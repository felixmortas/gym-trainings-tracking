package Bc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0716g;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0716g f840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f844f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f845g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f846h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f847i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f848j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f849k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C0714e f850l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C0714e f851m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f852n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final byte[] f853o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final C0714e.a f854p;

    public interface a {
        void a(String str);

        void c(C0717h c0717h);

        void e(C0717h c0717h);

        void f(C0717h c0717h);

        void g(int i10, String str);
    }

    public g(boolean z10, InterfaceC0716g source, a frameCallback, boolean z11, boolean z12) {
        q.g(source, "source");
        q.g(frameCallback, "frameCallback");
        this.f839a = z10;
        this.f840b = source;
        this.f841c = frameCallback;
        this.f842d = z11;
        this.f843e = z12;
        this.f850l = new C0714e();
        this.f851m = new C0714e();
        this.f853o = z10 ? null : new byte[4];
        this.f854p = z10 ? null : new C0714e.a();
    }

    private final void b() throws ProtocolException, EOFException {
        short s10;
        String strC1;
        long j10 = this.f846h;
        if (j10 > 0) {
            this.f840b.t0(this.f850l, j10);
            if (!this.f839a) {
                C0714e c0714e = this.f850l;
                C0714e.a aVar = this.f854p;
                q.d(aVar);
                c0714e.B0(aVar);
                this.f854p.j(0L);
                f fVar = f.f838a;
                C0714e.a aVar2 = this.f854p;
                byte[] bArr = this.f853o;
                q.d(bArr);
                fVar.b(aVar2, bArr);
                this.f854p.close();
            }
        }
        switch (this.f845g) {
            case 8:
                long jW0 = this.f850l.W0();
                if (jW0 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (jW0 != 0) {
                    s10 = this.f850l.readShort();
                    strC1 = this.f850l.c1();
                    String strA = f.f838a.a(s10);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s10 = 1005;
                    strC1 = "";
                }
                this.f841c.g(s10, strC1);
                this.f844f = true;
                return;
            case Spacing.BLOCK /* 9 */:
                this.f841c.f(this.f850l.U0());
                return;
            case Spacing.BLOCK_END /* 10 */:
                this.f841c.c(this.f850l.U0());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + oc.e.R(this.f845g));
        }
    }

    private final void d() throws IOException {
        boolean z10;
        if (this.f844f) {
            throw new IOException("closed");
        }
        long jH = this.f840b.timeout().h();
        this.f840b.timeout().b();
        try {
            int iD = oc.e.d(this.f840b.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY);
            this.f840b.timeout().g(jH, TimeUnit.NANOSECONDS);
            int i10 = iD & 15;
            this.f845g = i10;
            boolean z11 = (iD & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
            this.f847i = z11;
            boolean z12 = (iD & 8) != 0;
            this.f848j = z12;
            if (z12 && !z11) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z13 = (iD & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z13) {
                    z10 = false;
                } else {
                    if (!this.f842d) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z10 = true;
                }
                this.f849k = z10;
            } else if (z13) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iD & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iD & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iD2 = oc.e.d(this.f840b.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY);
            boolean z14 = (iD2 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
            if (z14 == this.f839a) {
                throw new ProtocolException(this.f839a ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j10 = iD2 & 127;
            this.f846h = j10;
            if (j10 == 126) {
                this.f846h = oc.e.e(this.f840b.readShort(), 65535);
            } else if (j10 == 127) {
                long j11 = this.f840b.readLong();
                this.f846h = j11;
                if (j11 < 0) {
                    throw new ProtocolException("Frame length 0x" + oc.e.S(this.f846h) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f848j && this.f846h > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z14) {
                InterfaceC0716g interfaceC0716g = this.f840b;
                byte[] bArr = this.f853o;
                q.d(bArr);
                interfaceC0716g.readFully(bArr);
            }
        } catch (Throwable th) {
            this.f840b.timeout().g(jH, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void i() throws IOException {
        while (!this.f844f) {
            long j10 = this.f846h;
            if (j10 > 0) {
                this.f840b.t0(this.f851m, j10);
                if (!this.f839a) {
                    C0714e c0714e = this.f851m;
                    C0714e.a aVar = this.f854p;
                    q.d(aVar);
                    c0714e.B0(aVar);
                    this.f854p.j(this.f851m.W0() - this.f846h);
                    f fVar = f.f838a;
                    C0714e.a aVar2 = this.f854p;
                    byte[] bArr = this.f853o;
                    q.d(bArr);
                    fVar.b(aVar2, bArr);
                    this.f854p.close();
                }
            }
            if (this.f847i) {
                return;
            }
            k();
            if (this.f845g != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + oc.e.R(this.f845g));
            }
        }
        throw new IOException("closed");
    }

    private final void j() throws IOException {
        int i10 = this.f845g;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException("Unknown opcode: " + oc.e.R(i10));
        }
        i();
        if (this.f849k) {
            c cVar = this.f852n;
            if (cVar == null) {
                cVar = new c(this.f843e);
                this.f852n = cVar;
            }
            cVar.a(this.f851m);
        }
        if (i10 == 1) {
            this.f841c.a(this.f851m.c1());
        } else {
            this.f841c.e(this.f851m.U0());
        }
    }

    private final void k() throws IOException {
        while (!this.f844f) {
            d();
            if (!this.f848j) {
                return;
            } else {
                b();
            }
        }
    }

    public final void a() {
        d();
        if (this.f848j) {
            b();
        } else {
            j();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c cVar = this.f852n;
        if (cVar != null) {
            cVar.close();
        }
    }
}
