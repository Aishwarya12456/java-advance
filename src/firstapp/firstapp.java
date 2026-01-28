package firstapp;
import java.awt.*;
public class firstapp {
    public static void main(String[] args){
        Frame f= new Frame("my first app");
        f.setLayout(new FlowLayout());
                f.setVisible(true);
                f.setSize(300,300);
                Button b=new Button("ok");
                Label l=new Label("Name");
                TextField tf=new TextField(20);
                f.add(l);
                f.add(tf);
                f.add(b);
    }

}
