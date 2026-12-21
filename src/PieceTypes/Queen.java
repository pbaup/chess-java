class Queen extends Piece{
	Queen(boolean isWhite, char file, int rank){
		super(isWhite,file,rank);
	}

	void updateOccupiableSquares(){
		queenMovement(true);
	}

	//Queen-type movement
	protected void queenMovement(boolean continuous){
		bishopMovement(continuous);
		rookMovement(continuous);
	}

	//Bishop-type movement
	protected void bishopMovement(boolean continuous){
		generateMovementPattern(1,1,continuous);
		generateMovementPattern(-1,1,continuous);
		generateMovementPattern(-1,-1,continuous);
		generateMovementPattern(1,-1,continuous);
	}

	//Rook-type movement
	protected void rookMovement(boolean continuous){
		generateMovementPattern(1,0,continuous);
		generateMovementPattern(0,1,continuous);
		generateMovementPattern(-1,0,continuous);
		generateMovementPattern(0,-1,continuous);
	}
}