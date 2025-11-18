package mars_rover;

public class Map {

	private Position[][] map;
	
	private static final int MAP_MAXSIZE = 10;
	private static final int MAP_MINSIZE = 0;
	
	public Map (){
		map = new Position[10][10];
		for (int i=MAP_MINSIZE;i<MAP_MAXSIZE;i++) {
			for (int j=MAP_MINSIZE;j<MAP_MAXSIZE;j++) {
				map[i][j] = new Position(new Coordonate(i,j),false);
			}
		}
		map[2][2] = new Position(new Coordonate(2,2),true);
		map[3][7] = new Position(new Coordonate(3,7),true);
		map[5][4] = new Position(new Coordonate(5,4),true);
		map[7][7] = new Position(new Coordonate(7,7),true);
		map[0][9] = new Position(new Coordonate(0,9),true);
	}
	
	public boolean isPositionWithObstacle(Coordonate coordonate) {
		return map[coordonate.x()][coordonate.y()].obstacle();
	}
}

