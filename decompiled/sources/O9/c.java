package O9;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5517c;

    public c(int i10, int i11, int i12) {
        this.f5515a = i10;
        this.f5516b = i11;
        this.f5517c = i12;
    }

    public int a() {
        return this.f5516b;
    }

    public int b() {
        return this.f5517c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f5515a == cVar.f5515a && this.f5516b == cVar.f5516b && this.f5517c == cVar.f5517c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f5515a * 31) + this.f5516b) * 31) + this.f5517c;
    }
}
