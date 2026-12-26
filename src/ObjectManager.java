import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Random;

public class ObjectManager implements ActionListener {

	Rocketship rocket;

	Random ran;
	int score = 0;

	ArrayList<Projectile> projectiles = new ArrayList<Projectile>();
	ArrayList<Alien> aliens = new ArrayList<Alien>();

	public ObjectManager(Rocketship rocket) {
		this.rocket = rocket;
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
			if (alien.y > LeagueInvaders.HEIGHT) {
				alien.isActive = false;
			}
		}
		for (Projectile projectile : projectiles) {
			projectile.update();
			if (projectile.y < 0) {
				projectile.isActive = false;
			}
		}
		checkCollision();
		purgeObjects();
	}

	void checkCollision() {
	ALIENLOOP:	for(Alien alien: aliens) {
	PROJECTILELOOP:		for(Projectile projectile: projectiles) {
				if(projectile.collisionBox.intersects(alien.collisionBox)) {
					projectile.isActive = false;
					alien.isActive = false;
					continue ALIENLOOP;
				}
			}
			if(rocket.collisionBox.intersects(alien.collisionBox)) {
				rocket.isActive = false;
				alien.isActive = false;
			}
		}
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
		for (int i = 0; i < aliens.size(); i++) {
			Alien a = aliens.get(i);
			if(a.isActive == false) {
				aliens.remove(i);
			}
		}
		
		for (int i = 0; i < projectiles.size(); i++) {
			Projectile p = projectiles.get(i);
			if(p.isActive == false) {
				projectiles.remove(i);
			}
		}
	}

	@Override
	public void actionPerformed(ActionEvent arg0) {
		// TODO Auto-generated method stub
		addAlien();
	}
}
