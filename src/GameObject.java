import java.awt.Rectangle;

public class GameObject {
	int y;
	int x;
	int height;
	int width;
	int speed = 0;
	boolean isActive = true;
	Rectangle collisionBox;
	
	

	public GameObject(int x, int y, int width, int height) {
		this.x = x;
		this.y = y;
		this.height = height;
		this.width = width;
		collisionBox = new Rectangle(10, 10, 10, 10);

	}

	void update() {
		 collisionBox.setBounds(50, 50, 50, 50);
	}
}
