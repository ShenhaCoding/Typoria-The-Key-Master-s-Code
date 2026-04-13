import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

class MainPage implements ActionListener {

    JFrame fr = new JFrame();
    JButton START;
    JButton EXIT;
    JLabel BG;
    ImageIcon icon = new ImageIcon("BackGround2.jpg");

MainPage(){
        START = new JButton("START");
        START.setFocusable(false);
        START.setFont(new Font("Arial",java.awt.Font.BOLD,35));
        START.setForeground(Color.white);
        START.setBackground(Color.black);
        START.setBounds(400,300,200,50);
        START.addActionListener(this);
        START.setBorder(BorderFactory.createEtchedBorder());

        EXIT = new JButton("EXIT");
        EXIT.setFocusable(false);
        EXIT.setFont(new Font("Arial",Font.BOLD,35));
        EXIT.setForeground(Color.white);
        EXIT.setBounds(400,375,200,50);
        EXIT.setBorder(BorderFactory.createEtchedBorder());
        EXIT.addActionListener(e -> System.exit(0));
        EXIT.setBackground(Color.black);

        BG = new JLabel(icon);
        BG.setBounds(0,0,1000,700);
        BG.setOpaque(true);
        BG.setVisible(true);
        BG.setLayout(null);

        
        fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fr.setResizable(false);
        fr.setTitle("Typoria: The Key Master's Code");
        fr.setSize(1000,700);
        fr.setLocationRelativeTo(null);
        fr.setVisible(true);
        fr.add(START);
        fr.add(EXIT);
        fr.add(BG);

    }
@Override
public void actionPerformed(ActionEvent e) {
    if(e.getSource()== START){
        fr.dispose();
        MenuPage newMenu = new MenuPage();
    }

}
}