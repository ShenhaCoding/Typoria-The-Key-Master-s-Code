import javax.swing.*;
import java.io.*;
import java.util.*;
import java.awt.Color;
import java.awt.Font;

public class HackerMode {
    JFrame frame;

    HackerMode() {

        JButton back = new JButton();
        back = new JButton("Back");
        back.setFont(new Font("Arial", Font.BOLD, 25));
        back.setFocusable(false);
        back.setBounds(100, 850, 200, 100);

        
        JLabel timerLabel = new JLabel("Time: ");
        timerLabel.setFont(new Font("Digital-7", Font.BOLD, 30));
        timerLabel.setBounds(850, 900, 300, 40);
        timerLabel.setForeground(Color.WHITE);
        frame = null; 
        timerLabel.setText("Time: 0:00");

        JTextField timeInput = new JTextField("60");
        timeInput.setFont(new Font("Arial", Font.PLAIN, 30));
        timeInput.setBounds(850, 950, 80, 40);

        JButton startTimerBtn = new JButton("START");
        startTimerBtn.setFont(new Font("Arial", Font.BOLD, 20));
        startTimerBtn.setBounds(950,950,100, 40);

        java.util.function.Function<Integer, String> formatTime = (totalSeconds) -> {
            int mins = totalSeconds / 60;
            int secs = totalSeconds % 60;
            return String.format("%d:%02d", mins, secs);
        };


        final int[] timeLeft = {0};
        final javax.swing.Timer[] timer = {null};
        final boolean[] timerStarted = {false};
        final boolean[] gameOver = {false};

        startTimerBtn.addActionListener(e -> {
            if (timer[0] != null) timer[0].stop();
            try {
            String input = timeInput.getText().trim();
            int seconds;
            if (input.contains(":")) {
                String[] parts = input.split(":");
                if (parts.length != 2) throw new NumberFormatException();
                int mins = Integer.parseInt(parts[0]);
                int secs = Integer.parseInt(parts[1]);
                if (mins < 0 || secs < 0 || secs >= 60) throw new NumberFormatException();
                seconds = mins * 60 + secs;
            } else {
                seconds = Integer.parseInt(input);
                if (seconds < 0) throw new NumberFormatException();
            }
            if (seconds == 0) throw new NumberFormatException();
            timeLeft[0] = seconds;
            timerLabel.setText("Time: " + formatTime.apply(timeLeft[0]));
            timerStarted[0] = true;
            gameOver[0] = false;
            timer[0] = new javax.swing.Timer(1000, evt -> {
                if (timeLeft[0] > 0) {
                timeLeft[0]--;
                timerLabel.setText("Time: " + formatTime.apply(timeLeft[0]));
                if (timeLeft[0] == 0) {
                    timer[0].stop();
                    timerStarted[0] = false;
                    gameOver[0] = true;
                    JOptionPane.showMessageDialog(frame, "Time's up! Game Over.");
                }
                }
            });
            timer[0].start();
            } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter time as seconds or mm:ss (e.g., 90 or 1:30)");
            }
        });

        JButton compile = new JButton("COMPILE");
        compile.setFont(new Font("Arial", Font.BOLD, 25));
        compile.setFocusable(false);
        compile.setBounds(1600,850,200,100);

