class Rook extends Queen{
	Rook(boolean isWhite, char file, int rank){
		super(isWhite,file,rank);
	}

	void updateOccupiableSquares(){
		rookMovement(true);
	}
}