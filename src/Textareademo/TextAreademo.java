package Textareademo;
import java.awt.*;
import java.awt.event.*;
class MyFrame extends  Frame implements  ActionListener{
    TextArea ta;
    TextField tf;
    Label l;
    Button b;
    MyFrame(){
        super("Text area demo ");
        l=new Label("");
        ta=new TextArea(10,30);
        tf=new TextField(20);
        b=new Button("click");
        setLayout(new FlowLayout());
        add(ta);
        add(l);
        add(tf);
        add(b);
        b.addActionListener(this);
    }


    public void actionPerformed(ActionEvent e) {
//        l.setText(ta.getSelectedText());
//         ta.append(tf.getText());
        ta.insert(tf.getText(),ta.getCaretPosition());
    }
}

public class TextAreademo {
    public static void main(String[] args)
    {
        MyFrame f=new MyFrame();
        f.setSize(500,500);
        f.setVisible(true);

    }
}
