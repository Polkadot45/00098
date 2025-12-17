package botton;
import java.awt.*;

public class botton {
    public Image _image;
    public int x;
    public int y;
    public botton(String s, int _x, int _y) {
        x = _x;
        y = _y;
        _image = Toolkit.getDefaultToolkit().createImage(s);
    }
}