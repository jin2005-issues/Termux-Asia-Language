package com.termux.app.asialang;

/**
 * Asian Language Support Module for Termux
 * Provides enhanced support for CJK and Southeast Asian languages
 */
public class AsianLanguageSupport {

    // Unicode ranges for Asian languages
    public static final int[] CJK_UNIFIED_IDEOGRAPHS = {0x4E00, 0x9FFF};
    public static final int[] HIRAGANA = {0x3040, 0x309F};
    public static final int[] KATAKANA = {0x30A0, 0x30FF};
    public static final int[] HANGUL_SYLLABLES = {0xAC00, 0xD7AF};
    public static final int[] THAI = {0x0E00, 0x0E7F};

    public static boolean isAsianCharacter(int codePoint) {
        return isCJK(codePoint) || isJapanese(codePoint) || isKorean(codePoint) || isThai(codePoint);
    }

    public static boolean isCJK(int codePoint) {
        return codePoint >= CJK_UNIFIED_IDEOGRAPHS[0] && codePoint <= CJK_UNIFIED_IDEOGRAPHS[1];
    }

    public static boolean isJapanese(int codePoint) {
        return (codePoint >= HIRAGANA[0] && codePoint <= HIRAGANA[1])
            || (codePoint >= KATAKANA[0] && codePoint <= KATAKANA[1]);
    }

    public static boolean isKorean(int codePoint) {
        return codePoint >= HANGUL_SYLLABLES[0] && codePoint <= HANGUL_SYLLABLES[1];
    }

    public static boolean isThai(int codePoint) {
        return codePoint >= THAI[0] && codePoint <= THAI[1];
    }

    public static int getEastAsianWidth(int codePoint) {
        if (isCJK(codePoint) || isJapanese(codePoint) || isKorean(codePoint)) {
            return 2;
        }
        return 1;
    }
}
