package replica;
import java.awt.*;

public class replica {
    public Image _image;
    public int x;
    public int y;
    public replica(String s, int _x, int _y) {
        x = _x;
        y = _y;
        _image = Toolkit.getDefaultToolkit().createImage(s);
    }
}