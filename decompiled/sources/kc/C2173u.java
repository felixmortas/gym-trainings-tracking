package kc;

/* JADX INFO: renamed from: kc.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2173u extends C2166m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f30979c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2173u(InterfaceC2178z writer, boolean z10) {
        super(writer);
        kotlin.jvm.internal.q.g(writer, "writer");
        this.f30979c = z10;
    }

    @Override // kc.C2166m
    public void e(byte b10) {
        boolean z10 = this.f30979c;
        String strF = p293vb.x.f(p293vb.x.b(b10));
        if (z10) {
            n(strF);
        } else {
            k(strF);
        }
    }

    @Override // kc.C2166m
    public void i(int i10) {
        boolean z10 = this.f30979c;
        int iB = p293vb.z.b(i10);
        if (z10) {
            n(Long.toString(((long) iB) & 4294967295L, 10));
        } else {
            k(Long.toString(((long) iB) & 4294967295L, 10));
        }
    }

    @Override // kc.C2166m
    public void j(long j10) {
        boolean z10 = this.f30979c;
        long jB = p293vb.B.b(j10);
        if (z10) {
            n(AbstractC2171s.a(jB, 10));
        } else {
            k(AbstractC2172t.a(jB, 10));
        }
    }

    @Override // kc.C2166m
    public void l(short s10) {
        boolean z10 = this.f30979c;
        String strF = p293vb.E.f(p293vb.E.b(s10));
        if (z10) {
            n(strF);
        } else {
            k(strF);
        }
    }
}
