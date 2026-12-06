package p053da;

import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.function.Function;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static String d(String str, String str2) {
        final String strF = f(str);
        String str3 = (String) g().entrySet().stream().filter(new Predicate() { // from class: da.c
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return strF.equals(g.f(((Map.Entry) obj).getKey().toString()));
            }
        }).map(new Function() { // from class: da.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Map.Entry) obj).getValue().toString();
            }
        }).findFirst().orElse(null);
        return str3 != null ? str3 : (String) System.getenv().entrySet().stream().filter(new Predicate() { // from class: da.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return strF.equals(g.e((String) ((Map.Entry) obj).getKey()));
            }
        }).map(new Function() { // from class: da.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (String) ((Map.Entry) obj).getValue();
            }
        }).findFirst().orElse(str2);
    }

    public static String e(String str) {
        return str.toLowerCase(Locale.ROOT).replace("_", ".");
    }

    public static String f(String str) {
        return str.toLowerCase(Locale.ROOT).replace("-", ".");
    }

    public static Properties g() {
        return (Properties) System.getProperties().clone();
    }
}
