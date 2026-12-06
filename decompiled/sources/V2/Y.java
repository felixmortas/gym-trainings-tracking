package V2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class Y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f8644c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y f8642a = new Y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8643b = Y.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f8645d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap f8646e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConcurrentHashMap f8647f = new ConcurrentHashMap();

    private Y() {
    }

    public static final String c() {
        if (A4.a.c(Y.class)) {
            return null;
        }
        try {
            if (!f8645d.get()) {
                f8642a.e();
            }
            HashMap map = new HashMap();
            map.putAll(f8646e);
            map.putAll(f8642a.d());
            return p286v4.Y.n0(map);
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
            return null;
        }
    }

    private final Map d() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Set setB = W2.d.f8891d.b();
            for (String str : f8647f.keySet()) {
                if (setB.contains(str)) {
                    map.put(str, f8647f.get(str));
                }
            }
            return map;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final synchronized void e() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f8645d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(com.facebook.M.m());
            kotlin.jvm.internal.q.f(defaultSharedPreferences, "getDefaultSharedPreferen….getApplicationContext())");
            f8644c = defaultSharedPreferences;
            SharedPreferences sharedPreferences = null;
            if (defaultSharedPreferences == null) {
                kotlin.jvm.internal.q.v("sharedPreferences");
                defaultSharedPreferences = null;
            }
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences2 = f8644c;
            if (sharedPreferences2 == null) {
                kotlin.jvm.internal.q.v("sharedPreferences");
            } else {
                sharedPreferences = sharedPreferences2;
            }
            String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
            if (string2 == null) {
                string2 = "";
            }
            f8646e.putAll(p286v4.Y.j0(string));
            f8647f.putAll(p286v4.Y.j0(string2));
            atomicBoolean.set(true);
            return;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return;
        }
        throw th;
    }

    public static final void f() {
        if (A4.a.c(Y.class)) {
            return;
        }
        try {
            if (f8645d.get()) {
                return;
            }
            f8642a.e();
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
        }
    }

    private final boolean g(String str) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            return new Rb.j("[A-Fa-f0-9]{64}").d(str);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final String h(String str, String str2) {
        String strSubstring;
        if (A4.a.c(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = kotlin.jvm.internal.q.i(str2.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            String lowerCase = str2.subSequence(i10, length + 1).toString().toLowerCase();
            kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase()");
            if (kotlin.jvm.internal.q.b("em", str)) {
                if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    Log.e(f8643b, "Setting email failure: this is not a valid email address");
                    return "";
                }
            } else {
                if (kotlin.jvm.internal.q.b("ph", str)) {
                    return new Rb.j("[^0-9]").e(lowerCase, "");
                }
                if (kotlin.jvm.internal.q.b("ge", str)) {
                    if (lowerCase.length() > 0) {
                        strSubstring = lowerCase.substring(0, 1);
                        kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        strSubstring = "";
                    }
                    if (!kotlin.jvm.internal.q.b("f", strSubstring) && !kotlin.jvm.internal.q.b("m", strSubstring)) {
                        Log.e(f8643b, "Setting gender failure: the supported value for gender is f or m");
                        return "";
                    }
                    return strSubstring;
                }
            }
            return lowerCase;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final void i(Map ud) {
        String[] strArr;
        List listH;
        if (A4.a.c(Y.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(ud, "ud");
            if (!f8645d.get()) {
                f8642a.e();
            }
            for (Map.Entry entry : ud.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Y y10 = f8642a;
                int length = str2.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = kotlin.jvm.internal.q.i(str2.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String strJ0 = p286v4.Y.J0(y10.h(str, str2.subSequence(i10, length + 1).toString()));
                ConcurrentHashMap concurrentHashMap = f8647f;
                if (concurrentHashMap.containsKey(str)) {
                    String str3 = (String) concurrentHashMap.get(str);
                    if (str3 == null || (listH = new Rb.j(com.amazon.a.a.o.b.f.f17904a).h(str3, 0)) == null || (strArr = (String[]) listH.toArray(new String[0])) == null) {
                        strArr = new String[0];
                    }
                    Set setG = p306wb.U.g(Arrays.copyOf(strArr, strArr.length));
                    if (setG.contains(strJ0)) {
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if (strArr.length == 0) {
                        sb2.append(strJ0);
                    } else if (strArr.length < 5) {
                        sb2.append(str3);
                        sb2.append(com.amazon.a.a.o.b.f.f17904a);
                        sb2.append(strJ0);
                    } else {
                        for (int i11 = 1; i11 < 5; i11++) {
                            sb2.append(strArr[i11]);
                            sb2.append(com.amazon.a.a.o.b.f.f17904a);
                        }
                        sb2.append(strJ0);
                        setG.remove(strArr[0]);
                    }
                    f8647f.put(str, sb2.toString());
                } else {
                    concurrentHashMap.put(str, strJ0);
                }
            }
            f8642a.o("com.facebook.appevents.UserDataStore.internalUserData", p286v4.Y.n0(f8647f));
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
        }
    }

    public static final void j(final Bundle bundle) {
        if (A4.a.c(Y.class)) {
            return;
        }
        try {
            P.f8611b.c().execute(new Runnable() { // from class: V2.W
                @Override // java.lang.Runnable
                public final void run() {
                    Y.m(bundle);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
        }
    }

    public static final void k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        if (A4.a.c(Y.class)) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putString("em", str);
            }
            if (str2 != null) {
                bundle.putString("fn", str2);
            }
            if (str3 != null) {
                bundle.putString("ln", str3);
            }
            if (str4 != null) {
                bundle.putString("ph", str4);
            }
            if (str5 != null) {
                bundle.putString("db", str5);
            }
            if (str6 != null) {
                bundle.putString("ge", str6);
            }
            if (str7 != null) {
                bundle.putString("ct", str7);
            }
            if (str8 != null) {
                bundle.putString("st", str8);
            }
            if (str9 != null) {
                bundle.putString("zp", str9);
            }
            if (str10 != null) {
                bundle.putString("country", str10);
            }
            if (str11 != null) {
                bundle.putString("external_id", str11);
            }
            j(bundle);
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
        }
    }

    public static /* synthetic */ void l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if (A4.a.c(Y.class)) {
            return;
        }
        try {
            k(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, (i10 & 1024) != 0 ? null : str11);
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(Bundle bundle) {
        if (A4.a.c(Y.class)) {
            return;
        }
        try {
            if (!f8645d.get()) {
                Log.w(f8643b, "initStore should have been called before calling setUserData");
                f8642a.e();
            }
            Y y10 = f8642a;
            y10.n(bundle);
            y10.o("com.facebook.appevents.UserDataStore.userData", p286v4.Y.n0(f8646e));
            y10.o("com.facebook.appevents.UserDataStore.internalUserData", p286v4.Y.n0(f8647f));
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
        }
    }

    private final void n(Bundle bundle) {
        if (A4.a.c(this) || bundle == null) {
            return;
        }
        try {
            for (String key : bundle.keySet()) {
                Object obj = bundle.get(key);
                if (obj != null) {
                    String string = obj.toString();
                    if (g(string)) {
                        ConcurrentHashMap concurrentHashMap = f8646e;
                        String lowerCase = string.toLowerCase();
                        kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase()");
                        concurrentHashMap.put(key, lowerCase);
                    } else {
                        kotlin.jvm.internal.q.f(key, "key");
                        String strJ0 = p286v4.Y.J0(h(key, string));
                        if (strJ0 != null) {
                            f8646e.put(key, strJ0);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void o(final String str, final String str2) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            com.facebook.M.u().execute(new Runnable() { // from class: V2.X
                @Override // java.lang.Runnable
                public final void run() {
                    Y.p(str, str2);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(String key, String value) {
        if (A4.a.c(Y.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(key, "$key");
            kotlin.jvm.internal.q.g(value, "$value");
            if (!f8645d.get()) {
                f8642a.e();
            }
            SharedPreferences sharedPreferences = f8644c;
            if (sharedPreferences == null) {
                kotlin.jvm.internal.q.v("sharedPreferences");
                sharedPreferences = null;
            }
            sharedPreferences.edit().putString(key, value).apply();
        } catch (Throwable th) {
            A4.a.b(th, Y.class);
        }
    }
}
