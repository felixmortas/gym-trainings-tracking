package I;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f3514b = a(new Locale[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f3515a;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Locale[] f3516a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    static class b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        static LocaleList b() {
            return LocaleList.getDefault();
        }
    }

    private h(i iVar) {
        this.f3515a = iVar;
    }

    public static h a(Locale... localeArr) {
        return i(b.a(localeArr));
    }

    public static h b(String str) {
        if (str == null || str.isEmpty()) {
            return e();
        }
        String[] strArrSplit = str.split(com.amazon.a.a.o.b.f.f17904a, -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.a(strArrSplit[i10]);
        }
        return a(localeArr);
    }

    public static h d() {
        return i(b.b());
    }

    public static h e() {
        return f3514b;
    }

    public static h i(LocaleList localeList) {
        return new h(new j(localeList));
    }

    public Locale c(int i10) {
        return this.f3515a.get(i10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof h) && this.f3515a.equals(((h) obj).f3515a);
    }

    public boolean f() {
        return this.f3515a.isEmpty();
    }

    public int g() {
        return this.f3515a.size();
    }

    public String h() {
        return this.f3515a.a();
    }

    public int hashCode() {
        return this.f3515a.hashCode();
    }

    public String toString() {
        return this.f3515a.toString();
    }
}
