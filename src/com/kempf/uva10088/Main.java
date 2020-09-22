package com.kempf.uva10088;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int V;

		while ( ( V = reader.nextInt() ) != 0 ) {
			Point[] vs = new Point[ V + 1 ];
			for ( int v = 0; v < V; ++v ) {
				vs[v] = new Point( reader.nextInt(), reader.nextInt() );
			}

			vs[V] = vs[0];
			double area = area( vs );
			long internalLattices = (long) ( area - lattices( vs ) / 2.0 + 1 );
			buffer.append( internalLattices ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private long lattices( Point[] vs ) {
		int lattices = 0;

		for ( int v = 0; v < vs.length - 1; ++v ) {
			long rise = Math.abs( vs[v + 1].y - vs[v].y );
			long run = Math.abs( vs[v + 1].x - vs[v].x );

			if ( rise == 0 ) {
				lattices += run + 1;
			} else if ( run == 0 ) {
				lattices += rise + 1;
			} else {
				lattices += gcd( run, rise ) + 1;
			}
		}

		return lattices - ( vs.length - 1 );
	}

	private long gcd( long a, long b ) {
		while ( b != 0 ) {
			long t = b;
			b = a % b;
			a = t;
		}

		return a;
	}

	private double area( Point[] vs ) {
		double area = 0.0;

		for ( int v = 0; v < vs.length - 1; ++v ) {
			area += ( vs[v + 1].x + vs[v].x ) * ( vs[v + 1].y - vs[v].y );
		}

		return Math.abs( area / 2.0 );
	}

	private static class Point {
		private long x;
		private long y;

		public Point( int x, int y ) {
			this.x = x;
			this.y = y;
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
