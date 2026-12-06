package Fa;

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

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m f2901i = new b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f2904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f2905h;

    public static final class a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2906d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f2907e = "";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List f2908f = C9.b.d();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List f2909g = C9.b.d();

        public c e() {
            return new c(this.f2906d, this.f2907e, this.f2908f, this.f2909g, super.c());
        }

        public a f(String str) {
            this.f2906d = str;
            return this;
        }

        public a g(String str) {
            this.f2907e = str;
            return this;
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, c.class, "type.googleapis.com/opentelemetry.proto.common.v1.EntityRef", H.PROTO_3, (Object) null, "opentelemetry/proto/common/v1/common.proto");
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
                    aVar.f((String) m.f26598J.c(yVar));
                } else if (iC == 2) {
                    aVar.g((String) m.f26598J.c(yVar));
                } else if (iC == 3) {
                    aVar.f2908f.add((String) m.f26598J.c(yVar));
                } else if (iC != 4) {
                    yVar.h(iC);
                } else {
                    aVar.f2909g.add((String) m.f26598J.c(yVar));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, c cVar) {
            if (!Objects.equals(cVar.f2902e, "")) {
                m.f26598J.j(c10, 1, cVar.f2902e);
            }
            if (!Objects.equals(cVar.f2903f, "")) {
                m.f26598J.j(c10, 2, cVar.f2903f);
            }
            m mVar = m.f26598J;
            mVar.a().j(c10, 3, cVar.f2904g);
            mVar.a().j(c10, 4, cVar.f2905h);
            c10.a(cVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, c cVar) {
            g10.i(cVar.b());
            m mVar = m.f26598J;
            mVar.a().k(g10, 4, cVar.f2905h);
            mVar.a().k(g10, 3, cVar.f2904g);
            if (!Objects.equals(cVar.f2903f, "")) {
                mVar.k(g10, 2, cVar.f2903f);
            }
            if (Objects.equals(cVar.f2902e, "")) {
                return;
            }
            mVar.k(g10, 1, cVar.f2902e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(c cVar) {
            int iM = !Objects.equals(cVar.f2902e, "") ? m.f26598J.m(1, cVar.f2902e) : 0;
            if (!Objects.equals(cVar.f2903f, "")) {
                iM += m.f26598J.m(2, cVar.f2903f);
            }
            m mVar = m.f26598J;
            return iM + mVar.a().m(3, cVar.f2904g) + mVar.a().m(4, cVar.f2905h) + cVar.b().H();
        }
    }

    public c(String str, String str2, List list, List list2, C0717h c0717h) {
        super(f2901i, c0717h);
        if (str == null) {
            throw new IllegalArgumentException("schema_url == null");
        }
        this.f2902e = str;
        if (str2 == null) {
            throw new IllegalArgumentException("type == null");
        }
        this.f2903f = str2;
        this.f2904g = C9.b.c("id_keys", list);
        this.f2905h = C9.b.c("description_keys", list2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return b().equals(cVar.b()) && C9.b.b(this.f2902e, cVar.f2902e) && C9.b.b(this.f2903f, cVar.f2903f) && this.f2904g.equals(cVar.f2904g) && this.f2905h.equals(cVar.f2905h);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = b().hashCode() * 37;
        String str = this.f2902e;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.f2903f;
        int iHashCode3 = ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37) + this.f2904g.hashCode()) * 37) + this.f2905h.hashCode();
        this.f26581c = iHashCode3;
        return iHashCode3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f2902e != null) {
            sb2.append(", schema_url=");
            sb2.append(C9.b.e(this.f2902e));
        }
        if (this.f2903f != null) {
            sb2.append(", type=");
            sb2.append(C9.b.e(this.f2903f));
        }
        if (!this.f2904g.isEmpty()) {
            sb2.append(", id_keys=");
            sb2.append(C9.b.f(this.f2904g));
        }
        if (!this.f2905h.isEmpty()) {
            sb2.append(", description_keys=");
            sb2.append(C9.b.f(this.f2905h));
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "EntityRef{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
