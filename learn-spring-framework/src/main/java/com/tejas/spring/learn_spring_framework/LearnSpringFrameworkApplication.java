package com.tejas.spring.learn_spring_framework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.tejas.spring.learn_spring_framework.enterprise.example.web.MyWebController;
import com.tejas.spring.learn_spring_framework.game.GameRunner;

//import com.tejas.spring.learn_spring_framework.game.MarioGame;
//import com.tejas.spring.learn_spring_framework.game.PacManGame;
//import com.tejas.spring.learn_spring_framework.game.SuperContraGame;
//import com.tejas.spring.learn_spring_framework.game.GamingConsole;

@SpringBootApplication
@ComponentScan("package com.tejas.spring.learn_spring_framework")
public class LearnSpringFrameworkApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(LearnSpringFrameworkApplication.class, args);
		//MarioGame game =new MarioGame();
		//SuperContraGame game =new SuperContraGame();
		//GamingConsole game = new MarioGame();
		//GameRunner runner = new GameRunner(game);
		GameRunner runner = context.getBean(GameRunner.class);
		runner.run();
		
		MyWebController controller = context.getBean(MyWebController.class);
		System.out.println(controller.returnValueFromBusinessService());
		
	}

}
