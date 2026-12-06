package p089g4;

import android.content.Context;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p061e4.k;
import p061e4.x;
import p195o4.f;
import p285v3.n;
import p285v3.o;
import p324y3.i;
import p324y3.l;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final b f28570K = new b(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final boolean f28571A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final boolean f28572B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final boolean f28573C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final boolean f28574D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final boolean f28575E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final boolean f28576F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final boolean f28577G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final int f28578H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f28579I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final f f28580J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f28581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f28583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f28584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f28585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f28586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f28587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f28588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f28589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f28590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f28591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f28592l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final d f28593m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final n f28594n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f28595o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f28596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f28597q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f28598r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f28599s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f28600t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f28601u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f28602v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f28603w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f28604x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f28605y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f28606z;

    public static final class a {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public boolean f28607A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f28608B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public boolean f28609C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public boolean f28610D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f28611E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean f28612F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public boolean f28613G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f28614H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public boolean f28615I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public boolean f28616J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public f f28617K;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C2016u.a f28618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f28619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f28620c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f28621d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f28622e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f28623f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f28624g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f28625h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f28626i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f28627j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f28628k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f28629l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f28630m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f28631n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public d f28632o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public n f28633p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f28634q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f28635r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public n f28636s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public boolean f28637t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public long f28638u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f28639v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f28640w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f28641x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f28642y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f28643z;

        public a(C2016u.a configBuilder) {
            q.g(configBuilder, "configBuilder");
            this.f28618a = configBuilder;
            this.f28625h = 1000;
            this.f28629l = CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
            n nVarA = o.a(Boolean.FALSE);
            q.f(nVarA, "of(...)");
            this.f28636s = nVarA;
            this.f28641x = true;
            this.f28642y = true;
            this.f28608B = 20;
            this.f28614H = 30;
            this.f28617K = new f(false, false, 3, null);
        }

        public final w a() {
            return new w(this, null);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c implements d {
        @Override // g4.w.d
        public B a(Context context, p324y3.a byteArrayPool, p130j4.c imageDecoder, p130j4.f progressiveJpegConfig, EnumC2010n downsampleMode, boolean z10, boolean z11, InterfaceC2012p executorSupplier, i pooledByteBufferFactory, l pooledByteStreams, x bitmapMemoryCache, x encodedMemoryCache, n diskCachesStoreSupplier, k cacheKeyFactory, p047d4.b platformBitmapFactory, int i10, int i11, boolean z12, int i12, C1997a closeableReferenceFactory, boolean z13, int i13) {
            q.g(context, "context");
            q.g(byteArrayPool, "byteArrayPool");
            q.g(imageDecoder, "imageDecoder");
            q.g(progressiveJpegConfig, "progressiveJpegConfig");
            q.g(downsampleMode, "downsampleMode");
            q.g(executorSupplier, "executorSupplier");
            q.g(pooledByteBufferFactory, "pooledByteBufferFactory");
            q.g(pooledByteStreams, "pooledByteStreams");
            q.g(bitmapMemoryCache, "bitmapMemoryCache");
            q.g(encodedMemoryCache, "encodedMemoryCache");
            q.g(diskCachesStoreSupplier, "diskCachesStoreSupplier");
            q.g(cacheKeyFactory, "cacheKeyFactory");
            q.g(platformBitmapFactory, "platformBitmapFactory");
            q.g(closeableReferenceFactory, "closeableReferenceFactory");
            return new B(context, byteArrayPool, imageDecoder, progressiveJpegConfig, downsampleMode, z10, z11, executorSupplier, pooledByteBufferFactory, bitmapMemoryCache, encodedMemoryCache, diskCachesStoreSupplier, cacheKeyFactory, platformBitmapFactory, i10, i11, z12, i12, closeableReferenceFactory, z13, i13);
        }
    }

    public interface d {
        B a(Context context, p324y3.a aVar, p130j4.c cVar, p130j4.f fVar, EnumC2010n enumC2010n, boolean z10, boolean z11, InterfaceC2012p interfaceC2012p, i iVar, l lVar, x xVar, x xVar2, n nVar, k kVar, p047d4.b bVar, int i10, int i11, boolean z12, int i12, C1997a c1997a, boolean z13, int i13);
    }

    public /* synthetic */ w(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public final boolean A() {
        return this.f28605y;
    }

    public final boolean B() {
        return this.f28602v;
    }

    public final boolean C() {
        return this.f28604x;
    }

    public final boolean D() {
        return this.f28603w;
    }

    public final boolean E() {
        return this.f28598r;
    }

    public final boolean F() {
        return this.f28595o;
    }

    public final n G() {
        return this.f28594n;
    }

    public final boolean H() {
        return this.f28591k;
    }

    public final boolean I() {
        return this.f28592l;
    }

    public final boolean J() {
        return this.f28581a;
    }

    public final boolean a() {
        return this.f28571A;
    }

    public final boolean b() {
        return this.f28576F;
    }

    public final int c() {
        return this.f28578H;
    }

    public final int d() {
        return this.f28586f;
    }

    public final boolean e() {
        return this.f28589i;
    }

    public final int f() {
        return this.f28588h;
    }

    public final int g() {
        return this.f28587g;
    }

    public final boolean h() {
        return this.f28577G;
    }

    public final boolean i() {
        return this.f28601u;
    }

    public final boolean j() {
        return this.f28596p;
    }

    public final boolean k() {
        return this.f28572B;
    }

    public final boolean l() {
        return this.f28600t;
    }

    public final int m() {
        return this.f28590j;
    }

    public final long n() {
        return this.f28599s;
    }

    public final f o() {
        return this.f28580J;
    }

    public final d p() {
        return this.f28593m;
    }

    public final boolean q() {
        return this.f28574D;
    }

    public final boolean r() {
        return this.f28573C;
    }

    public final boolean s() {
        return this.f28575E;
    }

    public final n t() {
        return this.f28597q;
    }

    public final int u() {
        return this.f28606z;
    }

    public final boolean v() {
        return this.f28585e;
    }

    public final boolean w() {
        return this.f28584d;
    }

    public final boolean x() {
        return this.f28583c;
    }

    public final E3.a y() {
        return null;
    }

    public final boolean z() {
        return this.f28582b;
    }

    private w(a aVar) {
        this.f28581a = aVar.f28620c;
        this.f28582b = aVar.f28621d;
        this.f28583c = aVar.f28622e;
        this.f28584d = aVar.f28623f;
        this.f28585e = aVar.f28624g;
        this.f28586f = aVar.f28625h;
        this.f28587g = aVar.f28626i;
        this.f28588h = aVar.f28627j;
        this.f28589i = aVar.f28628k;
        this.f28590j = aVar.f28629l;
        this.f28591k = aVar.f28630m;
        this.f28592l = aVar.f28631n;
        d dVar = aVar.f28632o;
        this.f28593m = dVar == null ? new c() : dVar;
        n BOOLEAN_FALSE = aVar.f28633p;
        if (BOOLEAN_FALSE == null) {
            BOOLEAN_FALSE = o.f36429b;
            q.f(BOOLEAN_FALSE, "BOOLEAN_FALSE");
        }
        this.f28594n = BOOLEAN_FALSE;
        this.f28595o = aVar.f28634q;
        this.f28596p = aVar.f28635r;
        this.f28597q = aVar.f28636s;
        this.f28598r = aVar.f28637t;
        this.f28599s = aVar.f28638u;
        this.f28600t = aVar.f28639v;
        this.f28601u = aVar.f28640w;
        this.f28602v = aVar.f28641x;
        this.f28603w = aVar.f28642y;
        this.f28604x = aVar.f28643z;
        this.f28605y = aVar.f28607A;
        this.f28606z = aVar.f28608B;
        this.f28576F = aVar.f28613G;
        this.f28578H = aVar.f28614H;
        this.f28571A = aVar.f28609C;
        this.f28572B = aVar.f28610D;
        this.f28573C = aVar.f28611E;
        this.f28574D = aVar.f28612F;
        this.f28575E = aVar.f28619b;
        this.f28577G = aVar.f28615I;
        this.f28579I = aVar.f28616J;
        this.f28580J = aVar.f28617K;
    }
}
