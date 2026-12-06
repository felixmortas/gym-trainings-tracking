package Fa;

import Cc.C0717h;
import com.squareup.wire.C;
import com.squareup.wire.EnumC1949e;
import com.squareup.wire.G;
import com.squareup.wire.H;
import com.squareup.wire.j;
import com.squareup.wire.m;
import com.squareup.wire.y;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final m f2879l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Boolean f2880m = Boolean.FALSE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Long f2881n = 0L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Double f2882o = Double.valueOf(0.0d);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0717h f2883p = C0717h.f1453e;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f2885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f2886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Double f2887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Fa.b f2888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f2889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0717h f2890k;

    /* JADX INFO: renamed from: Fa.a$a, reason: collision with other inner class name */
    public static final class C0061a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2891d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Boolean f2892e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f2893f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Double f2894g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Fa.b f2895h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public f f2896i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public C0717h f2897j;

        public C0061a e(Fa.b bVar) {
            this.f2895h = bVar;
            this.f2891d = null;
            this.f2892e = null;
            this.f2893f = null;
            this.f2894g = null;
            this.f2896i = null;
            this.f2897j = null;
            return this;
        }

        public C0061a f(Boolean bool) {
            this.f2892e = bool;
            this.f2891d = null;
            this.f2893f = null;
            this.f2894g = null;
            this.f2895h = null;
            this.f2896i = null;
            this.f2897j = null;
            return this;
        }

        public a g() {
            return new a(this.f2891d, this.f2892e, this.f2893f, this.f2894g, this.f2895h, this.f2896i, this.f2897j, super.c());
        }

        public C0061a h(C0717h c0717h) {
            this.f2897j = c0717h;
            this.f2891d = null;
            this.f2892e = null;
            this.f2893f = null;
            this.f2894g = null;
            this.f2895h = null;
            this.f2896i = null;
            return this;
        }

        public C0061a i(Double d10) {
            this.f2894g = d10;
            this.f2891d = null;
            this.f2892e = null;
            this.f2893f = null;
            this.f2895h = null;
            this.f2896i = null;
            this.f2897j = null;
            return this;
        }

        public C0061a j(Long l10) {
            this.f2893f = l10;
            this.f2891d = null;
            this.f2892e = null;
            this.f2894g = null;
            this.f2895h = null;
            this.f2896i = null;
            this.f2897j = null;
            return this;
        }

        public C0061a k(f fVar) {
            this.f2896i = fVar;
            this.f2891d = null;
            this.f2892e = null;
            this.f2893f = null;
            this.f2894g = null;
            this.f2895h = null;
            this.f2897j = null;
            return this;
        }

        public C0061a l(String str) {
            this.f2891d = str;
            this.f2892e = null;
            this.f2893f = null;
            this.f2894g = null;
            this.f2895h = null;
            this.f2896i = null;
            this.f2897j = null;
            return this;
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, a.class, "type.googleapis.com/opentelemetry.proto.common.v1.AnyValue", H.PROTO_3, (Object) null, "opentelemetry/proto/common/v1/common.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a c(y yVar) {
            C0061a c0061a = new C0061a();
            long jA = yVar.a();
            while (true) {
                int iC = yVar.c();
                if (iC == -1) {
                    c0061a.b(yVar.b(jA));
                    return c0061a.g();
                }
                switch (iC) {
                    case 1:
                        c0061a.l((String) m.f26598J.c(yVar));
                        break;
                    case 2:
                        c0061a.f((Boolean) m.f26616j.c(yVar));
                        break;
                    case 3:
                        c0061a.j((Long) m.f26627u.c(yVar));
                        break;
                    case 4:
                        c0061a.i((Double) m.f26595G.c(yVar));
                        break;
                    case 5:
                        c0061a.e((Fa.b) Fa.b.f2898f.c(yVar));
                        break;
                    case 6:
                        c0061a.k((f) f.f2924f.c(yVar));
                        break;
                    case 7:
                        c0061a.h((C0717h) m.f26597I.c(yVar));
                        break;
                    default:
                        yVar.h(iC);
                        break;
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, a aVar) {
            m.f26598J.j(c10, 1, aVar.f2884e);
            m.f26616j.j(c10, 2, aVar.f2885f);
            m.f26627u.j(c10, 3, aVar.f2886g);
            m.f26595G.j(c10, 4, aVar.f2887h);
            Fa.b.f2898f.j(c10, 5, aVar.f2888i);
            f.f2924f.j(c10, 6, aVar.f2889j);
            m.f26597I.j(c10, 7, aVar.f2890k);
            c10.a(aVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, a aVar) {
            g10.i(aVar.b());
            m.f26597I.k(g10, 7, aVar.f2890k);
            f.f2924f.k(g10, 6, aVar.f2889j);
            Fa.b.f2898f.k(g10, 5, aVar.f2888i);
            m.f26595G.k(g10, 4, aVar.f2887h);
            m.f26627u.k(g10, 3, aVar.f2886g);
            m.f26616j.k(g10, 2, aVar.f2885f);
            m.f26598J.k(g10, 1, aVar.f2884e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(a aVar) {
            return m.f26598J.m(1, aVar.f2884e) + m.f26616j.m(2, aVar.f2885f) + m.f26627u.m(3, aVar.f2886g) + m.f26595G.m(4, aVar.f2887h) + Fa.b.f2898f.m(5, aVar.f2888i) + f.f2924f.m(6, aVar.f2889j) + m.f26597I.m(7, aVar.f2890k) + aVar.b().H();
        }
    }

    public a(String str, Boolean bool, Long l10, Double d10, Fa.b bVar, f fVar, C0717h c0717h, C0717h c0717h2) {
        super(f2879l, c0717h2);
        if (C9.b.a(str, bool, l10, d10, bVar, fVar, c0717h) > 1) {
            throw new IllegalArgumentException("at most one of string_value, bool_value, int_value, double_value, array_value, kvlist_value, bytes_value may be non-null");
        }
        this.f2884e = str;
        this.f2885f = bool;
        this.f2886g = l10;
        this.f2887h = d10;
        this.f2888i = bVar;
        this.f2889j = fVar;
        this.f2890k = c0717h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return b().equals(aVar.b()) && C9.b.b(this.f2884e, aVar.f2884e) && C9.b.b(this.f2885f, aVar.f2885f) && C9.b.b(this.f2886g, aVar.f2886g) && C9.b.b(this.f2887h, aVar.f2887h) && C9.b.b(this.f2888i, aVar.f2888i) && C9.b.b(this.f2889j, aVar.f2889j) && C9.b.b(this.f2890k, aVar.f2890k);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = b().hashCode() * 37;
        String str = this.f2884e;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        Boolean bool = this.f2885f;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 37;
        Long l10 = this.f2886g;
        int iHashCode4 = (iHashCode3 + (l10 != null ? l10.hashCode() : 0)) * 37;
        Double d10 = this.f2887h;
        int iHashCode5 = (iHashCode4 + (d10 != null ? d10.hashCode() : 0)) * 37;
        Fa.b bVar = this.f2888i;
        int iHashCode6 = (iHashCode5 + (bVar != null ? bVar.hashCode() : 0)) * 37;
        f fVar = this.f2889j;
        int iHashCode7 = (iHashCode6 + (fVar != null ? fVar.hashCode() : 0)) * 37;
        C0717h c0717h = this.f2890k;
        int iHashCode8 = iHashCode7 + (c0717h != null ? c0717h.hashCode() : 0);
        this.f26581c = iHashCode8;
        return iHashCode8;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f2884e != null) {
            sb2.append(", string_value=");
            sb2.append(C9.b.e(this.f2884e));
        }
        if (this.f2885f != null) {
            sb2.append(", bool_value=");
            sb2.append(this.f2885f);
        }
        if (this.f2886g != null) {
            sb2.append(", int_value=");
            sb2.append(this.f2886g);
        }
        if (this.f2887h != null) {
            sb2.append(", double_value=");
            sb2.append(this.f2887h);
        }
        if (this.f2888i != null) {
            sb2.append(", array_value=");
            sb2.append(this.f2888i);
        }
        if (this.f2889j != null) {
            sb2.append(", kvlist_value=");
            sb2.append(this.f2889j);
        }
        if (this.f2890k != null) {
            sb2.append(", bytes_value=");
            sb2.append(this.f2890k);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "AnyValue{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
