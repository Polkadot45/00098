package character;
import java.awt.*;
import java.awt.image.BufferedImage;

public class charcter {
    public Image _image;

//    BufferedImage
    public int x;
    public int y;
    public charcter(String s, int _x, int _y) {
        x = _x;
        y = _y;
        _image = Toolkit.getDefaultToolkit().createImage(s);
    }
}