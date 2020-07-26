package com.kempf.uva12096;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {
	private static Set<Integer> empty = new HashSet<>();

	private Set<Integer> aux = new HashSet<>();
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Map<Set<Integer>, Integer> setToId = new HashMap<>();
	private List<Set<Integer>> setIndices = new ArrayList<>();
	private Stack<Integer> stack = new Stack<>();

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			setToId.clear();
			setIndices.clear();
			stack.clear();
			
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

				buffer.append( setIndices.get( stack.peek() ).size() ).append( '\n' );
			}

			buffer.append( "***\n" );
		}

		System.out.print( buffer );
	}

	private int getSetId( Set<Integer> x ) {
		if ( setToId.containsKey( x ) ) {
			return setToId.get( x );
		} else {
			Set<Integer> copy = new HashSet<>( x );
			setIndices.add( copy );
			setToId.put( copy, setIndices.size() - 1 );
			return setIndices.size() - 1;
		}
	}

	private void add() {
		Set<Integer> s1 = setIndices.get( stack.pop() );
		Set<Integer> s2 = setIndices.get( stack.pop() );

		aux.clear();
		aux.addAll( s2 );
		aux.add( getSetId( s1 ) );

		stack.push( getSetId( aux ) );
	}

	private void intersect() {
		Set<Integer> s1 = setIndices.get( stack.pop() );
		Set<Integer> s2 = setIndices.get( stack.pop() );

		aux.clear();
		aux.addAll( s1 );
		aux.retainAll( s2 );

		stack.push( getSetId( aux ) );
	}

	private void union() {
		Set<Integer> s1 = setIndices.get( stack.pop() );
		Set<Integer> s2 = setIndices.get( stack.pop() );

		aux.clear();
		aux.addAll( s1 );
		aux.addAll( s2 );

		stack.push( getSetId( aux ) );
	}

	private void dup() {
		stack.push( stack.peek() );
	}

	private void push() {
		stack.push( getSetId( empty ) );
	}

	private static enum Op {
		PUSH, DUP, UNION, INTERSECT, ADD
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
