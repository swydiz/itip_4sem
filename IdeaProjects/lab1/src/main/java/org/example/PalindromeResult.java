package org.example;

public class PalindromeResult {
    private String word;
    private boolean isPalindrome;
    private int length;

    // Конструктор по умолчанию
    public PalindromeResult() {
    }

    public PalindromeResult(String word, boolean isPalindrome) {
        this.word = word;
        this.isPalindrome = isPalindrome;
        this.length = word.length();
    }

    // Геттеры и сеттеры
    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
        this.length = word.length();
    }

    public boolean isPalindrome() {
        return isPalindrome;
    }

    public void setPalindrome(boolean palindrome) {
        isPalindrome = palindrome;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }
}

