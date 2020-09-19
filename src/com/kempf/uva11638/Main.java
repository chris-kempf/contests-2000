package com.kempf.uva11638;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int interval = reader.nextInt();
			int delay = reader.nextInt();

			Alert[] as = new Alert[ 4 ];
			for ( int i = 0; i < 4; ++i ) {
				as[i] = new Alert( reader.nextInt() );
			}

			configure( reader.nextInt(), as );

			int time = 0;
			int readings = reader.nextInt();
			boolean monitoring = false;
			for ( int r = 0; r < readings; ++r ) {
				int start = time;
				time += reader.nextInt();
				if ( time >= delay ) {
					time -= delay;
					monitoring = true;
				}

				int temp = reader.nextInt();

				if ( monitoring ) {
					int div = time / interval;
					int measurementTime = div * interval;

					if ( measurementTime == 0 || ( measurementTime > start && measurementTime <= time ) ) {
						for ( Alert a : as ) {
							a.measure( temp );
						}
					}
				}
			}

			buffer.append( "Case " ).append( t + 1 ).append( ": " );
			buffer.append( String.format( "%s %s %s %s", f( as[0].triggered ), f( as[1].triggered ), f( as[2].triggered ), f( as[3].triggered ) ) )
					.append( '\n' );
		}

		System.out.print( buffer );
	}

	private String f( boolean b ) {
		return b ? "yes" : "no";
	}

	private void configure( int C, Alert[] as ) {
		for ( int i = 0; i < 4; ++i ) {
			int mask = 1 << i;

			if ( ( mask & C ) == mask ) {
				as[i].active = true;
			}
		}

		for ( int i = 0; i < 4; ++i ) {
			int mask = 1 << ( i + 4 );

			if ( ( mask & C ) == mask ) {
				as[i].comp = Comp.GreaterThan;
			} else {
				as[i].comp = Comp.LessThan;
			}
		}
	}

	private static class Alert {
		private int threshold;
		private boolean active;
		private Comp comp;
		private boolean triggered;

		public Alert( int threshold ) {
			this.threshold = threshold;
		}

		public void measure( int temp ) {
			if ( triggered ) {
				return;
			}

			if ( active ) {
				triggered = comp.passes( temp, threshold );
			}
		}

	}

	private static enum Comp {
		LessThan {
			@Override
			public boolean passes( int val, int threshold ) {
				return val < threshold;
			}
		},
		GreaterThan {
			@Override
			public boolean passes( int val, int threshold ) {
				return val > threshold;
			}
		};

		public abstract boolean passes( int val, int threshold );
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
