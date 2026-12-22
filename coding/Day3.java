//2. Find the longest substring without vowels
public class Main {
    public static void main(String[] args) {
        String s = "strengthen";
        String current = "";
        String result = "";
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = Character.toLowerCase(s.charAt(i));
            if (ch != 'a' && ch != 'e' &&
                ch != 'i' && ch != 'o' &&
                ch != 'u') {
                current = current + s.charAt(i);
            } else {
                if (current.length() > max) {
                    max = current.length();
                    result = current;
                }
                current = "";
            }
        }
        System.out.println("Substring: " + result);
        System.out.println("Length: " + max);
    }
}

//3. Extract hashtags from a post
public class Main {
    public static void main(String[] args);
        String s = "#AI is growing! #Coding #ai #FutureTech";
        String result = ";
        String word = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '#') {
                if (!word.equals("")) {

                    if (!result.toLowerCase().contains(word.toLowerCase())) {
                        result = result + word + " ";
                    }
                }
                word = "#";
            } 
            else if (word.startsWith("#") &&
                    (Character.isLetterOrDigit(ch) || ch == '_')) {

                word = word + ch;

            } 
            else {

                if (!word.equals("")) {

                    if (!result.toLowerCase().contains(word.toLowerCase())) {
                        result = result + word + " ";
                    }
                }

                word = "";
            }
        }
        if (!word.equals("")) {

            if (!result.toLowerCase().contains(word.toLowerCase())) {
                result = result + word + " ";
            }
        }

        System.out.println(result.trim());
    }
}

//4. Parse a CSV record


import java.util.*;
public class Main {
    public static void main(String[] args) {
        String s = "1001,\"Smith, Arjun\",\"He said \"\"Hello\"\"\"";
        ArrayList<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '"') {
                if (inQuotes && i + 1 < s.length()
                        && s.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {

                    inQuotes = !inQuotes;
                }
            } else if (ch == ',' && !inQuotes) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(ch);
            }
        }
        fields.add(field.toString());
        for (String value : fields) {
            System.out.println(value);
        }
    }
}
