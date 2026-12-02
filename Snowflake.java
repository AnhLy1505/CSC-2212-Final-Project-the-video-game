import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Snowflake extends Item
{
    public Snowflake(String s)
    {
        super(s);
       
    }
    @Override
    public ImageView getItemView()
    {
        return this.ItemView;
    }
    
}