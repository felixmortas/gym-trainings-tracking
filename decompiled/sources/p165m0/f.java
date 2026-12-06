package p165m0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class f implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f31998c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f31999d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f32000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b.a f32001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.a f32002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f32003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f32004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f32005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f32006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ShortBuffer f32007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ByteBuffer f32008m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f32009n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f32010o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f32011p;

    public f() {
        b.a aVar = b.a.f31962e;
        this.f32000e = aVar;
        this.f32001f = aVar;
        this.f32002g = aVar;
        this.f32003h = aVar;
        ByteBuffer byteBuffer = b.f31961a;
        this.f32006k = byteBuffer;
        this.f32007l = byteBuffer.asShortBuffer();
        this.f32008m = byteBuffer;
        this.f31997b = -1;
    }

    @Override // p165m0.b
    public final ByteBuffer a() {
        int iK;
        e eVar = this.f32005j;
        if (eVar != null && (iK = eVar.k()) > 0) {
            if (this.f32006k.capacity() < iK) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(iK).order(ByteOrder.nativeOrder());
                this.f32006k = byteBufferOrder;
                this.f32007l = byteBufferOrder.asShortBuffer();
            } else {
                this.f32006k.clear();
                this.f32007l.clear();
            }
            eVar.j(this.f32007l);
            this.f32010o += (long) iK;
            this.f32006k.limit(iK);
            this.f32008m = this.f32006k;
        }
        ByteBuffer byteBuffer = this.f32008m;
        this.f32008m = b.f31961a;
        return byteBuffer;
    }

    @Override // p165m0.b
    public final boolean b() {
        if (this.f32001f.f31963a != -1) {
            return Math.abs(this.f31998c - 1.0f) >= 1.0E-4f || Math.abs(this.f31999d - 1.0f) >= 1.0E-4f || this.f32001f.f31963a != this.f32000e.f31963a;
        }
        return false;
    }

    @Override // p165m0.b
    public final boolean c() {
        if (!this.f32011p) {
            return false;
        }
        e eVar = this.f32005j;
        return eVar == null || eVar.k() == 0;
    }

    @Override // p165m0.b
    public final b.a d(b.a aVar) throws b.C0583b {
        if (aVar.f31965c != 2) {
            throw new b.C0583b(aVar);
        }
        int i10 = this.f31997b;
        if (i10 == -1) {
            i10 = aVar.f31963a;
        }
        this.f32000e = aVar;
        b.a aVar2 = new b.a(i10, aVar.f31964b, 2);
        this.f32001f = aVar2;
        this.f32004i = true;
        return aVar2;
    }

    @Override // p165m0.b
    public final void e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            e eVar = (e) AbstractC2240a.e(this.f32005j);
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.f32009n += (long) iRemaining;
            eVar.t(shortBufferAsShortBuffer);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // p165m0.b
    public final void f() {
        e eVar = this.f32005j;
        if (eVar != null) {
            eVar.s();
        }
        this.f32011p = true;
    }

    @Override // p165m0.b
    public final void flush() {
        if (b()) {
            b.a aVar = this.f32000e;
            this.f32002g = aVar;
            b.a aVar2 = this.f32001f;
            this.f32003h = aVar2;
            if (this.f32004i) {
                this.f32005j = new e(aVar.f31963a, aVar.f31964b, this.f31998c, this.f31999d, aVar2.f31963a);
            } else {
                e eVar = this.f32005j;
                if (eVar != null) {
                    eVar.i();
                }
            }
        }
        this.f32008m = b.f31961a;
        this.f32009n = 0L;
        this.f32010o = 0L;
        this.f32011p = false;
    }

    public final long g(long j10) {
        if (this.f32010o < 1024) {
            return (long) (((double) this.f31998c) * j10);
        }
        long jL = this.f32009n - ((long) ((e) AbstractC2240a.e(this.f32005j)).l());
        int i10 = this.f32003h.f31963a;
        int i11 = this.f32002g.f31963a;
        return i10 == i11 ? N.h1(j10, jL, this.f32010o) : N.h1(j10, jL * ((long) i10), this.f32010o * ((long) i11));
    }

    public final void h(float f10) {
        if (this.f31999d != f10) {
            this.f31999d = f10;
            this.f32004i = true;
        }
    }

    public final void i(float f10) {
        if (this.f31998c != f10) {
            this.f31998c = f10;
            this.f32004i = true;
        }
    }

    @Override // p165m0.b
    public final void reset() {
        this.f31998c = 1.0f;
        this.f31999d = 1.0f;
        b.a aVar = b.a.f31962e;
        this.f32000e = aVar;
        this.f32001f = aVar;
        this.f32002g = aVar;
        this.f32003h = aVar;
        ByteBuffer byteBuffer = b.f31961a;
        this.f32006k = byteBuffer;
        this.f32007l = byteBuffer.asShortBuffer();
        this.f32008m = byteBuffer;
        this.f31997b = -1;
        this.f32004i = false;
        this.f32005j = null;
        this.f32009n = 0L;
        this.f32010o = 0L;
        this.f32011p = false;
    }
}
