package com.kempf.uva10911;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static int[] masks;

	static {
		masks = new int[ 20 ];
		masks[0] = 1;

		for ( int i = 1; i < masks.length; ++i ) {
			masks[i] = masks[i - 1] << 1;
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );
	private int fullSet;
	private int nc;
	private List<Point> kids;
	private double[] memo;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int serial = 1;

		while ( ( N = reader.nextInt() ) != 0 ) {
			kids = new ArrayList<Point>();
			nc = 2 * N;

			for ( int i = 0; i < nc; ++i ) {
				reader.next();
				kids.add( new Point( reader.nextInt(), reader.nextInt() ) );
			}

			fullSet = ( 1 << nc ) - 1;
			memo = new double[ fullSet + 1 ];
			memo[fullSet] = 0;
			Arrays.fill( memo, -1.0 );
			buffer.append( "Case " ).append( serial++ ).append( ": " ).append( String.format( "%.2f", makeTeam( 0 ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private double makeTeam( int state ) {
		if ( state == fullSet ) {
			return 0;
		} else if ( memo[state] > 0.0 ) {
			return memo[state];
		} else {
			int coderA = 0;

			for ( ; coderA < nc; ++coderA ) {
				if ( ( state & masks[coderA] ) == 0 ) {
					break;
				}
			}

			double ans = Double.MAX_VALUE;
			for ( int coderB = coderA + 1; coderB < nc; ++coderB ) {
				if ( ( state & masks[coderB] ) == 0 ) {
					ans = Math.min( ans, kids.get( coderA ).dist( kids.get( coderB ) ) + makeTeam( state | masks[coderA] | masks[coderB] ) );
				}
			}

			return memo[state] = ans;
		}
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
		}
	}

	static class InputReader {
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
