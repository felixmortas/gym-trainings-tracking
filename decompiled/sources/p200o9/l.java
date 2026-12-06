package p200o9;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33462d;

    public l(int i10, int i11, int i12, boolean z10) {
        this.f33459a = i10;
        this.f33460b = i11;
        this.f33461c = i12;
        this.f33462d = z10;
    }

    public final int a() {
        return this.f33460b;
    }

    public final int b() {
        return this.f33461c;
    }

    public final boolean c() {
        return this.f33462d;
    }

    public final int d() {
        return this.f33459a;
    }

    public final void e(boolean z10) {
        this.f33462d = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f33459a == lVar.f33459a && this.f33460b == lVar.f33460b && this.f33461c == lVar.f33461c && this.f33462d == lVar.f33462d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f33459a) * 31) + Integer.hashCode(this.f33460b)) * 31) + Integer.hashCode(this.f33461c)) * 31) + Boolean.hashCode(this.f33462d);
    }

    public String toString() {
        return "KeyboardAnimationCallbackConfig(persistentInsetTypes=" + this.f33459a + ", deferredInsetTypes=" + this.f33460b + ", dispatchMode=" + this.f33461c + ", hasTranslucentNavigationBar=" + this.f33462d + ")";
    }
}
