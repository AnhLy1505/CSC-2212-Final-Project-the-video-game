
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.layout.Pane;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.input.KeyCode;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.Background;
import javafx.scene.layout.*;
import java.util.Timer;
import java.util.TimerTask;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.text.*;
import java.util.List;
import javafx.scene.Node;

public class ShadowEffectTest extends Application
{
    public void start(Stage stage)
    {
       double opacity = 1.0;
       
       Pane root = new Pane();
    
       
       SylasAble sylas = new Sylas();
       ImageView SylasView = sylas.getSylas();
       
       
       Image i = new Image("Shadowreal.png");
       ImageView[] sylasShadow = new  ImageView[45];
      
       sylasShadow[sylasShadow.length-1] = SylasView;  
           
        for(int x = sylasShadow.length-2; x>= 0;x--){
       ImageView shadowView = new ImageView(i);
       shadowView.setFitHeight(100.0);
       shadowView.setFitWidth(80.0);
       sylasShadow[x] = shadowView;
       sylasShadow[x].setX(sylasShadow[sylasShadow.length-1].getX());
       sylasShadow[x].setY(sylasShadow[sylasShadow.length-1].getY());
       sylasShadow[x].setOpacity(opacity);
       opacity -= 0.03;

       }
       Pane shadowPane = new Pane(sylasShadow);
          
       
       root.getChildren().add(shadowPane);
       Scene scene = new Scene(root, 1000,1000);
       scene.setOnKeyPressed(evt ->{
       KeyCode keycode = evt.getCode();
            if(keycode == keycode.D && sylasShadow[sylasShadow.length-1].getX() < 900){
                   sylasShadow[sylasShadow.length-1].setX( sylasShadow[sylasShadow.length-1].getX()+30.0);
                }
           else if (keycode == keycode.A && sylasShadow[sylasShadow.length-1].getX() > 0)
                   sylasShadow[sylasShadow.length-1].setX( sylasShadow[sylasShadow.length-1].getX()-30.0);
           else if (keycode == keycode.W && sylasShadow[sylasShadow.length-1].getY() > 10)
                   sylasShadow[sylasShadow.length-1].setY( sylasShadow[sylasShadow.length-1].getY()-30.0);
           else if (keycode == keycode.S && sylasShadow[sylasShadow.length-1].getY() < 900)
               sylasShadow[sylasShadow.length-1].setY( sylasShadow[sylasShadow.length-1].getY()+30.0);
             for (int z = 0; z < sylasShadow.length-1; z++)
         { 
            sylasShadow[z].setX(sylasShadow[z + 1].getX());
            sylasShadow[z].setY(sylasShadow[z + 1].getY());
          }
                  
            });
       stage.setScene(scene);
       stage.show();
       
    }
}