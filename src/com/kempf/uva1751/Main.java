package com.kempf.uva1751;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int R = reader.nextInt();
			int C = reader.nextInt();

			if ( R == -1 && C == -1 ) {
				break;
			}

			Warehouse w = new Warehouse( R, C );
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					w.grid[r][c] = reader.nextInt();
				}
			}

			w.initArrayManagers();
			long steals = 0;
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					int cur = w.grid[r][c];

					if ( cur > 0 ) {
						int maxForRow = w.rowManagers[r].max;
						int maxForCol = w.colManagers[c].max;

						if ( cur < maxForRow && cur < maxForCol ) {
							steals += cur - 1;
							w.grid[r][c] = 1;
						} else if ( cur < maxForRow ) {

						}
					}
				}
			}
		}

		System.out.print( buffer );
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

	private static class Warehouse {
		private int[][] grid;
		private int R;
		private int C;

		private ArrayManager[] rowManagers;
		private ArrayManager[] colManagers;

		public Warehouse( int R, int C ) {
			this.R = R;
			this.C = C;
			grid = new int[ R ][ C ];
			rowManagers = new ArrayManager[ C ];
			colManagers = new ArrayManager[ R ];

			for ( int r = 0; r < R; ++r ) {
				colManagers[r] = new ArrayManager( C );
			}

			for ( int c = 0; c < C; ++c ) {
				rowManagers[c] = new ArrayManager( R );
			}
		}

		public void initArrayManagers() {
			for ( int r = 0; r < R; ++r ) {
				for ( int c = C - 1; c >= 0; --c ) {
					colManagers[r].update( c, grid[r][c] );
				}
			}

			for ( int c = 0; c < C; ++c ) {
				for ( int r = 0; r < R; ++r ) {
					rowManagers[c].update( r, grid[r][c] );
				}
			}
		}

	}

	private static class ArrayManager {
		private int[] maxFromHere;
		private int max = -1;
		private int maxCt;

		public ArrayManager( int dim ) {
			maxFromHere = new int[ dim ];
		}

		public void update( int idx, int val ) {
			if ( idx == maxFromHere.length - 1 ) {
				maxFromHere[idx] = val;
			} else {
				maxFromHere[idx] = Math.max( val, maxFromHere[idx + 1] );
			}

			if ( maxFromHere[idx] > max ) {
				max = maxFromHere[idx];
				maxCt = 1;
			} else if ( maxFromHere[idx] == max ) {
				++maxCt;
			}
		}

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
