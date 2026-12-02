import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Random;
import javafx.animation.AnimationTimer;
public class Shuriken extends Enemy

{
    
    public Shuriken(String s)
    {
        super(s);
        this.EnemySpawnX = (Math.random() * 901) +50;
        this.EnemySpawnY = -50.0;
        this.EnemyView.setX(this.EnemySpawnX);
        this.EnemyView.setY(this.EnemySpawnY);
        this.EnemyView.setFitWidth(50.0);
        this.EnemyView.setFitHeight(50.0);
       
    }
    @Override
    public ImageView getEnemyView()
    {
        return this.EnemyView;
    }

}