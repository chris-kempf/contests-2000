package com.kempf.uva535;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static final double R = 6378e3;
	private static final double PI = 3.141592653589793;
	private static final double RAD_DIV = PI / 180.0;

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Map<String, Loc> cityToLoc = new HashMap<>();

		while ( true ) {
			String city = reader.next().trim();

			if ( "#".equals( city ) ) {
				break;
			}

			cityToLoc.put( city, new Loc( reader.nextDouble(), reader.nextDouble() ) );
		}

		while ( true ) {
			String city1 = reader.next().trim();

			if ( "#".equals( city1 ) ) {
				break;
			}

			String city2 = reader.next();
			buffer.append( city1 ).append( " - " ).append( city2 ).append( "\n" );
			Loc a = cityToLoc.get( city1 );
			Loc b = cityToLoc.get( city2 );

			if ( a == null || b == null ) {
				buffer.append( "Unknown\n" );
			} else {
				buffer.append( (int) Math.round( greatCircleDist( a, b ) ) ).append( " km\n" );
			}
		}

		System.out.print( buffer );
	}

	private double greatCircleDist( Loc a, Loc b ) {
		double phi1 = a.lat * RAD_DIV;
		double phi2 = b.lat * RAD_DIV;
		double deltaPhi = ( b.lat - a.lat ) * RAD_DIV;
		double deltaLambda = ( b.lon - a.lon ) * RAD_DIV;

		double A = Math.sin( deltaPhi / 2.0 ) * Math.sin( deltaPhi / 2.0 ) + Math.cos( phi1 ) * Math.cos( phi2 ) *
				Math.sin( deltaLambda / 2.0 ) * Math.sin( deltaLambda / 2.0 );

		double C = 2.0 * Math.atan( Math.sqrt( A ) / Math.sqrt( 1 - A ) );
		return R * C / 1000.0;
	}

	private static final class Loc {
		private double lat;
		private double lon;

		public Loc( double lat, double lon ) {
			this.lat = lat;
			this.lon = lon;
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
