package Listboxdemo;
import java.awt.*;
import java.awt.event.*;
class MyFrame extends  Frame implements ItemListener,ActionListener
{
    List l;
    Choice c;
    TextArea ta;
    MyFrame(){
        super("Listbox demo");
        l=new List(4,true);
        c=new Choice();
        ta=new TextArea(20,30);
        l.add("Monday");
        l.add("Tuesday");
        l.add("Wednesday");
        l.add("Thursday");
        l.add("Friday");
        l.add("Saturday");
        l.add("Sunday");
        //month
        c.add("x");
        c.add("y");
        c.add("z");
        c.add("t");
        c.add("u");
        setLayout(new FlowLayout());
        add(l);
        add(c);
        add(ta);
        l.addItemListener(this);
        c.addItemListener(this);
        l.addActionListener(this);

    }

    public void itemStateChanged(ItemEvent ie) {

        if(ie.getSource()==l)
        ta.setText(l.getSelectedItem());
else
    ta.setText(c.getSelectedItem());


    }

  //to display all selected items
    public void actionPerformed(ActionEvent e) {
        String list[]=l.getSelectedItems();
        String txt="";
        for(String x:list)
            txt+=x+"\n";
        ta.setText(txt);
        

    }
}

public class listboxdemo {
    public static void main(String[] args){

        MyFrame f=new MyFrame();
        f.setSize(500,500);
        f.setVisible(true);
    }
}
