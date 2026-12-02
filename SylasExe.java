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
import javafx.scene.Node;

public class SylasExe extends Application
{
   private int life = 3;
   private int  score = 0;
   private double speed = 0.15;
   private double SylasSpeed = 10.0;
   private double rotate = 5.5;
   private double opacity = 1.0;
   private Player player = new Player("Steve", 0);
   public static void throwNullName(boolean valid) throws NullNameException
   {
       if(valid)
       {
           throw new NullNameException("Bro please enter your name to start the game!");
       }
   }
   
   public Scene mainScene()
   {
       
       Label scoreLab = new Label("SCORE: "+ score);
       scoreLab.setFont(Font.font("Impact",30));
       scoreLab.setTextFill(Color.YELLOW);
       scoreLab.setLayoutX(450.0);
       scoreLab.setLayoutY(0.0);
       

       Label lifeLab = new Label("LIFE: "+life);
       lifeLab.setFont(Font.font("Impact",30));
       lifeLab.setTextFill(Color.YELLOW);
       lifeLab.setLayoutX(80.0);
       lifeLab.setLayoutY(0.0);
       
       
       
       SylasAble sylas = new Sylas();
       ImageView SylasView = sylas.getSylas();
       
       Image i = new Image("Shadowreal.png");
       ImageView[] sylasShadow = new ImageView[45];
       sylasShadow[sylasShadow.length-1] = SylasView;
       for(int x = sylasShadow.length-2; x>= 0;x--){
       ImageView shadowView = new ImageView(i);
       shadowView.setFitHeight(100.0);
       shadowView.setFitWidth(80.0);
       sylasShadow[x] = shadowView;
       sylasShadow[x].setX(sylasShadow[sylasShadow.length-1].getX()+10.0);
       sylasShadow[x].setY(sylasShadow[sylasShadow.length-1].getY());
       sylasShadow[x].setOpacity(opacity);
       opacity -= 0.02;
       }
       Pane shadowPane = new Pane(sylasShadow);

        
      
       Item book = new Book("Book.png");
       ImageView bookView = book.getItemView();
    
       Item clock = new Clock("Clock.png");
       ImageView clockView = clock.getItemView();
        AnimationTimer clockAnimation = new AnimationTimer() {
            public void handle( long time) {
                clockView.setVisible(false);
                if(score % 7 == 0 && score!=0)
                {
                    clockView.setVisible(true);
                }
                
            }
        };
        clockAnimation.start();
        
        
       
       Item snowflake = new Snowflake("Snowflake.png");
       ImageView snowView = snowflake.getItemView();
        AnimationTimer snowAnimation = new AnimationTimer() {
            public void handle( long time) {
                snowView.setVisible(false);
               
                if(score % 25 == 0 && score!=0)
                {
                    snowView.setVisible(true);
                }
                
            }
        };
        snowAnimation.start();
       
        
        
      
       Enemy rocket = new Rocket("Rocket.png");
       ImageView rocketView = rocket.getEnemyView();
    
    
   
   
    Enemy FireBall = new FireBall("FireBall.png");
    ImageView FireView = FireBall.getEnemyView();
    
    Enemy Shuriken = new Shuriken("Shuriken.png");
    ImageView shurikenView = Shuriken.getEnemyView();
    
     
    

       
       Pane root = new Pane();
       
        root.getChildren().add(shadowPane);
       shadowPane.setVisible(false);
       
       root.getChildren().add(SylasView);
       
       root.getChildren().add(scoreLab);
       
       root.getChildren().add(lifeLab);
       
       root.getChildren().add(bookView);
      
       root.getChildren().add(clockView);
      
       root.getChildren().add(snowView);
       snowView.setVisible(false);
       
       clockView.setVisible(false);
       
       root.getChildren().add(rocketView);
       
       root.getChildren().add(FireView);
      
       root.getChildren().add(shurikenView);
       
      
       
       
       

       
       
       Scene scene = new Scene(root, 1000, 1000);
       
       AnimationTimer RocketAnimation = new AnimationTimer() {
            public void handle( long time) { 
               rocketView.setX(rocketView.getX() + speed);
               if(rocketView.getX() > 930.0)
               {
                   double RocketY = (Math.random() * 901)+50;
                   rocketView.setX(-50.0);
                   rocketView.setY(RocketY);
               }  
    
    if(rocketView.getBoundsInParent().intersects(SylasView.getBoundsInParent()))
        {
        
        life--;
        
        double RocketY = (Math.random() * 901)+50;
        rocketView.setX(-50.0);
        rocketView.setY(RocketY);
      
        lifeLab.setText("LIFE: "+ life);
        if(life == 0)
        {
            player.setScore(score);
            scene.setRoot(overPane());
            
        }
   
      }
      
     }
     };
   RocketAnimation.start();
       
   
   AnimationTimer FireAnimation = new AnimationTimer() { 
            public void handle( long time) { 
               FireView.setX(FireView.getX() - speed);
               if(FireView.getX() < -50.0)
               {
                   double FireY = (Math.random() * 901)+50;
                   FireView.setX(910.0);
                   FireView.setY(FireY);
               }  
   
    if(FireView.getBoundsInParent().intersects(SylasView.getBoundsInParent()))
        {
        
        life--;
      
        double FireY = (Math.random() * 901)+50;
        FireView.setX(910.0);
        FireView.setY(FireY);
        lifeLab.setText("LIFE: "+ life);
        if(life == 0)
        {
            player.setScore(score);
            scene.setRoot(overPane());
           
        }
      }
     }
     };
   FireAnimation.start();
   
   AnimationTimer ShurikenAnimation = new AnimationTimer() { 
            public void handle( long time) { 
               shurikenView.setY(shurikenView.getY() + speed);
               shurikenView.setRotate(rotate += (3*speed));
               if(shurikenView.getY() > 930.0)
               {
                   double ShurikenX = (Math.random() * 901)+50;
                   shurikenView.setX(ShurikenX);
                   shurikenView.setY(-50.0);
                  
               }  
    
    if(shurikenView.getBoundsInParent().intersects(SylasView.getBoundsInParent()))
        {
        life--;
       
        double ShurikenX = (Math.random() * 901)+50;
        shurikenView.setX(ShurikenX);
        shurikenView.setY(-50.0);;
        lifeLab.setText("LIFE: "+ life);
        if(life == 0)
        {
            player.setScore(score);
            scene.setRoot(overPane());
            
        }
      }
     }
     };
   ShurikenAnimation.start();
   
       
       
       
       
       Image background = new Image("Background.png");
       
      
        BackgroundImage backgroundimage = new BackgroundImage(background, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundPosition.DEFAULT, 
                                              BackgroundSize.DEFAULT);

        
        Background backgroundView = new Background(backgroundimage);
        
        root.setBackground(backgroundView);
        
        
        
        Image EffectBackground = new Image("EffectBackground.png");
        
        BackgroundImage EffectBackgroundimage = new BackgroundImage(EffectBackground, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundPosition.DEFAULT, 
                                              BackgroundSize.DEFAULT);
                                              
         Background EffectbackgroundView = new Background( EffectBackgroundimage);
         
         

        Image StopBackground = new Image("EffectBackground.png");
        
        BackgroundImage FrozenBackgroundimage = new BackgroundImage(StopBackground, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundPosition.DEFAULT, 
                                              BackgroundSize.DEFAULT);
                                              
         Background FrozenbackgroundView = new Background(FrozenBackgroundimage);
       
       
       
      
       scene.setOnKeyPressed(evt ->{
       KeyCode keycode = evt.getCode();
            if(keycode == keycode.D && SylasView.getX() < 900)
                SylasView.setX(SylasView.getX()+SylasSpeed);
           else if (keycode == keycode.A && SylasView.getX() > 0)
               SylasView.setX(SylasView.getX()-SylasSpeed );
           else if (keycode == keycode.W && SylasView.getY() > 10)
               SylasView.setY(SylasView.getY()-SylasSpeed);
           else if (keycode == keycode.S && SylasView.getY() < 900)
               SylasView.setY(SylasView.getY()+SylasSpeed); 
        for (int z = 0; z < sylasShadow.length-1; z++)
         { 
            sylasShadow[z].setX(sylasShadow[z + 1].getX());
            sylasShadow[z].setY(sylasShadow[z + 1].getY());
          }
               
   
        if(SylasView.getBoundsInParent().intersects(bookView.getBoundsInParent()))
       {
          
          double RandomItemX = (Math.random() * 901) + 50;
          double RandomItemY = (Math.random() * 901) + 50;
          bookView.relocate(RandomItemX, RandomItemY);
          
          score++;
          
          SylasSpeed += 0.01;
         
          speed += 0.001;
          scoreLab.setText("SCORE: "+ score);
        }
        
      
    
        if(clockView.isVisible() &&
         SylasView.getBoundsInParent().intersects(clockView.getBoundsInParent()))
        {
          
           speed += 0.001;
           score+=1;
           scoreLab.setText("SCORE: "+ score);
           clockView.setVisible(false);
          double RandomClockX = (Math.random() * 901) + 50;
          double RandomClockY = (Math.random() * 901) + 50;
          clockView.relocate(RandomClockX, RandomClockY);
           shadowPane.setVisible(true);
           
              Timer timer = new Timer();
              TimerTask task = new TimerTask() {
              int second = 7;
              double speedReal = speed;
              double sylasSpeedReal = SylasSpeed;
               @Override
            public void run()
            {
           speed = 0.014;
           SylasSpeed = 40.0;
           second--;
           root.setBackground(EffectbackgroundView);
            if(second == 0)
            {
                SylasSpeed = sylasSpeedReal;
                speed = speedReal;
                root.setBackground(backgroundView);
                shadowPane.setVisible(false);
                timer.cancel();
            }
           }
       };
        timer.scheduleAtFixedRate(task, 0, 1000);
    }
        
        
       
        if(snowView.isVisible() && 
         SylasView.getBoundsInParent().intersects(snowView.getBoundsInParent()))
        {
           
           speed += 0.001;
           score+=1;
           scoreLab.setText("SCORE: "+ score);
           snowView.setVisible(false);
           
           
          double RandomClockX = (Math.random() * 901) + 50;
          double RandomClockY = (Math.random() * 901) + 50;
          snowView.relocate(RandomClockX, RandomClockY);
          shadowPane.setVisible(true);
           
          
         Timer timer = new Timer();
              TimerTask task = new TimerTask() {
              int second = 2;
              double speedReal = speed;
              
               @Override
               public void run()
            {
           speed = 0;
           second--;
           root.setBackground(FrozenbackgroundView);
            if(second == 0)
            {
                root.setBackground(backgroundView);
                speed = speedReal;
                shadowPane.setVisible(false);
                timer.cancel();
                
            }
           }
       };
        timer.scheduleAtFixedRate(task, 0, 1000);
      }
    
    });

  return scene;
   
}
   
