package com.kempf.uva13113;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;
//TODO - I am guessing I need to figure out how many places are after the decimal and math accordingly
class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			if ( t > 0 ) {
				buffer.append( '\n' );
			}

			int cands = reader.nextInt();
			int states = reader.nextInt();

			long[] votes = new long[ cands ];
			long totalVoters = 0;
			for ( int s = 0; s < states; ++s ) {
				long[] ps = loadPercs( reader, cands );
				long voters = reader.nextInt();

				for ( int c = 0; c < cands; ++c ) {
					votes[c] += ps[c] * voters / 1000;
				}

				totalVoters += voters;
			}

			Res[] rs = new Res[ cands ];
			for ( int i = 0; i < cands; ++i ) {
				rs[i] = new Res( i + 1, votes[i] );
			}
			Arrays.sort( rs );
//			long winningTotal = (long) Math.ceil( .501 * totalVoters );
			long intermediate = 501 * totalVoters;
			long winningTotal = intermediate / 1000;
			if ( intermediate % 1000 != 0 ) {
				++winningTotal;
			}

			if ( rs[0].votes >= winningTotal ) {
				buffer.append( rs[0].cid ).append( ' ' ).append( rs[0].votes ).append( '\n' );
			} else {
				buffer.append( rs[0].cid ).append( ' ' ).append( rs[0].votes ).append( '\n' );
				buffer.append( rs[1].cid ).append( ' ' ).append( rs[1].votes ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private long[] loadPercs( InputReader reader, int cs ) {
		long[] ps = new long[ cs ];

		for ( int i = 0; i < cs; ++i ) {
			ps[i] = (long) ( reader.nextDouble() * 10 );
		}

		return ps;
	}

	private static class Res implements Comparable<Res> {
		private int cid;
		private long votes;

		public Res( int cid, long votes ) {
			this.cid = cid;
			this.votes = votes;
		}

		@Override
		public int compareTo( Res o ) {
			if ( votes > o.votes ) {
				return -1;
			}

			if ( votes > o.votes ) {
				return 1;
			}

			return cid - o.cid;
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
