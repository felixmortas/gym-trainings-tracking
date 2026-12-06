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
public final class f extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f2924f = new b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2925e;

    public static final class a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f2926d = C9.b.d();

        public f e() {
            return new f(this.f2926d, super.c());
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, f.class, "type.googleapis.com/opentelemetry.proto.common.v1.KeyValueList", H.PROTO_3, (Object) null, "opentelemetry/proto/common/v1/common.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public f c(y yVar) {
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
                    aVar.f2926d.add((e) e.f2919g.c(yVar));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, f fVar) {
            e.f2919g.a().j(c10, 1, fVar.f2925e);
            c10.a(fVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, f fVar) {
            g10.i(fVar.b());
            e.f2919g.a().k(g10, 1, fVar.f2925e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(f fVar) {
            return e.f2919g.a().m(1, fVar.f2925e) + fVar.b().H();
        }
    }

    public f(List list, C0717h c0717h) {
        super(f2924f, c0717h);
        this.f2925e = C9.b.c("values", list);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return b().equals(fVar.b()) && this.f2925e.equals(fVar.f2925e);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = (b().hashCode() * 37) + this.f2925e.hashCode();
        this.f26581c = iHashCode;
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f2925e.isEmpty()) {
            sb2.append(", values=");
            sb2.append(this.f2925e);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "KeyValueList{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
