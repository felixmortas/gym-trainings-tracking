package Ea;

import Cc.C0717h;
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

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f2020f = new b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2021e;

    /* JADX INFO: renamed from: Ea.a$a, reason: collision with other inner class name */
    public static final class C0044a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f2022d = C9.b.d();

        public a e() {
            return new a(this.f2022d, super.c());
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, a.class, "type.googleapis.com/opentelemetry.proto.collector.logs.v1.ExportLogsServiceRequest", H.PROTO_3, (Object) null, "opentelemetry/proto/collector/logs/v1/logs_service.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public a c(y yVar) {
            C0044a c0044a = new C0044a();
            long jA = yVar.a();
            while (true) {
                int iC = yVar.c();
                if (iC == -1) {
                    c0044a.b(yVar.b(jA));
                    return c0044a.e();
                }
                if (iC != 1) {
                    yVar.h(iC);
                } else {
                    c0044a.f2022d.add((Ga.b) Ga.b.f3243h.c(yVar));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, a aVar) {
            Ga.b.f3243h.a().j(c10, 1, aVar.f2021e);
            c10.a(aVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, a aVar) {
            g10.i(aVar.b());
            Ga.b.f3243h.a().k(g10, 1, aVar.f2021e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(a aVar) {
            return Ga.b.f3243h.a().m(1, aVar.f2021e) + aVar.b().H();
        }
    }

    public a(List list, C0717h c0717h) {
        super(f2020f, c0717h);
        this.f2021e = C9.b.c("resource_logs", list);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return b().equals(aVar.b()) && this.f2021e.equals(aVar.f2021e);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (b().hashCode() * 37) + this.f2021e.hashCode();
        this.f26581c = iHashCode;
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f2021e.isEmpty()) {
            sb2.append(", resource_logs=");
            sb2.append(this.f2021e);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "ExportLogsServiceRequest{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
