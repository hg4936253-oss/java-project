import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class OxGameGUI implements ActionListener {

    JFrame f;
    JButton[] b = new JButton[9];
    char p = 'X';
    int move = 0;

    OxGameGUI(){

        f = new JFrame("Tic Tac Toe");

        for(int i=0;i<9;i++){
            b[i] = new JButton("");
            b[i].setFont(new Font("Arial",Font.BOLD,50));
            b[i].addActionListener(this);
            f.add(b[i]);
        }

        f.setLayout(new GridLayout(3,3));
        f.setSize(300,300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        JButton btn = (JButton)e.getSource();

        if(btn.getText().equals("")){
            btn.setText(String.valueOf(p));
            move++;

            if(checkWin()){
                JOptionPane.showMessageDialog(f,"Player "+p+" Wins!");
                System.exit(0);
            }
            if(move == 9){
                JOptionPane.showMessageDialog(f,"Match Draw!");
                System.exit(0);
            }

            if(p=='X')
                p='O';
            else
                p='X';
        }
    }

    boolean checkWin(){

        String a = b[0].getText();
        String b1 = b[1].getText();
        String c = b[2].getText();
        String d = b[3].getText();
        String e = b[4].getText();
        String f = b[5].getText();
        String g = b[6].getText();
        String h = b[7].getText();
        String i = b[8].getText();

        if(a.equals(b1) && b1.equals(c) && !a.equals("")) return true;
        if(d.equals(e) && e.equals(f) && !d.equals("")) return true;
        if(g.equals(h) && h.equals(i) && !g.equals("")) return true;

        if(a.equals(d) && d.equals(g) && !a.equals("")) return true;
        if(b1.equals(e) && e.equals(h) && !b1.equals("")) return true;
        if(c.equals(f) && f.equals(i) && !c.equals("")) return true;

        if(a.equals(e) && e.equals(i) && !a.equals("")) return true;
        if(c.equals(e) && e.equals(g) && !c.equals("")) return true;

        return false;
    }

    public static void main(String[] args){
        new OxGameGUI();
    }
}