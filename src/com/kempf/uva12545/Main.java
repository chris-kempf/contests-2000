package com.kempf.uva12545;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			buffer.append( "Case " ).append( t + 1 ).append( ": " );
			String change = reader.next();
			String target = reader.next();

			StringCons ch = new StringCons( change );
			StringCons tar = new StringCons( target );

			if ( change.length() != target.length() || ch.ones > tar.ones ) {
				buffer.append( -1 ).append( '\n' );
				continue;
			}

			int changes = ch.qs;
			replaceQsWithProperMatch( ch, tar, Con.Zero );
			replaceUntilMatch( ch, tar, Con.Zero );
			replaceQsWithProperMatch( ch, tar, Con.One );
			replaceUntilMatch( ch, tar, Con.One );

			changes += changeOnesToZerpsWhileMismatched( ch, tar );

			if ( ch.ones != tar.ones || ch.zeros != tar.zeros ) {
				buffer.append( "-1\n" );
			} else {
				changes += ch.totalMismatchs( tar ) / 2;
				buffer.append( changes ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int changeOnesToZerpsWhileMismatched( StringCons ch, StringCons tar ) {
		int changes = 0;
		int nextMismatch = 0;
		while ( nextMismatch < ch.cons.length ) {
			nextMismatch = ch.mismatch( tar, nextMismatch );

			if ( ch.ones < tar.ones && ch.cons[nextMismatch] == Con.Zero ) {
				++ch.ones;
				--ch.zeros;
				ch.cons[nextMismatch] = Con.One;
				++changes;
			}

			++nextMismatch;
		}

		return changes;
	}

	private void replaceUntilMatch( StringCons ch, StringCons tar, Con replacement ) {
		int chIdx = 0;

		while ( ch.getCount( replacement ) < tar.getCount( replacement ) && chIdx < ch.cons.length ) {
			chIdx = ch.matchTarget( Con.Ques, chIdx );

			if ( chIdx < ch.cons.length ) {
				if ( replacement == Con.One ) {
					++ch.ones;
				} else {
					++ch.zeros;
				}

				--ch.qs;
				ch.cons[chIdx] = replacement;
			}
		}
	}

	private void replaceQsWithProperMatch( StringCons ch, StringCons tar, Con replacement ) {
		int L = ch.cons.length;
		int chIdx = 0;

		while ( ch.qs > 0 && ch.getCount( replacement ) < tar.getCount( replacement ) && chIdx < L ) {
			chIdx = ch.matchTarget( Con.Ques, chIdx );

			if ( chIdx < L ) {
				if ( replacement == Con.Zero && tar.cons[chIdx] == Con.Zero ) {
					--ch.qs;
					++ch.zeros;
					ch.cons[chIdx] = Con.Zero;
				} else if ( replacement == Con.One && tar.cons[chIdx] == Con.One ) {
					--ch.qs;
					++ch.ones;
					ch.cons[chIdx] = Con.One;
				}

				++chIdx;
			}
		}

	}

	private static class StringCons {
		private int zeros;
		private int ones;
		private int qs;
		private Con[] cons;

		public StringCons( String s ) {
			init( s );
		}

		public int getCount( Con type ) {
			if ( type == Con.Zero ) {
				return zeros;
			} else if ( type == Con.One ) {
				return ones;
			} else {
				return qs;
			}
		}

		public int totalMismatchs( StringCons other ) {
			int ms = 0;

			for ( int i = 0; i < cons.length; ++i ) {
				if ( cons[i] != other.cons[i] ) {
					++ms;
				}
			}

			return ms;
		}

		public int mismatch( StringCons other, int idx ) {
			for ( int i = idx; i < cons.length; ++i ) {
				if ( cons[i] != other.cons[i] ) {
					return i;
				}
			}

			return cons.length;
		}

		public int matchTarget( Con targ, int idx ) {
			while ( idx < cons.length ) {
				if ( cons[idx] == targ ) {
					return idx;
				}

				++idx;
			}

			return idx;
		}

		private void init( String s ) {
			cons = new Con[ s.length() ];
			for ( int i = 0, lim = s.length(); i < lim; ++i ) {
				switch ( s.charAt( i ) ) {
					case '0' :
						cons[i] = Con.Zero;
						++zeros;
						break;
					case '1' :
						cons[i] = Con.One;
						++ones;
						break;
					case '?' :
						cons[i] = Con.Ques;
						++qs;
						break;
				}
			}
		}
	}

	private static enum Con {
		Zero, One, Ques;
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
