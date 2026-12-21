class Board{
	final static byte NUM_OF_RANKS = 8;
	final static byte NUM_OF_FILES = 8;
	static Piece[][] piecesOnBoard;

	//Singleton class
	private Board(){
		piecesOnBoard = new Piece[NUM_OF_FILES][NUM_OF_RANKS];
	}

	static Board initBoard(){
		return piecesOnBoard == null ? new Board() : null;
	}
}