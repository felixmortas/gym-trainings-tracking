package vc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0716g;
import Cc.X;
import Cc.Y;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f37044e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f37045f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0716g f37046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f37048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d.a f37049d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Logger a() {
            return h.f37045f;
        }

        public final int b(int i10, int i11, int i12) throws IOException {
            if ((i11 & 8) != 0) {
                i10--;
            }
            if (i12 <= i10) {
                return i10 - i12;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i12 + " > remaining length " + i10);
        }

        private a() {
        }
    }

    public interface c {
        void a(boolean z10, m mVar);

        void b(boolean z10, int i10, int i11, List list);

        void c(int i10, long j10);

        void d(boolean z10, int i10, InterfaceC0716g interfaceC0716g, int i11);

        void f(int i10, int i11, List list);

        void h();

        void i(int i10, vc.b bVar);

        void j(int i10, vc.b bVar, C0717h c0717h);

        void k(boolean z10, int i10, int i11);

        void l(int i10, int i11, int i12, boolean z10);
    }

    static {
        Logger logger = Logger.getLogger(e.class.getName());
        q.f(logger, "getLogger(Http2::class.java.name)");
        f37045f = logger;
    }

    public h(InterfaceC0716g source, boolean z10) {
        q.g(source, "source");
        this.f37046a = source;
        this.f37047b = z10;
        b bVar = new b(source);
        this.f37048c = bVar;
        this.f37049d = new d.a(bVar, 4096, 0, 4, null);
    }

    private final void M(c cVar, int i10) {
        int i11 = this.f37046a.readInt();
        cVar.l(i10, i11 & ViewDefaults.NUMBER_OF_LINES, oc.e.d(this.f37046a.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY) + 1, (Integer.MIN_VALUE & i11) != 0);
    }

    private final void V(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 == 5) {
            if (i12 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            M(cVar, i12);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i10 + " != 5");
        }
    }

    private final void X(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iD = (i11 & 8) != 0 ? oc.e.d(this.f37046a.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY) : 0;
        cVar.f(i12, this.f37046a.readInt() & ViewDefaults.NUMBER_OF_LINES, k(f37044e.b(i10 - 4, i11, iD), iD, i11, i12));
    }

    private final void Y(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i10 + " != 4");
        }
        if (i12 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i13 = this.f37046a.readInt();
        vc.b bVarA = vc.b.f36905b.a(i13);
        if (bVarA != null) {
            cVar.i(i12, bVarA);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i13);
    }

    private final void a0(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i11 & 1) != 0) {
            if (i10 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.h();
            return;
        }
        if (i10 % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i10);
        }
        m mVar = new m();
        Ob.e eVarO = Ob.k.o(Ob.k.q(0, i10), 6);
        int iE = eVarO.e();
        int iF = eVarO.f();
        int iG = eVarO.g();
        if ((iG > 0 && iE <= iF) || (iG < 0 && iF <= iE)) {
            while (true) {
                int iE2 = oc.e.e(this.f37046a.readShort(), 65535);
                int i13 = this.f37046a.readInt();
                if (iE2 != 2) {
                    if (iE2 == 3) {
                        iE2 = 4;
                    } else if (iE2 != 4) {
                        if (iE2 == 5 && (i13 < 16384 || i13 > 16777215)) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i13);
                        }
                    } else {
                        if (i13 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iE2 = 7;
                    }
                } else if (i13 != 0 && i13 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                mVar.h(iE2, i13);
                if (iE != iF) {
                    iE += iG;
                }
            }
        }
        cVar.a(false, mVar);
    }

    private final void b0(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i10);
        }
        long jF = oc.e.f(this.f37046a.readInt(), 2147483647L);
        if (jF == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.c(i12, jF);
    }

    private final void i(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        if ((i11 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iD = (i11 & 8) != 0 ? oc.e.d(this.f37046a.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY) : 0;
        cVar.d(z10, i12, this.f37046a, f37044e.b(i10, i11, iD));
        this.f37046a.skip(iD);
    }

    private final void j(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i13 = this.f37046a.readInt();
        int i14 = this.f37046a.readInt();
        int i15 = i10 - 8;
        vc.b bVarA = vc.b.f36905b.a(i14);
        if (bVarA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i14);
        }
        C0717h c0717hV0 = C0717h.f1453e;
        if (i15 > 0) {
            c0717hV0 = this.f37046a.v0(i15);
        }
        cVar.j(i13, bVarA, c0717hV0);
    }

    private final List k(int i10, int i11, int i12, int i13) throws IOException {
        this.f37048c.i(i10);
        b bVar = this.f37048c;
        bVar.j(bVar.a());
        this.f37048c.k(i11);
        this.f37048c.d(i12);
        this.f37048c.o(i13);
        this.f37049d.k();
        return this.f37049d.e();
    }

    private final void o(c cVar, int i10, int i11, int i12) throws IOException {
        if (i12 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z10 = (i11 & 1) != 0;
        int iD = (i11 & 8) != 0 ? oc.e.d(this.f37046a.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY) : 0;
        if ((i11 & 32) != 0) {
            M(cVar, i12);
            i10 -= 5;
        }
        cVar.b(z10, i12, -1, k(f37044e.b(i10, i11, iD), iD, i11, i12));
    }

    private final void v(c cVar, int i10, int i11, int i12) throws IOException {
        if (i10 != 8) {
            throw new IOException("TYPE_PING length != 8: " + i10);
        }
        if (i12 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.k((i11 & 1) != 0, this.f37046a.readInt(), this.f37046a.readInt());
    }

    public final boolean b(boolean z10, c handler) throws IOException {
        q.g(handler, "handler");
        try {
            this.f37046a.l0(9L);
            int iK = oc.e.K(this.f37046a);
            if (iK > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iK);
            }
            int iD = oc.e.d(this.f37046a.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY);
            int iD2 = oc.e.d(this.f37046a.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY);
            int i10 = this.f37046a.readInt() & ViewDefaults.NUMBER_OF_LINES;
            Logger logger = f37045f;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(e.f36953a.c(true, i10, iK, iD, iD2));
            }
            if (z10 && iD != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + e.f36953a.b(iD));
            }
            switch (iD) {
                case 0:
                    i(handler, iK, iD2, i10);
                    return true;
                case 1:
                    o(handler, iK, iD2, i10);
                    return true;
                case 2:
                    V(handler, iK, iD2, i10);
                    return true;
                case 3:
                    Y(handler, iK, iD2, i10);
                    return true;
                case 4:
                    a0(handler, iK, iD2, i10);
                    return true;
                case 5:
                    X(handler, iK, iD2, i10);
                    return true;
                case 6:
                    v(handler, iK, iD2, i10);
                    return true;
                case 7:
                    j(handler, iK, iD2, i10);
                    return true;
                case 8:
                    b0(handler, iK, iD2, i10);
                    return true;
                default:
                    this.f37046a.skip(iK);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f37046a.close();
    }

    public final void d(c handler) throws IOException {
        q.g(handler, "handler");
        if (this.f37047b) {
            if (!b(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        InterfaceC0716g interfaceC0716g = this.f37046a;
        C0717h c0717h = e.f36954b;
        C0717h c0717hV0 = interfaceC0716g.v0(c0717h.H());
        Logger logger = f37045f;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(oc.e.t("<< CONNECTION " + c0717hV0.p(), new Object[0]));
        }
        if (q.b(c0717h, c0717hV0)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + c0717hV0.N());
    }

    public static final class b implements X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0716g f37050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f37051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f37052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f37053d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f37054e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f37055f;

        public b(InterfaceC0716g source) {
            q.g(source, "source");
            this.f37050a = source;
        }

        private final void b() throws IOException {
            int i10 = this.f37053d;
            int iK = oc.e.K(this.f37050a);
            this.f37054e = iK;
            this.f37051b = iK;
            int iD = oc.e.d(this.f37050a.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY);
            this.f37052c = oc.e.d(this.f37050a.readByte(), SetSpanOperation.SPAN_MAX_PRIORITY);
            a aVar = h.f37044e;
            if (aVar.a().isLoggable(Level.FINE)) {
                aVar.a().fine(e.f36953a.c(true, this.f37053d, this.f37051b, iD, this.f37052c));
            }
            int i11 = this.f37050a.readInt() & ViewDefaults.NUMBER_OF_LINES;
            this.f37053d = i11;
            if (iD == 9) {
                if (i11 != i10) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iD + " != TYPE_CONTINUATION");
            }
        }

        public final int a() {
            return this.f37054e;
        }

        public final void d(int i10) {
            this.f37052c = i10;
        }

        public final void i(int i10) {
            this.f37054e = i10;
        }

        public final void j(int i10) {
            this.f37051b = i10;
        }

        public final void k(int i10) {
            this.f37055f = i10;
        }

        public final void o(int i10) {
            this.f37053d = i10;
        }

        @Override // Cc.X
        public long read(C0714e sink, long j10) throws IOException {
            q.g(sink, "sink");
            while (true) {
                int i10 = this.f37054e;
                if (i10 != 0) {
                    long j11 = this.f37050a.read(sink, Math.min(j10, i10));
                    if (j11 == -1) {
                        return -1L;
                    }
                    this.f37054e -= (int) j11;
                    return j11;
                }
                this.f37050a.skip(this.f37055f);
                this.f37055f = 0;
                if ((this.f37052c & 4) != 0) {
                    return -1L;
                }
                b();
            }
        }

        @Override // Cc.X
        public Y timeout() {
            return this.f37050a.timeout();
        }

        @Override // Cc.X, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
