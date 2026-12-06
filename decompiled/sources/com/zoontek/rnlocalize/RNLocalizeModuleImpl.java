package com.zoontek.rnlocalize;

import I.h;
import Rb.m;
import S9.c;
import android.app.Activity;
import android.content.Intent;
import android.icu.number.NumberFormatter;
import android.icu.util.MeasureUnit;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.amazon.a.a.o.b;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import io.sentry.protocol.SentryStackFrame;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class RNLocalizeModuleImpl {
    private static final String ERROR_INVALID_ACTIVITY = "E_INVALID_ACTIVITY";
    public static final String NAME = "RNLocalize";
    public static final RNLocalizeModuleImpl INSTANCE = new RNLocalizeModuleImpl();
    private static final List<String> USES_FAHRENHEIT = AbstractC2399p.n("BS", "BZ", "KY", "PR", "PW", "US");
    private static final List<String> USES_IMPERIAL = AbstractC2399p.n("LR", "MM", "US");

    private RNLocalizeModuleImpl() {
    }

    private final String createLanguageTag(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        if (str2.length() > 0) {
            sb2.append("-" + str2);
        }
        sb2.append("-" + str3);
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    private final String getCountryCodeForLocale(Locale locale) {
        try {
            String country = locale.getCountry();
            if (q.b(country, "419")) {
                return "UN";
            }
            q.d(country);
            if (country.length() > 0) {
                Locale locale2 = Locale.getDefault();
                q.f(locale2, "getDefault(...)");
                String upperCase = country.toUpperCase(locale2);
                q.f(upperCase, "toUpperCase(...)");
                return upperCase;
            }
        } catch (Exception unused) {
        }
        return "";
    }

    private final String getCurrencyCodeForLocale(Locale locale) {
        String currencyCode;
        try {
            Currency currency = Currency.getInstance(locale);
            return (currency == null || (currencyCode = currency.getCurrencyCode()) == null) ? "" : currencyCode;
        } catch (Exception unused) {
        }
    }

    private final String getLanguageCodeForLocale(Locale locale) {
        String language = locale.getLanguage();
        if (language == null) {
            return language;
        }
        int iHashCode = language.hashCode();
        if (iHashCode == 3365) {
            return !language.equals("in") ? language : "id";
        }
        if (iHashCode != 3374) {
            return (iHashCode == 3391 && language.equals("ji")) ? "yi" : language;
        }
        return !language.equals("iw") ? language : "he";
    }

    private final String getMiuiRegionCode() {
        try {
            Class<?> cls = Class.forName(b.at);
            Object objInvoke = cls.getMethod(b.au, String.class).invoke(cls, "ro.miui.region");
            Objects.requireNonNull(objInvoke);
            q.e(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Exception unused) {
            return "";
        }
    }

    private final String getScriptCodeForLocale(Locale locale) {
        String script = locale.getScript();
        return script.length() == 0 ? "" : script;
    }

    private final Locale getSystemLocale(ReactApplicationContext reactApplicationContext) {
        Locale locale = reactApplicationContext.getResources().getConfiguration().getLocales().get(0);
        q.f(locale, "get(...)");
        return locale;
    }

    private final List<Locale> getSystemLocales(ReactApplicationContext reactApplicationContext) {
        reactApplicationContext.getResources().getConfiguration();
        h hVarD = h.d();
        q.f(hVarD, "getDefault(...)");
        int iG = hVarD.g();
        ArrayList arrayList = new ArrayList(iG);
        for (int i10 = 0; i10 < iG; i10++) {
            Locale localeC = hVarD.c(i10);
            q.d(localeC);
            arrayList.add(localeC);
        }
        return arrayList;
    }

    public final String getCalendar() {
        return "gregorian";
    }

    public final String getCountry(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        String miuiRegionCode = getMiuiRegionCode();
        String countryCodeForLocale = getCountryCodeForLocale(getSystemLocale(reactContext));
        if (miuiRegionCode.length() > 0) {
            return miuiRegionCode;
        }
        return countryCodeForLocale.length() == 0 ? "US" : countryCodeForLocale;
    }

    public final WritableArray getCurrencies(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        List<Locale> systemLocales = getSystemLocales(reactContext);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator<T> it = systemLocales.iterator();
        while (it.hasNext()) {
            String currencyCodeForLocale = INSTANCE.getCurrencyCodeForLocale((Locale) it.next());
            if (currencyCodeForLocale.length() > 0 && linkedHashSet.add(currencyCodeForLocale)) {
                writableArrayCreateArray.pushString(currencyCodeForLocale);
            }
        }
        if (writableArrayCreateArray.size() == 0) {
            writableArrayCreateArray.pushString("USD");
        }
        q.d(writableArrayCreateArray);
        return writableArrayCreateArray;
    }

    public final WritableArray getLocales(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        List<Locale> systemLocales = getSystemLocales(reactContext);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        String country = getCountry(reactContext);
        for (Locale locale : systemLocales) {
            String languageCodeForLocale = getLanguageCodeForLocale(locale);
            String scriptCodeForLocale = getScriptCodeForLocale(locale);
            String countryCodeForLocale = getCountryCodeForLocale(locale);
            if (countryCodeForLocale.length() == 0) {
                countryCodeForLocale = country;
            }
            q.d(languageCodeForLocale);
            q.d(scriptCodeForLocale);
            String strCreateLanguageTag = createLanguageTag(languageCodeForLocale, scriptCodeForLocale, countryCodeForLocale);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("languageCode", languageCodeForLocale);
            writableMapCreateMap.putString("countryCode", countryCodeForLocale);
            writableMapCreateMap.putString("languageTag", strCreateLanguageTag);
            writableMapCreateMap.putBoolean("isRTL", TextUtils.getLayoutDirectionFromLocale(locale) == 1);
            if (scriptCodeForLocale.length() > 0) {
                writableMapCreateMap.putString("scriptCode", scriptCodeForLocale);
            }
            if (linkedHashSet.add(strCreateLanguageTag)) {
                writableArrayCreateArray.pushMap(writableMapCreateMap);
            }
        }
        q.d(writableArrayCreateArray);
        return writableArrayCreateArray;
    }

    public final WritableMap getNumberFormatSettings(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(getSystemLocale(reactContext));
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("decimalSeparator", String.valueOf(decimalFormatSymbols.getDecimalSeparator()));
        writableMapCreateMap.putString("groupingSeparator", String.valueOf(decimalFormatSymbols.getGroupingSeparator()));
        q.f(writableMapCreateMap, "apply(...)");
        return writableMapCreateMap;
    }

    public final String getTemperatureUnit(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        if (Build.VERSION.SDK_INT < 33) {
            return USES_FAHRENHEIT.contains(getCountry(reactContext)) ? "fahrenheit" : "celsius";
        }
        String identifier = c.a(c.a(NumberFormatter.with().usage("weather")).unit(MeasureUnit.CELSIUS)).locale(getSystemLocale(reactContext)).format(1L).getOutputUnit().getIdentifier();
        q.d(identifier);
        return m.I(identifier, "fahrenhe", false, 2, null) ? "fahrenheit" : "celsius";
    }

    public final String getTimeZone() {
        String id = TimeZone.getDefault().getID();
        q.f(id, "getID(...)");
        return id;
    }

    public final void openAppLanguageSettings(ReactApplicationContext reactContext, Promise promise) {
        q.g(reactContext, "reactContext");
        q.g(promise, "promise");
        if (Build.VERSION.SDK_INT < 33) {
            promise.reject("unsupported", "openAppLanguageSettings is supported only on Android 13+");
            return;
        }
        try {
            String packageName = reactContext.getPackageName();
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_LOCALE_SETTINGS");
            intent.setData(Uri.fromParts(SentryStackFrame.JsonKeys.PACKAGE, packageName, null));
            Activity currentActivity = reactContext.getCurrentActivity();
            if (currentActivity != null) {
                currentActivity.startActivity(intent);
            }
            promise.resolve(Boolean.TRUE);
        } catch (Exception e10) {
            promise.reject(ERROR_INVALID_ACTIVITY, e10);
        }
    }

    public final boolean uses24HourClock(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        return DateFormat.is24HourFormat(reactContext);
    }

    public final boolean usesAutoDateAndTime(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        return Settings.Global.getInt(reactContext.getContentResolver(), "auto_time", 0) != 0;
    }

    public final boolean usesAutoTimeZone(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        return Settings.Global.getInt(reactContext.getContentResolver(), "auto_time_zone", 0) != 0;
    }

    public final boolean usesMetricSystem(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        return !USES_IMPERIAL.contains(getCountry(reactContext));
    }
}
