package com.kempf.uva10288;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		Fraction[] hs = harmonics();
		String[] hyps = buildStrings( "-" );
		String[] spaces = buildStrings( " " );

		int n;
		while ( ( n = reader.nextInt() ) != -1 ) {
			Fraction ans = new Fraction( n, 1 ).mult( hs[n] );
			long num = ans.num / ans.denom;
			Fraction rem = ans.sub( new Fraction( num, 1 ) );

			if ( rem.num == 0 ) {
				buffer.append( num ).append( '\n' );
			} else {
				String nstr = String.valueOf( num );
				int len = Math.max( String.valueOf( rem.num ).length(), String.valueOf( rem.denom ).length() );
				int just = len + nstr.length() + 1;

				buffer.append( spaces[nstr.length() + 1] );
				buffer.append( rem.num ).append( '\n' );
				buffer.append( num ).append( ' ' ).append( hyps[just - nstr.length() - 1] ).append( '\n' );
				buffer.append( spaces[nstr.length() + 1] );
				buffer.append( rem.denom ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private String[] buildStrings( String c ) {
		String[] hyps = new String[ 20 ];
		hyps[1] = c;

		for ( int i = 2; i < hyps.length; ++i ) {
			hyps[i] = hyps[i - 1] + c;
		}

		return hyps;
	}

	private Fraction[] harmonics() {
		Fraction[] hs = new Fraction[ 34 ];
		hs[1] = new Fraction( 1, 1 );

		for ( int n = 2; n < hs.length; ++n ) {
			Fraction nf = new Fraction( 1, n );
			hs[n] = nf.add( hs[n - 1] );
		}

		return hs;
	}

	private static class Fraction {
		private long num;
		private long denom;

		public Fraction( long num, long denom ) {
			this.num = num;
			this.denom = denom;

			lowestTerms();
		}

		public Fraction sub( Fraction other ) {
			return new Fraction( num * other.denom - denom * other.num, denom * other.denom );
		}

		public Fraction div( Fraction other ) {
			return new Fraction( num * other.denom, denom * other.num );
		}

		public Fraction mult( Fraction other ) {
			return new Fraction( num * other.num, denom * other.denom );
		}

		public Fraction add( Fraction other ) {
			return new Fraction( num * other.denom + denom * other.num, denom * other.denom );
		}

		private void lowestTerms() {
			long gcd = gcd( Math.abs( num ), Math.abs( denom ) );

			num /= gcd;
			denom /= gcd;
		}

		private long gcd( long a, long b ) {
			while ( b != 0 ) {
				long t = b;
				b = a % b;
				a = t;
			}

			return a;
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
