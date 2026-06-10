package utilidades;

public class StringUtil {
	public static int countChars(String text) {
	    int count = 0;

	    for (char c : text.toCharArray()) {
	        count++;
	    }

	    return count;
	}
}
