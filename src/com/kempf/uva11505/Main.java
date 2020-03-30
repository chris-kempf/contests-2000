package com.kempf.uva11505;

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

		Point origin = new Point( 0.0, 0.0 );

		for ( int t = 0; t < T; ++t ) {
			int instructions = reader.nextInt();
			Bearing bearing = new Bearing( 0.0, new Point( 0.0, 0.0 ) );

			for ( int i = 0; i < instructions; ++i ) {
				Command c = Command.valueOf( reader.next() );
				double scalar = reader.nextDouble();
				bearing.move( c, scalar );
			}

			buffer.append( (int) Math.round( origin.dist( bearing.loc ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Bearing {
		private static final double DEGS_PER_RAD = 180.0 / Math.PI;
		private double angleRads;
		private Point loc;

		public Bearing( double angleRads, Point loc ) {
			this.angleRads = angleRads;
			this.loc = loc;
		}

		public void move( Command c, double scalar ) {
			switch ( c ) {
				case fd :
					move( 1.0, scalar );
					break;
				case bk :
					move( -1.0, scalar );
					break;
				case lt :
					angleRads += scalar / DEGS_PER_RAD;
					break;
				case rt :
					angleRads -= scalar / DEGS_PER_RAD;
					break;
			}
		}

		private void move( double dir, double dist ) {
			loc.x += dir * dist * Math.cos( angleRads );
			loc.y += dir * dist * Math.sin( angleRads );
		}

	}

	private static enum Command {
		fd, bk, lt, rt;
	}

	private static class Point {
		private double x;
		private double y;

		public Point( double x, double y ) {
			this.x = x;
			this.y = y;
		}

		public double dist( Point other ) {
			return Math.sqrt( ( x - other.x ) * ( x - other.x ) + ( y - other.y ) * ( y - other.y ) );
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
