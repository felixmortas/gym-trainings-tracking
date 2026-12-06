package p267tb;

/* JADX INFO: loaded from: classes2.dex */
final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f36034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f36035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f36036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f36037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f36038e;

    c(e eVar, e eVar2, e eVar3, e eVar4, e eVar5) {
        this.f36034a = eVar;
        this.f36035b = eVar2 == null ? e.b() : eVar2;
        this.f36036c = eVar3 == null ? e.a() : eVar3;
        this.f36037d = eVar4 == null ? e.b() : eVar4;
        this.f36038e = eVar5 == null ? e.a() : eVar5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f36034a.equals(cVar.f36034a) && this.f36035b.equals(cVar.f36035b) && this.f36036c.equals(cVar.f36036c) && this.f36037d.equals(cVar.f36037d) && this.f36038e.equals(cVar.f36038e);
    }

    @Override // p267tb.e
    public String getDescription() {
        return String.format("ParentBased{root:%s,remoteParentSampled:%s,remoteParentNotSampled:%s,localParentSampled:%s,localParentNotSampled:%s}", this.f36034a.getDescription(), this.f36035b.getDescription(), this.f36036c.getDescription(), this.f36037d.getDescription(), this.f36038e.getDescription());
    }

    public int hashCode() {
        return (((((((this.f36034a.hashCode() * 31) + this.f36035b.hashCode()) * 31) + this.f36036c.hashCode()) * 31) + this.f36037d.hashCode()) * 31) + this.f36038e.hashCode();
    }

    public String toString() {
        return getDescription();
    }
}
