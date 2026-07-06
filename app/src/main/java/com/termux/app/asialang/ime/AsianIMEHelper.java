package com.termux.app.asialang.ime;
import android.view.inputmethod.InputConnection;

public class AsianIMEHelper {
    public static boolean commitText(InputConnection ic, CharSequence text) {
        if (ic == null || text == null) return false;
        try {
            ic.commitText(text, text.length());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public static boolean setCompositionText(InputConnection ic, CharSequence text) {
        if (ic == null || text == null) return false;
        try {
            ic.setComposingText(text, text.length());
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public static boolean finishComposition(InputConnection ic) {
        if (ic == null) return false;
        try {
            ic.finishComposingText();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
