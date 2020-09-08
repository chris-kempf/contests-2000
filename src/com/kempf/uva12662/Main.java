package com.kempf.uva12662;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final String Q = "?";
	private StringBuilder buffer = new StringBuilder( 16384 );
	private StringBuilder aux = new StringBuilder( 1024 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		int N = reader.nextInt();
		String students = reader.readln().trim();
		String[] chart = buildChart( N, students );

		int Q = reader.nextInt();
		for ( int q = 0; q < Q; ++q ) {
			buffer.append( chart[reader.nextInt() - 1] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private String[] buildChart( int N, String students ) {
		String[] chart = new String[ N ];
		String[] ps = students.split( "\\s+" );
		String last = Q;

		for ( int i = 0; i < N; ++i ) {
			if ( Q.equals( ps[i] ) ) {
				boolean foundEnd = false;

				for ( int j = i + 1; j < N; ++j ) {
					if ( !Q.equals( ps[j] ) ) {
						fillChart( chart, last, ps[j], i, j );
						i = j - 1;
						last = ps[j];
						foundEnd = true;
						break;
					}
				}

				if ( !foundEnd ) {
					fillChart( chart, last, Q, i, N - 1 );
					i = N;
				}
			} else {
				last = ps[i];
				chart[i] = last;
			}
		}

		return chart;
	}

	private void fillChart( String[] chart, String left, String right, int i, int j ) {
		if ( Q.equals( left ) ) {
			fillLeft( chart, right, i, j );
		} else if ( Q.equals( right ) ) {
			fillRight( chart, left, i, j );
		} else {
			int spaces = j - i;
			fillRight( chart, left, i, i + spaces / 2 );

			if ( spaces % 2 != 0 ) {
				chart[i + spaces / 2] = "middle of " + left + " and " + right;
			}

			fillLeft( chart, right, i + spaces / 2 + spaces % 2, j );
		}
	}

	private void fillRight( String[] chart, String name, int i, int j ) {
		chart[i] = name;
		aux.setLength( 0 );
		aux.append( name );

		while ( i <= j ) {
			aux.insert( 0, "right of " );
			chart[i++] = aux.toString();
		}
	}

	private void fillLeft( String[] chart, String name, int i, int j ) {
		chart[j] = name;
		aux.setLength( 0 );
		aux.append( name );
		--j;

		while ( j >= i ) {
			aux.insert( 0, "left of " );
			chart[j--] = aux.toString();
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
