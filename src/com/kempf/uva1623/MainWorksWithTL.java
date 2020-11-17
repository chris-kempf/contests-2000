package com.kempf.uva1623;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

/**
 * This one works for:
 * 3 8
  * 0 0 0 1 0 1 2 3
  * But it times out
 *
 */
class MainWorksWithTL {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private InputReader reader;
	private PriorityQueue<RainDay> rainDays;
	private List<Integer> drinks = new ArrayList<>();
	private int[] forecast;
	private int lakes;
	private int days;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int T = reader.nextInt();

		List<RainDay> overflow = new LinkedList<>();
		for ( int t = 0; t < T; ++t ) {
			loadInstanceData();
			boolean disaster = false;

			int[] lakeLevels = new int[ lakes + 1 ];

			for ( int d = 0; d < days && !disaster; ++d ) {
				if ( forecast[d] == 0 ) {
					if ( rainDays.isEmpty() ) {
						drinks.add( 0 );
					} else {
						overflow.clear();

						boolean drank = false;
						while ( !rainDays.isEmpty() && !drank ) {
							RainDay r = rainDays.remove();

							if ( lakeLevels[r.lake] == 0 ) {
								lakeLevels[r.lake] = -1;
								drinks.add( r.lake );
								drank = true;
							} else {
								overflow.add( r );
							}
						}

						if ( !drank ) {
							drinks.add( 0 );
						}
						rainDays.addAll( overflow );
					}
				} else {
					++lakeLevels[forecast[d]];

					if ( lakeLevels[forecast[d]] > 0 ) {
						disaster = true;
					}
				}
			}

			output( disaster, drinks );
		}

		System.out.print( buffer );
	}

	private void loadInstanceData() {
		List<RainDay> lakeRain = new ArrayList<>();
		drinks.clear();

		lakes = reader.nextInt();
		days = reader.nextInt();
		forecast = new int[ days ];

		for ( int d = 0; d < days; ++d ) {
			forecast[d] = reader.nextInt();

			if ( forecast[d] != 0 ) {
				lakeRain.add( new RainDay( forecast[d], d ) );
			}
		}

		rainDays = new PriorityQueue<>( lakeRain );
	}

	private void output( boolean disaster, List<Integer> drinks ) {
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

	private static class RainDay implements Comparable<RainDay> {
		private int lake;
		private int day;

		public RainDay( int lake, int day ) {
			this.lake = lake;
			this.day = day;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + day;
			result = prime * result + lake;
			return result;
		}

		@Override
		public boolean equals( Object obj ) {
			if ( this == obj )
				return true;
			if ( obj == null )
				return false;
			if ( getClass() != obj.getClass() )
				return false;
			RainDay other = (RainDay) obj;
			if ( day != other.day )
				return false;
			if ( lake != other.lake )
				return false;
			return true;
		}

		@Override
		public int compareTo( RainDay o ) {
			return day - o.day;
		}

	}

	public static void main( String args[] ) throws IOException {
		new MainWorksWithTL().solve();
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
