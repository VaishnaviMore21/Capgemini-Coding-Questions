public class StringCompressor {
    
    public static String compress(String input) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        
        while (i < input.length()) {
            char currentChar = input.charAt(i);
            int count = 1;
            
            // Count consecutive repeating characters
            while (i + 1 < input.length() && input.charAt(i) == input.charAt(i + 1)) {
                count++;
                i++;
            }
            
            // Append character and its count (only if count > 1)
            result.append(currentChar);
            if (count > 1) {
                result.append(count);
            }
            
            i++;
        }
        
        return result.toString();
    }

    public static void main(String[] args) {
        String input1 = "aabbbbeeeeffggg";
        String input2 = "abbccccc";
        
        System.out.println(compress(input1)); // Output: a2b4e4f2g3
        System.out.println(compress(input2)); // Output: ab2c5
    }
}
