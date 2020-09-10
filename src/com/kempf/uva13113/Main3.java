package com.kempf.uva13113;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main3 {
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
				VoteTallyHelper[] helpers = tallys( reader, cands );
				long voters = reader.nextInt();

				for ( int c = 0; c < cands; ++c ) {
					votes[c] += helpers[c].getVotes( voters );
				}

				totalVoters += voters;
			}

			Res[] rs = new Res[ cands ];
			for ( int i = 0; i < cands; ++i ) {
				rs[i] = new Res( i + 1, votes[i] );
			}
			Arrays.sort( rs );

			double winningTotal = 0.501 * totalVoters;

			if ( rs[0].votes >= winningTotal ) {
				buffer.append( rs[0].cid ).append( ' ' ).append( rs[0].votes ).append( '\n' );
			} else {
				buffer.append( rs[0].cid ).append( ' ' ).append( rs[0].votes ).append( '\n' );
				buffer.append( rs[1].cid ).append( ' ' ).append( rs[1].votes ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private VoteTallyHelper[] tallys( InputReader reader, int cs ) {
		VoteTallyHelper[] ts = new VoteTallyHelper[ cs ];

		for ( int i = 0; i < cs; ++i ) {
			ts[i] = new VoteTallyHelper( reader.next() );
		}

		return ts;
	}

	private static class VoteTallyHelper {
		private static final long[] mults = new long[] { 1, 10, 100, 1_000, 10_000, 100_000, 1_000_000, 10_000_000, 100_000_000, 1_000_000_000 };
		private long num;
		private double denom = 100;

		public VoteTallyHelper( String raw ) {
			String[] chunks = raw.split( "\\." );
			num = Long.parseLong( chunks[0] );

			if ( chunks.length > 1 ) {
				if ( chunks[1].length() > 9 ) {
					chunks[1] = chunks[1].substring( 0, 9 );
				}

				num *= mults[chunks[1].length()];
				num += Long.parseLong( chunks[1] );
				denom *= mults[chunks[1].length()];
			}
		}

		public long getVotes( long totalVotes ) {
			return (long) Math.round( num * totalVotes / denom );
		}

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
		new Main3().solve();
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
