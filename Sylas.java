import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
public class Sylas implements SylasAble
{
    ImageView SylasView;
    
    public Sylas()
    {
       Image i = new Image("file:Sylas.png");
       SylasView = new ImageView(i);
       SylasView.setFitHeight(Height);
       SylasView.setFitWidth(Width);
       SylasView.setX(SpawnX);
       SylasView.setY(SpawnY);
       
      
    }
    
    @Override 
    public ImageView getSylas()
    {
        return this.SylasView;
    }
    
    
}