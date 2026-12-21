class Bishop extends Queen{
	Bishop(boolean isWhite, char file, int rank){
		super(isWhite,file,rank);
	}

	void updateOccupiableSquares(){
		bishopMovement(true);
	}
}