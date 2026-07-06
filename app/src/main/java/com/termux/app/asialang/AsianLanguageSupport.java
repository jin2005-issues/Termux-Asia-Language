package com.termux.app.asialang;

/**
 * Asian Language Support Module for Termux
 * Enhanced CJK and Southeast Asian languages support
 */
public class AsianLanguageSupport {
    // Unicode ranges for Asian languages
    public static final int CJK_START = 0x4E00, CJK_END = 0x9FFF;
    public static final int HIRA_START = 0x3040, HIRA_END = 0x309F;
    public static final int KATA_START = 0x30A0, KATA_END = 0x30FF;
    public static final int HANGUL_START = 0xAC00, HANGUL_END = 0xD7AF;
    public static final int THAI_START = 0x0E00, THAI_END = 0x0E7F;

    public static boolean isAsianCharacter(int cp) {
        return isCJK(cp) || isJapanese(cp) || isKorean(cp) || isThai(cp);
    }
    public static boolean isCJK(int cp) { return cp >= CJK_START && cp <= CJK_END; }
    public static boolean isJapanese(int cp) {
        return (cp >= HIRA_START && cp <= HIRA_END) || (cp >= KATA_START && cp <= KATA_END);
    }
    public static boolean isKorean(int cp) { return cp >= HANGUL_START && cp <= HANGUL_END; }
    public static boolean isThai(int cp) { return cp >= THAI_START && cp <= THAI_END; }
    public static int getWidth(int cp) { return isCJK(cp) || isJapanese(cp) || isKorean(cp) ? 2 : 1; }
}
