package com.kempf.uva12754;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int INVALID_DEGREE = -1;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			buffer.append( "Case " ).append( t + 1 ).append( ": " );
			int bars = 0;
			int degree = 0;
			String bar = null;
			String canonicalVerts = null;
			int vertsNeeded = 0;
			int totalVerts = 0;

			String row = null;
			while ( true ) {
				row = reader.next();
				if ( "*".contentEquals( row ) ) {
					break;
				}

				if ( degree == INVALID_DEGREE ) {
					continue;
				}

				if ( bars == 0 ) {
					bar = row;
					degree = degree( bar );
					++bars;
					vertsNeeded = degree;
					canonicalVerts = getCanonicalVerts( degree );
				} else if ( vertsNeeded == 0 ) {
					if ( !row.equals( bar ) ) {
						degree = INVALID_DEGREE;
					} else {
						vertsNeeded = degree;
					}

					++bars;
				} else if ( canonicalVerts.equals( row ) ) {
					--vertsNeeded;
					++totalVerts;
				} else {
					degree = INVALID_DEGREE;
				}
			}

			if ( degree == INVALID_DEGREE || degree * 2 != totalVerts || bars == 0 ) {
				buffer.append( "Bad\n" );
			} else {
				buffer.append( degree ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private String getCanonicalVerts( int degree ) {
		StringBuilder buffer = new StringBuilder( 64 );
		buffer.append( '|' );

		for ( int i = 0; i < degree; ++i ) {
			buffer.append( '.' );
		}

		buffer.append( '|' );
		return buffer.toString();
	}

	private int degree( String row ) {
		int deg = 0;
		int len = row.length();

		if ( row.length() < 2 || row.charAt( 0 ) != '.' || row.charAt( len - 1 ) != '.' ) {
			return INVALID_DEGREE;
		}

		int requiredDeg = len - 2;
		for ( int i = 1; i < len - 1; ++i ) {
			if ( row.charAt( i ) == '-' ) {
				++deg;
			} else {
				return INVALID_DEGREE;
			}
		}

		return deg == requiredDeg ? deg : INVALID_DEGREE;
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
