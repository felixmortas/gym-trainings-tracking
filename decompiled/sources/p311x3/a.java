package p311x3;

import Rb.m;
import com.amazon.a.a.o.c.a.b;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f38185a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f38186b = L.k(w.a("mkv", "video/x-matroska"), w.a("glb", "model/gltf-binary"));

    private a() {
    }

    private final String a(String str) {
        int iE0 = m.e0(str, b.f17916a, 0, false, 6, null);
        if (iE0 < 0 || iE0 == str.length() - 1) {
            return null;
        }
        String strSubstring = str.substring(iE0 + 1);
        q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String b(String path) {
        q.g(path, "path");
        String strA = f38185a.a(path);
        if (strA == null) {
            return null;
        }
        Locale US = Locale.US;
        q.f(US, "US");
        String lowerCase = strA.toLowerCase(US);
        q.f(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return null;
        }
        String strA2 = b.a(lowerCase);
        return strA2 == null ? (String) f38186b.get(lowerCase) : strA2;
    }

    public static final boolean c(String str) {
        if (str != null) {
            return m.I(str, "video/", false, 2, null);
        }
        return false;
    }
}
