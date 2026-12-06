package Fa;

import Cc.C0717h;
import com.squareup.wire.C;
import com.squareup.wire.EnumC1949e;
import com.squareup.wire.G;
import com.squareup.wire.H;
import com.squareup.wire.j;
import com.squareup.wire.m;
import com.squareup.wire.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f2919g = new b();
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Fa.a f2921f;

    public static final class a extends j.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2922d = "";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Fa.a f2923e;

        public e e() {
            return new e(this.f2922d, this.f2923e, super.c());
        }

        public a f(String str) {
            this.f2922d = str;
            return this;
        }

        public a g(Fa.a aVar) {
            this.f2923e = aVar;
            return this;
        }
    }

    private static final class b extends m {
        public b() {
            super(EnumC1949e.LENGTH_DELIMITED, e.class, "type.googleapis.com/opentelemetry.proto.common.v1.KeyValue", H.PROTO_3, (Object) null, "opentelemetry/proto/common/v1/common.proto");
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public e c(y yVar) {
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
                } else if (iC != 2) {
                    yVar.h(iC);
                } else {
                    aVar.g((Fa.a) Fa.a.f2879l.c(yVar));
                }
            }
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void f(C c10, e eVar) {
            if (!Objects.equals(eVar.f2920e, "")) {
                m.f26598J.j(c10, 1, eVar.f2920e);
            }
            if (!Objects.equals(eVar.f2921f, null)) {
                Fa.a.f2879l.j(c10, 2, eVar.f2921f);
            }
            c10.a(eVar.b());
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void g(G g10, e eVar) {
            g10.i(eVar.b());
            if (!Objects.equals(eVar.f2921f, null)) {
                Fa.a.f2879l.k(g10, 2, eVar.f2921f);
            }
            if (Objects.equals(eVar.f2920e, "")) {
                return;
            }
            m.f26598J.k(g10, 1, eVar.f2920e);
        }

        @Override // com.squareup.wire.m
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public int l(e eVar) {
            int iM = !Objects.equals(eVar.f2920e, "") ? m.f26598J.m(1, eVar.f2920e) : 0;
            if (!Objects.equals(eVar.f2921f, null)) {
                iM += Fa.a.f2879l.m(2, eVar.f2921f);
            }
            return iM + eVar.b().H();
        }
    }

    public e(String str, Fa.a aVar, C0717h c0717h) {
        super(f2919g, c0717h);
        if (str == null) {
            throw new IllegalArgumentException("key == null");
        }
        this.f2920e = str;
        this.f2921f = aVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return b().equals(eVar.b()) && C9.b.b(this.f2920e, eVar.f2920e) && C9.b.b(this.f2921f, eVar.f2921f);
    }

    public int hashCode() {
        int i10 = this.f26581c;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = b().hashCode() * 37;
        String str = this.f2920e;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        Fa.a aVar = this.f2921f;
        int iHashCode3 = iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
        this.f26581c = iHashCode3;
        return iHashCode3;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f2920e != null) {
            sb2.append(", key=");
            sb2.append(C9.b.e(this.f2920e));
        }
        if (this.f2921f != null) {
            sb2.append(", value=");
            sb2.append(this.f2921f);
        }
        StringBuilder sbReplace = sb2.replace(0, 2, "KeyValue{");
        sbReplace.append('}');
        return sbReplace.toString();
    }
}
