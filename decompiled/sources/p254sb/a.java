package p254sb;

/* JADX INFO: loaded from: classes2.dex */
final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f35709c;

    a(boolean z10) {
        this.f35709c = z10;
    }

    @Override // p254sb.c
    public boolean c() {
        return this.f35709c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof c) && this.f35709c == ((c) obj).c();
    }

    public int hashCode() {
        return (this.f35709c ? 1231 : 1237) ^ 1000003;
    }

    public String toString() {
        return "TracerConfig{enabled=" + this.f35709c + "}";
    }
}
