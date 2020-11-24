package com.kempf.uva12643;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		List<Integer> p1Rounds = new ArrayList<>();
		List<Integer> p2Rounds = new ArrayList<>();
		while ( ( N = reader.nextInt() ) != -1 ) {
			int i = reader.nextInt();
			int j = reader.nextInt();

			int players = (int) Math.pow( 2, N );

			int p1idx = players + i - 1;
			int p2idx = players + j - 1;

			playThrough( p1idx, p1Rounds );
			playThrough( p2idx, p2Rounds );

			int rd = 1;
			for ( int k = 0, lim = p1Rounds.size(); k < lim; ++k ) {
				int b1 = p1Rounds.get( k );
				int b2 = p2Rounds.get( k );

				if ( b1 == b2 ) {
					rd = k;
					break;
				}
			}

			buffer.append( rd ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void playThrough( int node, List<Integer> rds ) {
		rds.clear();

		while ( node > 0 ) {
			rds.add( node );
			node /= 2;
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
