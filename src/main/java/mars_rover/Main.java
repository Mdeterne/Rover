package mars_rover;

import java.util.Scanner;

public class Main {

	
	public static void main(String[] args) {
		
		Map map = new Map();
		Rover rover = new Rover();
		Scanner scanner = new Scanner(System.in);
		boolean stop = false;
		System.out.println("Vous dirigé un rover celui-ci ce situ au coordonées : ("+rover.x()+","+rover.y()+") pointant vers l'est");
		
		while(stop == false) {
			System.out.println("veuillez entrer une comande (pour plus d'info taper h)");
			String commands = scanner.next();
			for (int i = 0; i<commands.length();i++) {
				if (commands.charAt(i) == 'h') {
					System.out.println("voici toute les commandes h-help, e-exit, f-forward, b-backward, r-turnRight, l-turnLeft");
				}
				if (commands.charAt(i) == 'e') {
					stop = true;
				}
			}
		}
	}
}
