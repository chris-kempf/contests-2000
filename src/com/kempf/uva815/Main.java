package com.kempf.uva815;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static final Elevation MAX = new Elevation( 1_000_000_000 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int region = 1;

		while ( true ) {
			int R = reader.nextInt();
			int C = reader.nextInt();

			if ( R == 0 && C == 0 ) {
				break;
			}

			Map<Integer, Elevation> elevation = new HashMap<>();
			for ( int r = 0; r < R; ++r ) {
				for ( int c = 0; c < C; ++c ) {
					int el = reader.nextInt();
					Elevation cur = elevation.getOrDefault( el, new Elevation( el ) );

					++cur.count;
					elevation.put( el, cur );
				}
			}

			elevation.put( 1_000_000_000, MAX );
			flood( region++, elevation, reader.nextDouble(), R * C );
		}

		System.out.print( buffer );
	}

	private void flood( int region, Map<Integer, Elevation> elevation, double m3, int tracts ) {
		List<Elevation> els = new ArrayList<>( elevation.values() );
		Collections.sort( els );
		double regionsFlooded = 0;
		double level = els.get( 0 ).el;
		int idx = 0;

		if ( Math.abs( m3 ) < 1e-7 ) {
			printAnswer( region, level, 0.0 );
			return;
		}

		do {
			Elevation cur = els.get( idx++ );
			regionsFlooded += cur.count;
			Elevation next = els.get( idx );

			double distToNext = next.el - cur.el;
			double floodToNext = distToNext * 100 * regionsFlooded;
			if ( m3 < floodToNext || Math.abs( m3 - floodToNext ) < 1e-7 ) {
				level += ( m3 / ( 100 * regionsFlooded ) );
				m3 = 0;
			} else {
				level = next.el;
				m3 -= ( 100 * regionsFlooded * distToNext );
			}
		} while ( m3 > 0 );

		printAnswer( region, level, regionsFlooded / tracts * 100.0 );
	}

	private void printAnswer( int region, double waterLevel, double percentFlooded ) {
		waterLevel = Math.round( waterLevel * 100.0 ) / 100.0;
		percentFlooded = Math.round( percentFlooded * 100.0 ) / 100.0;
		
		buffer.append( String.format( "Region %d\n", region ) );
		buffer.append( String.format( "Water level is %.2f meters.\n", waterLevel ) );
		buffer.append( String.format( "%.2f percent of the region is under water.\n\n", percentFlooded ) );
	}

	private static class Elevation implements Comparable<Elevation> {
		private int el;
		private int count;

		public Elevation( int el ) {
			this.el = el;
		}

		@Override
		public int compareTo( Elevation other ) {
			return el - other.el;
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
