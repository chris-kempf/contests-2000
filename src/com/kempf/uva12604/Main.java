package com.kempf.uva12604;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			char[] alpha = reader.readln().trim().toCharArray();
			int A = alpha.length;
			int[] charToIdx = new int[ 128 ];
			for ( int i = 0; i < A; ++i ) {
				charToIdx[alpha[i]] = i;
			}

			String word = reader.readln();
			int W = word.length();
			String cipher = reader.readln();

			char[] buf = new char[ W ];

			List<Integer> shifts = new ArrayList<>();

			for ( int i = 0; i < A; ++i ) {
				for ( int j = 0; j < W; ++j ) {
					buf[j] = alpha[( charToIdx[word.charAt( j )] + i ) % A];
				}

				String pattern = new String( buf );
				if ( getOccurrances( pattern, cipher ) == 1 ) {
					shifts.add( i );
				}
			}

			if ( shifts.isEmpty() ) {
				buffer.append( "no solution\n" );
			} else if ( shifts.size() == 1 ) {
				buffer.append( String.format( "unique: %d", shifts.get( 0 ) ) ).append( '\n' );
			} else {
				buffer.append( "ambiguous:" );
				appendList( shifts );
				buffer.append( '\n' );
			}

		}
		System.out.print( buffer );
	}

	private int getOccurrances( String pat, String txt ) {
		int occs = 0;
		int M = pat.length();
		int N = txt.length();

		// create lps[] that will hold the longest 
		// prefix suffix values for pattern 
		int lps[] = new int[ M ];
		int j = 0; // index for pat[] 

		// Preprocess the pattern (calculate lps[] 
		// array) 
		computeLPSArray( pat, M, lps );

		int i = 0; // index for txt[] 
		while ( i < N && occs < 2 ) {
			if ( pat.charAt( j ) == txt.charAt( i ) ) {
				j++;
				i++;
			}
			if ( j == M ) {
				++occs;
				j = lps[j - 1];
			}

			// mismatch after j matches 
			else if ( i < N && pat.charAt( j ) != txt.charAt( i ) ) {
				// Do not match lps[0..lps[j-1]] characters, 
				// they will match anyway 
				if ( j != 0 )
					j = lps[j - 1];
				else
					i = i + 1;
			}
		}

		return occs;
	}

	private void computeLPSArray( String pat, int M, int lps[] ) {
		// length of the previous longest prefix suffix 
		int len = 0;
		int i = 1;
		lps[0] = 0; // lps[0] is always 0 

		// the loop calculates lps[i] for i = 1 to M-1 
		while ( i < M ) {
			if ( pat.charAt( i ) == pat.charAt( len ) ) {
				len++;
				lps[i] = len;
				i++;
			} else // (pat[i] != pat[len]) 
			{
				// This is tricky. Consider the example. 
				// AAACAAAA and i = 7. The idea is similar 
				// to search step. 
				if ( len != 0 ) {
					len = lps[len - 1];

					// Also, note that we do not increment 
					// i here 
				} else // if (len == 0) 
				{
					lps[i] = len;
					i++;
				}
			}
		}
	}

	private void appendList( List<Integer> shifts ) {
		for ( int i : shifts ) {
			buffer.append( ' ' ).append( i );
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
