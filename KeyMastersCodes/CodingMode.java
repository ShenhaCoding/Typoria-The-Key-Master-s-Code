import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Color;

public class CodingMode { 
    JFrame frame;
    private int randomProblem;
    private int lives = 5;
    private JLabel livesLabel;

    CodingMode() {
        
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.DARK_GRAY);
        frame.setTitle("Typoria: The Key Master's Code");
        frame.setSize(2200, 1038);
        frame.setLayout(null);

        JLabel problemLabel = new JLabel();
        problemLabel.setFont(new Font("Arial", Font.PLAIN, 30)); 
        problemLabel.setVerticalAlignment(SwingConstants.TOP);
        problemLabel.setHorizontalAlignment(SwingConstants.LEFT);
        problemLabel.setForeground(Color.BLACK);
        problemLabel.setOpaque(true);
        problemLabel.setBackground(Color.GRAY);
        problemLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        problemLabel.setBounds(100, 100, 800, 500); // Adjust position and size as needed
        frame.add(problemLabel);

        JLabel Output = new JLabel();
        Output.setFont(new Font("Arial", Font.PLAIN, 50)); 
        Output.setHorizontalAlignment(SwingConstants.RIGHT);
        Output.setForeground(Color.BLACK);
        Output.setOpaque(true);
        Output.setBackground(Color.GRAY);
        Output.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        Output.setBounds(1000, 100, 800, 500); 
        frame.add(Output);

        JLabel FirstText = new JLabel("Problem Statement");
        FirstText.setFont(new Font("Arial", Font.BOLD, 40));
        FirstText.setHorizontalAlignment(SwingConstants.LEFT);
        FirstText.setForeground(Color.WHITE);
        FirstText.setBounds(100, 50, 400, 50); 
        frame.add(FirstText);

        JLabel SecondText = new JLabel("Expected Output");
        SecondText.setFont(new Font("Arial", Font.BOLD, 40));
        SecondText.setHorizontalAlignment(SwingConstants.RIGHT);
        SecondText.setForeground(Color.WHITE);
        SecondText.setBounds(900, 50, 400, 50); // Below Output
        frame.add(SecondText);

        // Lives label
        livesLabel = new JLabel("Lives: " + lives);
        livesLabel.setFont(new Font("Arial", Font.BOLD, 40));
        livesLabel.setForeground(Color.RED);
        livesLabel.setBounds(1300, 750, 300, 50);
        frame.add(livesLabel);

        JTextArea typingBox = new JTextArea();
        typingBox.setFont(new Font("Arial", Font.PLAIN, 40));
        typingBox.setLineWrap(true);
        typingBox.setWrapStyleWord(true);
        typingBox.setForeground(Color.BLACK);
        typingBox.setBackground(Color.WHITE);
        typingBox.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        typingBox.setBounds(100, 620, 800, 300); 
        frame.add(typingBox); 

        JButton compile = new JButton();
        compile = new JButton("COMPILE");
        compile.setFont(new Font("Arial", Font.BOLD, 25));
        compile.setFocusable(false);
        compile.setBounds(1600,850,200,100);
        frame.add(compile);

        JButton Back = new JButton();
        Back = new JButton("BACK");
        Back.setFont(new Font("Arial", Font.BOLD, 25));
        Back.setFocusable(false);
        Back.setBounds(1300,850,200,100);
        frame.add(Back);

       
        final int[][] problemRanges = {
            {0, 9}, {11, 19}, {21, 31}, {33, 41}, {43, 50},
            {52, 62}, {64, 73}, {75, 86}, {88, 97}, {99, 109},
            {111, 120}, {122, 132}
        };

       
        final int[][] answerRanges = {
            {0, 2},
            {3, 5},    
            {6, 7},    
            {8, 10},   
            {11, 12},  
            {13, 14},  
            {15, 17},  
            {18, 20},  
            {21, 23},  
            {24, 25},  
            {26, 27},  
            {28, 29}   
        };

