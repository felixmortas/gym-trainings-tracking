package p202ob;

import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ya.b f33479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f33480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f33481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p176mb.b f33482d;

    b(Ya.b bVar, c cVar, long j10, p176mb.b bVar2) {
        if (bVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f33479a = bVar;
        if (cVar == null) {
            throw new NullPointerException("Null resource");
        }
        this.f33480b = cVar;
        this.f33481c = j10;
        if (bVar2 == null) {
            throw new NullPointerException("Null exemplarFilter");
        }
        this.f33482d = bVar2;
    }

    @Override // p202ob.g
    public Ya.b b() {
        return this.f33479a;
    }

    @Override // p202ob.g
    public p176mb.b c() {
        return this.f33482d;
    }

    @Override // p202ob.g
    public c d() {
        return this.f33480b;
    }

    @Override // p202ob.g
    public long e() {
        return this.f33481c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f33479a.equals(gVar.b()) && this.f33480b.equals(gVar.d()) && this.f33481c == gVar.e() && this.f33482d.equals(gVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f33479a.hashCode() ^ 1000003) * 1000003) ^ this.f33480b.hashCode()) * 1000003;
        long j10 = this.f33481c;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ this.f33482d.hashCode();
    }

    public String toString() {
        return "MeterProviderSharedState{clock=" + this.f33479a + ", resource=" + this.f33480b + ", startEpochNanos=" + this.f33481c + ", exemplarFilter=" + this.f33482d + "}";
    }
}
