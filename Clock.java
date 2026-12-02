import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Clock extends Item
{
    public Clock(String s)
    {
        super(s);
     
    }
    
    @Override
    public ImageView getItemView()
    {
        return this.ItemView;
    }
}