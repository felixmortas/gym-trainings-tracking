package p240ra;

import X9.g;
import X9.p;
import Ya.f;
import p067ea.h;
import p095ga.i;
import p228qb.c;

/* JADX INFO: loaded from: classes2.dex */
final class a extends p240ra.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f35301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f35302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f35303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f35305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f35306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f35307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f35308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f35309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p f35310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f35311k;

    static final class b extends ra.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f35312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f f35313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f35314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f35315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private i f35316e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private h f35317f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f35318g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f35319h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private g f35320i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private p f35321j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f35322k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte f35323l;

        b() {
        }

        @Override // ra.b.a
        public p240ra.b a() {
            c cVar;
            f fVar;
            i iVar;
            h hVar;
            g gVar;
            if (this.f35323l == 7 && (cVar = this.f35312a) != null && (fVar = this.f35313b) != null && (iVar = this.f35316e) != null && (hVar = this.f35317f) != null && (gVar = this.f35320i) != null) {
                return new a(cVar, fVar, this.f35314c, this.f35315d, iVar, hVar, this.f35318g, this.f35319h, gVar, this.f35321j, this.f35322k);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f35312a == null) {
                sb2.append(" resource");
            }
            if (this.f35313b == null) {
                sb2.append(" instrumentationScopeInfo");
            }
            if ((this.f35323l & 1) == 0) {
                sb2.append(" timestampEpochNanos");
            }
            if ((this.f35323l & 2) == 0) {
                sb2.append(" observedTimestampEpochNanos");
            }
            if (this.f35316e == null) {
                sb2.append(" spanContext");
            }
            if (this.f35317f == null) {
                sb2.append(" severity");
            }
            if ((this.f35323l & 4) == 0) {
                sb2.append(" totalAttributeCount");
            }
            if (this.f35320i == null) {
                sb2.append(" attributes");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // ra.b.a
        public ra.b.a b(g gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null attributes");
            }
            this.f35320i = gVar;
            return this;
        }

        @Override // ra.b.a
        public ra.b.a c(p pVar) {
            this.f35321j = pVar;
            return this;
        }

        @Override // ra.b.a
        public ra.b.a d(String str) {
            this.f35322k = str;
            return this;
        }

        @Override // ra.b.a
        public ra.b.a e(f fVar) {
            if (fVar == null) {
                throw new NullPointerException("Null instrumentationScopeInfo");
            }
            this.f35313b = fVar;
            return this;
        }

        @Override // ra.b.a
        public ra.b.a f(Long l10) {
            if (l10 == null) {
                throw new NullPointerException("Null observedTimestampEpochNanos");
            }
            this.f35315d = l10.longValue();
            this.f35323l = (byte) (this.f35323l | 2);
            return this;
        }

        @Override // ra.b.a
        public ra.b.a g(c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null resource");
            }
            this.f35312a = cVar;
            return this;
        }

        @Override // ra.b.a
        public ra.b.a h(h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null severity");
            }
            this.f35317f = hVar;
            return this;
        }

        @Override // ra.b.a
        public ra.b.a i(String str) {
            this.f35318g = str;
            return this;
        }

        @Override // ra.b.a
        public ra.b.a j(i iVar) {
            if (iVar == null) {
                throw new NullPointerException("Null spanContext");
            }
            this.f35316e = iVar;
            return this;
        }

        @Override // ra.b.a
        public ra.b.a k(Long l10) {
            if (l10 == null) {
                throw new NullPointerException("Null timestampEpochNanos");
            }
            this.f35314c = l10.longValue();
            this.f35323l = (byte) (this.f35323l | 1);
            return this;
        }

        @Override // ra.b.a
        public ra.b.a l(Integer num) {
            if (num == null) {
                throw new NullPointerException("Null totalAttributeCount");
            }
            this.f35319h = num.intValue();
            this.f35323l = (byte) (this.f35323l | 4);
            return this;
        }
    }

    @Override // p040cb.a
    public h a() {
        return this.f35306f;
    }

    @Override // p240ra.b, p040cb.a
    public p b() {
        return this.f35310j;
    }

    @Override // p040cb.a
    public long c() {
        return this.f35304d;
    }

    @Override // p040cb.a
    public int d() {
        return this.f35308h;
    }

    @Override // p040cb.a
    public long e() {
        return this.f35303c;
    }

    public boolean equals(Object obj) {
        String str;
        p pVar;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof p240ra.b) {
            p240ra.b bVar = (p240ra.b) obj;
            if (this.f35301a.equals(bVar.j()) && this.f35302b.equals(bVar.f()) && this.f35303c == bVar.e() && this.f35304d == bVar.c() && this.f35305e.equals(bVar.getSpanContext()) && this.f35306f.equals(bVar.a()) && ((str = this.f35307g) != null ? str.equals(bVar.i()) : bVar.i() == null) && this.f35308h == bVar.d() && this.f35309i.equals(bVar.getAttributes()) && ((pVar = this.f35310j) != null ? pVar.equals(bVar.b()) : bVar.b() == null) && ((str2 = this.f35311k) != null ? str2.equals(bVar.g()) : bVar.g() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p040cb.a
    public f f() {
        return this.f35302b;
    }

    @Override // p240ra.b, p040cb.a
    public String g() {
        return this.f35311k;
    }

    @Override // p240ra.b, p054db.a, p040cb.a
    public g getAttributes() {
        return this.f35309i;
    }

    @Override // p040cb.a
    public i getSpanContext() {
        return this.f35305e;
    }

    public int hashCode() {
        int iHashCode = (((this.f35301a.hashCode() ^ 1000003) * 1000003) ^ this.f35302b.hashCode()) * 1000003;
        long j10 = this.f35303c;
        int i10 = (iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f35304d;
        int iHashCode2 = (((((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f35305e.hashCode()) * 1000003) ^ this.f35306f.hashCode()) * 1000003;
        String str = this.f35307g;
        int iHashCode3 = (((((iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f35308h) * 1000003) ^ this.f35309i.hashCode()) * 1000003;
        p pVar = this.f35310j;
        int iHashCode4 = (iHashCode3 ^ (pVar == null ? 0 : pVar.hashCode())) * 1000003;
        String str2 = this.f35311k;
        return iHashCode4 ^ (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p040cb.a
    public String i() {
        return this.f35307g;
    }

    @Override // p040cb.a
    public c j() {
        return this.f35301a;
    }

    public String toString() {
        return "LogRecordDataImpl{resource=" + this.f35301a + ", instrumentationScopeInfo=" + this.f35302b + ", timestampEpochNanos=" + this.f35303c + ", observedTimestampEpochNanos=" + this.f35304d + ", spanContext=" + this.f35305e + ", severity=" + this.f35306f + ", severityText=" + this.f35307g + ", totalAttributeCount=" + this.f35308h + ", attributes=" + this.f35309i + ", bodyValue=" + this.f35310j + ", eventName=" + this.f35311k + "}";
    }

    private a(c cVar, f fVar, long j10, long j11, i iVar, h hVar, String str, int i10, g gVar, p pVar, String str2) {
        this.f35301a = cVar;
        this.f35302b = fVar;
        this.f35303c = j10;
        this.f35304d = j11;
        this.f35305e = iVar;
        this.f35306f = hVar;
        this.f35307g = str;
        this.f35308h = i10;
        this.f35309i = gVar;
        this.f35310j = pVar;
        this.f35311k = str2;
    }
}
