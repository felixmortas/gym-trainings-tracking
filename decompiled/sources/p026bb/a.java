package p026bb;

import X9.p;
import Y9.g;
import Ya.f;
import p067ea.h;
import p095ga.i;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f16984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f16985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f16986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f16987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f16988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f16989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f16991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p f16992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f16993k;

    a(c cVar, f fVar, long j10, long j11, i iVar, h hVar, String str, int i10, g gVar, p pVar, String str2) {
        if (cVar == null) {
            throw new NullPointerException("Null resource");
        }
        this.f16983a = cVar;
        if (fVar == null) {
            throw new NullPointerException("Null instrumentationScopeInfo");
        }
        this.f16984b = fVar;
        this.f16985c = j10;
        this.f16986d = j11;
        if (iVar == null) {
            throw new NullPointerException("Null spanContext");
        }
        this.f16987e = iVar;
        if (hVar == null) {
            throw new NullPointerException("Null severity");
        }
        this.f16988f = hVar;
        this.f16989g = str;
        this.f16990h = i10;
        if (gVar == null) {
            throw new NullPointerException("Null extendedAttributes");
        }
        this.f16991i = gVar;
        this.f16992j = pVar;
        this.f16993k = str2;
    }

    @Override // p040cb.a
    public h a() {
        return this.f16988f;
    }

    @Override // p026bb.e, p040cb.a
    public p b() {
        return this.f16992j;
    }

    @Override // p040cb.a
    public long c() {
        return this.f16986d;
    }

    @Override // p040cb.a
    public int d() {
        return this.f16990h;
    }

    @Override // p040cb.a
    public long e() {
        return this.f16985c;
    }

    public boolean equals(Object obj) {
        String str;
        p pVar;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f16983a.equals(eVar.j()) && this.f16984b.equals(eVar.f()) && this.f16985c == eVar.e() && this.f16986d == eVar.c() && this.f16987e.equals(eVar.getSpanContext()) && this.f16988f.equals(eVar.a()) && ((str = this.f16989g) != null ? str.equals(eVar.i()) : eVar.i() == null) && this.f16990h == eVar.d() && this.f16991i.equals(eVar.h()) && ((pVar = this.f16992j) != null ? pVar.equals(eVar.b()) : eVar.b() == null) && ((str2 = this.f16993k) != null ? str2.equals(eVar.g()) : eVar.g() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p040cb.a
    public f f() {
        return this.f16984b;
    }

    @Override // p026bb.e, p040cb.a
    public String g() {
        return this.f16993k;
    }

    @Override // p040cb.a
    public i getSpanContext() {
        return this.f16987e;
    }

    @Override // p054db.a
    public g h() {
        return this.f16991i;
    }

    public int hashCode() {
        int iHashCode = (((this.f16983a.hashCode() ^ 1000003) * 1000003) ^ this.f16984b.hashCode()) * 1000003;
        long j10 = this.f16985c;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f16986d;
        int iHashCode2 = (((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f16987e.hashCode()) * 1000003) ^ this.f16988f.hashCode()) * 1000003;
        String str = this.f16989g;
        int iHashCode3 = (((((iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f16990h) * 1000003) ^ this.f16991i.hashCode()) * 1000003;
        p pVar = this.f16992j;
        int iHashCode4 = (iHashCode3 ^ (pVar == null ? 0 : pVar.hashCode())) * 1000003;
        String str2 = this.f16993k;
        return iHashCode4 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p040cb.a
    public String i() {
        return this.f16989g;
    }

    @Override // p040cb.a
    public c j() {
        return this.f16983a;
    }

    public String toString() {
        return "ExtendedSdkLogRecordData{resource=" + this.f16983a + ", instrumentationScopeInfo=" + this.f16984b + ", timestampEpochNanos=" + this.f16985c + ", observedTimestampEpochNanos=" + this.f16986d + ", spanContext=" + this.f16987e + ", severity=" + this.f16988f + ", severityText=" + this.f16989g + ", totalAttributeCount=" + this.f16990h + ", extendedAttributes=" + this.f16991i + ", bodyValue=" + this.f16992j + ", eventName=" + this.f16993k + "}";
    }
}
