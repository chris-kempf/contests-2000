package com.kempf.uva622;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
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
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			Queue<Token> toks = parser.parse( reader.readln() );

			if ( toks.isEmpty() ) {
				buffer.append( "ERROR\n" );
			} else {
				boolean invalid = false;
				Stack<Long> eval = new Stack<>();

				for ( Token tok : toks ) {
					if ( tok.isOp() ) {
						if ( eval.size() < 2 ) {
							invalid = true;
							break;
						}

						switch ( tok.op ) {
							case Plus :
								eval.push( eval.pop() + eval.pop() );
								break;
							case Mult :
								eval.push( eval.pop() * eval.pop() );
								break;
						}
					} else {
						eval.push( Long.parseLong( tok.number ) );
					}
				}

				if ( invalid || eval.size() > 1 ) {
					buffer.append( "ERROR\n" );
				} else {
					buffer.append( eval.pop() ).append( '\n' );
				}
			}
		}

		System.out.print( buffer );
	}

	private static class ShuntingYardParser {
		private static final Queue<Token> EMPTY = new LinkedList<>();

		private Tokenizer tokenizer = new Tokenizer();

		public Queue<Token> parse( String exp ) {
			Stack<Op> ops = new Stack<Op>();
			Queue<Token> output = new LinkedList<>();
			List<Token> input = tokenizer.tokenize( exp );

			for ( Token tok : input ) {
				if ( tok.isOp() ) {
					if ( tok.op == Op.LeftParen ) {
						ops.push( tok.op );
					} else if ( tok.op == Op.RightParen ) {
						while ( !ops.isEmpty() && ops.peek() != Op.LeftParen ) {
							output.add( new Token( ops.pop() ) );
						}

						if ( !ops.isEmpty() ) {
							ops.pop();
						} else {
							return EMPTY;
						}
					} else {
						Op cur = tok.op;

						while ( !ops.isEmpty() && ops.peek().precedence >= cur.precedence && ops.peek() != Op.LeftParen ) {
							output.add( new Token( ops.pop() ) );
						}

						ops.push( tok.op );
					}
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
		private static final List<Token> EMPTY = new ArrayList<>();

		public List<Token> tokenize( String exp ) {
			List<Token> toks = new ArrayList<>();
			StringBuilder numBuf = new StringBuilder( 2048 );
			StringBuilder opBuf = new StringBuilder( 8 );

			for ( int i = 0, lim = exp.length(); i < lim; ++i ) {
				char next = exp.charAt( i );

				if ( next >= '0' && next <= '9' ) {
					if ( opBuf.length() > 0 ) {
						List<Op> ops = Op.parseAll( opBuf.toString() );

						if ( ops.isEmpty() ) {
							return EMPTY;
						}

						for ( Op op : ops ) {
							toks.add( new Token( op ) );
						}

						opBuf.setLength( 0 );
					}

					numBuf.append( next );
				} else {
					if ( numBuf.length() > 0 ) {
						String num = numBuf.toString();

						if ( num.matches( "^[0-9]*" ) ) {
							toks.add( new Token( numBuf.toString() ) );
							numBuf.setLength( 0 );
						} else {
							return EMPTY;
						}
					}

					opBuf.append( next );
				}
			}

			if ( opBuf.length() > 0 ) {
				List<Op> ops = Op.parseAll( opBuf.toString() );
				for ( Op op : ops ) {
					toks.add( new Token( op ) );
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

	protected static enum Op {
		Plus( "+", 0 ),
		Mult( "*", 1 ),
		LeftParen( "(", 3 ),
		RightParen( ")", 3 );

		public static List<Op> parseAll( String opStr ) {
			List<Op> ops = new ArrayList<>();

			while ( opStr.length() > 0 ) {
				boolean matchedOne = false;

				for ( Op op : Op.values() ) {
					if ( opStr.startsWith( op.token ) ) {
						ops.add( op );
						matchedOne = true;
						opStr = opStr.substring( op.token.length() );
						break;
					}
				}

				if ( !matchedOne ) {
					return EMPTY;
				}
			}

			return ops;
		}

		public static Op parse( String op ) {
			switch ( op ) {
				case "+" :
					return Plus;
				case "*" :
					return Mult;
				case "(" :
					return LeftParen;
				case ")" :
					return RightParen;
				default:
					return null;
			}
		}

		private String token;
		private int precedence;

		private Op( String token, int precedence ) {
			this.token = token;
			this.precedence = precedence;
		}

		private static List<Op> EMPTY = new ArrayList<>();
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
