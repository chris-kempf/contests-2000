package com.kempf.uva12096;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class MainOrig {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Stack<Set<Integer>> stack;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			stack = new Stack<>();
			int ops = reader.nextInt();

			for ( int i = 0; i < ops; ++i ) {
				Op op = Op.valueOf( reader.next() );

				switch ( op ) {
					case PUSH :
						push();
						break;
					case DUP :
						dup();
						break;
					case UNION :
						union();
						break;
					case INTERSECT :
						intersect();
						break;
					case ADD :
						add();
						break;
				}

				buffer.append( stack.peek().size() ).append( '\n' );
			}

			buffer.append( "***\n" );
		}

		System.out.print( buffer );
	}

	private void add() {
		Set<Integer> s2 = stack.pop();
		Set<Integer> s1 = stack.pop();

		if ( s1.isEmpty() ) {
			s2.add( 0 );
		} else {
			for ( int s : s1 ) {
				s2.add( s + 1 );
			}
		}

		stack.push( s2 );
	}

	private void intersect() {
		Set<Integer> s = stack.pop();
		s.retainAll( stack.pop() );
		stack.push( s );
	}

	private void union() {
		Set<Integer> s = stack.pop();
		s.addAll( stack.pop() );
		stack.push( s );
	}

	private void dup() {
		Set<Integer> s = stack.peek();
		Set<Integer> copy = new HashSet<>( s );
		stack.push( copy );
	}

	private void push() {
		stack.push( new HashSet<>() );
	}

	private static enum Op {
		PUSH, DUP, UNION, INTERSECT, ADD
	}

	public static void main( String args[] ) throws IOException {
		new MainOrig().solve();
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
