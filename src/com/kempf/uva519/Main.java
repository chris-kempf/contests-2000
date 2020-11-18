package com.kempf.uva519;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Piece[][] puzzle;
	private boolean[] used;
	private int R;
	private int C;
	private boolean solved;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			R = reader.nextInt();
			C = reader.nextInt();

			if ( R == 0 && C == 0 ) {
				break;
			}

			if ( R == 1 && C == 1 ) {
				buffer.append( "FFFF".equals( reader.next() ) ? "YES\n" : "NO\n" );
				continue;
			}

			PieceManager pm = new PieceManager( R, C );
			for ( int i = 0, lim = R * C; i < lim; ++i ) {
				pm.add( new Piece( i, reader.next() ) );
			}

			if ( !pm.classify() ) {
				buffer.append( "NO\n" );
				continue;
			}

			solved = false;
			used = new boolean[ R * C ];
			puzzle = new Piece[ R ][ C ];
			backtrack( 0, 0, pm );

			buffer.append( solved ? "YES" : "NO" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	public void backtrack( int r, int c, PieceManager pm ) {
		if ( solved ) {
			return;
		}

		if ( r == R ) {
			solved = true;
			return;
		} else {
			for ( Piece p : pm.getPiecesForSpot( r, c, R, C ) ) {
				if ( !used[p.id] && fits( p, r, c ) ) {
					used[p.id] = true;
					puzzle[r][c] = p;

					if ( c + 1 == C ) {
						backtrack( r + 1, 0, pm );
					} else {
						backtrack( r, c + 1, pm );
					}

					if ( solved ) {
						return;
					}

					used[p.id] = false;
				}
			}
		}
	}

	private boolean fits( Piece p, int r, int c ) {
		boolean fitsAbove = true;
		boolean fitsLeft = true;

		if ( r - 1 >= 0 ) {
			fitsAbove = Side.fit( p.top, puzzle[r - 1][c].bottom );
		}

		if ( c - 1 >= 0 ) {
			fitsLeft = Side.fit( p.left, puzzle[r][c - 1].right );
		}

		return fitsAbove && fitsLeft;
	}

	private static class PieceManager {
		private Piece[] pieces;
		private int idx;
		private Set<Piece> upperLeft = new HashSet<>();
		private Set<Piece> upperRight = new HashSet<>();
		private Set<Piece> lowerRight = new HashSet<>();
		private Set<Piece> lowerLeft = new HashSet<>();
		private Set<Piece> top = new HashSet<>();
		private Set<Piece> right = new HashSet<>();
		private Set<Piece> bottom = new HashSet<>();
		private Set<Piece> left = new HashSet<>();
		private Set<Piece> interior = new HashSet<>();
		private int tct;
		private int bct;
		private int lct;
		private int rct;
		private int intct;
		private int R;
		private int C;

		public PieceManager( int R, int C ) {
			this.R = R;
			this.C = C;
			pieces = new Piece[ R * C ];

			if ( C > 2 ) {
				tct = C - 2;
				bct = C - 2;
			}

			if ( R > 2 ) {
				lct = R - 2;
				rct = R - 2;
			}

			int all = R * C;
			int edges = R * 2 + C * 2 - 4;
			intct = Math.max( 0, all - edges );
		}

		public void add( Piece p ) {
			pieces[idx++] = p;
		}

		public Set<Piece> getPiecesForSpot( int r, int c, int R, int C ) {
			if ( r == 0 && c == 0 ) {
				return upperLeft;
			} else if ( r == 0 && c == C - 1 ) {
				return upperRight;
			} else if ( r == R - 1 && c == C - 1 ) {
				return lowerRight;
			} else if ( r == R - 1 && c == 0 ) {
				return lowerLeft;
			} else if ( r == 0 ) {
				return top;
			} else if ( r == R - 1 ) {
				return bottom;
			} else if ( c == 0 ) {
				return left;
			} else if ( c == C - 1 ) {
				return right;
			} else {
				return interior;
			}
		}

		public boolean classify() {
			for ( Piece p : pieces ) {
				if ( p.isUpperLeft() ) {
					upperLeft.add( p );
				} else if ( p.isUpperRight() ) {
					upperRight.add( p );
				} else if ( p.isLowerRight() ) {
					lowerRight.add( p );
				} else if ( p.isLowerLeft() ) {
					lowerLeft.add( p );
				} else if ( p.isTop() ) {
					top.add( p );
				} else if ( p.isBottom() ) {
					bottom.add( p );
				} else if ( p.isLeft() ) {
					left.add( p );
				} else if ( p.isRight() ) {
					right.add( p );
				} else {
					interior.add( p );
				}
			}

			if ( R == 1 || C == 1 ) {
				return true;
			}

			if ( upperLeft.size() == 0 || upperRight.size() == 0 || lowerRight.size() == 0 || lowerLeft.size() == 0 ) {
				return false;
			}

			return tct == top.size() && bct == bottom.size() && lct == left.size() && rct == right.size() && intct == interior.size();
		}

	}

	private static enum Side {
		Jut, Flat, Cavity;

		public static boolean fit( Side a, Side b ) {
			return a == Jut && b == Cavity || a == Cavity && b == Jut;
		}

		public static Side parse( char c ) {
			switch ( c ) {
				case 'I' :
					return Cavity;
				case 'O' :
					return Jut;
				default:
					return Flat;
			}
		}
	}

	private static class Piece {
		private int id;
		private Side top;
		private Side right;
		private Side bottom;
		private Side left;

		public Piece( int id, String piece ) {
			this.id = id;
			top = Side.parse( piece.charAt( 0 ) );
			right = Side.parse( piece.charAt( 1 ) );
			bottom = Side.parse( piece.charAt( 2 ) );
			left = Side.parse( piece.charAt( 3 ) );
		}

		public boolean isTop() {
			return top == Side.Flat;
		}

		public boolean isLeft() {
			return left == Side.Flat;
		}

		public boolean isBottom() {
			return bottom == Side.Flat;
		}

		public boolean isRight() {
			return right == Side.Flat;
		}

		public boolean isUpperLeft() {
			return top == Side.Flat && left == Side.Flat;
		}

		public boolean isUpperRight() {
			return top == Side.Flat && right == Side.Flat;
		}

		public boolean isLowerLeft() {
			return bottom == Side.Flat && left == Side.Flat;
		}

		public boolean isLowerRight() {
			return bottom == Side.Flat && right == Side.Flat;
		}

		public boolean isInterior() {
			return top != Side.Flat && right != Side.Flat && bottom != Side.Flat && left != Side.Flat;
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
