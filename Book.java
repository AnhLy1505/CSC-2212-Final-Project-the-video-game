import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
public class Book extends Item
{
    public Book(String s)
    {
        super(s);
    }
    
    @Override
    public ImageView getItemView()
    {
        return this.ItemView;
    }
}