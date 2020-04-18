package com.kempf.uva225;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static final Intersection ORIGIN = new Intersection( 0, 0 );

	private static final String[] sevens = new String[] { "enwnwse",
			"eswswne",
			"neseswn",
			"nwswsen",
			"senenws",
			"swnwnes",
			"wnenesw",
			"wsesenw" };

	private static final String[] eights = new String[] { "enwswsen",
			"eswnwnes",
			"neswswne",
			"nwsesenw",
			"senwnwse",
			"swnenesw",
			"wneseswn",
			"wsenenws" };

	private static final String[] fifteens = new String[] { "enenwswnwswsene",
			"enenwswswnwnese",
			"eneswnwnwswnese",
			"eneswswswswnene",
			"enwneswnwseswne",
			"enwseswswsenwne",
			"enwswnenwsenesw",
			"enwswseseswnwne",
			"enwswseswsenenw",
			"esenwnwnwnwsese",
			"esenwswswnwsene",
			"eseswnwnwswsene",
			"eseswnwswnwnese",
			"eswnenwnwneswse",
			"eswnwnenenwswse",
			"eswnwnenwnesesw",
			"eswnwseswnesenw",
			"eswsenwswnenwse",
			"neneswseswswnen",
			"neneswswsesenwn",
			"nenwseseswsenwn",
			"nenwswswswsenen",
			"nesenwseswnwsen",
			"neswnwswswnesen",
			"neswseneswnenws",
			"neswswnwnwsesen",
			"neswswnwswnenes",
			"nwneseseseswnwn",
			"nwneswswseswnen",
			"nwnwseseswswnen",
			"nwnwseswsesenwn",
			"nwsenesesenwswn",
			"nwseseneneswswn",
			"nwsesenesenwnws",
			"nwseswnwsenwnes",
			"nwswneswseneswn",
			"seneswnenwswnes",
			"senwnesenwseswn",
			"senwnwswnwsesen",
			"senwnwswswnenes",
			"senwswnwnwsenes",
			"sesenwnenwnwses",
			"sesenwnwnenesws",
			"seswnenenwnesws",
			"seswnwnwnwneses",
			"swneneseneswswn",
			"swnenesesenwnws",
			"swnenwswneswsen",
			"swneseneneswnws",
			"swnwsenwnesenws",
			"swsenenenenwsws",
			"swsenwnwnenwses",
			"swswnenenwnwses",
			"swswnenwnenesws",
			"wnenwseneswsenw",
			"wnesenwneswnwse",
			"wneseswseswnwne",
			"wneseswswsenenw",
			"wneswseseswnenw",
			"wnwneseneseswnw",
			"wnwnesesenenwsw",
			"wnwsenenesenwsw",
			"wnwsesesesenwnw",
			"wsenenwnenwswse",
			"wsenenwnwnesesw",
			"wseneswsenwswne",
			"wsenwnenenwsesw",
			"wseswnesenwnesw",
			"wswneneneneswsw",
			"wswneseseneswnw",
			"wswseneneseswnw",
			"wswsenesenenwsw" };

	private static final String[] sixteens = new String[] { "enenwnwnwswsesen",
			"enenwnwswnwsenes",
			"enenwswnwnwneses",
			"enenwswswswsenen",
			"eneswnwswswnesen",
			"eneswswnwnwsesen",
			"eneswswnwswnenes",
			"enwnenwnwseswsen",
			"enwneswnwnenwses",
			"enwneswswseswnen",
			"enwnwneneswswsen",
			"enwnwnenwseseswn",
			"enwnwneswnesenws",
			"enwswneswseneswn",
			"esenwnwswnwsesen",
			"esenwnwswswnenes",
			"esenwswnwnwsenes",
			"eseswnwnwnwneses",
			"eseswnwswswsenen",
			"eseswswnwswnesen",
			"eseswswswnwnenes",
			"eswnwsenwnesenws",
			"eswsenwnwnenwses",
			"eswsenwswseswnen",
			"eswseswswnenwnes",
			"eswswsenwseneswn",
			"eswswsesenwnwnes",
			"eswswseswnenenws",
			"neneseseswswnwne",
			"neneseswseswnenw",
			"neneswsesesenwnw",
			"neneswswswswnene",
			"nenwseswswsenwne",
			"nenwswseseswnwne",
			"nenwswseswsenenw",
			"neseneseswnwswne",
			"nesenwseseneswnw",
			"nesenwswswnwsene",
			"nesesenenwswswne",
			"neseseneswnwnwse",
			"nesesenwsenwnesw",
			"neswsenwswnenwse",
			"nwneseswseswnwne",
			"nwneseswswsenenw",
			"nwneswseseswnenw",
			"nwnwsesesesenwnw",
			"nwnwseswswswnene",
			"nwnwswseswsenwne",
			"nwnwswswsesenenw",
			"nwseswnesenwnesw",
			"nwswneseseneswnw",
			"nwswneswswnwsene",
			"nwswnwswsenesenw",
			"nwswswneswnenwse",
			"nwswswnwnesesenw",
			"nwswswnwsenenesw",
			"senenesenwswswne",
			"seneneseswnwnwse",
			"seneneswneswsenw",
			"senesenenwswnwse",
			"seneswnenesenwsw",
			"seneswnwnwswnese",
			"senwneswnwseswne",
			"sesenenenwnwswse",
			"sesenenwnenwsesw",
			"sesenwneneneswsw",
			"sesenwnwnwnwsese",
			"seswnenwnwneswse",
			"seswnwnenenwswse",
			"seswnwnenwnesesw",
			"swnenwseneswsenw",
			"swnwnwsenwseswne",
			"swnwnwswnesesenw",
			"swnwnwswsenenesw",
			"swnwsenenesenwsw",
			"swnwsenwnwswnese",
			"swnwswnwnesenesw",
			"swsenenwnenwswse",
			"swsenenwnwnesesw",
			"swsenwnenenwsesw",
			"swswneneneneswsw",
			"swswnenwnwnwsese",
			"swswnwnenwneswse",
			"swswnwnwnenesesw",
			"wnenenwneswswsen",
			"wnenenwnwseseswn",
			"wnenenwsenwswnes",
			"wnenwneneswseswn",
			"wnenwsenenwnesws",
			"wnenwseseswsenwn",
			"wnesenwseswnwsen",
			"wnwneneneseswswn",
			"wnwneneseneswnws",
			"wnwnesenenenwsws",
			"wnwneseseseswnwn",
			"wnwsenesesenwswn",
			"wnwseseneneswswn",
			"wnwsesenesenwnws",
			"wseneswnenwswnes",
			"wseseswneswnwsen",
			"wseseswsenwnwnes",
			"wseseswswnenenws",
			"wseswnenenwnesws",
			"wseswneseswsenwn",
			"wseswsesenwnenws",
			"wswneneseneswswn",
			"wswnenesesenwnws",
			"wswneseneneswnws",
			"wswsenenenenwsws",
			"wswseneseseswnwn",
			"wswsesenesenwswn",
			"wswsesesenenwnws" };

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int lastLen = reader.nextInt();
			Set<Intersection> blocked = new HashSet<>();

			int I = reader.nextInt();
			for ( int i = 0; i < I; ++i ) {
				blocked.add( new Intersection( reader.nextInt(), reader.nextInt() ) );
			}

			Intersection origin = new Intersection( 0, 0 );
			if ( blocked.contains( origin ) ) {
				buffer.append( "Found 0 golygon(s).\n\n" );
			} else if ( lastLen == 7 ) {
				findPaths( sevens, blocked );
			} else if ( lastLen == 8 ) {
				findPaths( eights, blocked );
			} else if ( lastLen == 15 ) {
				findPaths( fifteens, blocked );
			} else if ( lastLen == 16 ) {
				findPaths( sixteens, blocked );
			} else {
				buffer.append( "Found 0 golygon(s).\n\n" );
			}
		}

		System.out.print( buffer );
	}

	private void findPaths( String[] paths, Set<Intersection> blocked ) {
		Set<String> ans = new HashSet<String>();

		for ( String path : paths ) {
			if ( canTraverse( path, blocked ) ) {
				ans.add( path );
			}
		}

		output( ans );
	}

	private boolean canTraverse( String path, Set<Intersection> blocked ) {
		Intersection coord = ORIGIN;
		int unitsToMove = 1;

		for ( char d : path.toCharArray() ) {
			Dir dir = Dir.parse( d );

			Intersection next = null;
			for ( int i = 0; i < unitsToMove; ++i ) {
				next = new Intersection( coord.x + ( i + 1 ) * dir.dx, coord.y + ( i + 1 ) * dir.dy );

				if ( blocked.contains( next ) ) {
					return false;
				}
			}

			coord = next;
			++unitsToMove;
		}

		return true;
	}

	private void output( Set<String> paths ) {
		List<String> sorted = new ArrayList<>( paths );
		Collections.sort( sorted );
		for ( String path : sorted ) {
			buffer.append( path ).append( '\n' );
		}

		buffer.append( String.format( "Found %d golygon(s).\n\n", paths.size() ) );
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

		public static Dir parse( char c ) {
			switch ( c ) {
				case 'n' :
					return n;
				case 'w' :
					return w;
				case 's' :
					return s;
				case 'e' :
					return e;
			}

			return null;
		}

		private int dx;
		private int dy;

		private Dir( int dx, int dy ) {
			this.dx = dx;
			this.dy = dy;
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
