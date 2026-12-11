import java.util.*;

public class Lex {
	final String LOWERCASE = "qwertyuiopasdfghjklzxcvbnm";
	final String UPPERCASE = "QWERTYUIOPASDFGHJKLZXCVBNM";
	final String NUMBERS = "1234567890";
	final String WHITESPACE = " 	\n\r";
	final String SYNTAX_SYMBOLS = "=*/+-[]();,.";
	String stream;



	public static int TEMP_ARRAY_MAX;


	/*Constructor spec
	The constructor function takes the entire
	plain text of an input source file*/
	Lex(String input)
	{
		stream = input;
		String[] stream_lines = stream.split("\r\n"); // DISCLAIMER!! The split function mentions regex in it input. It is a built-in for the string class and I have only split along newlines.
		for (int i=0; i<stream_lines.length; i++){
			stream_lines[i] = stream_lines[i] + "\r\n";
		}

		parserOutput results = this.lexParse(stream_lines);


	}


	
	/*getTokens spec 
	the getTokens() function should return an ordered array of the lexical tokens
	that were found in that input text, where each token has the appropriate
	character indices and the appropriate token type as found in the LexToken
	class. Character and line indices should start from one, and character
	indices should be reset to one for each new line*/
	LexToken[] getTokens()
	{
		return null;
	}
	
	/*getErrors spec
	The getErrors() function should return an array of errors that were detected, with suitable character
	indices and error types as found in the LexError class. The character index of a lexical error should
	point to the beginning of the entity which contains the error: for a string with a bad escape character,
	for example, this should be the start of the string. */
	LexError[] getErrors()
	{
		return null;
	}

	public parserOutput lexParse(String[] work_stream){
		final Integer DEFAULT = 0;
		final Integer String = 1;
		final Integer NUMERIC = 2;

		String currentToken = "";
		int currentOffset = 1;
		int currentLine = 1;
		int i = 0; // current line - 1
		int j = 0; // current offset - 1
		Stack<Integer> parseMode = new Stack<Integer>();

		parserOutput output = new parserOutput();
		parseMode.add(DEFAULT);
		
		Boolean running = true;
		while (i<work_stream.length){ // i+1 is the current line number
			while (j<work_stream[i].length()){
				currentToken = currentToken + work_stream[i].charAt(j);

				// The first character of a token is very important for determining what kind of token it is
				if (currentToken.length() == 1){
					// Syntax Tokens
					if (WHITESPACE.contains(currentToken)) {
						currentToken = "";
					} else if (SYNTAX_SYMBOLS.contains(currentToken)){
						if (currentToken == "="){
							if (work_stream[i].charAt(j+1) == '=') {
								output.tokens.add(new LexToken(LexToken.SYNTAX_TOKEN, i + 1, j + 1, "=="));
								j++;
							} else {
								output.tokens.add(new LexToken(LexToken.SYNTAX_TOKEN, i+1, j+1, "="));
							}
						}
						output.tokens.add(new LexToken(LexToken.SYNTAX_TOKEN, i + 1, j + 1, currentToken));
					
					} else if (NUMBERS.contains(currentToken)) {
						int before_dot = 1;

					}
				}

				j++;
			}

			i++;
		}


		return output;

	}

	// Doing this with a helper class because I am not familliar enough with Java"s collections. All I want is a Tuple :(
	private class parserOutput{
		public ArrayList<LexToken> tokens;
		public ArrayList<LexError> errors;

		public parserOutput(){
			this.tokens = new ArrayList<>();
			this.errors = new ArrayList<>();
		}

		public LexToken[] getTokens(){
			return this.tokens.toArray(new LexToken[0]);
		}

		public LexError[] getErrors(){
			return this.errors.toArray(new LexError[0]);
		}


	}
}

// keywords -> if|else|endif|while|endw|endf|return
// SyntaxTokens -> =|==|*|/|+|-|(|)|[|]|;|,|.
// TypeNames -> int|float|string|bool
// Whitespace -> space|tab|newline|carriage_return
// StringLiteral -> "{.|\r|\n|\t|\"|\\}*"
// NumericLiteral -> "{0..9}+\.{0..9}*"
// Identifier -> ({a..z}|{A..Z})({a..z}|{A..Z}|{1..9})*

