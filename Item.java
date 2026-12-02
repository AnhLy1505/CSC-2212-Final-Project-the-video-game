import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Random;

public abstract class Item
{
    protected double ItemSpawnX;
    protected double ItemSpawnY;
    static final double ItemW = 48.0;
    static final double ItemH = 48.0;
    protected ImageView ItemView;
    public Item(String nameItem)
    {

        this.ItemSpawnX = (Math.random() * 901) + 50;
        this.ItemSpawnY = (Math.random() * 901) + 50;
        Image i = new Image(nameItem);
        ItemView = new ImageView(i);
        ItemView.setX(ItemSpawnX);
        ItemView.setY(ItemSpawnY);
        ItemView.setFitWidth(ItemW);
        ItemView.setFitHeight(ItemH);
    }
    public abstract ImageView getItemView();
}