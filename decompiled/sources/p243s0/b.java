package p243s0;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;
import p230r0.f;
import p230r0.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p243s0.a f35448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f35449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f35451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f35452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private File f35453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private OutputStream f35454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f35456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private q f35457j;

    public static final class a extends p243s0.a.C0623a {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    /* JADX INFO: renamed from: s0.b$b, reason: collision with other inner class name */
    public static final class C0624b implements f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p243s0.a f35458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f35459b = 5242880;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f35460c = 20480;

        @Override // r0.f.a
        public f a() {
            return new b((p243s0.a) AbstractC2240a.e(this.f35458a), this.f35459b, this.f35460c);
        }

        public C0624b b(p243s0.a aVar) {
            this.f35458a = aVar;
            return this;
        }
    }

    public b(p243s0.a aVar, long j10, int i10) {
        AbstractC2240a.h(j10 > 0 || j10 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j10 != -1 && j10 < 2097152) {
            q.h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f35448a = (p243s0.a) AbstractC2240a.e(aVar);
        this.f35449b = j10 == -1 ? Long.MAX_VALUE : j10;
        this.f35450c = i10;
    }

    private void b() {
        OutputStream outputStream = this.f35454g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            N.m(this.f35454g);
            this.f35454g = null;
            File file = (File) N.i(this.f35453f);
            this.f35453f = null;
            this.f35448a.h(file, this.f35455h);
        } catch (Throwable th) {
            N.m(this.f35454g);
            this.f35454g = null;
            File file2 = (File) N.i(this.f35453f);
            this.f35453f = null;
            file2.delete();
            throw th;
        }
    }

    private void c(k kVar) {
        long j10 = kVar.f34938h;
        this.f35453f = this.f35448a.a((String) N.i(kVar.f34939i), kVar.f34937g + this.f35456i, j10 != -1 ? Math.min(j10 - this.f35456i, this.f35452e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f35453f);
        if (this.f35450c > 0) {
            q qVar = this.f35457j;
            if (qVar == null) {
                this.f35457j = new q(fileOutputStream, this.f35450c);
            } else {
                qVar.a(fileOutputStream);
            }
            this.f35454g = this.f35457j;
        } else {
            this.f35454g = fileOutputStream;
        }
        this.f35455h = 0L;
    }

    @Override // p230r0.f
    public void a(k kVar) throws a {
        AbstractC2240a.e(kVar.f34939i);
        if (kVar.f34938h == -1 && kVar.d(2)) {
            this.f35451d = null;
            return;
        }
        this.f35451d = kVar;
        this.f35452e = kVar.d(4) ? this.f35449b : Long.MAX_VALUE;
        this.f35456i = 0L;
        try {
            c(kVar);
        } catch (IOException e10) {
            throw new a(e10);
        }
    }

    @Override // p230r0.f
    public void close() throws a {
        if (this.f35451d == null) {
            return;
        }
        try {
            b();
        } catch (IOException e10) {
            throw new a(e10);
        }
    }

    @Override // p230r0.f
    public void n(byte[] bArr, int i10, int i11) throws a {
        k kVar = this.f35451d;
        if (kVar == null) {
            return;
        }
        int i12 = 0;
        while (i12 < i11) {
            try {
                if (this.f35455h == this.f35452e) {
                    b();
                    c(kVar);
                }
                int iMin = (int) Math.min(i11 - i12, this.f35452e - this.f35455h);
                ((OutputStream) N.i(this.f35454g)).write(bArr, i10 + i12, iMin);
                i12 += iMin;
                long j10 = iMin;
                this.f35455h += j10;
                this.f35456i += j10;
            } catch (IOException e10) {
                throw new a(e10);
            }
        }
    }
}
