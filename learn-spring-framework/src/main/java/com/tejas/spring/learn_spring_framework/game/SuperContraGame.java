package com.tejas.spring.learn_spring_framework.game;


//import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("SuperContraGame")

public class SuperContraGame implements GamingConsole{
   public void up() {
	   System.out.println("up");
   }
   public void down() {
	   System.out.println("Sit Down");
   }
   public void left() {
	   System.out.println(" Go Back");
   }
   public void right() {
	   System.out.println(" Shoot A  Bullet");
   }
}