        final java.util.function.IntConsumer loadProblemAndOutput = new java.util.function.IntConsumer() {
            @Override
            public void accept(int index) {
                try {
                    
                    java.nio.file.Path path = java.nio.file.Paths.get("CodingMode.txt");
                    java.util.List<String> allLines = java.nio.file.Files.readAllLines(path);
                    int start = 0;
                    int end = -1;
                    if (index >= 0 && index < problemRanges.length) {
                        start = problemRanges[index][0];
                        end = problemRanges[index][1];
                    }
                    StringBuilder problem = new StringBuilder();
                    for (int i = start; i <= end && i < allLines.size(); i++) {
                        problem.append(allLines.get(i)).append("\n");
                    }
                    problemLabel.setText("<html>" + problem.toString().replace("\n", "<br>") + "</html>");

                    java.nio.file.Path outputPath = java.nio.file.Paths.get("CodingModeOutput.txt");
                    java.util.List<String> outputLines = java.nio.file.Files.readAllLines(outputPath);
                    
                    String outText = "No output available";
                    if (index == 0) outText = outputLines.get(0);
                    else if (index == 1) outText = outputLines.get(1);
                    else if (index == 2) outText = outputLines.get(2) + "\n" + outputLines.get(3);
                    else if (index == 3) outText = outputLines.get(4);
                    else if (index == 4) outText = outputLines.get(5) + "\n" + outputLines.get(6);
                    else if (index == 5) outText = outputLines.get(7);
                    else if (index == 6) outText = outputLines.get(8);
                    else if (index == 7) outText = outputLines.get(9) + "\n" + outputLines.get(10);
                    else if (index == 8) outText = outputLines.get(11);
                    else if (index == 9) outText = outputLines.get(12);
                    else if (index == 10) outText = outputLines.get(13);
                    else if (index == 11) outText = outputLines.get(14) + "\n" + outputLines.get(15);

                    Output.setVerticalAlignment(SwingConstants.TOP);
                    Output.setHorizontalAlignment(SwingConstants.LEFT);
                    Output.setText("<html>" + outText.replace("\n", "<br>") + "</html>");
                } catch (java.io.IOException e) {
                    problemLabel.setText("Error loading problem: " + e.getMessage());
                    Output.setText("Error loading output: " + e.getMessage());
                }
            } 
        };

        Runnable resetGame = () -> {
            lives = 5;
            livesLabel.setText("Lives: " + lives);
            typingBox.setText("");
            this.randomProblem = (int)(Math.random() * problemRanges.length);
            loadProblemAndOutput.accept(this.randomProblem);
        };

        compile.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
            if (lives <= 0) {
                return;
            }
            String userAnswer = typingBox.getText();
            if (userAnswer == null || userAnswer.trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(frame, "Please enter an answer before compiling.");
                return;
            }

            int idx = CodingMode.this.randomProblem;
            if (idx < 0 || idx >= answerRanges.length) {
                javax.swing.JOptionPane.showMessageDialog(frame, "No answer range configured for this problem.");
                return;
            }

            int start = answerRanges[idx][0];
            int end = answerRanges[idx][1];
            if (start < 0 || end < start) {
                javax.swing.JOptionPane.showMessageDialog(frame, "No answer range configured for this problem.");
                return;
            }

