package com.kempf.uva625;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		reader.readln();

		for ( int t = 0; t < T; ++t ) {
			if ( t > 0 ) {
				buffer.append( '\n' );
			}

			Compressor c = new Compressor();

			while ( c.compress( reader.readln(), buffer ) )
				;

			reader.readln();
		}

		System.out.print( buffer );
	}

	private static class Compressor {
		private static final String END = "end.";
		private static Map<String, String> keywords = new HashMap<>();
		private static Set<Character> progChars = new HashSet<>();

		private Map<String, String> variables = new HashMap<>();
		private StringBuilder buffer = new StringBuilder( 256 );
		private int varCounter = 16;

		public Compressor() {
			init();
		}

		public boolean compress( String line, StringBuilder output ) {
			buffer.setLength( 0 );

			for ( int i = 0, lim = line.length(); i < lim; ++i ) {
				char next = line.charAt( i );

				if ( Character.isWhitespace( next ) ) {
					if ( buffer.length() > 0 ) {
						output.append( getReplacement( buffer.toString() ) );
						buffer.setLength( 0 );
					}

					output.append( next );
				} else if ( !isAlphanumeric( next ) ) {
					if ( buffer.length() > 0 ) {
						output.append( getReplacement( buffer.toString() ) );
						buffer.setLength( 0 );
					}

					output.append( next );
				} else {
					buffer.append( next );
				}
			}

			if ( buffer.length() > 0 ) {
				output.append( getReplacement( buffer.toString() ) );
				buffer.setLength( 0 );
			}

			output.append( '\n' );
			if ( line.contains( END ) ) {
				return false;
			}

			return true;
		}

		private boolean isAlphanumeric( char c ) {
			return ( c >= 'A' && c <= 'Z' ) || ( c >= 'a' && c <= 'z' ) || ( c >= '0' && c <= '9' );
		}

		private String getReplacement( String token ) {
			if ( token.equals( END ) ) {
				return "&1.";
			} else if ( keywords.containsKey( token ) ) {
				return keywords.get( token );
			} else if ( token.length() < 3 ) {
				return token;
			} else if ( variables.containsKey( token ) ) {
				return variables.get( token );
			} else {
				variables.put( token, "&" + String.valueOf( varCounter ) );
				++varCounter;
			}

			return token;
		}

		private void init() {
			keywords.put( "var", "&0" );
			keywords.put( "end", "&1" );
			keywords.put( "for", "&2" );
			keywords.put( "then", "&3" );

			keywords.put( "else", "&4" );
			keywords.put( "case", "&5" );
			keywords.put( "goto", "&6" );
			keywords.put( "const", "&7" );

			keywords.put( "label", "&8" );
			keywords.put( "while", "&9" );
			keywords.put( "begin", "&10" );
			keywords.put( "until", "&11" );

			keywords.put( "repeat", "&12" );
			keywords.put( "downto", "&13" );
			keywords.put( "function", "&14" );
			keywords.put( "procedure", "&15" );

			progChars.add( ';' );
			progChars.add( ':' );
			progChars.add( '=' );
			progChars.add( '\'' );
			progChars.add( '/' );
			progChars.add( '(' );
			progChars.add( ')' );
			progChars.add( '-' );
			progChars.add( '+' );
			progChars.add( '*' );
			progChars.add( '[' );
			progChars.add( ']' );
			progChars.add( '{' );
			progChars.add( '}' );
			progChars.add( '<' );
			progChars.add( '>' );
			progChars.add( '\"' );
			progChars.add( ',' );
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
