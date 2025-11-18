package mars_rover;

public class Rover {

	private Coordonate coordonate;
	private Direction direction;
	
	public Rover(Coordonate coordonate, Direction direction) {
		this.coordonate = coordonate;
		this.direction = direction;
	}
	
	public Rover() {
		this(new Coordonate(0,0), Direction.E);
	}
	
	public Coordonate coordonate() {
		return coordonate;
	}
	
	public Direction direction() {
		return direction;
	}
	
	public void forward() {
		if (direction == Direction.N) {
			coordonate = new Coordonate(coordonate.x(),coordonate.y()+1);
			if(coordonate.y() == 10) {
				coordonate = new Coordonate(coordonate.x(),0);
			}
		}
		if (direction == Direction.S) {
			coordonate = new Coordonate(coordonate.x(),coordonate.y()-1);
			if(coordonate.y() == -1) {
				coordonate = new Coordonate(coordonate.x(),9);
			}
		}
		if (direction == Direction.W) {
			coordonate = new Coordonate(coordonate.x()-1,coordonate.y());
			if(coordonate.x() == -1) {
				coordonate = new Coordonate(9,coordonate.y());
			}
		}
		if (direction == Direction.E) {
			coordonate = new Coordonate(coordonate.x()+1,coordonate.y());
			if(coordonate.x() == 10) {
				coordonate = new Coordonate(0,coordonate.y());
			}
		}
	}
	
	public void backward() {
		if (direction == Direction.S) {
			coordonate = new Coordonate(coordonate.x(),coordonate.y()+1);
			if(coordonate.y() == 10) {
				coordonate = new Coordonate(coordonate.x(),0);
			}
		}
		if (direction == Direction.N) {
			coordonate = new Coordonate(coordonate.x(),coordonate.y()-1);
			if(coordonate.y() == -1) {
				coordonate = new Coordonate(coordonate.x(),9);
			}
		}
		if (direction == Direction.E) {
			coordonate = new Coordonate(coordonate.x()-1,coordonate.y());
			if(coordonate.x() == -1) {
				coordonate = new Coordonate(9,coordonate.y());
			}
		}
		if (direction == Direction.W) {
			coordonate = new Coordonate(coordonate.x()+1,coordonate.y());
			if(coordonate.x() == 10) {
				coordonate = new Coordonate(0,coordonate.y());
			}
		}
	}
	
	public void turnLeft() {
		if (direction == Direction.S) {
			direction = Direction.E;
		}else if (direction == Direction.E) {
			direction = Direction.N;
		}else if (direction == Direction.N) {
			direction = Direction.W;
		}else if (direction == Direction.W) {
			direction = Direction.S;
		}
	}
	
	public void turnRight() {
		if (direction == Direction.S) {
			direction = Direction.W;
		}else if (direction == Direction.E) {
			direction = Direction.S;
		}else if (direction == Direction.N) {
			direction = Direction.E;
		}else if (direction == Direction.W) {
			direction = Direction.N;
		}
	}
}
