import java.awt.*;
class AWT
{
    public static void main(String[] args) 
    {
        Frame f = new Frame("AWT Example");
        Button b = new Button("Click Me");
        b.setBounds(100, 100, 80, 30);
        f.add(b);
        f.setSize(300, 200);
        f.setLayout(null);
        f.setVisible(true);
    }
}
