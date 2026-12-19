import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

public class ObjectManager implements ActionListener {

	Rocketship rocket;
	Projectile projectile;
	Random ran;
	

	ArrayList<Projectile> projectiles = new ArrayList<Projectile>();
	ArrayList<Alien> aliens = new ArrayList<Alien>();

	public ObjectManager(Rocketship rocket) {
		rocket = new Rocketship(50, 50, 50, 50);
		ran = new Random();
		
	}

	void addProjectile(Projectile projectile) {
		projectiles.add(projectile);
	}

	void addAlien() {
		aliens.add(new Alien(ran.nextInt(LeagueInvaders.WIDTH), 0, 50, 50));
	}

	void update() {
		// might cause issues, switch to regular for loop if so
		for (Alien alien : aliens) {
			alien.update();
			if (alien.y < LeagueInvaders.HEIGHT) {
				alien.isActive(false);
			}
		}
		for (Projectile projectile : projectiles) {
			projectile.update();
			if (projectile.y < LeagueInvaders.HEIGHT) {
				projectile.isActive(false);
			}
		}
	      
	}
	
	void checkCollision() {
		
	}

	void draw(Graphics g) {

		for (Alien alien : aliens) {
			alien.draw(g);
		}
		for (Projectile projectile : projectiles) {
			projectile.draw(g);
		}
	}

	void purgeObjects() {
		for (Alien alien : aliens) {
			alien.purgeObjects();
		}
		for (Projectile projectile : projectiles) {
			projectile.purgeObjects();
		}
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		addAlien();
	}
}
