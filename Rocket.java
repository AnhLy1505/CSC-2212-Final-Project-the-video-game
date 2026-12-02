import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Random;
import javafx.animation.AnimationTimer;
public class Rocket extends Enemy
{
    public Rocket(String s)
    {
        super(s);
        this.EnemySpawnX = -50.0;
        this.EnemySpawnY = (Math.random() * 901) +50;
        this.EnemyView.setX(this.EnemySpawnX);
        this.EnemyView.setY(this.EnemySpawnY);
        this.EnemyView.setFitWidth(EnemyW);
        this.EnemyView.setFitHeight(EnemyH);
      
        
    }
    @Override
    public ImageView getEnemyView()
    {
        return this.EnemyView;
    }
    
}