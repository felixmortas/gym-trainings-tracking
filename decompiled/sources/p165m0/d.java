package p165m0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected b.a f31968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected b.a f31969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b.a f31970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f31971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ByteBuffer f31972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f31973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f31974h;

    public d() {
        ByteBuffer byteBuffer = b.f31961a;
        this.f31972f = byteBuffer;
        this.f31973g = byteBuffer;
        b.a aVar = b.a.f31962e;
        this.f31970d = aVar;
        this.f31971e = aVar;
        this.f31968b = aVar;
        this.f31969c = aVar;
    }

    @Override // p165m0.b
    public ByteBuffer a() {
        ByteBuffer byteBuffer = this.f31973g;
        this.f31973g = b.f31961a;
        return byteBuffer;
    }

    @Override // p165m0.b
    public boolean b() {
        return this.f31971e != b.a.f31962e;
    }

    @Override // p165m0.b
    public boolean c() {
        return this.f31974h && this.f31973g == b.f31961a;
    }

    @Override // p165m0.b
    public final b.a d(b.a aVar) {
        this.f31970d = aVar;
        this.f31971e = h(aVar);
        return b() ? this.f31971e : b.a.f31962e;
    }

    @Override // p165m0.b
    public final void f() {
        this.f31974h = true;
        j();
    }

    @Override // p165m0.b
    public final void flush() {
        this.f31973g = b.f31961a;
        this.f31974h = false;
        this.f31968b = this.f31970d;
        this.f31969c = this.f31971e;
        i();
    }

    protected final boolean g() {
        return this.f31973g.hasRemaining();
    }

    protected abstract b.a h(b.a aVar);

    protected final ByteBuffer l(int i10) {
        if (this.f31972f.capacity() < i10) {
            this.f31972f = ByteBuffer.allocateDirect(i10).order(ByteOrder.nativeOrder());
        } else {
            this.f31972f.clear();
        }
        ByteBuffer byteBuffer = this.f31972f;
        this.f31973g = byteBuffer;
        return byteBuffer;
    }

    @Override // p165m0.b
    public final void reset() {
        flush();
        this.f31972f = b.f31961a;
        b.a aVar = b.a.f31962e;
        this.f31970d = aVar;
        this.f31971e = aVar;
        this.f31968b = aVar;
        this.f31969c = aVar;
        k();
    }

    protected void i() {
    }

    protected void j() {
    }

    protected void k() {
    }
}
