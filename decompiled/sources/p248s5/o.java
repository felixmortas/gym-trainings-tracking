package p248s5;

import android.util.Base64;
import p222q5.e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    public static abstract class a {
        public abstract o a();

        public abstract a b(String str);

        public abstract a c(byte[] bArr);

        public abstract a d(e eVar);
    }

    public static a a() {
        return new d.b().d(e.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract e d();

    public boolean e() {
        return c() != null;
    }

    public o f(e eVar) {
        return a().b(b()).d(eVar).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
