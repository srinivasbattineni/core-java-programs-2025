package com.sriniit.stringprogs;
public class RemoveSpaces {

    public static void main(String[] args) {
        String str = "J a v a  P r o g r a m";

        String result = "";

        // Loop through each character and add it if not space
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                //result =result + ch;
            	result += ch;
            }
        }

        System.out.println("String without spaces: " + result);
    }
}
