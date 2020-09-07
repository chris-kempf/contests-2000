package com.kempf.uva13151;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			String num = reader.next();
			int lines = reader.nextInt();

			if ( "0".equals( num ) && lines == 0 ) {
				break;
			}

			int ivalue = parseInt( num );
			int correct = 0;
			for ( int i = 0; i < lines; ++i ) {
				String opStr = reader.next();
				int output = parseInt( reader.next() );

				OpPrecedence precedence = OpPrecedence.parse( opStr );
				Op op = Op.parse( opStr );

				if ( precedence == OpPrecedence.Pre ) {
					ivalue = op.eval( ivalue );
				}

				boolean right = false;
				if ( ivalue == output ) {
					right = true;
				}

				if ( precedence != OpPrecedence.Pre ) {
					ivalue = op.eval( ivalue );
				}

				if ( right ) {
					++correct;
				} else {
					ivalue = output;
					if ( precedence == OpPrecedence.Post ) {
						ivalue = op.eval( ivalue );
					}
				}
			}

			buffer.append( correct ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static enum Op {
		Inc {
			@Override
			public int eval( int operand ) {
				return operand + 1;
			}
		},
		Dec {
			@Override
			public int eval( int operand ) {
				return operand - 1;
			}
		},
		NoOp {
			@Override
			public int eval( int operand ) {
				return operand;
			}
		};

		public static Op parse( String str ) {
			if ( str.startsWith( "++" ) || str.endsWith( "++" ) ) {
				return Inc;
			} else if ( str.endsWith( "--" ) || str.startsWith( "--" ) ) {
				return Dec;
			} else {
				return NoOp;
			}
		}

		public abstract int eval( int operand );
	}

	private static enum OpPrecedence {
		Pre, Post, NoOp;

		public static OpPrecedence parse( String str ) {
			if ( str.startsWith( "++" ) || str.startsWith( "--" ) ) {
				return Pre;
			} else if ( str.endsWith( "--" ) || str.endsWith( "++" ) ) {
				return Post;
			} else {
				return NoOp;
			}
		}
	}

	private int parseInt( String num ) {
		if ( num.startsWith( "0x" ) ) {
			return Integer.parseInt( num.substring( 2 ), 16 );
		} else if ( num.startsWith( "0" ) ) {
			return Integer.parseInt( num, 8 );
		} else {
			return Integer.parseInt( num );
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
