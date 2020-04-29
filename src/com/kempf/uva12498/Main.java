package com.kempf.uva12498;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int R = reader.nextInt();
			int C = reader.nextInt();

			char[][] grid = new char[ R ][];
			for ( int r = 0; r < R; ++r ) {
				grid[r] = reader.next().toCharArray();
			}

			int best = Integer.MAX_VALUE;
			for ( int c = 0; c < C; ++c ) {
				int curMoves = 0;

				for ( int r = 0; r < R; ++r ) {
					int cost = bestMove( r, c, grid );

					if ( cost == Integer.MAX_VALUE ) {
						curMoves = Integer.MAX_VALUE;
						break;
					} else {
						curMoves += cost;
					}
				}

				best = Math.min( best, curMoves );
			}

			buffer.append( "Case " ).append( t + 1 ).append( ": " );
			if ( best == Integer.MAX_VALUE ) {
				buffer.append( -1 );
			} else {
				buffer.append( best );
			}

			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private int bestMove( int r, int c, char[][] grid ) {
		if ( grid[r][c] == '0' ) {
			return 0;
		}

		return Math.min( rightCost( r, c, grid ), leftCost( r, c, grid ) );
	}

	private int rightCost( int r, int c, char[][] grid ) {
		int moves = 0;

		while ( c < grid[r].length - 1 ) {
			++c;
			++moves;
			if ( grid[r][c] == '0' ) {
				return moves;
			}
		}

		return Integer.MAX_VALUE;
	}

	private int leftCost( int r, int c, char[][] grid ) {
		int moves = 0;

		while ( c > 0 ) {
			--c;
			++moves;

			if ( grid[r][c] == '0' ) {
				return moves;
			}
		}

		return Integer.MAX_VALUE;
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

	class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}
			}

			return tokenizer.nextToken();
		}

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

}
