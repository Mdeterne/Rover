package mars_rover;

import java.util.Scanner;

public class Main {

	
	public static void main(String[] args) {
		
		Map map = new Map();
		Rover rover = new Rover();
		Scanner scanner = new Scanner(System.in);
		boolean stop = false;
		System.out.println("Vous dirigé un rover celui-ci ce situ au coordonées : "+rover.coordonate()+" pointant vers l'est");
		
		while(stop == false) {
			System.out.println("veuillez entrer une comande (pour plus d'info taper h)");
			String commands = scanner.next();
			for (int i = 0; i<commands.length();i++) {
				boolean obstacle = false;
				if (commands.charAt(i) == 'h') {
					System.out.println("voici toute les commandes h-help, e-exit, f-forward, b-backward, r-turnRight, l-turnLeft");
				}
				if (commands.charAt(i) == 'e') {
					stop = true;
					i=commands.length()-1;
				}
				if (commands.charAt(i) == 'f') {
					rover.forward();
					if(map.isPositionWithObstacle(rover.coordonate())) {
						rover.backward();
						
					}
				}
				if (commands.charAt(i) == 'b') {
					rover.backward();
					if(map.isPositionWithObstacle(rover.coordonate())) {
						rover.forward();
						System.out.println("un obstacle a été rencontrée voici vos coordonées: "+rover.coordonate());
					}
				}
				if (commands.charAt(i) == 'r') {
					rover.turnRight();
				}
				if (commands.charAt(i) == 'l') {
					rover.turnLeft();
				}
				if (obstacle == true) {
					System.out.println("un obstacle a été rencontrée voici vos coordonées: "+rover.coordonate());
					i=commands.length()-1;
				}
			}
			System.out.println("votre commande a bien été réaliser");
			System.out.println("coordonnées actuels: "+rover.coordonate());
		}
	}
}
