package com.facebook.hermes.unicode;

import com.facebook.proguard.annotations.DoNotStrip;
import java.text.Collator;
import java.text.DateFormat;
import java.text.Normalizer;
import java.util.Locale;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
public final class AndroidUnicodeUtils {
    private static final int FORM_C = 0;
    private static final int FORM_D = 1;
    private static final int FORM_KC = 2;
    private static final int FORM_KD = 3;
    public static final AndroidUnicodeUtils INSTANCE = new AndroidUnicodeUtils();
    private static final int TARGET_LOWERCASE = 1;
    private static final int TARGET_UPPERCASE = 0;

    private AndroidUnicodeUtils() {
    }

    @DoNotStrip
    public static final String convertToCase(String input, int i10, boolean z10) {
        q.g(input, "input");
        Locale locale = z10 ? Locale.getDefault() : Locale.ENGLISH;
        if (i10 == 0) {
            q.d(locale);
            String upperCase = input.toUpperCase(locale);
            q.f(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        if (i10 != 1) {
            throw new IllegalStateException("Invalid target case");
        }
        q.d(locale);
        String lowerCase = input.toLowerCase(locale);
        q.f(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @DoNotStrip
    public static final String dateFormat(double d10, boolean z10, boolean z11) {
        DateFormat timeInstance;
        if (z10 && z11) {
            timeInstance = DateFormat.getDateTimeInstance(2, 2);
        } else if (z10) {
            timeInstance = DateFormat.getDateInstance(2);
        } else {
            if (!z11) {
                throw new IllegalStateException("Bad dateFormat configuration");
            }
            timeInstance = DateFormat.getTimeInstance(2);
        }
        return timeInstance.format(Long.valueOf((long) d10)).toString();
    }

    @DoNotStrip
    public static final int localeCompare(String str, String str2) {
        return Collator.getInstance().compare(str, str2);
    }

    @DoNotStrip
    public static final String normalize(String str, int i10) {
        if (i10 == 0) {
            String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFC);
            q.f(strNormalize, "normalize(...)");
            return strNormalize;
        }
        if (i10 == 1) {
            String strNormalize2 = Normalizer.normalize(str, Normalizer.Form.NFD);
            q.f(strNormalize2, "normalize(...)");
            return strNormalize2;
        }
        if (i10 == 2) {
            String strNormalize3 = Normalizer.normalize(str, Normalizer.Form.NFKC);
            q.f(strNormalize3, "normalize(...)");
            return strNormalize3;
        }
        if (i10 != 3) {
            throw new IllegalStateException("Invalid form");
        }
        String strNormalize4 = Normalizer.normalize(str, Normalizer.Form.NFKD);
        q.f(strNormalize4, "normalize(...)");
        return strNormalize4;
    }
}
