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
public final class d extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m f2910i = new b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f2913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2914h;

    public static final class a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2915d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f2916e = "";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public List f2917f = C9.b.d();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f2918g = 0;

        public d e() {
            return new d(this.f2915d, this.f2916e, this.f2917f, this.f2918g, super.c());
        }

        public a f(int i10) {
            this.f2918g = i10;
            return this;
        }

        public a g(String str) {
            this.f2915d = str;
            return this;
        }

        public a h(String str) {
            this.f2916e = str;
            return this;
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, d.class, "type.googleapis.com/opentelemetry.proto.common.v1.InstrumentationScope", H.PROTO_3, (Object) null, "opentelemetry/proto/common/v1/common.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public d c(y yVar) {
            a aVar = new a();
            long jA = yVar.a();
            while (true) {
                int iC = yVar.c();
                if (iC == -1) {
                    aVar.b(yVar.b(jA));
                    return aVar.e();
                }
                if (iC == 1) {
                    aVar.g((String) m.f26598J.c(yVar));
                } else if (iC == 2) {
                    aVar.h((String) m.f26598J.c(yVar));
                } else if (iC == 3) {
                    aVar.f2917f.add((e) e.f2919g.c(yVar));
                } else if (iC != 4) {
                    yVar.h(iC);
                } else {
                    aVar.f(((Integer) m.f26619m.c(yVar)).intValue());
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, d dVar) {
            if (!Objects.equals(dVar.f2911e, "")) {
                m.f26598J.j(c10, 1, dVar.f2911e);
            }
            if (!Objects.equals(dVar.f2912f, "")) {
                m.f26598J.j(c10, 2, dVar.f2912f);
            }
            e.f2919g.a().j(c10, 3, dVar.f2913g);
            if (!Integer.valueOf(dVar.f2914h).equals(0)) {
                m.f26619m.j(c10, 4, Integer.valueOf(dVar.f2914h));
            }
            c10.a(dVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, d dVar) {
            g10.i(dVar.b());
            if (!Integer.valueOf(dVar.f2914h).equals(0)) {
                m.f26619m.k(g10, 4, Integer.valueOf(dVar.f2914h));
            }
            e.f2919g.a().k(g10, 3, dVar.f2913g);
            if (!Objects.equals(dVar.f2912f, "")) {
                m.f26598J.k(g10, 2, dVar.f2912f);
            }
            if (Objects.equals(dVar.f2911e, "")) {
                return;
            }
            m.f26598J.k(g10, 1, dVar.f2911e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(d dVar) {
            int iM = !Objects.equals(dVar.f2911e, "") ? m.f26598J.m(1, dVar.f2911e) : 0;
            if (!Objects.equals(dVar.f2912f, "")) {
                iM += m.f26598J.m(2, dVar.f2912f);
            }
            int iM2 = iM + e.f2919g.a().m(3, dVar.f2913g);
            if (!Integer.valueOf(dVar.f2914h).equals(0)) {
                iM2 += m.f26619m.m(4, Integer.valueOf(dVar.f2914h));
            }
            return iM2 + dVar.b().H();
        }
    }

    public d(String str, String str2, List list, int i10, C0717h c0717h) {
        super(f2910i, c0717h);
        if (str == null) {
            throw new IllegalArgumentException("name == null");
        }
        this.f2911e = str;
        if (str2 == null) {
            throw new IllegalArgumentException("version == null");
        }
        this.f2912f = str2;
        this.f2913g = C9.b.c("attributes", list);
        this.f2914h = i10;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return b().equals(dVar.b()) && C9.b.b(this.f2911e, dVar.f2911e) && C9.b.b(this.f2912f, dVar.f2912f) && this.f2913g.equals(dVar.f2913g) && C9.b.b(Integer.valueOf(this.f2914h), Integer.valueOf(dVar.f2914h));
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = b().hashCode() * 37;
        String str = this.f2911e;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.f2912f;
        int iHashCode3 = ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37) + this.f2913g.hashCode()) * 37) + Integer.hashCode(this.f2914h);
        this.f26581c = iHashCode3;
        return iHashCode3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f2911e != null) {
            sb2.append(", name=");
            sb2.append(C9.b.e(this.f2911e));
        }
        if (this.f2912f != null) {
            sb2.append(", version=");
            sb2.append(C9.b.e(this.f2912f));
        }
        if (!this.f2913g.isEmpty()) {
            sb2.append(", attributes=");
            sb2.append(this.f2913g);
        }
        sb2.append(", dropped_attributes_count=");
        sb2.append(this.f2914h);
        StringBuilder sbReplace = sb2.replace(0, 2, "InstrumentationScope{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
