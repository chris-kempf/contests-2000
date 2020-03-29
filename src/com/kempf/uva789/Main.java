package com.kempf.uva789;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String targ = reader.readln().trim();

		String cur = null;
		Map<String, Match> words = new HashMap<>();
		int line = 1;
		
		while ( ( cur = reader.readln() ) != null ) {
			if ( "-1".equals( cur ) ) {
				break;
			}

			String[] cs = cur.split( "\\s+" );
			for ( String c : cs ) {
				c = c.replaceAll( "\\W", "" );

				if ( c.startsWith( targ ) ) {
					Match m = words.getOrDefault( c, new Match( c ) );
					m.occs.add( line );
					words.put( c, m );
				}
			}
			++line;
		}

		List<String> ms = new ArrayList<>( words.keySet() );
		Collections.sort( ms );

		for ( String w : ms ) {
			buffer.append( w );

			for ( int i : words.get( w ).os() ) {
				buffer.append( ' ' ).append( i );
			}
			buffer.append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class Match {
		private String word;
		private Set<Integer> occs = new HashSet<>();

		public Match( String word ) {
			super();
			this.word = word;
		}

		public List<Integer> os() {
			List<Integer> is = new ArrayList<>( occs );
			Collections.sort( is );
			return is;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + ( ( word == null ) ? 0 : word.hashCode() );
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
			Match other = (Match) obj;
			if ( word == null ) {
				if ( other.word != null )
					return false;
			} else if ( !word.equals( other.word ) )
				return false;
			return true;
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
