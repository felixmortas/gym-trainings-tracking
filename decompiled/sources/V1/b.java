package V1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f8588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f8589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8591d;

    public b(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f8588a = z10;
        this.f8589b = z11;
        this.f8590c = z12;
        this.f8591d = z13;
    }

    public final boolean a() {
        return this.f8588a;
    }

    public final boolean b() {
        return this.f8590c;
    }

    public final boolean c() {
        return this.f8591d;
    }

    public final boolean d() {
        return this.f8589b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8588a == bVar.f8588a && this.f8589b == bVar.f8589b && this.f8590c == bVar.f8590c && this.f8591d == bVar.f8591d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        boolean z10 = this.f8588a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = r10 * 31;
        boolean z11 = this.f8589b;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (i10 + r11) * 31;
        boolean z12 = this.f8590c;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i12 = (i11 + r12) * 31;
        boolean z13 = this.f8591d;
        return i12 + (z13 ? 1 : z13);
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.f8588a + ", isValidated=" + this.f8589b + ", isMetered=" + this.f8590c + ", isNotRoaming=" + this.f8591d + ')';
    }
}