   public Pane overPane(){
       Label title = new Label("YOU DIED!");
       title.setFont(Font.font("Impact",100));
       title.setTextFill(Color.RED);
       title.setLayoutX(300.0);
       title.setLayoutY(450.0);
       
       Image background = new Image("BlackBackground.png");

        BackgroundImage backgroundimage = new BackgroundImage(background, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundPosition.DEFAULT, 
                                              BackgroundSize.DEFAULT);
        
       Background backgroundView = new Background(backgroundimage);
       Pane root = new Pane();
       root.setBackground(backgroundView);
       root.getChildren().add(title);
       System.out.println(player.toString());
       return root;
   }
   
   
   public void start(Stage stage){  
       Label Title = new Label("DAVID GAME");
       Title.setFont(Font.font("Impact",100));
       Title.setTextFill(Color.WHITE);
       Title.setLayoutX(250.0);
       Title.setLayoutY(0.0);
       
       
       TextField nameField = new TextField();
       Text playerName = new Text("Player name:");
       playerName.setFont(Font.font("Times New Roman", FontWeight.BOLD, 20));
       playerName.setFill(Color.WHITE);
       Button startButton = new Button("START");
       HBox hbox = new HBox(playerName,nameField, startButton);
       hbox.setLayoutX(300.0);
       hbox.setLayoutY(400.0);
       hbox.setSpacing(10.0);
       
      startButton.setOnMouseClicked(evt->{
          boolean result = nameField.getText().isBlank();
          try{
              throwNullName(result);
              player.setName(nameField.getText());
              stage.setScene(mainScene());
          }
          catch(Exception e)
          {
              System.out.println("Bro we got a problem: "+e);
          }
          
      });
      
      
       Pane root = new Pane();
     
       root.getChildren().add(Title);
       
       root.getChildren().add(hbox);
       
       
     
       Image background = new Image("LoginBackGround.png");

        BackgroundImage backgroundimage = new BackgroundImage(background, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundRepeat.NO_REPEAT, 
                                              BackgroundPosition.DEFAULT, 
                                              BackgroundSize.DEFAULT);
        
        Background backgroundView = new Background(backgroundimage);
    
       root.setBackground(backgroundView);
       Scene sceneLogin = new Scene(root, 1000,1000);
       stage.setScene(sceneLogin);
       stage.setTitle("David the video game");
       stage.setResizable(false);
       stage.show();
    
       
     
   }
}