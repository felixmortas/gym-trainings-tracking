package nc;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0715f;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f32999f = new b(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f33000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f33001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f33002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f33003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f33004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte[] f33005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f33006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f33007n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0717h f33008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f33009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f33010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f33011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f33012e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0717h f33013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private x f33014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f33015c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(t tVar, C body) {
            kotlin.jvm.internal.q.g(body, "body");
            b(c.f33016c.a(tVar, body));
            return this;
        }

        public final a b(c part) {
            kotlin.jvm.internal.q.g(part, "part");
            this.f33015c.add(part);
            return this;
        }

        public final y c() {
            if (this.f33015c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new y(this.f33013a, this.f33014b, oc.e.V(this.f33015c));
        }

        public final a d(x type) {
            kotlin.jvm.internal.q.g(type, "type");
            if (kotlin.jvm.internal.q.b(type.g(), "multipart")) {
                this.f33014b = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        public a(String boundary) {
            kotlin.jvm.internal.q.g(boundary, "boundary");
            this.f33013a = C0717h.f1452d.d(boundary);
            this.f33014b = y.f33000g;
            this.f33015c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i10 & 1) != 0) {
                str = UUID.randomUUID().toString();
                kotlin.jvm.internal.q.f(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f33016c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t f33017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final C f33018b;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final c a(t tVar, C body) {
                kotlin.jvm.internal.q.g(body, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if ((tVar != null ? tVar.b("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((tVar != null ? tVar.b("Content-Length") : null) == null) {
                    return new c(tVar, body, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            private a() {
            }
        }

        public /* synthetic */ c(t tVar, C c10, DefaultConstructorMarker defaultConstructorMarker) {
            this(tVar, c10);
        }

        public final C a() {
            return this.f33018b;
        }

        public final t b() {
            return this.f33017a;
        }

        private c(t tVar, C c10) {
            this.f33017a = tVar;
            this.f33018b = c10;
        }
    }

    static {
        x.a aVar = x.f32992e;
        f33000g = aVar.a("multipart/mixed");
        f33001h = aVar.a("multipart/alternative");
        f33002i = aVar.a("multipart/digest");
        f33003j = aVar.a("multipart/parallel");
        f33004k = aVar.a("multipart/form-data");
        f33005l = new byte[]{58, 32};
        f33006m = new byte[]{13, 10};
        f33007n = new byte[]{45, 45};
    }

    public y(C0717h boundaryByteString, x type, List parts) {
        kotlin.jvm.internal.q.g(boundaryByteString, "boundaryByteString");
        kotlin.jvm.internal.q.g(type, "type");
        kotlin.jvm.internal.q.g(parts, "parts");
        this.f33008a = boundaryByteString;
        this.f33009b = type;
        this.f33010c = parts;
        this.f33011d = x.f32992e.a(type + "; boundary=" + a());
        this.f33012e = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long b(InterfaceC0715f interfaceC0715f, boolean z10) throws EOFException {
        C0714e c0714e;
        if (z10) {
            interfaceC0715f = new C0714e();
            c0714e = interfaceC0715f;
        } else {
            c0714e = 0;
        }
        int size = this.f33010c.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) this.f33010c.get(i10);
            t tVarB = cVar.b();
            C cA = cVar.a();
            kotlin.jvm.internal.q.d(interfaceC0715f);
            interfaceC0715f.e0(f33007n);
            interfaceC0715f.H(this.f33008a);
            interfaceC0715f.e0(f33006m);
            if (tVarB != null) {
                int size2 = tVarB.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    interfaceC0715f.N(tVarB.c(i11)).e0(f33005l).N(tVarB.i(i11)).e0(f33006m);
                }
            }
            x xVarContentType = cA.contentType();
            if (xVarContentType != null) {
                interfaceC0715f.N("Content-Type: ").N(xVarContentType.toString()).e0(f33006m);
            }
            long jContentLength = cA.contentLength();
            if (jContentLength != -1) {
                interfaceC0715f.N("Content-Length: ").m0(jContentLength).e0(f33006m);
            } else if (z10) {
                kotlin.jvm.internal.q.d(c0714e);
                c0714e.a();
                return -1L;
            }
            byte[] bArr = f33006m;
            interfaceC0715f.e0(bArr);
            if (z10) {
                j10 += jContentLength;
            } else {
                cA.writeTo(interfaceC0715f);
            }
            interfaceC0715f.e0(bArr);
        }
        kotlin.jvm.internal.q.d(interfaceC0715f);
        byte[] bArr2 = f33007n;
        interfaceC0715f.e0(bArr2);
        interfaceC0715f.H(this.f33008a);
        interfaceC0715f.e0(bArr2);
        interfaceC0715f.e0(f33006m);
        if (!z10) {
            return j10;
        }
        kotlin.jvm.internal.q.d(c0714e);
        long jW0 = j10 + c0714e.W0();
        c0714e.a();
        return jW0;
    }

    public final String a() {
        return this.f33008a.N();
    }

    @Override // nc.C
    public long contentLength() throws EOFException {
        long j10 = this.f33012e;
        if (j10 != -1) {
            return j10;
        }
        long jB = b(null, true);
        this.f33012e = jB;
        return jB;
    }

    @Override // nc.C
    public x contentType() {
        return this.f33011d;
    }

    @Override // nc.C
    public void writeTo(InterfaceC0715f sink) throws EOFException {
        kotlin.jvm.internal.q.g(sink, "sink");
        b(sink, false);
    }
}
