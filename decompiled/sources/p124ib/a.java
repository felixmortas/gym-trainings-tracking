package p124ib;

/* JADX INFO: loaded from: classes2.dex */
final class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f29647c;

    a(boolean z10) {
        this.f29647c = z10;
    }

    @Override // p124ib.b
    public boolean c() {
        return this.f29647c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof b) && this.f29647c == ((b) obj).c();
    }

    public int hashCode() {
        return (this.f29647c ? 1231 : 1237) ^ 1000003;
    }

    public String toString() {
        return "MeterConfig{enabled=" + this.f29647c + "}";
    }
}
