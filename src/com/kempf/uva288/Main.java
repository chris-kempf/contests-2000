package com.kempf.uva288;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		ShuntingYardParser parser = new ShuntingYardParser();
		String exp;

		while ( ( exp = reader.readln() ) != null ) {
			if ( "done".equals( exp ) ) {
				break;
			}
			Queue<Token> toks = parser.parse( exp );
			Stack<BigInteger> vals = new Stack<>();

			for ( Token tok : toks ) {
				if ( tok.isOp() ) {
					BigInteger right = vals.pop();
					BigInteger left = vals.pop();

					switch ( tok.op ) {
						case Plus :
							vals.push( right.add( left ) );
							break;
						case Minus :
							vals.push( left.subtract( right ) );
							break;
						case Mult :
							vals.push( right.multiply( left ) );
							break;
						case Div :
							vals.push( left.divide( right ) );
							break;
						case Pow :
							vals.push( left.pow( right.intValue() ) );
							break;
						default:

					}
				} else {
					vals.push( new BigInteger( tok.number ) );
				}
			}

			buffer.append( vals.pop() ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static class ShuntingYardParser {
		private Tokenizer tokenizer = new Tokenizer();

		public Queue<Token> parse( String exp ) {
			Stack<Op> ops = new Stack<Op>();
			Queue<Token> output = new LinkedList<>();
			List<Token> input = tokenizer.tokenize( exp );

			for ( Token tok : input ) {
				if ( tok.isOp() ) {
					Op cur = tok.op;

					while ( !ops.isEmpty() && ops.peek().precedence >= cur.precedence ) {
						output.add( new Token( ops.pop() ) );
					}

					ops.push( tok.op );
				} else {
					output.add( tok );
				}
			}

			while ( !ops.isEmpty() ) {
				output.add( new Token( ops.pop() ) );
			}

			return output;
		}

	}

	private static class Tokenizer {

		public List<Token> tokenize( String exp ) {
			List<Token> toks = new ArrayList<>();
			StringBuilder numBuf = new StringBuilder( 2048 );
			StringBuilder opBuf = new StringBuilder( 8 );

			for ( int i = 0, lim = exp.length(); i < lim; ++i ) {
				char next = exp.charAt( i );

				if ( next >= '0' && next <= '9' ) {
					if ( opBuf.length() > 0 ) {
						toks.add( new Token( Op.parse( opBuf.toString() ) ) );
						opBuf.setLength( 0 );
					}

					numBuf.append( next );
				} else {
					if ( numBuf.length() > 0 ) {
						toks.add( new Token( numBuf.toString() ) );
						numBuf.setLength( 0 );
					}

					opBuf.append( next );
				}
			}

			if ( numBuf.length() > 0 ) {
				toks.add( new Token( numBuf.toString() ) );
			}

			return toks;
		}
	}

	private static class Token {
		private String number;
		private Op op;

		public Token( String number ) {
			this.number = number;
		}

		public Token( Op op ) {
			this.op = op;
		}

		public boolean isOp() {
			return op != null;
		}

		@Override
		public String toString() {
			return "Token [number=" + number + ", op=" + op + "]";
		}

	}

	private static enum Op {
		Plus( "+", 0 ),
		Minus( "-", 0 ),
		Mult( "*", 1 ),
		Div( "/", 1 ),
		Pow( "**", 2 ),
		NoOp( "", -1 );

		public static Op parse( String op ) {
			switch ( op ) {
				case "+" :
					return Plus;
				case "-" :
					return Minus;
				case "*" :
					return Mult;
				case "/" :
					return Div;
				case "**" :
					return Pow;
				default:
					return NoOp;
			}
		}

		private String token;
		private int precedence;

		private Op( String token, int precedence ) {
			this.token = token;
			this.precedence = precedence;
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
