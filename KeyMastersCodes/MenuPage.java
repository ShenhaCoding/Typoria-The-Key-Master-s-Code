import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class MenuPage implements ActionListener {

    JButton Normal;
    JButton Coding;
    JButton Hacker;
    JButton Back;
    JFrame frame = new JFrame();
    JLabel BG;
    ImageIcon MenuBG= new ImageIcon("MenuBG.jpg");

MenuPage() {

        BG = new JLabel(MenuBG);
        BG.setBounds(0,0,1000,700);
        BG.setOpaque(true);
        BG.setVisible(true);
        BG.setLayout(null);

        Back = new JButton("<<<");
        Back.setFont(new Font("Arial", Font.BOLD,20));
        Back.setFocusable(false);
        Back.setBounds(10, 10, 70, 30);
        Back.addActionListener(e -> {
            frame.dispose();
            MainPage newMain = new MainPage();
        });


        Normal = new JButton("Normal Mode");
        Normal.setFont(new Font("Arial", Font.BOLD,25));
        Normal.setFocusable(false);
        Normal.setBounds(400, 200, 200, 50);
        Normal.addActionListener(this);

        Coding = new JButton("Coding Mode");
        Coding.setFont(new Font("Arial", Font.BOLD,25));
        Coding.setFocusable(false);
        Coding.setBounds(400, 275, 200, 50);
        Coding.addActionListener(this);

        Hacker = new JButton("Hacker Mode");
        Hacker.setFont(new Font("Arial", Font.BOLD,25));
        Hacker.setFocusable(false);
        Hacker.setBounds(400, 350, 200, 50);
        Hacker.addActionListener(this);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setTitle("Typoria: The Key Master's Code");
        frame.setSize(1000, 700);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.add(Normal);
        frame.add(Coding);
        frame.add(Hacker);
        frame.add(Back);
        frame.add(BG);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()== Normal){
            frame.dispose();
            NormalMode newNormal = new NormalMode();
        }else if(e.getSource()== Coding){
            frame.dispose();
            CodingMode newCoding = new CodingMode();
        }else if(e.getSource()== Hacker){ 
            frame.dispose();
            new HackerMode();
        }
}
}