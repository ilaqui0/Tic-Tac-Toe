import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class TicTac  extends JFrame implements ActionListener, MouseListener{
	JTextField p1Score = new JTextField("0");
	int score1 = 0;
	int playerWon = 1;
	int score2 = 0;
	JTextField p2Score = new JTextField("0");
	int count = 0;
	int check = 0;
	JTextField player1 = new JTextField("Player 1");
	JLabel p1 = new JLabel("Enter name for player 1:");
	JTextField player2 = new JTextField("Player 2");
	JLabel p2 = new JLabel("Enter name for player 2:");
	JButton playButton = new JButton("Play!");
	JButton resetButton = new JButton("RESET");
	JTextArea gameInfo = new JTextArea(5, 10);
	JPanel playerBoard = new JPanel();
	JPanel gameBoard = new JPanel();
	JPanel gamePlay = new JPanel();
	JPanel playGame = new JPanel();
	JPanel resetGame = new JPanel();
	JTextField[][] board = new JTextField[3][3];
	public void initiateBoard(){
		gameInfo.setText("");
		for (int i = 0; i < 3; i++){
			for (int j = 0; j < 3; j++){
				board[i][j].setText("");
				board[i][j].setEnabled(false);
				board[i][j].setEditable(true);
			}
		}
	}
	public int startGame(){
		return (int)(Math.random()*2);
	}
	public void playFirst(){
		count = startGame();
		if (count == 0){
			gameInfo.setText(player1.getText() + " plays first.");
		}
		else{
			gameInfo.setText(player2.getText() + " plays first.");
		}
		check = count;
	}
	public boolean checkRectilinear(JTextField[][] b){
		int countHorizontal = 0;
		int countVertical = 0;
		for (int i = 0; i < 3; i++){
			countHorizontal = 0;
			for (int j = 1; j < 3; j++){
				if (b[i][j].getText().equals("X") || b[i][j].getText().equals("O")){
					if (b[i][j-1].getText().equals(b[i][j].getText())){
						countHorizontal++;
					}
				}
			}
			if (countHorizontal == 2){
				return true;
			}
		}
		for (int m = 0; m < 3; m++){
			countVertical = 0;
			for (int n = 1; n < 3; n++){
				if (b[n][m].getText().equals("X") || b[n][m].getText().equals("O")){
					if (b[n-1][m].getText().equals(b[n][m].getText())){
						countVertical++;
					}
				}
			}
			if (countVertical == 2){
				return true;
			}
		}
		return false;
	}
	public boolean checkDiagonal(JTextField[][] b){
		int i = 2;
		int j = 2;
		if (b[i][j].getText().equals("X") || b[i][j].getText().equals("O")){
			if (b[i-2][j-2].getText().equals(b[i-1][j-1].getText()) && b[i][j].getText().equals(b[i-2][j-2].getText())){
				return true;
			}
		}
		if (b[i-2][j].getText().equals("X") || b[i-2][j].getText().equals("O")){
			if (b[i-2][j].getText().equals(b[i-1][j-1].getText()) && b[i-2][j].getText().equals(b[i][j-2].getText())){
				return true;
				}
			}
		return false;
	}
	public void  endGame(){
		boolean b = false;
		if (checkRectilinear(board) || checkDiagonal(board)){
			winText();
			b = true;
		}
		if ((count - check == 9) && (playerWon == 0)){
			gameInfo.append("\nTie!");
			b = true;
			playButton.setEnabled(true);
			player1.setEditable(true);
			player2.setEditable(true);
		} 
		if (b){
			for (int i = 0; i < 3; i++){
				for (int j = 0; j<3; j++){
					board[i][j].setEditable(false);
				}
			}
		}
	}
	public void winText(){
		if (playerWon == 0){
			playerWon++;
			if (count%2 == 0){
				gameInfo.append("\n" + player2.getText() + " won!");
				p2Score.setText("" + (++score2));
			}
			else{
				gameInfo.append("\n" + player1.getText() + " won!");
				p1Score.setText("" + (++score1));
			}
			playButton.setEnabled(true);
			player1.setEditable(true);
			player2.setEditable(true);
		}
	}
	public TicTac(){
		super("Tic Tac");
		setSize(350, 600);
		setResizable(false);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setVisible(true);
		playGame.add(playButton);
		playButton.addActionListener(this);
		resetGame.add(resetButton);
		resetButton.addActionListener(this);
		playerBoard.setLayout(new GridLayout(3, 2));
		playerBoard.add(p1);
		playerBoard.add(p2);
		playerBoard.add(player1);
		player1.setHorizontalAlignment(JTextField.CENTER);
		playerBoard.add(player2);
		player2.setHorizontalAlignment(JTextField.CENTER);
		playerBoard.add(p1Score);
		p1Score.setHorizontalAlignment(JTextField.CENTER);
		playerBoard.add(p2Score);
		p2Score.setHorizontalAlignment(JTextField.CENTER);
		p1Score.setEditable(false);
		p2Score.setEditable(false);
		gamePlay.setLayout(new BorderLayout());
		gameBoard.setLayout(new GridLayout(3, 3));
		for (int i = 0; i < 3; i++){
			for (int j = 0; j < 3; j++){
				board[i][j] = new JTextField("");
				gameBoard.add(board[i][j]);
				board[i][j].addMouseListener(this);
				board[i][j].setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
				board[i][j].setHorizontalAlignment(JTextField.CENTER);
			}
		}
		gamePlay.add(gameBoard, BorderLayout.CENTER);
		gameBoard.setBorder(BorderFactory.createEmptyBorder(0, 70,  20, 70));
		gameBoard.setVisible(false);
		setLayout(new GridLayout(5, 1));
		add(playerBoard);
		add(gameInfo);
		gameInfo.setEditable(false);
		add(playGame);
		add(gamePlay);;
		add(resetGame);
	}
	public void actionPerformed(ActionEvent e){
		if (e.getSource() == playButton){
			gameBoard.setVisible(true);
			playButton.setEnabled(false);
			player1.setEditable(false);
			player2.setEditable(false);
			initiateBoard();
			playFirst();
			playerWon = 0;
		}
		else{
			initiateBoard();
			score1 = 0;
			score2 = 0;
			p1Score.setText("" + score1);
			p2Score.setText("" + score2);
			playButton.setEnabled(true);
			gameBoard.setVisible(false);
			player1.setEditable(true);
			player2.setEditable(true);
			player1.setText("Player 1");
			player2.setText("Player 2");
		}
	}
	public void mouseClicked(MouseEvent e){
		for (int i = 0; i < 3; i++){
			for (int j = 0; j < 3; j++){
				if ((e.getSource() == board[i][j]) && (board[i][j].isEditable())){
					if (count%2 == 0){
						board[i][j].setText("X");}
					else{
						board[i][j].setText("O");}
					count++;
					endGame();
					board[i][j].setEditable(false);
					board[i][j].setEnabled(false);
					return;
				}
			}
		}
	}
	public void mousePressed(MouseEvent e){}
	public void mouseExited(MouseEvent e){}
	public void mouseEntered(MouseEvent e){}
	public void mouseReleased(MouseEvent e){}
	public static void main(String args[]){
		TicTac t = new TicTac();
	}
}
