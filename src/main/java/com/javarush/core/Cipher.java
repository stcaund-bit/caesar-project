package com.javarush.core;

import java.util.Map;
import java.util.TreeMap;

public class Cipher {

    private final char[] alphabet;

    private Map<Character, Integer> alphMapByChar;
    private Map<Integer, Character> alphMapByKey;

    public Cipher(char[] alphabet) {
        this.alphabet = alphabet;
        alphMapByChar = new TreeMap<>();
        alphMapByKey = new TreeMap<>();
        for (int i = 0; i < alphabet.length; i++) {
            alphMapByChar.put(alphabet[i], i);
            alphMapByKey.put(i, alphabet[i]);
        }
    }

    public String encrypt(String text, int shift) {
        text = text.toLowerCase();
        StringBuilder encrypted = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            if (alphMapByKey.containsValue(text.charAt(i))) {
                Integer symbolCode = alphMapByChar.get(text.charAt(i));
                encrypted.append(alphMapByKey.get((symbolCode + shift) % alphMapByChar.size()));
            }
        }
        return encrypted.toString();
    }

    public String decrypt(String encryptedText, int shift) {
        return encrypt(encryptedText, alphabet.length - shift % alphabet.length);
    }
}
