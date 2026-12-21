import java.util.ArrayList;

abstract class Piece{
	protected boolean isWhite;
	protected char file;
	protected int rank;
	protected ArrayList<Square> occupiableSquares;

	static protected class Square{
		char file;
		int rank;
		Square(char file, int rank){
			this.file = file;
			this.rank = rank;
		}
	}

	Piece(boolean isWhite, char file, int rank){
		this.isWhite = isWhite;
		this.file = file;
		this.rank = rank;
		this.occupiableSquares = new ArrayList<Square>();
	}

	abstract void updateOccupiableSquares();

	protected void move(){
		/*//Squares a piece can occupy depends on its name
		switch(this.getClass().getName()){
			case "Pawn":
				break;
			case "Knight":
				break;
			case "Bishop":
				break;
			case "Rook":
				break;
			case "Queen":
				break;
			case "King":
				break;
		}*/

		for(Square occupiableSquare : occupiableSquares){
			
		}
	}

	//Generic piece movement
	protected void generateMovementPattern(int x_increment, int y_increment, boolean continuous){
		int x=file-'a'+1, y=rank;

		while(x+x_increment>=1 && x+x_increment<=Board.NUM_OF_FILES && y+y_increment>=1 && y+y_increment<=Board.NUM_OF_RANKS){
			if(Board.piecesOnBoard[x-1+x_increment][y-1+y_increment]==null)
				occupiableSquares.add(new Square((char)(x+x_increment+'a'-1),y+y_increment));
			else{
				if(Board.piecesOnBoard[x-1+x_increment][y-1+y_increment].isWhite!=isWhite)
					occupiableSquares.add(new Square((char)(x+x_increment+'a'-1),y+y_increment));
				break;
			}

			if(continuous){
				x+=x_increment;
				y+=y_increment;
			}
			else
				break;
		}
	}
}