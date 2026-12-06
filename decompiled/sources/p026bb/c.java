package p026bb;

import X9.g;
import X9.p;
import Ya.f;
import p067ea.h;
import p095ga.i;

/* JADX INFO: loaded from: classes2.dex */
final class c extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p228qb.c f16996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f16997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f16999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f17000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f17001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f17002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g f17003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f17004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p f17005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f17006k;

    c(p228qb.c cVar, f fVar, long j10, long j11, i iVar, h hVar, String str, g gVar, int i10, p pVar, String str2) {
        if (cVar == null) {
            throw new NullPointerException("Null resource");
        }
        this.f16996a = cVar;
        if (fVar == null) {
            throw new NullPointerException("Null instrumentationScopeInfo");
        }
        this.f16997b = fVar;
        this.f16998c = j10;
        this.f16999d = j11;
        if (iVar == null) {
            throw new NullPointerException("Null spanContext");
        }
        this.f17000e = iVar;
        if (hVar == null) {
            throw new NullPointerException("Null severity");
        }
        this.f17001f = hVar;
        this.f17002g = str;
        if (gVar == null) {
            throw new NullPointerException("Null attributes");
        }
        this.f17003h = gVar;
        this.f17004i = i10;
        this.f17005j = pVar;
        this.f17006k = str2;
    }

    @Override // p040cb.a
    public h a() {
        return this.f17001f;
    }

    @Override // p026bb.q, p040cb.a
    public p b() {
        return this.f17005j;
    }

    @Override // p040cb.a
    public long c() {
        return this.f16999d;
    }

    @Override // p040cb.a
    public int d() {
        return this.f17004i;
    }

    @Override // p040cb.a
    public long e() {
        return this.f16998c;
    }

    public boolean equals(Object obj) {
        String str;
        p pVar;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f16996a.equals(qVar.j()) && this.f16997b.equals(qVar.f()) && this.f16998c == qVar.e() && this.f16999d == qVar.c() && this.f17000e.equals(qVar.getSpanContext()) && this.f17001f.equals(qVar.a()) && ((str = this.f17002g) != null ? str.equals(qVar.i()) : qVar.i() == null) && this.f17003h.equals(qVar.getAttributes()) && this.f17004i == qVar.d() && ((pVar = this.f17005j) != null ? pVar.equals(qVar.b()) : qVar.b() == null) && ((str2 = this.f17006k) != null ? str2.equals(qVar.g()) : qVar.g() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p040cb.a
    public f f() {
        return this.f16997b;
    }

    @Override // p026bb.q, p040cb.a
    public String g() {
        return this.f17006k;
    }

    @Override // p040cb.a
    public g getAttributes() {
        return this.f17003h;
    }

    @Override // p040cb.a
    public i getSpanContext() {
        return this.f17000e;
    }

    public int hashCode() {
        int iHashCode = (((this.f16996a.hashCode() ^ 1000003) * 1000003) ^ this.f16997b.hashCode()) * 1000003;
        long j10 = this.f16998c;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f16999d;
        int iHashCode2 = (((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f17000e.hashCode()) * 1000003) ^ this.f17001f.hashCode()) * 1000003;
        String str = this.f17002g;
        int iHashCode3 = (((((iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f17003h.hashCode()) * 1000003) ^ this.f17004i) * 1000003;
        p pVar = this.f17005j;
        int iHashCode4 = (iHashCode3 ^ (pVar == null ? 0 : pVar.hashCode())) * 1000003;
        String str2 = this.f17006k;
        return iHashCode4 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p040cb.a
    public String i() {
        return this.f17002g;
    }

    @Override // p040cb.a
    public p228qb.c j() {
        return this.f16996a;
    }

    public String toString() {
        return "SdkLogRecordData{resource=" + this.f16996a + ", instrumentationScopeInfo=" + this.f16997b + ", timestampEpochNanos=" + this.f16998c + ", observedTimestampEpochNanos=" + this.f16999d + ", spanContext=" + this.f17000e + ", severity=" + this.f17001f + ", severityText=" + this.f17002g + ", attributes=" + this.f17003h + ", totalAttributeCount=" + this.f17004i + ", bodyValue=" + this.f17005j + ", eventName=" + this.f17006k + "}";
    }
}
