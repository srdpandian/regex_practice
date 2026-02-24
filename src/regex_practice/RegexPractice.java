package regex_practice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexPractice {
	
	public static void main(String[] args) {
		RegexPractice regex = new RegexPractice();
		regex.findxyz();
	}
	
	private void findxyz() {
		String input = "xyz yy xy xx xyz xx";
		Pattern pattern = Pattern.compile("[^xyz]");
		Matcher match = pattern.matcher(input);
		while(match.find()) {
			System.out.println(match.group() + " is present start with " + match.start() + " end with " + match.end());
		}
	}

}