        for (java.awt.event.ActionListener al : compile.getActionListeners()) {
            compile.removeActionListener(al);
        }
        compile.addActionListener(e -> {
            String problemText = null;
            for (java.awt.Component comp : frame.getContentPane().getComponents()) {
            if (comp instanceof JLabel) {
                String t = ((JLabel) comp).getText();
                if (t != null && !t.trim().isEmpty()) { problemText = t; break; }
            }
            }

            String typedText = "";
            for (java.awt.Component comp : frame.getContentPane().getComponents()) {
            if (comp instanceof JScrollPane) {
                JViewport vp = ((JScrollPane) comp).getViewport();
                java.awt.Component view = vp.getView();
                typedText = ((JTextArea) view).getText();
                break;
            }
            }

            if (problemText == null) {
            JOptionPane.showMessageDialog(frame, "No problem found to check against.");
            return;
            }

            int index = -1;
            try (BufferedReader r = new BufferedReader(new FileReader("HardMode.txt"))) {
            String line;
            int i = 0;
            while ((line = r.readLine()) != null) {
                if (line.replaceAll("\\s+", " ").trim().equals(problemText.replaceAll("\\s+", " ").trim())) { 
                index = i; 
                break; 
                }
                i++;
            }
            } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error reading HardMode: " + ex.getMessage());
            return;
            }

            if (index == -1) {
            JOptionPane.showMessageDialog(frame, "Displayed problem not HardMode.");
            return;
            }

            // read the corresponding answer from EasyAnswer.txt (same line index)
            String correctAnswer = null;
            try (BufferedReader r = new BufferedReader(new FileReader("HardModeAns.txt"))) {
            String line;
            int i = 0;
            while ((line = r.readLine()) != null) {
                if (i == index) { correctAnswer = line; break; }
                i++;
            }
            } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error reading HardModeAns.txt: " + ex.getMessage());
            return;
            }

            if (correctAnswer == null) {
            JOptionPane.showMessageDialog(frame, "No corresponding answer found in HardModeAns.txt.");
            return;
            }

