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
public final class b extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f3243h = new C0066b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ha.a f3244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f3245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3246g;

    public static final class a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Ha.a f3247d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List f3248e = C9.b.d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f3249f = "";

        public b e() {
            return new b(this.f3247d, this.f3248e, this.f3249f, super.c());
        }

        public a f(Ha.a aVar) {
            this.f3247d = aVar;
            return this;
        }

        public a g(String str) {
            this.f3249f = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: Ga.b$b, reason: collision with other inner class name */
    private static final class C0066b extends m {
        public C0066b() {
            super(EnumC1949e.LENGTH_DELIMITED, b.class, "type.googleapis.com/opentelemetry.proto.logs.v1.ResourceLogs", H.PROTO_3, (Object) null, "opentelemetry/proto/logs/v1/logs.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b c(y yVar) {
            a aVar = new a();
            long jA = yVar.a();
            while (true) {
                int iC = yVar.c();
                if (iC == -1) {
                    aVar.b(yVar.b(jA));
                    return aVar.e();
                }
                if (iC == 1) {
                    aVar.f((Ha.a) Ha.a.f3496h.c(yVar));
                } else if (iC == 2) {
                    aVar.f3248e.add((c) c.f3250h.c(yVar));
                } else if (iC != 3) {
                    yVar.h(iC);
                } else {
                    aVar.g((String) m.f26598J.c(yVar));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, b bVar) {
            if (!Objects.equals(bVar.f3244e, null)) {
                Ha.a.f3496h.j(c10, 1, bVar.f3244e);
            }
            c.f3250h.a().j(c10, 2, bVar.f3245f);
            if (!Objects.equals(bVar.f3246g, "")) {
                m.f26598J.j(c10, 3, bVar.f3246g);
            }
            c10.a(bVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, b bVar) {
            g10.i(bVar.b());
            if (!Objects.equals(bVar.f3246g, "")) {
                m.f26598J.k(g10, 3, bVar.f3246g);
            }
            c.f3250h.a().k(g10, 2, bVar.f3245f);
            if (Objects.equals(bVar.f3244e, null)) {
                return;
            }
            Ha.a.f3496h.k(g10, 1, bVar.f3244e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(b bVar) {
            int iM = (!Objects.equals(bVar.f3244e, null) ? Ha.a.f3496h.m(1, bVar.f3244e) : 0) + c.f3250h.a().m(2, bVar.f3245f);
            if (!Objects.equals(bVar.f3246g, "")) {
                iM += m.f26598J.m(3, bVar.f3246g);
            }
            return iM + bVar.b().H();
        }
    }

    public b(Ha.a aVar, List list, String str, C0717h c0717h) {
        super(f3243h, c0717h);
        this.f3244e = aVar;
        this.f3245f = C9.b.c("scope_logs", list);
        if (str == null) {
            throw new IllegalArgumentException("schema_url == null");
        }
        this.f3246g = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return b().equals(bVar.b()) && C9.b.b(this.f3244e, bVar.f3244e) && this.f3245f.equals(bVar.f3245f) && C9.b.b(this.f3246g, bVar.f3246g);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = b().hashCode() * 37;
        Ha.a aVar = this.f3244e;
        int iHashCode2 = (((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 37) + this.f3245f.hashCode()) * 37;
        String str = this.f3246g;
        int iHashCode3 = iHashCode2 + (str != null ? str.hashCode() : 0);
        this.f26581c = iHashCode3;
        return iHashCode3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f3244e != null) {
            sb2.append(", resource=");
            sb2.append(this.f3244e);
        }
        if (!this.f3245f.isEmpty()) {
            sb2.append(", scope_logs=");
            sb2.append(this.f3245f);
        }
        if (this.f3246g != null) {
            sb2.append(", schema_url=");
            sb2.append(C9.b.e(this.f3246g));
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "ResourceLogs{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
