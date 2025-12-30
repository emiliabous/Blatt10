package h2;

public class H2_main {
	public static void main(String[] args) {

		Spielbrett spielbrett = new Spielbrett(3);

		for (int i = 0; i < spielbrett.getDim(); i++) {
			for (int j = 0; j < spielbrett.getDim(); j++) {
				spielbrett.getBrett()[i][j] = new Feld(false, 'U');
			}
		}

		Feld[][] brett = spielbrett.getBrett();

		brett[0][1].setBoese(true);

		brett[0][0].setDirection('L');
		brett[0][1].setDirection('R');
		brett[0][2].setDirection('L');
		brett[1][0].setDirection('L');
		brett[1][1].setDirection('R');
		brett[1][2].setDirection('U');
		brett[2][0].setDirection('L');
		brett[2][1].setDirection('U');
		brett[2][2].setDirection('U');

		Spielstein spielstein = new Spielstein(spielbrett, 1, 1);

		for (int n = 0; n < 4; n++) {
			spielstein.go(1);
			System.out.println(
					"Schritt " + n + ": Feld(" + spielstein.getCurrentRow() + ", " + spielstein.getCurrentCol() + ")");
		}
	}
}
