package p323y2;

import S2.k;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f38853e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f38854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f38855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f38856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f38857d;

    public interface b {
        void a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    private h(String str, Object obj, b bVar) {
        this.f38856c = k.b(str);
        this.f38854a = obj;
        this.f38855b = (b) k.d(bVar);
    }

    public static h a(String str, Object obj, b bVar) {
        return new h(str, obj, bVar);
    }

    private static b b() {
        return f38853e;
    }

    private byte[] d() {
        if (this.f38857d == null) {
            this.f38857d = this.f38856c.getBytes(f.f38851a);
        }
        return this.f38857d;
    }

    public static h e(String str) {
        return new h(str, null, b());
    }

    public static h f(String str, Object obj) {
        return new h(str, obj, b());
    }

    public Object c() {
        return this.f38854a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f38856c.equals(((h) obj).f38856c);
        }
        return false;
    }

    public void g(Object obj, MessageDigest messageDigest) {
        this.f38855b.a(d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.f38856c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f38856c + "'}";
    }

    class a implements b {
        a() {
        }

        @Override // y2.h.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
