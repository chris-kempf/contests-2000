package com.kempf.uva225;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.StringTokenizer;

class MainWithFullStateSearch {
	private static final Intersection ORIGIN = new Intersection( 0, 0 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		Set<Integer> sols = new HashSet<>();
		sols.add( 7 );
		sols.add( 8 );
		sols.add( 15 );
		sols.add( 16 );

		for ( int t = 0; t < T; ++t ) {
			int lastLen = reader.nextInt();
			Set<Intersection> blocked = new HashSet<>();

			int I = reader.nextInt();
			for ( int i = 0; i < I; ++i ) {
				blocked.add( new Intersection( reader.nextInt(), reader.nextInt() ) );
			}

			Intersection origin = new Intersection( 0, 0 );
			if ( blocked.contains( origin ) || !sols.contains( lastLen ) ) {
				buffer.append( "Found 0 golygon(s).\n\n" );
			} else {
				findGolygons( blocked, lastLen, origin );
			}
		}

		System.out.print( buffer );
	}

	private void findGolygons( Set<Intersection> blocked, int lastLen, Intersection origin ) {
		Set<String> paths = new HashSet<>();
		Queue<State> q = new LinkedList<>();
		q.add( new State( origin, Dir.n, "" ) );
		q.add( new State( origin, Dir.w, "" ) );
		q.add( new State( origin, Dir.s, "" ) );
		q.add( new State( origin, Dir.e, "" ) );

		while ( !q.isEmpty() ) {
			State state = q.remove();

			if ( state.path.length() == lastLen ) {
				if ( state.coord.equals( origin ) ) {
					paths.add( state.path );
				}
			} else {
				state.generateNextStates( q, blocked, lastLen );
			}
		}

		output( paths );
	}

	private void output( Set<String> paths ) {
		List<String> sorted = new ArrayList<>( paths );
		Collections.sort( sorted );
		for ( String path : sorted ) {
			buffer.append( path ).append( '\n' );
		}

		buffer.append( String.format( "Found %d golygon(s).\n\n", paths.size() ) );
	}

	private static class State {
		private Intersection coord;
		private Dir dir;
		private String path;
		private Set<Intersection> seen;

		public State( Intersection coord, Dir dir, String path ) {
			this( coord, dir, path, new HashSet<>() );
		}

		public State( Intersection coord, Dir dir, String path, Set<Intersection> seen ) {
			this.coord = coord;

			this.dir = dir;
			this.path = path;

			this.seen = new HashSet<>( seen );
			this.seen.add( coord );
		}

		public void generateNextStates( Queue<State> q, Set<Intersection> blocked, int targetLen ) {
			int unitsToMove = path.length() + 1;

			for ( Dir d : Dir.getNextDir( dir ) ) {
				Intersection next = null;

				for ( int i = 0; i < unitsToMove; ++i ) {
					next = new Intersection( coord.x + ( i + 1 ) * d.dx, coord.y + ( i + 1 ) * d.dy );

					if ( blocked.contains( next ) ) {
						next = null;
						break;
					}
				}

				if ( next != null && ( ( next.equals( ORIGIN ) && path.length() == targetLen - 1 ) || !seen.contains( next ) ) ) {
					if ( pathPossible( next, d, targetLen ) ) {
						q.add( new State( next, d, path + d.name(), seen ) );
					}
				}
			}
		}

		private boolean pathPossible( Intersection next, Dir dir, int targetLen ) {
			int curLen = path.length() + 1;
			int verts = 0;
			int hors = 0;
			boolean upDown = dir == Dir.n || dir == Dir.s;

			for ( int i = curLen + 1; i <= targetLen; ++i ) {
				if ( upDown ) {
					hors += i;
				} else {
					verts += i;
				}

				upDown = !upDown;
			}

			return ( verts % 2 == Math.abs( next.y ) || verts == Math.abs( next.y ) )
					&& ( hors % 2 == Math.abs( next.x ) || hors == Math.abs( next.x ) );
		}

	}

	private static class Intersection {
		private int x;
		private int y;

		public Intersection( int x, int y ) {
			this.x = x;
			this.y = y;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + x;
			result = prime * result + y;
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
			Intersection other = (Intersection) obj;
			if ( x != other.x )
				return false;
			if ( y != other.y )
				return false;
			return true;
		}

	}

	private static enum Dir {
		n( 0, 1 ), w( -1, 0 ), s( 0, -1 ), e( 1, 0 );

		public static Dir[] getNextDir( Dir cur ) {
			switch ( cur ) {
				case e :
				case w :
					return fromEW;
				case n :
				case s :
					return fromNS;
			}

			return null;
		}

		private int dx;
		private int dy;

		private Dir( int dx, int dy ) {
			this.dx = dx;
			this.dy = dy;
		}

		private static Dir[] fromEW = new Dir[] { n, s };
		private static Dir[] fromNS = new Dir[] { e, w };
	}

	public static void main( String args[] ) throws IOException {
		new MainWithFullStateSearch().solve();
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
