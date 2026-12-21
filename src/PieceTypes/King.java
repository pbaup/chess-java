class King extends Queen{
	King(boolean isWhite, char file, int rank){
		super(isWhite,file,rank);
	}

	void updateOccupiableSquares(){
		queenMovement(false);
	}
}