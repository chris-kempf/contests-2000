package com.kempf.uva700;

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
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int serial = 1;

		while ( ( N = reader.nextInt() ) != 0 ) {
			buffer.append( "Case #" ).append( serial++ ).append( ":\n" );
			List<Clock> cs = new ArrayList<>();
			Set<Integer> pos = new HashSet<>();

			for ( int n = 0; n < N; ++n ) {
				cs.add( new Clock( reader.nextInt(), reader.nextInt(), reader.nextInt() ) );
				pos.addAll( cs.get( n ).getRepresentable() );
			}

			List<Integer> allPos = new ArrayList<>( pos );
			Collections.sort( allPos );

			int actualYear = -1;
			for ( int year : allPos ) {
				boolean canRep = true;

				for ( Clock c : cs ) {
					if ( !c.isRepresentable( year ) ) {
						canRep = false;
						break;
					}
				}

				if ( canRep ) {
					actualYear = year;
					break;
				}
			}

			if ( actualYear == -1 ) {
				buffer.append( "Unknown bugs detected.\n\n" );
			} else {
				buffer.append( "The actual year is " ).append( actualYear ).append( ".\n\n" );
			}
		}

		System.out.print( buffer );
	}

	private static class Clock {
		private int earliest;
		private Set<Integer> representable = new HashSet<>();

		public Clock( int earliest, int clockStart, int clockEnd ) {
			this.earliest = earliest;

			int span = clockEnd - clockStart;
			for ( int i = earliest; i < 10_000; i += span ) {
				representable.add( i );
			}
		}

		public Set<Integer> getRepresentable() {
			return representable;
		}

		public boolean isRepresentable( int year ) {
			return representable.contains( year );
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
