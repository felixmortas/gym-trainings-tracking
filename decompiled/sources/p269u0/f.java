package p269u0;

import java.nio.ByteBuffer;
import p152l0.C2212t;
import p152l0.y;

/* JADX INFO: loaded from: classes.dex */
public class f extends p269u0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2212t f36087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f36088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f36089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f36091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteBuffer f36092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f36094i;

    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f36096b;

        public a(int i10, int i11) {
            super("Buffer too small (" + i10 + " < " + i11 + ")");
            this.f36095a = i10;
            this.f36096b = i11;
        }
    }

    static {
        y.a("media3.decoder");
    }

    public f(int i10) {
        this(i10, 0);
    }

    private ByteBuffer q(int i10) {
        int i11 = this.f36093h;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f36089d;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    public static f u() {
        return new f(0);
    }

    @Override // p269u0.a
    public void g() {
        super.g();
        ByteBuffer byteBuffer = this.f36089d;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f36092g;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f36090e = false;
    }

    public void r(int i10) {
        int i11 = i10 + this.f36094i;
        ByteBuffer byteBuffer = this.f36089d;
        if (byteBuffer == null) {
            this.f36089d = q(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f36089d = byteBuffer;
            return;
        }
        ByteBuffer byteBufferQ = q(i12);
        byteBufferQ.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferQ.put(byteBuffer);
        }
        this.f36089d = byteBufferQ;
    }

    public final void s() {
        ByteBuffer byteBuffer = this.f36089d;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f36092g;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final boolean t() {
        return h(1073741824);
    }

    public void w(int i10) {
        ByteBuffer byteBuffer = this.f36092g;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f36092g = ByteBuffer.allocate(i10);
        } else {
            this.f36092g.clear();
        }
    }

    public f(int i10, int i11) {
        this.f36088c = new c();
        this.f36093h = i10;
        this.f36094i = i11;
    }
}