            // compare answers (trim and case-insensitive)
            boolean match = correctAnswer.trim().equalsIgnoreCase(typedText.trim());
            if (match) {
            JOptionPane.showMessageDialog(frame, "Congratulations! You got it correct!");
            int option = JOptionPane.showOptionDialog(
                frame,
                "Do you want another problem or go back to main menu?",
                "Next Step",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new Object[]{"Another Problem", "Back to Menu"},
                "Another Problem"
            );
            if (option == JOptionPane.YES_OPTION) {
                String newProblem = getRandomProblem();
                for (java.awt.Component comp : frame.getContentPane().getComponents()) {
                if (comp instanceof JLabel) {
                    ((JLabel) comp).setText(newProblem);
                    break;
                }
                }
                // Clear the typing box and update the problem label to the new problem
                for (java.awt.Component comp : frame.getContentPane().getComponents()) {
                    if (comp instanceof JScrollPane) {
                        JViewport vp = ((JScrollPane) comp).getViewport();
                        java.awt.Component view = vp.getView();
                        if (view instanceof JTextArea) {
                            ((JTextArea) view).setText("");
                        }
                    } else if (comp instanceof JLabel) {
                        ((JLabel) comp).setText(newProblem);
                    }
                }
            } else if (option == JOptionPane.NO_OPTION) {
                frame.dispose();
                new MenuPage();
            }
            } else {
            JOptionPane.showMessageDialog(frame, "Incorrect.\nExpected: " + correctAnswer);
            }
        });

        frame = new JFrame(); 
        SwingUtilities.invokeLater(() -> {
            frame.add(timerLabel);
            frame.add(timeInput);
            frame.add(startTimerBtn);
        });

        startTimerBtn.addActionListener(e -> {
            if (timer[0] != null) timer[0].stop();
            try {
            int seconds = Integer.parseInt(timeInput.getText().trim());
            if (seconds <= 0) throw new NumberFormatException();
            timeLeft[0] = seconds;
            timerLabel.setText("Time: " + timeLeft[0]);
            timerStarted[0] = true;
            gameOver[0] = false;
            timer[0] = new javax.swing.Timer(1000, evt -> {
                if (timeLeft[0] > 0) {
                timeLeft[0]--;
                timerLabel.setText("Time: " + timeLeft[0]);
                if (timeLeft[0] == 0) {
                    timer[0].stop();
                    timerStarted[0] = false;
                    gameOver[0] = true;
                    JOptionPane.showMessageDialog(frame, "Time's up! Game Over.");
                }
                }
            });
            timer[0].start();
            } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid positive number for time.");
            }
        });
        back.addActionListener((var1) -> {
         this.frame.dispose();
         new MenuPage();
      });

        compile = new JButton("COMPILE");
        compile.setFont(new Font("Arial", Font.BOLD, 25));
        compile.setFocusable(false);
        compile.setBounds(1600,850,200,100);

        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(Color.DARK_GRAY);
        frame.setResizable(false);
        frame.setTitle("Typoria: The Key Master's Code");
        frame.setSize(1925, 1038);
        frame.setLayout(null);
        frame.add(compile);
        frame.add(back);


        compile.addActionListener(e -> {
            String problemText = null;
            for (java.awt.Component comp : frame.getContentPane().getComponents()) {
            if (comp instanceof JLabel) {
                String t = ((JLabel) comp).getText();
                if (t != null && !t.trim().isEmpty()) { problemText = t; break; }
            }
            }
            String typedText = "";
            for (java.awt.Component comp : frame.getContentPane().getComponents()) {
            if (comp instanceof JScrollPane) {
                JViewport vp = ((JScrollPane) comp).getViewport();
                java.awt.Component view = vp.getView();
                typedText = ((JTextArea) view).getText();
                try {
                    if (problemText == null) {
                        JOptionPane.showMessageDialog(frame, "No problem found to check against.");
                        return;
                    }

                    // find the index of the problem in Easy.txt
                    int index = -1;
                    try (BufferedReader r = new BufferedReader(new FileReader("HardMode.txt"))) {
                        String line;
                        int i = 0;
                        while ((line = r.readLine()) != null) {
                            if (line.equals(problemText)) { index = i; break; }
                            i++;
                        }
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error reading HardMode.txt: " + ex.getMessage());
                        return;
                    }

                    if (index == -1) {
                        JOptionPane.showMessageDialog(frame, "Displayed problem not found in Easy.txt.");
                        return;
                    }

                    int startLine, endLine;
                    switch (index) {
                        case 0:  startLine = 1;  endLine = 3;  break;   // Question 1
                        case 1:  startLine = 5;  endLine = 10; break;   // Question 2
                        case 2:  startLine = 12; endLine = 22; break;   // Question 3
                        case 3:  startLine = 24; endLine = 32; break;   // Question 4
                        case 4:  startLine = 34; endLine = 39; break;   // Question 5
                        case 5:  startLine = 41; endLine = 44; break;   // Question 6
                        case 6:  startLine = 46; endLine = 57; break;   // Question 7
                        case 7:  startLine = 59; endLine = 65; break;   // Question 8
                        case 8:  startLine = 67; endLine = 76; break;   // Question 9
                        case 9:  startLine = 78; endLine = 85; break;   // Question 10
                        default:
                            JOptionPane.showMessageDialog(frame, "No answer range mapped for this question.");
                            return;
                    }

                    // read the corresponding answer block from EasyAnswer.txt
                    StringBuilder correctSb = new StringBuilder();
                    try (BufferedReader r = new BufferedReader(new FileReader("EasyAnswer.txt"))) {
                        String line;
                        int i = 1; // 1-based line counting for EasyAnswer.txt
                        while ((line = r.readLine()) != null) {
                            if (i >= startLine && i <= endLine) {
                                if (correctSb.length() > 0) correctSb.append("\n");
                                correctSb.append(line);
                            }
                            if (i > endLine) break;
                            i++;
                        }
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error reading EasyAnswer.txt: " + ex.getMessage());
                        return;
                    }

                    if (correctSb.length() == 0) {
                        JOptionPane.showMessageDialog(frame, "No corresponding answer found in EasyAnswer.txt.");
                        return;
                    }

                    String correctAnswer = correctSb.toString();

                    boolean match = correctAnswer.trim().equalsIgnoreCase(typedText.trim());
                    if (match) {
                        JOptionPane.showMessageDialog(frame, "Correct!");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Incorrect.\nExpected: " + correctAnswer);
                    }
                    return;
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Unexpected error: " + ex.getMessage());
                    return;
                }
            } else if (comp instanceof JTextArea) {
                typedText = ((JTextArea) comp).getText();
                return; 
            }
            }

            if (problemText == null) {
            JOptionPane.showMessageDialog(frame, "No problem found to check against.");
            return;
            }

            int index = -1;
            try (BufferedReader r = new BufferedReader(new FileReader("HardMode.txt"))) {
            String line;
            int i = 0;
            while ((line = r.readLine()) != null) {
                if (line.replaceAll("\\s+", " ").trim().equals(problemText.replaceAll("\\s+", " ").trim())) { 
                    index = i; 
                    break; 
                }
                i++;
            }
            } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error reading Easy.txt: " + ex.getMessage());
            return;
            }

            if (index == -1) {
            JOptionPane.showMessageDialog(frame, "Displayed problem not found in Easy.txt.");
            return;
            }

            // read the corresponding answer from EasyAnswer.txt (same line index)
            String correctAnswer = null;
            try (BufferedReader r = new BufferedReader(new FileReader("HardModeAns.txt"))) {
            String line;
            int i = 0;
            while ((line = r.readLine()) != null) {
                if (i == index) { correctAnswer = line; break; }
                i++;
            }
            } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error reading EasyAnswer.txt: " + ex.getMessage());
            return;
            }

            if (correctAnswer == null) {
            JOptionPane.showMessageDialog(frame, "No corresponding answer fogund in EasyAnswer.txt.");
            return;
            }

            // compare answers (trim and case-insensitive)
            boolean match = correctAnswer.trim().equalsIgnoreCase(typedText.trim());
            if (match) {
            JOptionPane.showMessageDialog(frame, "Correct!");
            } else {
            JOptionPane.showMessageDialog(frame, "Incorrect.\nExpected: " + correctAnswer);
            }
        }); // Correctly close the action listener

        String randomProblem = getRandomProblem();

        JLabel problemLabel = new JLabel(randomProblem);
        problemLabel.setFont(new Font("Arial", Font.PLAIN, 50)); 
        problemLabel.setHorizontalAlignment(SwingConstants.CENTER);
        problemLabel.setForeground(Color.BLACK);
        problemLabel.setOpaque(true);
        problemLabel.setBackground(Color.GRAY);
        problemLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        problemLabel.setBounds(50, 50, 1800, 50); // Adjust position and size as needed
        problemLabel.setOpaque(true);
        frame.add(problemLabel);

        // Add typing box below the question
        JTextArea typingBox = new JTextArea();
        typingBox.setFont(new Font("Arial", Font.PLAIN, 40));
        typingBox.setLineWrap(true);
        typingBox.setBackground(Color.GRAY);
        typingBox.setWrapStyleWord(true);
        typingBox.setForeground(Color.BLACK);
        typingBox.setBackground(Color.GRAY);
        typingBox.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        typingBox.setOpaque(true);

     
        JScrollPane scrollPane = new JScrollPane(typingBox);
        scrollPane.setBounds(50, 120, 1800, 700); // Make it bigger and scrollable
        frame.add(scrollPane);

        frame.setVisible(true);
        }

    private String getRandomProblem() {
        List<String> problems = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("Easy.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                problems.add(line);
            }
        } catch (IOException e) {
            return "Error reading file: " + e.getMessage();
        }
        // If problems list is empty, return a default message
        if (problems.isEmpty()) {
            return "No problems found in Easy.txt";
        }
        // Pick a random problem from the list
        Random rand = new Random();
        return problems.get(rand.nextInt(problems.size()));
    }

    public static void main(String[] args) {
        new HackerMode();
    }
}