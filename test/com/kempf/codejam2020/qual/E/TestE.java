package com.kempf.codejam2020.qual.E;

import org.junit.jupiter.api.Test;

import com.kempf.codejam2020.qual.E.Solution.BacktrackingSudokuSolver;
import com.kempf.codejam2020.qual.E.Solution.SudokuPuzzle;
import com.kempf.codejam2020.qual.E.Solution.SudokuSolution;

/**
  * @since Apr 4, 2020
  * @author anacharis
  */
public class TestE {

	@Test
	public void test5() {
		SudokuPuzzle suds = new SudokuPuzzle( 5 );
		suds.setPuzzleCell( 0, 0, 5 );
		suds.setPuzzleCell( 1, 1, 5 );
		suds.setPuzzleCell( 2, 2, 5 );
		suds.setPuzzleCell( 3, 3, 5 );
		suds.setPuzzleCell( 4, 4, 1 );

		SudokuSolution sol = new BacktrackingSudokuSolver().solve( suds );
		System.out.println( sol.solved() );
	}

}
