package Ga;

import Cc.C0717h;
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
public final class c extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f3250h = new b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fa.d f3251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f3252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3253g;

    public static final class a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Fa.d f3254d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List f3255e = C9.b.d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f3256f = "";

        public c e() {
            return new c(this.f3254d, this.f3255e, this.f3256f, super.c());
        }

        public a f(String str) {
            this.f3256f = str;
            return this;
        }

        public a g(Fa.d dVar) {
            this.f3254d = dVar;
            return this;
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, c.class, "type.googleapis.com/opentelemetry.proto.logs.v1.ScopeLogs", H.PROTO_3, (Object) null, "opentelemetry/proto/logs/v1/logs.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public c c(y yVar) {
            a aVar = new a();
            long jA = yVar.a();
            while (true) {
                int iC = yVar.c();
                if (iC == -1) {
                    aVar.b(yVar.b(jA));
                    return aVar.e();
                }
                if (iC == 1) {
                    aVar.g((Fa.d) Fa.d.f2910i.c(yVar));
                } else if (iC == 2) {
                    aVar.f3255e.add((Ga.a) Ga.a.f3220p.c(yVar));
                } else if (iC != 3) {
                    yVar.h(iC);
                } else {
                    aVar.f((String) m.f26598J.c(yVar));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, c cVar) {
            if (!Objects.equals(cVar.f3251e, null)) {
                Fa.d.f2910i.j(c10, 1, cVar.f3251e);
            }
            Ga.a.f3220p.a().j(c10, 2, cVar.f3252f);
            if (!Objects.equals(cVar.f3253g, "")) {
                m.f26598J.j(c10, 3, cVar.f3253g);
            }
            c10.a(cVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, c cVar) {
            g10.i(cVar.b());
            if (!Objects.equals(cVar.f3253g, "")) {
                m.f26598J.k(g10, 3, cVar.f3253g);
            }
            Ga.a.f3220p.a().k(g10, 2, cVar.f3252f);
            if (Objects.equals(cVar.f3251e, null)) {
                return;
            }
            Fa.d.f2910i.k(g10, 1, cVar.f3251e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(c cVar) {
            int iM = (!Objects.equals(cVar.f3251e, null) ? Fa.d.f2910i.m(1, cVar.f3251e) : 0) + Ga.a.f3220p.a().m(2, cVar.f3252f);
            if (!Objects.equals(cVar.f3253g, "")) {
                iM += m.f26598J.m(3, cVar.f3253g);
            }
            return iM + cVar.b().H();
        }
    }

    public c(Fa.d dVar, List list, String str, C0717h c0717h) {
        super(f3250h, c0717h);
        this.f3251e = dVar;
        this.f3252f = C9.b.c("log_records", list);
        if (str == null) {
            throw new IllegalArgumentException("schema_url == null");
        }
        this.f3253g = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b().equals(cVar.b()) && C9.b.b(this.f3251e, cVar.f3251e) && this.f3252f.equals(cVar.f3252f) && C9.b.b(this.f3253g, cVar.f3253g);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = b().hashCode() * 37;
        Fa.d dVar = this.f3251e;
        int iHashCode2 = (((iHashCode + (dVar != null ? dVar.hashCode() : 0)) * 37) + this.f3252f.hashCode()) * 37;
        String str = this.f3253g;
        int iHashCode3 = iHashCode2 + (str != null ? str.hashCode() : 0);
        this.f26581c = iHashCode3;
        return iHashCode3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f3251e != null) {
            sb2.append(", scope=");
            sb2.append(this.f3251e);
        }
        if (!this.f3252f.isEmpty()) {
            sb2.append(", log_records=");
            sb2.append(this.f3252f);
        }
        if (this.f3253g != null) {
            sb2.append(", schema_url=");
            sb2.append(C9.b.e(this.f3253g));
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "ScopeLogs{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
