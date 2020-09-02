package com.kempf.uva11786;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int SEA_LEVEL = 10000;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int curHeight = SEA_LEVEL;
			int maxFromLeft = curHeight;
			double water = 0.0;

			String contours = reader.readln().trim();
			int[] maxHeights = getMaxHeights( contours );
			for ( int i = 0, lim = contours.length(); i < lim; ++i ) {
				switch ( contours.charAt( i ) ) {
					case '/' :
						++curHeight;
						maxFromLeft = Math.max( maxFromLeft, curHeight );
						water += areaAbove( curHeight, maxFromLeft, maxHeights[i + 1], true );
						break;
					case '_' :
						water += areaAbove( curHeight, maxFromLeft, maxHeights[i + 1], false );
						break;
					case '\\' :
						--curHeight;
						maxFromLeft = Math.max( maxFromLeft, curHeight );
						water += areaAbove( curHeight, maxFromLeft, maxHeights[i + 1], true );
						break;
				}
			}

			buffer.append( String.format( "%d", (int) Math.round( water ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[] getMaxHeights( String contours ) {
		int[] hs = new int[ contours.length() + 1 ];
		int curHeight = SEA_LEVEL;
		int max = curHeight;

		for ( int i = contours.length() - 1; i >= 0; --i ) {
			if ( contours.charAt( i ) == '\\' ) {
				++curHeight;
			} else if ( contours.charAt( i ) == '/' ) {
				--curHeight;
			}

			max = Math.max( curHeight, max );
			hs[i] = max;
		}

		return hs;
	}

	private double areaAbove( int curHeight, int maxFromLeft, int maxToRight, boolean partial ) {
		double area = Math.min( maxFromLeft, maxToRight ) - curHeight;

		if ( partial ) {
			area -= 0.5;
		}

		return Math.max( area, 0.0 );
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
