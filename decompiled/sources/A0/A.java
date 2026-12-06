package A0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
public interface A {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f98a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f99b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f100c;

        public a(byte[] bArr, String str, int i10) {
            this.f98a = bArr;
            this.f99b = str;
            this.f100c = i10;
        }

        public byte[] a() {
            return this.f98a;
        }

        public String b() {
            return this.f99b;
        }
    }

    public interface b {
        void a(A a10, byte[] bArr, int i10, int i11, byte[] bArr2);
    }

    public interface c {
        A a(UUID uuid);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f102b;

        public d(byte[] bArr, String str) {
            this.f101a = bArr;
            this.f102b = str;
        }

        public byte[] a() {
            return this.f101a;
        }

        public String b() {
            return this.f102b;
        }
    }

    Map a(byte[] bArr);

    d b();

    void c(b bVar);

    byte[] d();

    void e(byte[] bArr, byte[] bArr2);

    void f(byte[] bArr);

    int g();

    p269u0.b i(byte[] bArr);

    boolean j(byte[] bArr, String str);

    void k(byte[] bArr);

    byte[] l(byte[] bArr, byte[] bArr2);

    a m(byte[] bArr, List list, int i10, HashMap map);

    void release();

    default void h(byte[] bArr, x1 x1Var) {
    }
}
