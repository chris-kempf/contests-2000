package com.kempf.uva1623;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class MainOrig {
	private StringBuilder buffer = new StringBuilder( 16384 );

	/*
	 * have to deal with this case
	 * 1
3 8
0 0 0 1 0 1 2 3

  map of lake id to the rain days
	 */
	
	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		List<Integer> lakeRain = new ArrayList<>();
		List<Integer> drinks = new ArrayList<>();

		for ( int t = 0; t < T; ++t ) {
			boolean disaster = false;
			lakeRain.clear();
			drinks.clear();

			int lakes = reader.nextInt();
			int days = reader.nextInt();

			int[] forecast = new int[ days ];
			for ( int d = 0; d < days; ++d ) {
				forecast[d] = reader.nextInt();

				if ( forecast[d] != 0 ) {
					lakeRain.add( forecast[d] );
				}
			}

			int[] lakeLevels = new int[ lakes + 1 ];
			int lakeRainIdx = 0;
			for ( int d = 0; d < days && !disaster; ++d ) {
				if ( forecast[d] == 0 ) {
					if ( lakeRainIdx < lakeRain.size() ) {
						lakeLevels[lakeRain.get( lakeRainIdx )] = -1;
						drinks.add( lakeRain.get( lakeRainIdx ) );
						++lakeRainIdx;
					} else {
						drinks.add( 0 );
					}
				} else {
					++lakeLevels[forecast[d]];

					if ( lakeLevels[forecast[d]] > 0 ) {
						disaster = true;
					}
				}
			}

			if ( disaster ) {
				buffer.append( "NO\n" );
			} else {
				buffer.append( "YES\n" );

				for ( int i = 0, lim = drinks.size(); i < lim; ++i ) {
					if ( i > 0 ) {
						buffer.append( ' ' );
					}

					buffer.append( drinks.get( i ) );
				}

				buffer.append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	public static void main( String args[] ) throws IOException {
		new MainOrig().solve();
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
