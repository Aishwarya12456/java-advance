package keyeventdemo;
import java.awt.*;
import java.awt.event.*;
import java.util.Date;

class MyFrame extends Frame implements  KeyListener{
    Label l1,l2,l3,l4;
    MyFrame(){
        super("KEYWORDDEMO");
        l1=new Label("");
        l2=new Label("");
        l3=new Label("");
        l4=new Label("");
        setLayout(null);
        l1.setBounds(30,10,100,20);
        l2.setBounds(30,40,100,20);
        l3.setBounds(30,70,100,20);
        l4.setBounds(30,100,100,20);
        add(l1);
        add(l2);
        add(l3);
        add(l4);
        addKeyListener(this);
    }



    public void keyTyped(KeyEvent e) {
        l3.setText("key typed");
        l4.setText(new Date(e.getWhen())+"");

    }

    public void keyPressed(KeyEvent e) {
        l1.setText("key pressed");
        l2.setText("");
    }


    public void keyReleased(KeyEvent e) {
        l2.setText("key released");
        l1.setText("");
        l3.setText("");
        l4.setText("");
    }

    }



    public class keyeventdemo {
            public static void main(String[] args) {

                MyFrame f = new MyFrame();
                f.setSize(500, 500);
                f.setVisible(true);


            }
        }

