import java.awt.Color;
import java.awt.event.KeyEvent;

import edu.princeton.cs.introcs.StdDraw;

public class Game {

	public static double calcDistance(Ball b1, Ball b2){
		return Math.sqrt(Math.pow(b1.getX() - b2.getX(), 2) + Math.pow(b1.getY() - b2.getY(), 2)
	}

	public static void main(String[] args) {
		double lowerVelocity = 0.005; //lower bound velo
		double upperVelocity = 0.01; //upper bound velo
		int numBalls = 3; //number of balls
		double radius = 0.025; //radius
		int score = 0; //score
		int highScore = 0; //high score
		double px = 0.5; //player x
		double py = 0.5; //player y
		double ps = 0.01; //player speed
		Ball player = new Ball(px, py, ps, ps, radius);
		Ball[] balls = new Ball[numBalls];
		
		for(int i = 0; i < numBalls; i++) {
			balls[i] = new Ball(Math.random(), Math.random(), upperVelocity, lowerVelocity, radius);
		}
		
		StdDraw.enableDoubleBuffering();
		
		long st = System.currentTimeMillis();
		long dt = System.currentTimeMillis();
		
		while (true) {
			
			StdDraw.clear();
			boolean gameOver = false;
			for(int i = 0; i < numBalls; i++) {
				
			
				balls[i].moveX();
				balls[i].moveY();
				if(balls[i].getX() + radius > 1 || balls[i].getX() - radius < 0) { 
					balls[i].reverseX();
				}
				if(balls[i].getY() + radius > 1 || balls[i].getY() - radius < 0) { 
					balls[i].reverseY();
				}
				for(int j = 0; j < numBalls; j++) {
					if(i != j) {
						double distance = calcDistance(balls[i], balls[j]);
						if(distance < 2 * radius) {
							balls[i].reverseX();
							balls[i].reverseY();
						}
					}
				}
				
				double distance = calcDistance(balls[i], player);
				if(distance < 2 * radius) {
					gameOver = true;
				}
			}
			
			if(gameOver) {
				numBalls = 3;
				for(int i = 0; i < numBalls; i++) {
					balls[i].resetEnemy(lowerVelocity, upperVelocity);
					score = 0;
					st = System.currentTimeMillis();
					dt = System.currentTimeMillis();
					player.resetPlayer();
				}
				
				
			}
			
			if(StdDraw.isKeyPressed(KeyEvent.VK_W)) {
				py = py + ps;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_S)) {
				py = py - ps;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_A)) {
				px = px - ps;
			}
			if(StdDraw.isKeyPressed(KeyEvent.VK_D)) {
				px = px + ps;
			}
			
			if(px > 1) {
				px = 1;
			}
			if(px < 0) {
				px = 0;
			}
			if(py > 1) {
				py = 1;
			}
			if(py < 0) {
				py = 0;
			}
			
			long now = System.currentTimeMillis();
			if(now > st + 1000) {
				score++;
				if(score > highScore) {
					highScore = score;
				}
				st = now;
			}
			
			
			if(now > dt + 10000) {
				b++;
				double[] ballXnew = new double[b];
				double[] ballYnew = new double[b];
				double[] ballXVnew = new double[b];
				double[] ballYVnew = new double[b];
				for(int i = 0; i < b - 1; i++) {
					ballXnew[i] = bx[i];
					ballYnew[i] = bY[i];
					ballXVnew[i] = bxv[i];
					ballYVnew[i] = bYv[i];
				}
				ballXnew[b-1] = Math.random();
				ballYnew[b-1] = Math.random();
				ballXVnew[b-1] = Math.random() * (uv - lv) + lv;
				ballYVnew[b-1] = Math.random() * (uv - lv) + lv;
				bx = ballXnew;
				bY = ballYnew;
				bxv = ballXVnew;
				bYv = ballYVnew;
				dt = now;
			}
			StdDraw.setPenColor(Color.red);
			for(int i = 0; i < b; i++) {
				StdDraw.filledCircle(bx[i], bY[i], r);
			}
			
			StdDraw.setPenColor(Color.black);
			StdDraw.filledCircle(px, py, r);
			StdDraw.text(0.5, 0.1, "Score: " + s + " High Score: " + hs);
			
			StdDraw.show();
			StdDraw.pause(10);
			
		}
	}
}
