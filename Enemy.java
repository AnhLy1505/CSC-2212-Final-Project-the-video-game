import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.util.Random;
import javafx.animation.AnimationTimer;
public abstract class  Enemy
{
    protected double EnemySpawnX;
    protected double EnemySpawnY;
    static final double EnemyW = 100.0;
    static final double EnemyH = 50.0;
    protected ImageView EnemyView;
    
    public Enemy(String s)
    {
        Image i = new Image(s);
        this.EnemyView = new ImageView(i);
        
    }
    
    public abstract ImageView getEnemyView();
}