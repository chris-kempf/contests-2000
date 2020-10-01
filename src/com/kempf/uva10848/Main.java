package com.kempf.uva10848;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	private String first;
	private int[] fcts = new int[ 128 ];
	private String num;
	private String sec;
	private int[] scts = new int[ 128 ];
	private int inum;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		String line = null;
		while ( ( line = reader.readln() ) != null ) {
			if ( "2293".equals( line ) ) {
				break;
			}

			getInput( line );

			boolean[] rules = new boolean[ 7 ];
			rules[0] = p1();
			boolean accepted = rules[0];

			if ( rules[0] ) {
				accepted &= rules[1] = p2();
				accepted &= rules[2] = p3();
				accepted &= rules[3] = p4();
				accepted &= rules[4] = p5();
				accepted &= rules[5] = p6();
				accepted &= rules[6] = p7();
			}

			for ( boolean b : rules ) {
				buffer.append( b ? 'T' : 'F' );
			}
			buffer.append( " The solution is " ).append( accepted ? "accepted" : "not accepted" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void getInput( String line ) {
		String[] cs = line.split( " " );

		if ( cs.length == 0 || cs.length > 3 ) {
			first = "";
			num = "b";
			sec = "";
		} else if ( cs.length == 1 ) {
			first = cs[0];
			num = "b";
			sec = "";
		} else if ( cs.length == 2 ) {
			if ( line.endsWith( " " ) ) {
				first = cs[0];
				num = cs[1];
			} else {
				first = cs[0];
				num = "b";
			}
			sec = "";
		} else {
			if ( line.endsWith( " " ) ) {
				first = cs[0];
				num = "b";
				sec = "";
			} else {
				first = cs[0];
				num = cs[1];
				sec = cs[2];
			}
		}
	}

	private boolean p7() {
		return inum < first.length();
	}

	private boolean p6() {
		return first.length() + inum == sec.length();
	}

	private boolean p5() {
		return lcs( first.toCharArray(), sec.toCharArray(), first.length(), sec.length() ) == first.length();
	}

	private int lcs( char[] X, char[] Y, int m, int n ) {
		int L[][] = new int[ m + 1 ][ n + 1 ];

		for ( int i = 0; i <= m; i++ ) {
			for ( int j = 0; j <= n; j++ ) {
				if ( i == 0 || j == 0 )
					L[i][j] = 0;
				else if ( X[i - 1] == Y[j - 1] )
					L[i][j] = L[i - 1][j - 1] + 1;
				else
					L[i][j] = Math.max( L[i - 1][j], L[i][j - 1] );
			}
		}

		return L[m][n];
	}

	private boolean p4() {
		for ( char i = 'a'; i <= 'z'; ++i ) {
			if ( fcts[i] > 0 && scts[i] < fcts[i] ) {
				return false;
			}
		}

		return true;
	}

	private boolean p3() {
		for ( char i = 'a'; i <= 'z'; ++i ) {
			if ( fcts[i] != 0 && scts[i] == 0 ) {
				return false;
			}
		}

		return true;
	}

	private boolean p2() {
		int end = sec.length() - 1;

		for ( int i = 0; end > i; ++i ) {
			if ( sec.charAt( i ) != sec.charAt( end-- ) ) {
				return false;
			}
		}

		return true;
	}

	private boolean p1() {
		return isValidString( first, 1000, fcts ) && intInRange() && isValidString( sec, 2000, scts );
	}

	private boolean intInRange() {
		try {
			inum = Integer.parseInt( num );
			return inum >= 0 && inum <= 1000;
		} catch ( Throwable t ) {
			return false;
		}
	}

	private boolean isValidString( String s, int max, int[] cts ) {
		Arrays.fill( cts, 0 );
		if ( s.length() > max ) {
			return false;
		}

		for ( char c : s.toCharArray() ) {
			++cts[c];

			if ( c < 'a' || c > 'z' ) {
				return false;
			}
		}

		return true;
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
