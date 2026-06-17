import java.awt.*;

public class ContainerExample 
{
    public static void main(String[] args)
     {
        Frame f = new Frame("Container Example");

        // Frame is a Container
        Button b1 = new Button("OK");
        Button b2 = new Button("Cancel");

        // By default, Frame uses BorderLayout
        f.add(b1, BorderLayout.NORTH);
        f.add(b2, BorderLayout.SOUTH);

        f.setSize(300, 200);
        f.setVisible(true);
    }
}
