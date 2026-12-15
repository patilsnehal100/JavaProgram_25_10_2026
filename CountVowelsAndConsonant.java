package javapractiseprogram;

public class CountVowelsAndConsonant {

        public static void main(String[] args) {

        String str = "Snehal";
        int vowels = 0, consonants = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') {

                if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u') {

                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels count is: " + vowels);
        System.out.println("Consonants count is: " + consonants);
    }
}

