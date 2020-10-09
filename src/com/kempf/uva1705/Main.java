package com.kempf.uva1705;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	@SuppressWarnings( "unchecked" )
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int P;
		int D;

		while ( ( P = reader.nextInt() ) != -1 && ( D = reader.nextInt() ) != -1 ) {
			Point[] ps = new Point[ P ];

			for ( int p = 0; p < P; ++p ) {
				ps[p] = new Point( reader.nextInt(), reader.nextInt() );
			}

			double[][] grid = new double[ P ][ P ];
			Set<Integer>[] groups = new Set[ P ];
			for ( int p = 0; p < P; ++p ) {
				groups[p] = new HashSet<>();
			}

			for ( int v = 0; v < P; ++v ) {
				for ( int w = v + 1; w < P; ++w ) {
					double d = ps[v].dist( ps[w] );

					grid[v][w] = d;
					grid[w][v] = d;

					if ( d <= D ) {
						groups[v].add( w );
						groups[w].add( v );
					}
				}
			}

			Set<Integer> best = new HashSet<>();
			for ( Set<Integer> cur : groups ) {

			}
			for ( int v = 0; v < P; ++v ) {

				//					if ( vs > bestVs ) {
				//						bestVs = vs;
				//						bestId = id;
				//					}

			}

			buffer.append( best.size() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Point {
		private int x;
		private int y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			int xDelta = x - other.x;
			int yDelta = y - other.y;

			return Math.sqrt( xDelta * xDelta + yDelta * yDelta );
		}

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
