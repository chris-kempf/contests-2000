package com.kempf.uva11519;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static Point origin = new Point( 0.0, 0.0 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			List<Move> moves = new ArrayList<>();
			int instructions = reader.nextInt();
			Bearing bearing = new Bearing( 0.0, new Point( 0.0, 0.0 ) );
			Move missing = null;

			for ( int i = 0; i < instructions; ++i ) {
				Command c = Command.valueOf( reader.next() );

				String scStr = reader.next();
				if ( scStr.equals( "?" ) ) {
					missing = new Move( c, 0, true );
					moves.add( missing );
					continue;
				}

				double scalar = Double.parseDouble( scStr );
				bearing.move( c, scalar );
				moves.add( new Move( c, scalar ) );
			}

			switch ( missing.c ) {
				case fd :
				case bk :
					buffer.append( (int) Math.round( origin.dist( bearing.loc ) ) ).append( '\n' );
					break;

				case lt :
				case rt :
					buffer.append( getMissingAngle( moves ) ).append( '\n' );
			}

		}

		System.out.print( buffer );
	}

	private int getMissingAngle( List<Move> moves ) {
		int angle = 0;
		double closestDistToOrigin = Double.MAX_VALUE;

		for ( int a = 0; a < 360; ++a ) {
			Bearing bearing = new Bearing( 0.0, new Point( 0.0, 0.0 ) );

			for ( Move move : moves ) {
				if ( move.wildcard ) {
					bearing.move( move.c, a );
				} else {
					bearing.move( move.c, move.scalar );
				}
			}

			double dist = origin.dist( bearing.loc );

			if ( dist < closestDistToOrigin ) {
				closestDistToOrigin = dist;
				angle = a;
			}
		}

		return angle;
	}

	private static class Move {
		private Command c;
		private double scalar;
		private boolean wildcard;

		public Move( Command c, double scalar ) {
			this( c, scalar, false );
		}

		public Move( Command c, double scalar, boolean wildcard ) {
			this.c = c;
			this.scalar = scalar;
			this.wildcard = wildcard;
		}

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

		@Override
		public String toString() {
			return "Point [x=" + x + ", y=" + y + "]";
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
