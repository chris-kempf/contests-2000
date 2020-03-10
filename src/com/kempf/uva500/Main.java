package com.kempf.uva500;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static final char BAR = (char) 179;
	private static final char LEFT_TOP = (char) 218;
	private static final char LEFT_BOTTOM = (char) 218;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		reader.readln();

		List<String> lines = new ArrayList<>();
		for ( int t = 0; t < T; ++t ) {
			lines.clear();

			while ( true ) {
				String line = reader.readln();

				if ( line == null || line.trim().isEmpty() ) {
					break;
				}

				lines.add( line );
			}
		}

		System.out.print( buffer );
	}

	private void formatTable( List<String> lines ) {
		Column[] cs = new Column[ 300 ];
		int cols = 0;

		for ( String line : lines ) {
			line = line.trim();

			if ( line.charAt( 0 ) == BAR ) {
				line = line.substring( 1, line.length() - 2 );
				String[] parsed = line.split( "|" );

				for ( int p = 0; p < parsed.length; ++p ) {
					String cur = parsed[p].trim();

					Column col = cs[p];
					if ( col == null ) {
						cs[p] = col;
					}
					
					col.width = Math.max( col.width, cur.length() );
				}
			}
		}
	}

	private static class Column {
		private int width;

		public Column( int width ) {
			this.width = width;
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
