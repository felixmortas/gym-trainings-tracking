package vc;

import Cc.C0714e;
import Cc.InterfaceC0715f;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f37084g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Logger f37085h = Logger.getLogger(e.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0715f f37086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0714e f37088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f37089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d.b f37091f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(InterfaceC0715f sink, boolean z10) {
        q.g(sink, "sink");
        this.f37086a = sink;
        this.f37087b = z10;
        C0714e c0714e = new C0714e();
        this.f37088c = c0714e;
        this.f37089d = 16384;
        this.f37091f = new d.b(0, false, c0714e, 3, null);
    }

    private final void b0(int i10, long j10) {
        while (j10 > 0) {
            long jMin = Math.min(this.f37089d, j10);
            j10 -= jMin;
            j(i10, (int) jMin, 9, j10 == 0 ? 4 : 0);
            this.f37086a.J0(this.f37088c, jMin);
        }
    }

    public final synchronized void M(boolean z10, int i10, int i11) {
        if (this.f37090e) {
            throw new IOException("closed");
        }
        j(0, 8, 6, z10 ? 1 : 0);
        this.f37086a.z(i10);
        this.f37086a.z(i11);
        this.f37086a.flush();
    }

    public final synchronized void V(int i10, int i11, List requestHeaders) {
        q.g(requestHeaders, "requestHeaders");
        if (this.f37090e) {
            throw new IOException("closed");
        }
        this.f37091f.g(requestHeaders);
        long jW0 = this.f37088c.W0();
        int iMin = (int) Math.min(((long) this.f37089d) - 4, jW0);
        long j10 = iMin;
        j(i10, iMin + 4, 5, jW0 == j10 ? 4 : 0);
        this.f37086a.z(i11 & ViewDefaults.NUMBER_OF_LINES);
        this.f37086a.J0(this.f37088c, j10);
        if (jW0 > j10) {
            b0(i10, jW0 - j10);
        }
    }

    public final synchronized void X(int i10, b errorCode) {
        q.g(errorCode, "errorCode");
        if (this.f37090e) {
            throw new IOException("closed");
        }
        if (errorCode.b() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        j(i10, 4, 3, 0);
        this.f37086a.z(errorCode.b());
        this.f37086a.flush();
    }

    public final synchronized void Y(m settings) {
        int i10;
        try {
            q.g(settings, "settings");
            if (this.f37090e) {
                throw new IOException("closed");
            }
            int i11 = 0;
            j(0, settings.i() * 6, 4, 0);
            while (i11 < 10) {
                if (settings.f(i11)) {
                    if (i11 != 4) {
                        i10 = i11 != 7 ? i11 : 4;
                    } else {
                        i10 = 3;
                    }
                    this.f37086a.x0(i10);
                    this.f37086a.z(settings.a(i11));
                }
                i11++;
            }
            this.f37086a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(m peerSettings) {
        try {
            q.g(peerSettings, "peerSettings");
            if (this.f37090e) {
                throw new IOException("closed");
            }
            this.f37089d = peerSettings.e(this.f37089d);
            if (peerSettings.b() != -1) {
                this.f37091f.e(peerSettings.b());
            }
            j(0, 0, 4, 1);
            this.f37086a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a0(int i10, long j10) {
        if (this.f37090e) {
            throw new IOException("closed");
        }
        if (j10 == 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j10).toString());
        }
        j(i10, 4, 8, 0);
        this.f37086a.z((int) j10);
        this.f37086a.flush();
    }

    public final synchronized void b() {
        try {
            if (this.f37090e) {
                throw new IOException("closed");
            }
            if (this.f37087b) {
                Logger logger = f37085h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(oc.e.t(">> CONNECTION " + e.f36954b.p(), new Object[0]));
                }
                this.f37086a.H(e.f36954b);
                this.f37086a.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f37090e = true;
        this.f37086a.close();
    }

    public final synchronized void d(boolean z10, int i10, C0714e c0714e, int i11) {
        if (this.f37090e) {
            throw new IOException("closed");
        }
        i(i10, z10 ? 1 : 0, c0714e, i11);
    }

    public final synchronized void flush() {
        if (this.f37090e) {
            throw new IOException("closed");
        }
        this.f37086a.flush();
    }

    public final void i(int i10, int i11, C0714e c0714e, int i12) {
        j(i10, i12, 0, i11);
        if (i12 > 0) {
            InterfaceC0715f interfaceC0715f = this.f37086a;
            q.d(c0714e);
            interfaceC0715f.J0(c0714e, i12);
        }
    }

    public final void j(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        Logger logger = f37085h;
        if (logger.isLoggable(Level.FINE)) {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            logger.fine(e.f36953a.c(false, i14, i15, i16, i17));
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        if (i15 > this.f37089d) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f37089d + ": " + i15).toString());
        }
        if ((Integer.MIN_VALUE & i14) != 0) {
            throw new IllegalArgumentException(("reserved bit set: " + i14).toString());
        }
        oc.e.c0(this.f37086a, i15);
        this.f37086a.G0(i16 & SetSpanOperation.SPAN_MAX_PRIORITY);
        this.f37086a.G0(i17 & SetSpanOperation.SPAN_MAX_PRIORITY);
        this.f37086a.z(Integer.MAX_VALUE & i14);
    }

    public final synchronized void k(int i10, b errorCode, byte[] debugData) {
        try {
            q.g(errorCode, "errorCode");
            q.g(debugData, "debugData");
            if (this.f37090e) {
                throw new IOException("closed");
            }
            if (errorCode.b() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            j(0, debugData.length + 8, 7, 0);
            this.f37086a.z(i10);
            this.f37086a.z(errorCode.b());
            if (!(debugData.length == 0)) {
                this.f37086a.e0(debugData);
            }
            this.f37086a.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(boolean z10, int i10, List headerBlock) {
        q.g(headerBlock, "headerBlock");
        if (this.f37090e) {
            throw new IOException("closed");
        }
        this.f37091f.g(headerBlock);
        long jW0 = this.f37088c.W0();
        long jMin = Math.min(this.f37089d, jW0);
        int i11 = jW0 == jMin ? 4 : 0;
        if (z10) {
            i11 |= 1;
        }
        j(i10, (int) jMin, 1, i11);
        this.f37086a.J0(this.f37088c, jMin);
        if (jW0 > jMin) {
            b0(i10, jW0 - jMin);
        }
    }

    public final int v() {
        return this.f37089d;
    }
}
