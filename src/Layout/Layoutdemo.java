package Layout;
import java.awt.*;
import java.awt.event.*;
class MyFrame extends Frame {
    Button b1,b2,b3,b4,b5,b6;
    public MyFrame()
    {
        super("FlowLayout-demo");
        b1=new Button("one");
        b2=new Button("two");
        b3=new Button("three");
        b4=new Button("four");
        b5=new Button("five");
        b6=new Button("six");
//        FlowLayout f=new FlowLayout();
//        f.setAlignment(FlowLayout.RIGHT);
//        f.setHgap(100);
//        setLayout(f);
        add(b1,BorderLayout.NORTH);
//        add(b2,BorderLayout.EAST);
        add(b3,BorderLayout.SOUTH);
        add(b4,BorderLayout.WEST);
        add(b5,BorderLayout.CENTER);
        Panel p=new Panel();
        p.setLayout(new GridLayout(3,1));
        p.add(new Button("Mon"));
        p.add(new Button("Tue"));
        p.add(new Button("Wed"));
        add(p,BorderLayout.EAST);
        add(b6);

        }
    }

    public class Layoutdemo {
        public static void main(String[] args) {

            MyFrame f = new MyFrame();
            f.setSize(500, 500);
            f.setVisible(true);


    }
}

