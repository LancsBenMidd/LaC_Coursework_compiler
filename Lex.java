public class Lex {
	String stream;

	/*Constructor spec
	The constructor function takes the entire
	plain text of an input source file*/
	Lex(String input)
	{
		stream = input;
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
}
