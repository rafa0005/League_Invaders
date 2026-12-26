import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
	public static BufferedImage image;
	public static boolean needImage = true;
	public static boolean gotImage = false;
	final int MENU = 0;
	final int GAME = 1;
	final int END = 2;
	Font titleFont;
	Font subheading;
	ObjectManager manage;
	int x = 30;
	int y = 60;
	int a = 120;
	int b = 300;
	int c = 500;
	int d = 70;
	int e = 100;
	Timer frameDraw;
	Timer alienSpawn;
	Rocketship rocket = new Rocketship(250, 700, 50, 50);

	public GamePanel() {
		titleFont = new Font("Arial", Font.PLAIN, 48);
		subheading = new Font("TimesNewRoman", Font.PLAIN, 28);
		frameDraw = new Timer(1000 / 30, this);
		frameDraw.start();
		manage = new ObjectManager(rocket);
		if (needImage) {
			loadImage("space.png");
			manage.addProjectile(rocket.getProjectile());
		}
	}

	
	void startGame() {
		alienSpawn = new Timer(1200, manage);
		alienSpawn.start();
	}

	void stopGame() {
		alienSpawn.stop();
	}

	void loadImage(String imageFile) {
		if (needImage) {
			try {
				image = ImageIO.read(this.getClass().getResourceAsStream(imageFile));
				gotImage = true;
			} catch (Exception e) {

			}
			needImage = false;
		}
	}

	int currentState = MENU;

	void updateMenuState() {
	}

	void updateGameState() {
		manage.update();
		if(rocket.isActive == false) {
			currentState = END;
		}
	}

	void updateEndState() {
	}

	void drawMenuState(Graphics g) {
		g.setColor(Color.BLUE);
		g.fillRect(0, 0, LeagueInvaders.WIDTH, LeagueInvaders.HEIGHT);
		g.setFont(titleFont);
		g.setColor(Color.YELLOW);
		g.drawString("LEAGUE INVADERS", x, y);
		g.setFont(subheading);
		g.setColor(Color.YELLOW);
		g.drawString("Press ENTER to start", a, b);
		g.drawString("Press SPACE for instructions", d, c);
	}

	void drawGameState(Graphics g) {
		if (gotImage) {
			g.drawImage(image, 0, 0, 500, 800, null);
		} else {
			g.setColor(Color.BLUE);
			g.fillRect(x, y, WIDTH, HEIGHT);
		}
		rocket.draw(g);
		manage.draw(g);
	}

	void drawEndState(Graphics g) {
		g.setColor(Color.RED);
		g.fillRect(0, 0, LeagueInvaders.WIDTH, LeagueInvaders.HEIGHT);
		g.setFont(titleFont);
		g.setColor(Color.BLACK);
		g.drawString("Game Over", e, y);
		g.setFont(subheading);
		g.setColor(Color.BLACK);
		g.drawString("You Killed Enemies", a, b);
		g.drawString("Press ENTER to restart", d, c);
	}


	@Override
	public void paintComponent(Graphics g) {
		if (currentState == MENU) {
			drawMenuState(g);
		} else if (currentState == GAME) {
			drawGameState(g);
		} else if (currentState == END) {
			drawEndState(g);
		}

	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		if (currentState == MENU) {
			updateMenuState();
		} else if (currentState == GAME) {
			updateGameState();
		} else if (currentState == END) {
			updateEndState();
		}

		repaint();
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub

		if (e.getKeyCode() == KeyEvent.VK_ENTER) {
			if (currentState == END) {
				currentState = MENU;
			} else {
				currentState++;
			}
			
			if(currentState == GAME) {
				startGame();
			}
		}
		if (e.getKeyCode() == KeyEvent.VK_UP) {
	//		System.out.println("UP");
			rocket.up();
		}
		if (e.getKeyCode() == KeyEvent.VK_DOWN) {
//			System.out.println("DOWN");
			rocket.down();
		}
		if (e.getKeyCode() == KeyEvent.VK_LEFT) {
//			System.out.println("LEFT");
			rocket.left();
		}
		if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
//			System.out.println("RIGHT");
			rocket.right();
		}
		if (e.getKeyCode() == KeyEvent.VK_SPACE) {
			System.out.println("SHOOT");
			manage.addProjectile(rocket.getProjectile());
		}
	}

	@Override
	public void keyReleased(KeyEvent arg0) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyTyped(KeyEvent arg0) {
		// TODO Auto-generated method stub

	}
}
