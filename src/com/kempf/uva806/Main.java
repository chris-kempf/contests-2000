package com.kempf.uva806;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int image = 1;
		List<Integer> leaves = new ArrayList<>();

		while ( true ) {
			int N = reader.nextInt();

			if ( N == 0 ) {
				break;
			}

			if ( image > 1 ) {
				buffer.append( '\n' );
			}
			
			buffer.append( "Image " ).append( image++ ).append( '\n' );
			if ( N > 0 ) {
				char[][] grid = new char[ N ][];

				for ( int n = 0; n < N; ++n ) {
					grid[n] = reader.next().toCharArray();
				}

				fromGrid( N, grid );
			} else {
				leaves.clear();

				int leaf;
				while ( ( leaf = reader.nextInt() ) != -1 ) {
					leaves.add( leaf );
				}
				toGrid( -N, leaves );
			}
		}

		System.out.print( buffer );
	}

	private void fromGrid( int N, char[][] grid ) {
		Section s = new Section( new Coord( 0, 0 ), N );
		List<Integer> leaves = new ArrayList<>();
		segment( s, grid, "", leaves );

		Collections.sort( leaves );
		if ( leaves.size() > 0 ) {
			for ( int i = 0, lim = leaves.size(); i < lim; ++i ) {
				if ( i % 12 == 0 && i > 0 ) {
					buffer.append( '\n' );
				} else if ( i > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( leaves.get( i ) );
			}

			buffer.append( '\n' );
		}

		buffer.append( "Total number of black nodes = " ).append( leaves.size() ).append( '\n' );
	}

	private void segment( Section s, char[][] grid, String path, List<Integer> leaves ) {
		int white = countWhite( s, grid );

		if ( white == s.sz * s.sz ) {
			return;
		} else if ( white == 0 ) {
			path = '0' + path;
			leaves.add( Integer.parseInt( path, 5 ) );
		} else {
			segment( s.forQuad( Quad.I ), grid, '1' + path, leaves );
			segment( s.forQuad( Quad.II ), grid, '2' + path, leaves );
			segment( s.forQuad( Quad.III ), grid, '3' + path, leaves );
			segment( s.forQuad( Quad.IV ), grid, '4' + path, leaves );
		}
	}

	private int countWhite( Section s, char[][] g ) {
		int bs = 0;

		for ( int r = s.ul.r; r < s.ul.r + s.sz; ++r ) {
			for ( int c = s.ul.c; c < s.ul.c + s.sz; ++c ) {
				if ( g[r][c] == '0' ) {
					++bs;
				}
			}
		}

		return bs;
	}

	private void toGrid( int N, List<Integer> leafPaths ) {
		char[][] g = grid( N );

		for ( int leaf : leafPaths ) {
			String b5 = Integer.toString( leaf, 5 );
			Section s = new Section( new Coord( 0, 0 ), N );

			for ( int q = b5.length() - 1; q >= 0; --q ) {
				Quad quad = Quad.fromChar( b5.charAt( q ) );
				s = s.forQuad( quad );
			}

			fill( s, g );
		}

		for ( int n = 0; n < N; ++n ) {
			buffer.append( new String( g[n] ) ).append( '\n' );
		}
	}

	private void fill( Section s, char[][] g ) {
		for ( int r = s.ul.r; r < s.ul.r + s.sz; ++r ) {
			for ( int c = s.ul.c; c < s.ul.c + s.sz; ++c ) {
				g[r][c] = '*';
			}
		}
	}

	private char[][] grid( int N ) {
		char[][] grid = new char[ N ][ N ];

		for ( int r = 0; r < N; ++r ) {
			for ( int c = 0; c < N; ++c ) {
				grid[r][c] = '.';
			}
		}

		return grid;
	}

	private static enum Quad {
		I, II, III, IV, All;

		public static Quad fromChar( char c ) {
			switch ( c ) {
				case '0' :
					return All;
				case '1' :
					return I;
				case '2' :
					return II;
				case '3' :
					return III;
				case '4' :
					return IV;
			}

			return null;
		}
	}

	private static class Section {
		private Coord ul;
		private int sz;

		public Section( Coord ul, int sz ) {
			this.ul = ul;
			this.sz = sz;
		}

		public Section forQuad( Quad q ) {
			int nextSz = sz / 2;

			switch ( q ) {
				case All :
					return this;
				case I :
					return new Section( new Coord( ul.r, ul.c ), nextSz );
				case II :
					return new Section( new Coord( ul.r, ul.c + nextSz ), nextSz );
				case III :
					return new Section( new Coord( ul.r + nextSz, ul.c ), nextSz );
				case IV :
					return new Section( new Coord( ul.r + nextSz, ul.c + nextSz ), nextSz );

			}
			return null;
		}
	}

	private static class Coord {
		private int r;
		private int c;

		public Coord( int r, int c ) {
			this.r = r;
			this.c = c;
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