            java.nio.file.Path ansPath = java.nio.file.Paths.get("CodingModeAns.txt");
            try {
                java.util.List<String> ansLines = java.nio.file.Files.readAllLines(ansPath);

               
                java.util.List<String> expected = new java.util.ArrayList<>();
                for (int i = start; i <= end && i < ansLines.size(); i++) {
                expected.add(ansLines.get(i).trim());
                }

   
                String[] userArr = userAnswer.split("\\R", -1);
                java.util.List<String> userLines = new java.util.ArrayList<>();
                for (String s : userArr) {
                userLines.add(s.trim());
                }
               
                while (!userLines.isEmpty() && userLines.get(userLines.size() - 1).isEmpty()) {
                userLines.remove(userLines.size() - 1);
                }

                boolean correct = false;
            
                if (userLines.size() == expected.size()) {
                    correct = true;
                    for (int i = 0; i < expected.size(); i++) {
                        String exp = expected.get(i).replaceAll("\\s+", " ").trim();
                        String usr = userLines.get(i).replaceAll("\\s+", " ").trim();
                        if (!exp.equalsIgnoreCase(usr)) {
                            correct = false;
                            break;
                        }
                    }
                } else {
                   
                    if (expected.size() == 1) {
                        String combined = String.join(" ", userLines).replaceAll("\\s+", " ").trim();
                        String exp = expected.get(0).replaceAll("\\s+", " ").trim();
                        if (exp.equalsIgnoreCase(combined)) {
                            correct = true;
                        }
                    }
                }

                if (correct) {
                    javax.swing.JOptionPane.showMessageDialog(frame, "Correct answer!");
                } else {
                    lives--;
                    livesLabel.setText("Lives: " + lives);
                    if (lives <= 0) {
                        int option = javax.swing.JOptionPane.showOptionDialog(
                            frame,
                            "Game Over!\nDo you want to try again or go back to Main Menu?",
                            "Game Over",
                            javax.swing.JOptionPane.YES_NO_OPTION,
                            javax.swing.JOptionPane.INFORMATION_MESSAGE,
                            null,
                            new String[]{"Try Again", "Main Menu"},
                            "Try Again"
                        );
                        if (option == 0) { 
                            resetGame.run();
                        } else { 
                            frame.dispose();
                            MainPage newMain = new MainPage();
                        }
                        return;
                    } else {
                        javax.swing.JOptionPane.showMessageDialog(frame, "Wrong answer. Showing the correct answer.\nLives left: " + lives);
                    }

                    StringBuilder sb = new StringBuilder();
                    for (int i = start; i <= end && i < ansLines.size(); i++) {
                        sb.append(ansLines.get(i));
                        if (i < end) sb.append(System.lineSeparator());
                    }
                    typingBox.setText(sb.toString());
                    typingBox.setCaretPosition(0);
                }
            } catch (java.io.IOException e) {
                javax.swing.JOptionPane.showMessageDialog(frame, "Error reading answer file: " + e.getMessage());
            }
            }
        });
        JButton showAnswer = new JButton("SHOW ANSWER");
        showAnswer.setFont(new Font("Arial", Font.BOLD, 25));
        showAnswer.setFocusable(false);
        showAnswer.setBounds(1900, 850, 200, 100);
        showAnswer.addActionListener(new java.awt.event.ActionListener() {
           
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
            int idx = CodingMode.this.randomProblem;
            if (idx < 0 || idx >= answerRanges.length) {
                javax.swing.JOptionPane.showMessageDialog(frame, "No answer configured for this problem.");
                return;
            }
            int start = answerRanges[idx][0];
            int end = answerRanges[idx][1];
            if (start < 0 || end < start) {
                javax.swing.JOptionPane.showMessageDialog(frame, "No answer configured for this problem.");
                return;
            }

            java.nio.file.Path ansPath = java.nio.file.Paths.get("CodingModeAns.txt");
            try {
                java.util.List<String> ansLines = java.nio.file.Files.readAllLines(ansPath);
                StringBuilder sb = new StringBuilder();
                for (int i = start; i <= end && i < ansLines.size(); i++) {
                sb.append(ansLines.get(i));
                if (i < end) sb.append(System.lineSeparator());
                }
                if (sb.length() == 0) {
                javax.swing.JOptionPane.showMessageDialog(frame, "Answer file does not contain the expected lines.");
                return;
                }
                typingBox.setText(sb.toString());
                typingBox.setCaretPosition(0);
            } catch (java.io.IOException ex) {
                javax.swing.JOptionPane.showMessageDialog(frame, "Error reading answer file: " + ex.getMessage());
            }
            }
        });
        frame.add(showAnswer);
        Back.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
            frame.dispose();
            MenuPage newMain = new MenuPage();
            }
        });

        this.randomProblem = (int)(Math.random() * problemRanges.length);
        loadProblemAndOutput.accept(this.randomProblem);

        
        java.awt.event.ActionListener nextAction = new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent ae) {
                if (lives <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(frame, "Game Over! Please try again or go back to Main Menu.");
                    return;
                }
                int newIndex;
                if (problemRanges.length <= 1) {
                    newIndex = 0;
                } else {
                    do {
                        newIndex = (int) (Math.random() * problemRanges.length);
                    } while (newIndex == CodingMode.this.randomProblem);
                }
                CodingMode.this.randomProblem = newIndex;
                loadProblemAndOutput.accept(newIndex);
                typingBox.setText("");
            }
        };

        JButton Next = new JButton();
        Next = new JButton("NEXT");
        Next.setFont(new Font("Arial", Font.BOLD, 25));
        Next.setFocusable(false);
        Next.setBounds(1000,850,200,100);
        Next.addActionListener(nextAction);
        frame.add(Next);

        frame.setVisible(true);

    }
    
}
