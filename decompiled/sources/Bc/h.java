package Bc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0715f;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0715f f856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Random f857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0714e f861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0714e f862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final byte[] f865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C0714e.a f866l;

    public h(boolean z10, InterfaceC0715f sink, Random random, boolean z11, boolean z12, long j10) {
        q.g(sink, "sink");
        q.g(random, "random");
        this.f855a = z10;
        this.f856b = sink;
        this.f857c = random;
        this.f858d = z11;
        this.f859e = z12;
        this.f860f = j10;
        this.f861g = new C0714e();
        this.f862h = sink.g();
        this.f865k = z10 ? new byte[4] : null;
        this.f866l = z10 ? new C0714e.a() : null;
    }

    private final void b(int i10, C0717h c0717h) throws IOException {
        if (this.f863i) {
            throw new IOException("closed");
        }
        int iH = c0717h.H();
        if (iH > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f862h.G0(i10 | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
        if (this.f855a) {
            this.f862h.G0(iH | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            Random random = this.f857c;
            byte[] bArr = this.f865k;
            q.d(bArr);
            random.nextBytes(bArr);
            this.f862h.e0(this.f865k);
            if (iH > 0) {
                long jW0 = this.f862h.W0();
                this.f862h.H(c0717h);
                C0714e c0714e = this.f862h;
                C0714e.a aVar = this.f866l;
                q.d(aVar);
                c0714e.B0(aVar);
                this.f866l.j(jW0);
                f.f838a.b(this.f866l, this.f865k);
                this.f866l.close();
            }
        } else {
            this.f862h.G0(iH);
            this.f862h.H(c0717h);
        }
        this.f856b.flush();
    }

    public final void a(int i10, C0717h c0717h) {
        C0717h c0717hU0 = C0717h.f1453e;
        if (i10 != 0 || c0717h != null) {
            if (i10 != 0) {
                f.f838a.c(i10);
            }
            C0714e c0714e = new C0714e();
            c0714e.x0(i10);
            if (c0717h != null) {
                c0714e.H(c0717h);
            }
            c0717hU0 = c0714e.U0();
        }
        try {
            b(8, c0717hU0);
        } finally {
            this.f863i = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        a aVar = this.f864j;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void d(int i10, C0717h data) throws IOException {
        q.g(data, "data");
        if (this.f863i) {
            throw new IOException("closed");
        }
        this.f861g.H(data);
        int i11 = i10 | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        if (this.f858d && data.H() >= this.f860f) {
            a aVar = this.f864j;
            if (aVar == null) {
                aVar = new a(this.f859e);
                this.f864j = aVar;
            }
            aVar.a(this.f861g);
            i11 = i10 | 192;
        }
        long jW0 = this.f861g.W0();
        this.f862h.G0(i11);
        int i12 = this.f855a ? CipherStorageKeystoreAesGcm.IV.TAG_LENGTH : 0;
        if (jW0 <= 125) {
            this.f862h.G0(i12 | ((int) jW0));
        } else if (jW0 <= 65535) {
            this.f862h.G0(i12 | 126);
            this.f862h.x0((int) jW0);
        } else {
            this.f862h.G0(i12 | 127);
            this.f862h.x1(jW0);
        }
        if (this.f855a) {
            Random random = this.f857c;
            byte[] bArr = this.f865k;
            q.d(bArr);
            random.nextBytes(bArr);
            this.f862h.e0(this.f865k);
            if (jW0 > 0) {
                C0714e c0714e = this.f861g;
                C0714e.a aVar2 = this.f866l;
                q.d(aVar2);
                c0714e.B0(aVar2);
                this.f866l.j(0L);
                f.f838a.b(this.f866l, this.f865k);
                this.f866l.close();
            }
        }
        this.f862h.J0(this.f861g, jW0);
        this.f856b.f();
    }

    public final void i(C0717h payload) {
        q.g(payload, "payload");
        b(9, payload);
    }

    public final void j(C0717h payload) throws IOException {
        q.g(payload, "payload");
        b(10, payload);
    }
}
