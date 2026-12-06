package Ga;

import Cc.C0717h;
import Fa.e;
import com.facebook.react.uimanager.Spacing;
import com.squareup.wire.C;
import com.squareup.wire.EnumC1949e;
import com.squareup.wire.G;
import com.squareup.wire.H;
import com.squareup.wire.j;
import com.squareup.wire.m;
import com.squareup.wire.y;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends j {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final m f3220p = new b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f3223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Fa.a f3225i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f3226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f3227k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f3228l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0717h f3229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0717h f3230n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f3231o;

    /* JADX INFO: renamed from: Ga.a$a, reason: collision with other inner class name */
    public static final class C0065a extends j.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Fa.a f3236h;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public C0717h f3240l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public C0717h f3241m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f3242n;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f3232d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3233e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d f3234f = d.SEVERITY_NUMBER_UNSPECIFIED;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f3235g = "";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public List f3237i = C9.b.d();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3238j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3239k = 0;

        public C0065a() {
            C0717h c0717h = C0717h.f1453e;
            this.f3240l = c0717h;
            this.f3241m = c0717h;
            this.f3242n = "";
        }

        public C0065a e(Fa.a aVar) {
            this.f3236h = aVar;
            return this;
        }

        public a f() {
            return new a(this.f3232d, this.f3233e, this.f3234f, this.f3235g, this.f3236h, this.f3237i, this.f3238j, this.f3239k, this.f3240l, this.f3241m, this.f3242n, super.c());
        }

        public C0065a g(int i10) {
            this.f3238j = i10;
            return this;
        }

        public C0065a h(String str) {
            this.f3242n = str;
            return this;
        }

        public C0065a i(int i10) {
            this.f3239k = i10;
            return this;
        }

        public C0065a j(long j10) {
            this.f3233e = j10;
            return this;
        }

        public C0065a k(d dVar) {
            this.f3234f = dVar;
            return this;
        }

        public C0065a l(String str) {
            this.f3235g = str;
            return this;
        }

        public C0065a m(C0717h c0717h) {
            this.f3241m = c0717h;
            return this;
        }

        public C0065a n(long j10) {
            this.f3232d = j10;
            return this;
        }

        public C0065a o(C0717h c0717h) {
            this.f3240l = c0717h;
            return this;
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, a.class, "type.googleapis.com/opentelemetry.proto.logs.v1.LogRecord", H.PROTO_3, (Object) null, "opentelemetry/proto/logs/v1/logs.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a c(y yVar) {
            C0065a c0065a = new C0065a();
            long jA = yVar.a();
            while (true) {
                int iC = yVar.c();
                if (iC == -1) {
                    c0065a.b(yVar.b(jA));
                    return c0065a.f();
                }
                switch (iC) {
                    case 1:
                        c0065a.n(((Long) m.f26589A.c(yVar)).longValue());
                        break;
                    case 2:
                        try {
                            c0065a.k((d) d.f3257A.c(yVar));
                        } catch (m.b e10) {
                            c0065a.a(iC, EnumC1949e.VARINT, Long.valueOf(e10.f26641a));
                        }
                        break;
                    case 3:
                        c0065a.l((String) m.f26598J.c(yVar));
                        break;
                    case 4:
                    default:
                        yVar.h(iC);
                        break;
                    case 5:
                        c0065a.e((Fa.a) Fa.a.f2879l.c(yVar));
                        break;
                    case 6:
                        c0065a.f3237i.add((e) e.f2919g.c(yVar));
                        break;
                    case 7:
                        c0065a.g(((Integer) m.f26619m.c(yVar)).intValue());
                        break;
                    case 8:
                        c0065a.i(((Integer) m.f26623q.c(yVar)).intValue());
                        break;
                    case Spacing.BLOCK /* 9 */:
                        c0065a.o((C0717h) m.f26597I.c(yVar));
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        c0065a.m((C0717h) m.f26597I.c(yVar));
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                        c0065a.j(((Long) m.f26589A.c(yVar)).longValue());
                        break;
                    case 12:
                        c0065a.h((String) m.f26598J.c(yVar));
                        break;
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, a aVar) {
            if (!Long.valueOf(aVar.f3221e).equals(0L)) {
                m.f26589A.j(c10, 1, Long.valueOf(aVar.f3221e));
            }
            if (!Long.valueOf(aVar.f3222f).equals(0L)) {
                m.f26589A.j(c10, 11, Long.valueOf(aVar.f3222f));
            }
            if (!Objects.equals(aVar.f3223g, d.SEVERITY_NUMBER_UNSPECIFIED)) {
                d.f3257A.j(c10, 2, aVar.f3223g);
            }
            if (!Objects.equals(aVar.f3224h, "")) {
                m.f26598J.j(c10, 3, aVar.f3224h);
            }
            if (!Objects.equals(aVar.f3225i, null)) {
                Fa.a.f2879l.j(c10, 5, aVar.f3225i);
            }
            e.f2919g.a().j(c10, 6, aVar.f3226j);
            if (!Integer.valueOf(aVar.f3227k).equals(0)) {
                m.f26619m.j(c10, 7, Integer.valueOf(aVar.f3227k));
            }
            if (!Integer.valueOf(aVar.f3228l).equals(0)) {
                m.f26623q.j(c10, 8, Integer.valueOf(aVar.f3228l));
            }
            C0717h c0717h = aVar.f3229m;
            C0717h c0717h2 = C0717h.f1453e;
            if (!Objects.equals(c0717h, c0717h2)) {
                m.f26597I.j(c10, 9, aVar.f3229m);
            }
            if (!Objects.equals(aVar.f3230n, c0717h2)) {
                m.f26597I.j(c10, 10, aVar.f3230n);
            }
            if (!Objects.equals(aVar.f3231o, "")) {
                m.f26598J.j(c10, 12, aVar.f3231o);
            }
            c10.a(aVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, a aVar) {
            g10.i(aVar.b());
            if (!Objects.equals(aVar.f3231o, "")) {
                m.f26598J.k(g10, 12, aVar.f3231o);
            }
            C0717h c0717h = aVar.f3230n;
            C0717h c0717h2 = C0717h.f1453e;
            if (!Objects.equals(c0717h, c0717h2)) {
                m.f26597I.k(g10, 10, aVar.f3230n);
            }
            if (!Objects.equals(aVar.f3229m, c0717h2)) {
                m.f26597I.k(g10, 9, aVar.f3229m);
            }
            if (!Integer.valueOf(aVar.f3228l).equals(0)) {
                m.f26623q.k(g10, 8, Integer.valueOf(aVar.f3228l));
            }
            if (!Integer.valueOf(aVar.f3227k).equals(0)) {
                m.f26619m.k(g10, 7, Integer.valueOf(aVar.f3227k));
            }
            e.f2919g.a().k(g10, 6, aVar.f3226j);
            if (!Objects.equals(aVar.f3225i, null)) {
                Fa.a.f2879l.k(g10, 5, aVar.f3225i);
            }
            if (!Objects.equals(aVar.f3224h, "")) {
                m.f26598J.k(g10, 3, aVar.f3224h);
            }
            if (!Objects.equals(aVar.f3223g, d.SEVERITY_NUMBER_UNSPECIFIED)) {
                d.f3257A.k(g10, 2, aVar.f3223g);
            }
            if (!Long.valueOf(aVar.f3222f).equals(0L)) {
                m.f26589A.k(g10, 11, Long.valueOf(aVar.f3222f));
            }
            if (Long.valueOf(aVar.f3221e).equals(0L)) {
                return;
            }
            m.f26589A.k(g10, 1, Long.valueOf(aVar.f3221e));
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(a aVar) {
            int iM = Long.valueOf(aVar.f3221e).equals(0L) ? 0 : m.f26589A.m(1, Long.valueOf(aVar.f3221e));
            if (!Long.valueOf(aVar.f3222f).equals(0L)) {
                iM += m.f26589A.m(11, Long.valueOf(aVar.f3222f));
            }
            if (!Objects.equals(aVar.f3223g, d.SEVERITY_NUMBER_UNSPECIFIED)) {
                iM += d.f3257A.m(2, aVar.f3223g);
            }
            if (!Objects.equals(aVar.f3224h, "")) {
                iM += m.f26598J.m(3, aVar.f3224h);
            }
            if (!Objects.equals(aVar.f3225i, null)) {
                iM += Fa.a.f2879l.m(5, aVar.f3225i);
            }
            int iM2 = iM + e.f2919g.a().m(6, aVar.f3226j);
            if (!Integer.valueOf(aVar.f3227k).equals(0)) {
                iM2 += m.f26619m.m(7, Integer.valueOf(aVar.f3227k));
            }
            if (!Integer.valueOf(aVar.f3228l).equals(0)) {
                iM2 += m.f26623q.m(8, Integer.valueOf(aVar.f3228l));
            }
            C0717h c0717h = aVar.f3229m;
            C0717h c0717h2 = C0717h.f1453e;
            if (!Objects.equals(c0717h, c0717h2)) {
                iM2 += m.f26597I.m(9, aVar.f3229m);
            }
            if (!Objects.equals(aVar.f3230n, c0717h2)) {
                iM2 += m.f26597I.m(10, aVar.f3230n);
            }
            if (!Objects.equals(aVar.f3231o, "")) {
                iM2 += m.f26598J.m(12, aVar.f3231o);
            }
            return iM2 + aVar.b().H();
        }
    }

    public a(long j10, long j11, d dVar, String str, Fa.a aVar, List list, int i10, int i11, C0717h c0717h, C0717h c0717h2, String str2, C0717h c0717h3) {
        super(f3220p, c0717h3);
        this.f3221e = j10;
        this.f3222f = j11;
        if (dVar == null) {
            throw new IllegalArgumentException("severity_number == null");
        }
        this.f3223g = dVar;
        if (str == null) {
            throw new IllegalArgumentException("severity_text == null");
        }
        this.f3224h = str;
        this.f3225i = aVar;
        this.f3226j = C9.b.c("attributes", list);
        this.f3227k = i10;
        this.f3228l = i11;
        if (c0717h == null) {
            throw new IllegalArgumentException("trace_id == null");
        }
        this.f3229m = c0717h;
        if (c0717h2 == null) {
            throw new IllegalArgumentException("span_id == null");
        }
        this.f3230n = c0717h2;
        if (str2 == null) {
            throw new IllegalArgumentException("event_name == null");
        }
        this.f3231o = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return b().equals(aVar.b()) && C9.b.b(Long.valueOf(this.f3221e), Long.valueOf(aVar.f3221e)) && C9.b.b(Long.valueOf(this.f3222f), Long.valueOf(aVar.f3222f)) && C9.b.b(this.f3223g, aVar.f3223g) && C9.b.b(this.f3224h, aVar.f3224h) && C9.b.b(this.f3225i, aVar.f3225i) && this.f3226j.equals(aVar.f3226j) && C9.b.b(Integer.valueOf(this.f3227k), Integer.valueOf(aVar.f3227k)) && C9.b.b(Integer.valueOf(this.f3228l), Integer.valueOf(aVar.f3228l)) && C9.b.b(this.f3229m, aVar.f3229m) && C9.b.b(this.f3230n, aVar.f3230n) && C9.b.b(this.f3231o, aVar.f3231o);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((((b().hashCode() * 37) + Long.hashCode(this.f3221e)) * 37) + Long.hashCode(this.f3222f)) * 37;
        d dVar = this.f3223g;
        int iHashCode2 = (iHashCode + (dVar != null ? dVar.hashCode() : 0)) * 37;
        String str = this.f3224h;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 37;
        Fa.a aVar = this.f3225i;
        int iHashCode4 = (((((((iHashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 37) + this.f3226j.hashCode()) * 37) + Integer.hashCode(this.f3227k)) * 37) + Integer.hashCode(this.f3228l)) * 37;
        C0717h c0717h = this.f3229m;
        int iHashCode5 = (iHashCode4 + (c0717h != null ? c0717h.hashCode() : 0)) * 37;
        C0717h c0717h2 = this.f3230n;
        int iHashCode6 = (iHashCode5 + (c0717h2 != null ? c0717h2.hashCode() : 0)) * 37;
        String str2 = this.f3231o;
        int iHashCode7 = iHashCode6 + (str2 != null ? str2.hashCode() : 0);
        this.f26581c = iHashCode7;
        return iHashCode7;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(", time_unix_nano=");
        sb2.append(this.f3221e);
        sb2.append(", observed_time_unix_nano=");
        sb2.append(this.f3222f);
        if (this.f3223g != null) {
            sb2.append(", severity_number=");
            sb2.append(this.f3223g);
        }
        if (this.f3224h != null) {
            sb2.append(", severity_text=");
            sb2.append(C9.b.e(this.f3224h));
        }
        if (this.f3225i != null) {
            sb2.append(", body=");
            sb2.append(this.f3225i);
        }
        if (!this.f3226j.isEmpty()) {
            sb2.append(", attributes=");
            sb2.append(this.f3226j);
        }
        sb2.append(", dropped_attributes_count=");
        sb2.append(this.f3227k);
        sb2.append(", flags=");
        sb2.append(this.f3228l);
        if (this.f3229m != null) {
            sb2.append(", trace_id=");
            sb2.append(this.f3229m);
        }
        if (this.f3230n != null) {
            sb2.append(", span_id=");
            sb2.append(this.f3230n);
        }
        if (this.f3231o != null) {
            sb2.append(", event_name=");
            sb2.append(C9.b.e(this.f3231o));
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "LogRecord{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
