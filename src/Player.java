import java.util.ArrayList;

class Player{
	boolean isWhite;
	ArrayList<Piece> capturedPieces = new ArrayList<Piece>();

	Player(boolean isWhite){
		this.isWhite = isWhite;
	}
}