package p305wa;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f37480a;

    /* JADX INFO: renamed from: wa.a$a, reason: collision with other inner class name */
    public static class C0650a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0650a f37481a = new C0650a();

        private C0650a() {
        }

        public static C0650a b() {
            return f37481a;
        }

        @Override // wa.b.a
        public b a(InputStream inputStream) {
            return new a(inputStream);
        }
    }

    public a(InputStream inputStream) {
        this.f37480a = inputStream;
    }

    private int a() {
        try {
            int i10 = this.f37480a.read();
            if (i10 == -1) {
                return 0;
            }
            return Aa.a.a(i10, this.f37480a);
        } catch (IOException unused) {
            return 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f37480a.close();
    }

    @Override // p305wa.b
    public byte[] j1() throws IOException {
        int iA = a();
        if (iA < 1) {
            return null;
        }
        byte[] bArr = new byte[iA];
        int i10 = 0;
        do {
            int i11 = this.f37480a.read(bArr, i10, iA - i10);
            i10 += i11;
            if (i11 == -1) {
                break;
            }
        } while (i10 < iA);
        if (i10 != iA) {
            return null;
        }
        return bArr;
    }
}
