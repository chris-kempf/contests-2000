package com.kempf.uva12988;

import java.io.IOException;

import com.kempf.contest.input.InputReader;
import com.kempf.sudoku.SudokuPuzzle;
import com.kempf.sudoku.SudokuSolution;
import com.kempf.sudoku.solver.BacktrackingSudokuSolver;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			SudokuPuzzle puzzle = new SudokuPuzzle( 2 );

			for ( int i = 0; i < 4; ++i ) {
				String row = reader.next();

				for ( int j = 0; j < 4; ++j ) {
					char next = row.charAt( j );

					if ( next != '*' ) {
						puzzle.setPuzzleCell( i, j, next - '0' );
					}
				}
			}

			SudokuSolution sol = new BacktrackingSudokuSolver().solve( puzzle );
			SudokuPuzzle solved = sol.getSolved();
			buffer.append( "Case #" ).append( t + 1 ).append( ":\n" );
			int[][] board = solved.getPuzzle();
			for ( int i = 0; i < 4; ++i ) {
				for ( int j = 0; j < 4; ++j ) {
					buffer.append( board[i][j] );
				}
				buffer.append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
