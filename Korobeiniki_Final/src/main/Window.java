package main;

import javax.swing.JFrame;
import java.awt.Color;

public class Window {
	// window size
	public static final int WIDTH = 445, HEIGHT = 629;

	// objects to use
	private Board board;
	private Title title;
	private JFrame window;

	public Window() {

		window = new JFrame("Tetris");
		window.setSize(WIDTH, HEIGHT);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setLocationRelativeTo(null);
		window.setResizable(false);

		// here the class adds the necessary components
		board = new Board(this);

		title = new Title(this);

		title.setForeground(Color.DARK_GRAY);

		// listeners that the classes board and title uses
		window.addKeyListener(board);
		window.addMouseMotionListener(title);
		window.addMouseListener(title);

		window.getContentPane().add(title);

		window.setVisible(true);

	}

	public void startTetris() {
		// start game method

		window.remove(title);
		window.addMouseMotionListener(board);
		window.addMouseListener(board);
		window.getContentPane().add(board);
		board.startGame();
		window.revalidate();

	}

	public static void main(String[] args) {
		new Window();
	}
	// method to clean the JFrame and open the JFrame that contains the scores

	public void dispose() {
		window.dispose();

	}

}
