package Y1;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9683c;

    public i(String workSpecId, int i10, int i11) {
        kotlin.jvm.internal.q.g(workSpecId, "workSpecId");
        this.f9681a = workSpecId;
        this.f9682b = i10;
        this.f9683c = i11;
    }

    public final int a() {
        return this.f9682b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.q.b(this.f9681a, iVar.f9681a) && this.f9682b == iVar.f9682b && this.f9683c == iVar.f9683c;
    }

    public int hashCode() {
        return (((this.f9681a.hashCode() * 31) + Integer.hashCode(this.f9682b)) * 31) + Integer.hashCode(this.f9683c);
    }

    public String toString() {
        return "SystemIdInfo(workSpecId=" + this.f9681a + ", generation=" + this.f9682b + ", systemId=" + this.f9683c + ')';
    }
}
