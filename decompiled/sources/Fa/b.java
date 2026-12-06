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

/* JADX INFO: loaded from: classes2.dex */
public final class b extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f2898f = new C0062b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2899e;

    public static final class a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f2900d = C9.b.d();

        public b e() {
            return new b(this.f2900d, super.c());
        }
    }

    /* JADX INFO: renamed from: Fa.b$b, reason: collision with other inner class name */
    private static final class C0062b extends m {
        public C0062b() {
            super(EnumC1949e.LENGTH_DELIMITED, b.class, "type.googleapis.com/opentelemetry.proto.common.v1.ArrayValue", H.PROTO_3, (Object) null, "opentelemetry/proto/common/v1/common.proto");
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
                if (iC != 1) {
                    yVar.h(iC);
                } else {
                    aVar.f2900d.add((Fa.a) Fa.a.f2879l.c(yVar));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, b bVar) {
            Fa.a.f2879l.a().j(c10, 1, bVar.f2899e);
            c10.a(bVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, b bVar) {
            g10.i(bVar.b());
            Fa.a.f2879l.a().k(g10, 1, bVar.f2899e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(b bVar) {
            return Fa.a.f2879l.a().m(1, bVar.f2899e) + bVar.b().H();
        }
    }

    public b(List list, C0717h c0717h) {
        super(f2898f, c0717h);
        this.f2899e = C9.b.c("values", list);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return b().equals(bVar.b()) && this.f2899e.equals(bVar.f2899e);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (b().hashCode() * 37) + this.f2899e.hashCode();
        this.f26581c = iHashCode;
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f2899e.isEmpty()) {
            sb2.append(", values=");
            sb2.append(this.f2899e);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "ArrayValue{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
