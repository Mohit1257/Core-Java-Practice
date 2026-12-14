package com.string;

import java.util.LinkedHashMap;
import java.util.Map;

public class FindDuplicateCharacters {

    public static void main(String[] args) {
        String input = "programming language";
        Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch != ' ') {
                if (map.containsKey(ch)) {
                    map.put(ch, map.get(ch) + 1);
                } else {
                    map.put(ch, 1);
                }
            }
        }

        System.out.println("String               : " + input);
        System.out.println("Duplicate Characters :");
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " -> " + entry.getValue() + " times");
            }
        }
    }
}
