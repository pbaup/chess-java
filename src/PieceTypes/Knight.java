class Knight extends Piece{
	Knight(boolean isWhite, char file, int rank){
		super(isWhite,file,rank);
	}

	void updateOccupiableSquares(){
		generateMovementPattern(2,1,false);
		generateMovementPattern(1,2,false);
		generateMovementPattern(-1,2,false);
		generateMovementPattern(-2,1,false);
		generateMovementPattern(-2,-1,false);
		generateMovementPattern(-1,-2,false);
		generateMovementPattern(1,-2,false);
		generateMovementPattern(2,-1,false);
	}
}