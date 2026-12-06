package kc;

/* JADX INFO: renamed from: kc.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2166m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC2178z f30976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30977b;

    public C2166m(InterfaceC2178z writer) {
        kotlin.jvm.internal.q.g(writer, "writer");
        this.f30976a = writer;
        this.f30977b = true;
    }

    public final boolean a() {
        return this.f30977b;
    }

    public void b() {
        this.f30977b = true;
    }

    public void c() {
        this.f30977b = false;
    }

    public void d() {
        this.f30977b = false;
    }

    public void e(byte b10) {
        this.f30976a.c(b10);
    }

    public final void f(char c10) {
        this.f30976a.a(c10);
    }

    public void g(double d10) {
        this.f30976a.d(String.valueOf(d10));
    }

    public void h(float f10) {
        this.f30976a.d(String.valueOf(f10));
    }

    public void i(int i10) {
        this.f30976a.c(i10);
    }

    public void j(long j10) {
        this.f30976a.c(j10);
    }

    public final void k(String v10) {
        kotlin.jvm.internal.q.g(v10, "v");
        this.f30976a.d(v10);
    }

    public void l(short s10) {
        this.f30976a.c(s10);
    }

    public void m(boolean z10) {
        this.f30976a.d(String.valueOf(z10));
    }

    public void n(String value) {
        kotlin.jvm.internal.q.g(value, "value");
        this.f30976a.b(value);
    }

    protected final void o(boolean z10) {
        this.f30977b = z10;
    }

    public void p() {
    }

    public void q() {
    }
}
