package botton;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class botton {
    public BufferedImage _image;
    public int x;
    public int y;
    public botton(String path, int _x, int _y) throws IOException {
        x = _x;
        y = _y;
        _image = ImageIO.read(new File(path));
    }
}