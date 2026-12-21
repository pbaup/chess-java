class Pawn extends Piece{
	int initialRank;
	boolean moved2Squares;

	Pawn(boolean isWhite, char file, int rank){
		super(isWhite,file,rank);
		initialRank = rank;
	}

	void updateOccupiableSquares(){
		//Pawn can move to unoccupied square in front of it
		if(Board.piecesOnBoard[file-'a'][rank + (isWhite ? 0 : -2)]==null){
			occupiableSquares.add(new Square(file,rank + (isWhite ? 1 : -1)));

			//Please fix: When the opposite player doesn't capture the pawn that just moved 2 squares, moved2Squares=false
			moved2Squares = false;

			//Pawn can move up to 2 squares forward in its initial position
			if(rank==initialRank && Board.piecesOnBoard[file-'a'][rank + (isWhite ? 1 : -3)]==null){
				occupiableSquares.add(new Square(file,rank + (isWhite ? 2 : -2)));
				moved2Squares = true;
			}
		}

		//Pawn can capture enemy pieces diagonally in front of it
		//NOTE: When a pawn captures an enemy piece, the pawn displaces the captured piece from its position on the board.
		//This means that after the captured piece is displaced, its address is no longer contained in the Board.piecesOnBoard 2D array
		//Diagonally to the left of the pawn relative to the White player
		if(file>'a' && Board.piecesOnBoard[file-'a'-1][rank + (isWhite ? 0 : -2)]!=null && Board.piecesOnBoard[file-'a'-1][rank + (isWhite ? 0 : -2)].isWhite!=isWhite){
			occupiableSquares.add(new Square((char)(file-1),rank + (isWhite ? 1 : -1)));
		}

		//Diagonally to the right of the pawn relative to the White player
		if(file<'h' && Board.piecesOnBoard[file-'a'+1][rank + (isWhite ? 0 : -2)]!=null && Board.piecesOnBoard[file-'a'+1][rank + (isWhite ? 0 : -2)].isWhite!=isWhite){
			occupiableSquares.add(new Square((char)(file+1),rank + (isWhite ? 1 : -1)));
		}

		//En passant
		//Left of the pawn relative to the White player
		if(file>'a' && Board.piecesOnBoard[file-'a'-1][rank-1]!=null && Board.piecesOnBoard[file-'a'-1][rank-1].isWhite!=isWhite && Board.piecesOnBoard[file-'a'-1][rank-1].getClass().getName()=="Pawn" && ((Pawn)Board.piecesOnBoard[file-'a'-1][rank-1]).moved2Squares)
			occupiableSquares.add(new Square((char)(file-1),rank + (isWhite ? 1 : -1)));

		//Right of the pawn relative to the White player
		if(file-'a'+1<Board.NUM_OF_FILES && Board.piecesOnBoard[file-'a'+1][rank-1]!=null && Board.piecesOnBoard[file-'a'+1][rank-1].isWhite!=isWhite && Board.piecesOnBoard[file-'a'+1][rank-1].getClass().getName()=="Pawn" && ((Pawn)Board.piecesOnBoard[file-'a'+1][rank-1]).moved2Squares)
			occupiableSquares.add(new Square((char)(file+1),rank + (isWhite ? 1 : -1))); 
	}
}