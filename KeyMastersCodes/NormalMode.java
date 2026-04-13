import javax.swing.*;
import java.io.*;
import java.util.*;
import java.awt.Color;
import java.awt.Font;

public class NormalMode {
    JFrame frame;

    NormalMode() {

        JButton back = new JButton();
        back = new JButton("BACK");
        back.setFont(new Font("Arial", Font.BOLD, 25));
        back.setFocusable(false);
        back.setBounds(100, 850,200 , 100);
        back.addActionListener((var1) -> {
         this.frame.dispose();
         new MenuPage();
      });

        JButton compile = new JButton();
        compile = new JButton("COMPILE");
        compile.setFont(new Font("Arial", Font.BOLD, 25));
        compile.setFocusable(false);
        compile.setBounds(1600,850,200,100);

        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.getContentPane().setBackground(Color.DARK_GRAY);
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

                    int index = -1;
                    try (BufferedReader r = new BufferedReader(new FileReader("Easy.txt"))) {
                        String line;
                        int i = 0;
                        while ((line = r.readLine()) != null) {
                            if (line.equals(problemText)) { index = i; break; }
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

                    StringBuilder correctSb = new StringBuilder();
                    try (BufferedReader r = new BufferedReader(new FileReader("EasyAnswer.txt"))) {
                        String line;
                        int i = 1; 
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
            try (BufferedReader r = new BufferedReader(new FileReader("Easy.txt"))) {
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

            String correctAnswer = null;
            try (BufferedReader r = new BufferedReader(new FileReader("EasyAnswer.txt"))) {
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
            JOptionPane.showMessageDialog(frame, "No corresponding answer found in EasyAnswer.txt.");
            return;
            }

            boolean match = correctAnswer.trim().equalsIgnoreCase(typedText.trim());
            if (match) {
            JOptionPane.showMessageDialog(frame, "Correct!");
            } else {
            JOptionPane.showMessageDialog(frame, "Incorrect.\nExpected: " + correctAnswer);
            }
        }); 

        String randomProblem = getRandomProblem();

        JLabel problemLabel = new JLabel(randomProblem);
        problemLabel.setFont(new Font("Arial", Font.PLAIN, 50)); 
        problemLabel.setHorizontalAlignment(SwingConstants.CENTER);
        problemLabel.setForeground(Color.BLACK);
        problemLabel.setOpaque(true);
        problemLabel.setBackground(Color.GRAY);
        problemLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        problemLabel.setBounds(50, 50, 1800, 50); 
        frame.add(problemLabel);

        JButton next = new JButton("NEXT");
        next.setFont(new Font("Arial", Font.BOLD, 25));
        next.setFocusable(false);
        next.setBounds(1350, 850, 200, 100);
        frame.add(next);

        next.addActionListener(e -> {
            String newProblem = getRandomProblem();
            problemLabel.setText(newProblem);
            for (java.awt.Component comp : frame.getContentPane().getComponents()) {
            if (comp instanceof JScrollPane) {
                JViewport vp = ((JScrollPane) comp).getViewport();
                java.awt.Component view = vp.getView();
                if (view instanceof JTextArea) {
                ((JTextArea) view).setText("");
                }
            }
            }
        });
        
        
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
        scrollPane.setBounds(50, 120, 1800, 700); 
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
        
        if (problems.isEmpty()) {
            return "No problems found in Easy.txt";
        } 

        Random rand = new Random();
        return problems.get(rand.nextInt(problems.size()));
    }

    public static void main(String[] args) {
        new NormalMode();
    }
}