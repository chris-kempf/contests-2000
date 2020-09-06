package com.kempf.uva10942;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private int[] days = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			long century = reader.nextLong();
			Date ans = new Date( 99, 99, 99 );
			int[] yymmdd = new int[ 3 ];
			yymmdd[0] = reader.nextInt();
			yymmdd[1] = reader.nextInt();
			yymmdd[2] = reader.nextInt();

			for ( int i = 0; i < 3; ++i ) {
				for ( int j = 0; j < 3; ++j ) {
					for ( int k = 0; k < 3; ++k ) {
						if ( i != j && j != k && i != k ) {
							if ( valid( century, yymmdd[i], yymmdd[j], yymmdd[k] ) ) {
								Date pos = new Date( yymmdd[i], yymmdd[j], yymmdd[k] );
								if ( ans == null || pos.compareTo( ans ) < 0 ) {
									ans = pos;
								}
							}
						}
					}
				}
			}

			if ( ans.mm == 99 && ans.dd == 99 ) {
				buffer.append( "-1" ).append( '\n' );
			} else {
				buffer.append( String.format( "%02d %02d %02d", ans.yy, ans.mm, ans.dd ) ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private boolean valid( long century, int yy, int mm, int dd ) {
		if ( mm < 1 || mm > 12 ) {
			return false;
		}

		if (  dd > days[mm] ) {
			if ( mm == 2 && dd == 29 ) {
				return isLeapYear( century, yy );
			}

			return false;
		}

		return dd > 0;
	}

	private boolean isLeapYear( long century, int yy ) {
		long year = century * 100 + yy;

		if ( year % 100 == 0 ) {
			return year % 400 == 0;
		}

		return year % 4 == 0;
	}

	private static class Date implements Comparable<Date> {
		private int yy;
		private int mm;
		private int dd;

		public Date( int yy, int mm, int dd ) {
			this.yy = yy;
			this.mm = mm;
			this.dd = dd;
		}

		@Override
		public int compareTo( Date o ) {
			int yd = yy - o.yy;

			if ( yd != 0 ) {
				return yd;
			}

			int md = mm - o.mm;
			if ( md != 0 ) {
				return md;
			}

			return dd - o.dd;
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
