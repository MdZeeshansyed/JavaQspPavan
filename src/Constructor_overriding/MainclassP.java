package Constructor_overriding;

public class MainclassP {
	public static void main(String[] args) {
		Player p1 = PlayerManager.createPlayer();
		PlayerManager.displayPlayerInfo(p1);
		
	}
}