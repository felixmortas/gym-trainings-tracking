package p019b4;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;
import p306wb.I;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16870a = new f();

    private f() {
    }

    public static final byte[] a(String value) {
        q.g(value, "value");
        try {
            Charset charsetForName = Charset.forName("ASCII");
            q.f(charsetForName, "forName(...)");
            byte[] bytes = value.getBytes(charsetForName);
            q.f(bytes, "getBytes(...)");
            return bytes;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("ASCII not found!", e10);
        }
    }

    public static final boolean b(byte[] byteArray, byte[] pattern, int i10) {
        q.g(byteArray, "byteArray");
        q.g(pattern, "pattern");
        if (pattern.length + i10 > byteArray.length) {
            return false;
        }
        Iterable iterableD = AbstractC2392i.D(pattern);
        if ((iterableD instanceof Collection) && ((Collection) iterableD).isEmpty()) {
            return true;
        }
        Iterator it = iterableD.iterator();
        while (it.hasNext()) {
            int iB = ((I) it).b();
            if (byteArray[i10 + iB] != pattern[iB]) {
                return false;
            }
        }
        return true;
    }

    public static final boolean c(byte[] byteArray, byte[] pattern) {
        q.g(byteArray, "byteArray");
        q.g(pattern, "pattern");
        return b(byteArray, pattern, 0);
    }
}
