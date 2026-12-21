import java.util.ArrayList;
import java.util.Collections;

abstract class Game{
	private static Board chessBoard;
	private static Player playerWhite;
	private static Player playerBlack;
	private static ArrayList<Piece> piecesOnBoard = new ArrayList<Piece>();
	static boolean white2Move;
	
	//Game initialization methods
	static void startGame(){
		initPlayers();
		initBoard();
		initPieces();
		updateOccupiableSquares();
		white2Move = true;
	}

	private static void initPlayers(){
		playerWhite = new Player(true);
		playerBlack = new Player(false);
	}

	private static void initBoard(){
		chessBoard = Board.initBoard();
	}

	private static void initPieces(){
		//Initialize a white and black pawn per file then add each pair to pieceOnBoard
		for(byte i=0;i<Board.NUM_OF_FILES;i++){
			chessBoard.piecesOnBoard[i][1] = new Pawn(true,(char)('a'+i),2);  //white Pawns
			piecesOnBoard.add(chessBoard.piecesOnBoard[i][1]);

			chessBoard.piecesOnBoard[i][Board.NUM_OF_RANKS-2] = new Pawn(false,(char)('a'+i),Board.NUM_OF_RANKS-1);  //black Pawns
			piecesOnBoard.add(chessBoard.piecesOnBoard[i][Board.NUM_OF_RANKS-2]);
		}

		//Initialize rook, knight, and bishop trio per side
		//White Queen's side
		chessBoard.piecesOnBoard[1][0] = new Knight(true,(char)('a'+1),1);
		piecesOnBoard.add(chessBoard.piecesOnBoard[1][0]);
		chessBoard.piecesOnBoard[2][0] = new Bishop(true,(char)('a'+2),1);
		piecesOnBoard.add(chessBoard.piecesOnBoard[2][0]);
		chessBoard.piecesOnBoard[0][0] = new Rook(true,'a',1);
		piecesOnBoard.add(chessBoard.piecesOnBoard[0][0]);
		//White King's side
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES-2][0] = new Knight(true,(char)(Board.NUM_OF_FILES+'a'-2),1);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES-2][0]);
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES-3][0] = new Bishop(true,(char)(Board.NUM_OF_FILES+'a'-3),1);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES-3][0]);
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES-1][0] = new Rook(true,(char)(Board.NUM_OF_FILES+'a'-1),1);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES-1][0]);
		//Black Queen's side
		chessBoard.piecesOnBoard[1][Board.NUM_OF_RANKS-1] = new Knight(false,(char)('a'+1),Board.NUM_OF_RANKS);
		piecesOnBoard.add(chessBoard.piecesOnBoard[1][Board.NUM_OF_RANKS-1]);
		chessBoard.piecesOnBoard[2][Board.NUM_OF_RANKS-1] = new Bishop(false,(char)('a'+2),Board.NUM_OF_RANKS);
		piecesOnBoard.add(chessBoard.piecesOnBoard[2][Board.NUM_OF_RANKS-1]);
		chessBoard.piecesOnBoard[0][Board.NUM_OF_RANKS-1] = new Rook(false,'a',Board.NUM_OF_RANKS);
		piecesOnBoard.add(chessBoard.piecesOnBoard[0][Board.NUM_OF_RANKS-1]);
		//Black King's side
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES-2][Board.NUM_OF_RANKS-1] = new Knight(false,(char)(Board.NUM_OF_FILES+'a'-2),Board.NUM_OF_RANKS);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES-2][Board.NUM_OF_RANKS-1]);
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES-3][Board.NUM_OF_RANKS-1] = new Bishop(false,(char)(Board.NUM_OF_FILES+'a'-3),Board.NUM_OF_RANKS);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES-3][Board.NUM_OF_RANKS-1]);
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES-1][Board.NUM_OF_RANKS-1] = new Rook(false,(char)(Board.NUM_OF_FILES+'a'-1),Board.NUM_OF_RANKS);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES-1][Board.NUM_OF_RANKS-1]);

		//Initialize queen and king pair per color
		//White side
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES/2][0] = new King(true,(char)(Board.NUM_OF_FILES/2+'a'),1);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES/2][0]);
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES/2-1][0] = new Queen(true,(char)(Board.NUM_OF_FILES/2-1+'a'),1);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES/2-1][0]);
		//Black side
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES/2][Board.NUM_OF_RANKS-1] = new King(false,(char)(Board.NUM_OF_FILES/2+'a'),Board.NUM_OF_RANKS);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES/2][Board.NUM_OF_RANKS-1]);
		chessBoard.piecesOnBoard[Board.NUM_OF_FILES/2-1][Board.NUM_OF_RANKS-1] = new Queen(false,(char)(Board.NUM_OF_FILES/2-1+'a'),Board.NUM_OF_RANKS);
		piecesOnBoard.add(chessBoard.piecesOnBoard[Board.NUM_OF_FILES/2-1][Board.NUM_OF_RANKS-1]);

		// chessBoard.piecesOnBoard[2][5] = new Pawn(true,'c',6);
		// piecesOnBoard.add(chessBoard.piecesOnBoard[2][5]);

		// chessBoard.piecesOnBoard[3][3] = new Knight(true,'d',4);
		// piecesOnBoard.add(chessBoard.piecesOnBoard[3][3]);
	}

	//Gameplay methods
	private static void updateOccupiableSquares(){
		for(Piece pieceOnBoard : piecesOnBoard){
			pieceOnBoard.updateOccupiableSquares();
			pieceOnBoard.occupiableSquares.trimToSize();

			//Uncomment to print out the occupiable squares of each piece currently on the board
			System.out.println((pieceOnBoard.isWhite?"White ":"Black ")+pieceOnBoard.getClass().getName()+" "+pieceOnBoard.file+pieceOnBoard.rank);
			System.out.print('[');
			for(Piece.Square occupiableSquare : pieceOnBoard.occupiableSquares){
				System.out.print(String.format("%c%d",occupiableSquare.file,occupiableSquare.rank));
				if(occupiableSquare != pieceOnBoard.occupiableSquares.get(pieceOnBoard.occupiableSquares.size()-1))
					System.out.print(',');
			}
			System.out.println("]\n");
		}
	}
}