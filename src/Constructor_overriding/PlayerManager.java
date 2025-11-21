package Constructor_overriding;

import java.util.Scanner;

public class PlayerManager {
	static void displayPlayerInfo(Player p) {
		if(p!=null)
		{
			System.out.println("JerseyNumber : "+ p.jerseyNumber);
			System.out.println("PlayerName: "+ p.name);
		}
		
	}
	static Player createPlayer() {
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Jersey Number");
		int jerseyNumber= scn.nextInt();
		System.out.println("Enter player name");
		String name = scn.next();
		Player p = new Player(jerseyNumber, name);
		return p;
	}

}
