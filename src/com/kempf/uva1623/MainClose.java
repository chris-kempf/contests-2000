package com.kempf.uva1623;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.StringTokenizer;
import java.util.TreeMap;

/**
 * 
 * fails
1
50 25
0  0  0  0  0  20 19 11 0  46 0  50 11 46 0  0 19 43 0 18 0 0 0 0 3 

20 19 11 46 50          11    46          19 43      18   3 0 0 0

               5  6  7      9    10 11 12      15 16   18
 *
 */

class MainClose {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private InputReader reader;
	private PriorityQueue<RainDay> rainDays;
	private Map<Integer, DragonDrink> dayToDrink;
	private int[] forecast;
	private int lakes;
	private int days;
	private int lines;

	void solve() throws IOException {
		reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			List<Integer> drinks = new ArrayList<>();
			boolean disaster = loadAndPreprocessData();

			int[] lakeLevels = new int[ lakes + 1 ];

			for ( int d = 0; d < days && !disaster; ++d ) {
				if ( forecast[d] == 0 ) {
					if ( dayToDrink.containsKey( d ) ) {
						DragonDrink drink = dayToDrink.get( d );
						lakeLevels[drink.lake] = -1;
						drinks.add( drink.lake );
					} else if ( rainDays.isEmpty() ) {
						drinks.add( 0 );
					} else {
						RainDay rain = rainDays.remove();
						lakeLevels[rain.lake] = -1;
						drinks.add( rain.lake );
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

	private boolean loadAndPreprocessData() {
		boolean disaster = false;
		List<RainDay> lakeRain = new ArrayList<>();

		lakes = reader.nextInt();
		days = reader.nextInt();
		forecast = new int[ days ];
		TreeMap<Integer, Integer> drinkDays = new TreeMap<>();
		dayToDrink = new HashMap<>();
		Map<Integer, RainDay> lakeToRainDay = new HashMap<>();

		for ( int d = 0; d < days; ++d ) {
			forecast[d] = reader.nextInt();

			if ( forecast[d] != 0 ) {
				RainDay rain = new RainDay( forecast[d], d );

				if ( lakeToRainDay.containsKey( rain.lake ) ) {
					RainDay last = lakeToRainDay.get( rain.lake );

					Integer drinkDay = drinkDays.floorKey( rain.day );
					if ( drinkDay == null ) {
						disaster = true;
					} else {
						if ( drinkDay <= last.day ) {
							disaster = true;
						}

						drinkDays.remove( drinkDay );
						dayToDrink.put( drinkDay, new DragonDrink( rain.lake, drinkDay ) );
					}
				} else {
					lakeRain.add( rain );
				}

				lakeToRainDay.put( rain.lake, rain );
			} else {
				drinkDays.put( d, d );
			}
		}

		rainDays = new PriorityQueue<>( lakeRain );
		return disaster;
	}

	private void output( boolean disaster, List<Integer> drinks ) {
		if ( disaster ) {
			buffer.append( "NO\n" );
			++lines;
		} else {
			buffer.append( "YES\n" );

			for ( int i = 0, lim = drinks.size(); i < lim; ++i ) {
				if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( drinks.get( i ) );
			}

			buffer.append( '\n' );
			lines += 2;
		}
	}

	private static class DragonDrink implements Comparable<DragonDrink> {
		private int lake;
		private int day;

		public DragonDrink( int lake, int day ) {
			this.lake = lake;
			this.day = day;
		}

		@Override
		public int compareTo( DragonDrink o ) {
			return day - o.day;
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
		new MainClose().solve();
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
