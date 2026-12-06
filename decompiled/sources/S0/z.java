package S0;

/* JADX INFO: loaded from: classes.dex */
public abstract class z implements InterfaceC0885q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0885q f6790a;

    public z(InterfaceC0885q interfaceC0885q) {
        this.f6790a = interfaceC0885q;
    }

    @Override // S0.InterfaceC0885q
    public int b(int i10) {
        return this.f6790a.b(i10);
    }

    @Override // S0.InterfaceC0885q
    public boolean c(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f6790a.c(bArr, i10, i11, z10);
    }

    @Override // S0.InterfaceC0885q
    public void e() {
        this.f6790a.e();
    }

    @Override // S0.InterfaceC0885q
    public boolean f(byte[] bArr, int i10, int i11, boolean z10) {
        return this.f6790a.f(bArr, i10, i11, z10);
    }

    @Override // S0.InterfaceC0885q
    public long g() {
        return this.f6790a.g();
    }

    @Override // S0.InterfaceC0885q
    public long getLength() {
        return this.f6790a.getLength();
    }

    @Override // S0.InterfaceC0885q
    public long getPosition() {
        return this.f6790a.getPosition();
    }

    @Override // S0.InterfaceC0885q
    public void h(int i10) {
        this.f6790a.h(i10);
    }

    @Override // S0.InterfaceC0885q
    public int i(byte[] bArr, int i10, int i11) {
        return this.f6790a.i(bArr, i10, i11);
    }

    @Override // S0.InterfaceC0885q
    public void j(int i10) {
        this.f6790a.j(i10);
    }

    @Override // S0.InterfaceC0885q
    public boolean k(int i10, boolean z10) {
        return this.f6790a.k(i10, z10);
    }

    @Override // S0.InterfaceC0885q
    public void n(byte[] bArr, int i10, int i11) {
        this.f6790a.n(bArr, i10, i11);
    }

    @Override // S0.InterfaceC0885q, p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) {
        return this.f6790a.read(bArr, i10, i11);
    }

    @Override // S0.InterfaceC0885q
    public void readFully(byte[] bArr, int i10, int i11) {
        this.f6790a.readFully(bArr, i10, i11);
    }
}
