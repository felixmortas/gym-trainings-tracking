package com.revenuecat.purchases.utils;

import I.h;
import Rb.m;
import com.revenuecat.purchases.common.LogWrapperKt;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public final class LocaleExtensionsKt {
    public static final Locale convertToCorrectlyFormattedLocale(Locale locale) {
        q.g(locale, "<this>");
        String string = locale.toString();
        q.f(string, "toString()");
        return toLocale(string);
    }

    public static final List<Locale> getDefaultLocales() {
        h hVarD = h.d();
        q.f(hVarD, "getDefault()");
        return toList(hVarD);
    }

    private static final String inferScript(Locale locale) {
        String country;
        String script = locale.getScript();
        if (script != null && script.length() != 0) {
            String script2 = locale.getScript();
            q.f(script2, "script");
            return script2;
        }
        if (q.b(locale.getLanguage(), "zh") && (country = locale.getCountry()) != null) {
            int iHashCode = country.hashCode();
            if (iHashCode != 2155) {
                if (iHashCode != 2307) {
                    if (iHashCode != 2466) {
                        if (iHashCode != 2644) {
                            if (iHashCode == 2691 && country.equals("TW")) {
                                return "Hant";
                            }
                        } else if (country.equals("SG")) {
                            return "Hans";
                        }
                    } else if (country.equals("MO")) {
                        return "Hant";
                    }
                } else if (country.equals("HK")) {
                    return "Hant";
                }
            } else if (country.equals("CN")) {
                return "Hans";
            }
        }
        return "";
    }

    public static final boolean sharedLanguageCodeWith(Locale locale, Locale locale2) {
        q.g(locale, "<this>");
        q.g(locale2, "locale");
        try {
            return q.b(locale.getISO3Language(), locale2.getISO3Language()) && q.b(inferScript(locale), inferScript(locale2));
        } catch (MissingResourceException e10) {
            LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Locale " + locale + " or " + locale2 + " can't obtain ISO3 language code (" + e10 + "). Falling back to language.", null);
            return q.b(locale.getLanguage(), locale2.getLanguage());
        }
    }

    private static final List<Locale> toList(h hVar) {
        int iG = hVar.g();
        Locale[] localeArr = new Locale[iG];
        for (int i10 = 0; i10 < iG; i10++) {
            localeArr[i10] = hVar.c(i10);
        }
        return AbstractC2392i.z(localeArr);
    }

    public static final Locale toLocale(String str) {
        q.g(str, "<this>");
        Locale localeForLanguageTag = Locale.forLanguageTag(m.E(str, "_", "-", false, 4, null));
        q.f(localeForLanguageTag, "forLanguageTag(replace(\"_\", \"-\"))");
        return localeForLanguageTag;
    }
}
