package Tb;

/* JADX INFO: renamed from: Tb.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0923d0 implements InterfaceC0947p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7732a;

    public C0923d0(boolean z10) {
        this.f7732a = z10;
    }

    @Override // Tb.InterfaceC0947p0
    public boolean b() {
        return this.f7732a;
    }

    @Override // Tb.InterfaceC0947p0
    public H0 c() {
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(b() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }
}
