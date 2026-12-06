package Ha;

import Cc.C0717h;
import Fa.c;
import Fa.e;
import com.squareup.wire.C;
import com.squareup.wire.EnumC1949e;
import com.squareup.wire.G;
import com.squareup.wire.H;
import com.squareup.wire.j;
import com.squareup.wire.m;
import com.squareup.wire.y;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f3496h = new b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f3497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f3499g;

    /* JADX INFO: renamed from: Ha.a$a, reason: collision with other inner class name */
    public static final class C0074a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f3500d = C9.b.d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3501e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List f3502f = C9.b.d();

        public a e() {
            return new a(this.f3500d, this.f3501e, this.f3502f, super.c());
        }

        public C0074a f(int i10) {
            this.f3501e = i10;
            return this;
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, a.class, "type.googleapis.com/opentelemetry.proto.resource.v1.Resource", H.PROTO_3, (Object) null, "opentelemetry/proto/resource/v1/resource.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a c(y yVar) {
            C0074a c0074a = new C0074a();
            long jA = yVar.a();
            while (true) {
                int iC = yVar.c();
                if (iC == -1) {
                    c0074a.b(yVar.b(jA));
                    return c0074a.e();
                }
                if (iC == 1) {
                    c0074a.f3500d.add((e) e.f2919g.c(yVar));
                } else if (iC == 2) {
                    c0074a.f(((Integer) m.f26619m.c(yVar)).intValue());
                } else if (iC != 3) {
                    yVar.h(iC);
                } else {
                    c0074a.f3502f.add((c) c.f2901i.c(yVar));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, a aVar) {
            e.f2919g.a().j(c10, 1, aVar.f3497e);
            if (!Integer.valueOf(aVar.f3498f).equals(0)) {
                m.f26619m.j(c10, 2, Integer.valueOf(aVar.f3498f));
            }
            c.f2901i.a().j(c10, 3, aVar.f3499g);
            c10.a(aVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, a aVar) {
            g10.i(aVar.b());
            c.f2901i.a().k(g10, 3, aVar.f3499g);
            if (!Integer.valueOf(aVar.f3498f).equals(0)) {
                m.f26619m.k(g10, 2, Integer.valueOf(aVar.f3498f));
            }
            e.f2919g.a().k(g10, 1, aVar.f3497e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(a aVar) {
            int iM = e.f2919g.a().m(1, aVar.f3497e);
            if (!Integer.valueOf(aVar.f3498f).equals(0)) {
                iM += m.f26619m.m(2, Integer.valueOf(aVar.f3498f));
            }
            return iM + c.f2901i.a().m(3, aVar.f3499g) + aVar.b().H();
        }
    }

    public a(List list, int i10, List list2, C0717h c0717h) {
        super(f3496h, c0717h);
        this.f3497e = C9.b.c("attributes", list);
        this.f3498f = i10;
        this.f3499g = C9.b.c("entity_refs", list2);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return b().equals(aVar.b()) && this.f3497e.equals(aVar.f3497e) && C9.b.b(Integer.valueOf(this.f3498f), Integer.valueOf(aVar.f3498f)) && this.f3499g.equals(aVar.f3499g);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (((((b().hashCode() * 37) + this.f3497e.hashCode()) * 37) + Integer.hashCode(this.f3498f)) * 37) + this.f3499g.hashCode();
        this.f26581c = iHashCode;
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f3497e.isEmpty()) {
            sb2.append(", attributes=");
            sb2.append(this.f3497e);
        }
        sb2.append(", dropped_attributes_count=");
        sb2.append(this.f3498f);
        if (!this.f3499g.isEmpty()) {
            sb2.append(", entity_refs=");
            sb2.append(this.f3499g);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "Resource{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
