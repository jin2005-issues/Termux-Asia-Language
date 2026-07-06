package com.termux.app.asialang.font;
import android.graphics.Typeface;

public class AsianFontConfig {
    public static Typeface getFontForLanguage(String languageCode) {
        if (languageCode == null) return Typeface.MONOSPACE;
        switch (languageCode.substring(0, 2)) {
            case "zh": return Typeface.create("Noto Sans CJK SC", Typeface.NORMAL);
            case "ja": return Typeface.create("Noto Sans CJK JP", Typeface.NORMAL);
            case "ko": return Typeface.create("Noto Sans CJK KR", Typeface.NORMAL);
            case "th": return Typeface.create("Noto Sans Thai", Typeface.NORMAL);
            default: return Typeface.MONOSPACE;
        }
    }
}
