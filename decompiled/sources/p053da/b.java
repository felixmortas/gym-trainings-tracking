package p053da;

import p095ga.l;
import p095ga.n;

/* JADX INFO: loaded from: classes2.dex */
final class b extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f27516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f27517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f27518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f27519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f27520g;

    b(String str, String str2, l lVar, n nVar, boolean z10, boolean z11) {
        if (str == null) {
            throw new NullPointerException("Null traceId");
        }
        this.f27515b = str;
        if (str2 == null) {
            throw new NullPointerException("Null spanId");
        }
        this.f27516c = str2;
        if (lVar == null) {
            throw new NullPointerException("Null traceFlags");
        }
        this.f27517d = lVar;
        if (nVar == null) {
            throw new NullPointerException("Null traceState");
        }
        this.f27518e = nVar;
        this.f27519f = z10;
        this.f27520g = z11;
    }

    @Override // p095ga.i
    public boolean b() {
        return this.f27519f;
    }

    @Override // p095ga.i
    public n c() {
        return this.f27518e;
    }

    @Override // p095ga.i
    public l d() {
        return this.f27517d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f27515b.equals(iVar.g()) && this.f27516c.equals(iVar.f()) && this.f27517d.equals(iVar.d()) && this.f27518e.equals(iVar.c()) && this.f27519f == iVar.b() && this.f27520g == iVar.j()) {
                return true;
            }
        }
        return false;
    }

    @Override // p095ga.i
    public String f() {
        return this.f27516c;
    }

    @Override // p095ga.i
    public String g() {
        return this.f27515b;
    }

    public int hashCode() {
        return ((((((((((this.f27515b.hashCode() ^ 1000003) * 1000003) ^ this.f27516c.hashCode()) * 1000003) ^ this.f27517d.hashCode()) * 1000003) ^ this.f27518e.hashCode()) * 1000003) ^ (this.f27519f ? 1231 : 1237)) * 1000003) ^ (this.f27520g ? 1231 : 1237);
    }

    @Override // p053da.i
    public boolean j() {
        return this.f27520g;
    }

    public String toString() {
        return "ImmutableSpanContext{traceId=" + this.f27515b + ", spanId=" + this.f27516c + ", traceFlags=" + this.f27517d + ", traceState=" + this.f27518e + ", remote=" + this.f27519f + ", valid=" + this.f27520g + "}";
    }
}
