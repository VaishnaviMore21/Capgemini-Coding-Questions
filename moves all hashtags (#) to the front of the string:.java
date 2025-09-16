public class HashtagMover {

    public static String moveHashtagsToFront(String str) {
        int n = str.length();
        int hashCount = 0;
        StringBuilder sb = new StringBuilder();

        // Count hashtags and build string without hashtags
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (ch == '#') {
                hashCount++;
            } else {
                sb.append(ch);
            }
        }

        // Prepend hashtags at the front
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < hashCount; i++) {
            result.append('#');
        }
        result.append(sb);

        // Print the result
        System.out.println(result.toString());
        return result.toString();
    }

    public static void main(String[] args) {
        moveHashtagsToFront("ab#c#d#ef"); // Output: ###abcdef
    }
}
