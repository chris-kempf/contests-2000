package com.kempf.uva1721;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		long X = reader.nextLong();
		long Y = reader.nextLong();
		
		System.out.print( buffer );
	}

	private static enum WindowOp {
		OPEN, CLOSE, RESIZE, MOVE;

		public OpData getData( InputReader reader, WindowOp op ) {
			switch ( op ) {
				case OPEN :
				case RESIZE :
				case MOVE :
					return new OpData( new Point( reader.nextLong(), reader.nextLong() ), new Point( reader.nextLong(), reader.nextLong() ) );

				default:
					return new OpData( new Point( reader.nextLong(), reader.nextLong() ) );
			}
		}

	}

	private static class OpData {
		private Point p1;
		private Point p2;

		public OpData( Point p1 ) {
			this.p1 = p1;
		}

		public OpData( Point p1, Point p2 ) {
			this.p1 = p1;
			this.p2 = p2;
		}

	}

	private static class Point {
		private long x;
		private long y;

		public Point( long x, long y ) {
			this.x = x;
			this.y = y;
		}

	}

	private static class Window {
		private Point ul;
		private Point lr;

		public Window( long x, long y, long width, long height ) {
			ul = new Point( x, y );
			lr = new Point( x + width, y + height );
		}

		public boolean contains( Point p ) {
			return false;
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
