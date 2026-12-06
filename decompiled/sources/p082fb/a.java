package p082fb;

/* JADX INFO: loaded from: classes2.dex */
final class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28111c;

    a(boolean z10) {
        this.f28111c = z10;
    }

    @Override // p082fb.b
    public boolean c() {
        return this.f28111c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof b) && this.f28111c == ((b) obj).c();
    }

    public int hashCode() {
        return (this.f28111c ? 1231 : 1237) ^ 1000003;
    }

    public String toString() {
        return "LoggerConfig{enabled=" + this.f28111c + "}";
    }
}
