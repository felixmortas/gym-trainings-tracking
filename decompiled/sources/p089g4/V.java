package p089g4;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import com.facebook.imagepipeline.producers.A;
import com.facebook.imagepipeline.producers.C1393a;
import com.facebook.imagepipeline.producers.C1399g;
import com.facebook.imagepipeline.producers.C1400h;
import com.facebook.imagepipeline.producers.C1401i;
import com.facebook.imagepipeline.producers.C1403k;
import com.facebook.imagepipeline.producers.C1404l;
import com.facebook.imagepipeline.producers.C1407o;
import com.facebook.imagepipeline.producers.C1408p;
import com.facebook.imagepipeline.producers.C1410s;
import com.facebook.imagepipeline.producers.C1413v;
import com.facebook.imagepipeline.producers.C1414w;
import com.facebook.imagepipeline.producers.C1416y;
import com.facebook.imagepipeline.producers.H;
import com.facebook.imagepipeline.producers.I;
import com.facebook.imagepipeline.producers.M;
import com.facebook.imagepipeline.producers.N;
import com.facebook.imagepipeline.producers.S;
import com.facebook.imagepipeline.producers.T;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.imagepipeline.producers.b0;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.i0;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.k0;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.p0;
import com.facebook.imagepipeline.producers.r0;
import com.facebook.imagepipeline.producers.t0;
import com.facebook.imagepipeline.producers.u0;
import com.facebook.imagepipeline.request.b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p234r4.d;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final a f28395K = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Lazy f28396A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Lazy f28397B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Lazy f28398C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Lazy f28399D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Lazy f28400E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Lazy f28401F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Lazy f28402G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Lazy f28403H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Lazy f28404I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Lazy f28405J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f28406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f28407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X f28408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f28409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f28410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p0 f28411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final EnumC2010n f28412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f28413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f28414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f28415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f28416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f28417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f28418m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f28419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f28420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Map f28421p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map f28422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map f28423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Lazy f28424s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Lazy f28425t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Lazy f28426u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Lazy f28427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Lazy f28428w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Lazy f28429x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Lazy f28430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Lazy f28431z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(Uri uri) {
            String string = uri.toString();
            q.f(string, "toString(...)");
            if (string.length() <= 30) {
                return string;
            }
            String strSubstring = string.substring(0, 30);
            q.f(strSubstring, "substring(...)");
            return strSubstring + "...";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(b bVar) {
            k.b(Boolean.valueOf(bVar.getLowestPermittedRequestLevel().b() <= b.c.ENCODED_MEMORY_CACHE.b()));
        }

        private a() {
        }
    }

    public V(ContentResolver contentResolver, B producerFactory, X networkFetcher, boolean z10, boolean z11, p0 threadHandoffProducerQueue, EnumC2010n downsampleMode, boolean z12, boolean z13, boolean z14, d imageTranscoderFactory, boolean z15, boolean z16, boolean z17, Set set) {
        q.g(contentResolver, "contentResolver");
        q.g(producerFactory, "producerFactory");
        q.g(networkFetcher, "networkFetcher");
        q.g(threadHandoffProducerQueue, "threadHandoffProducerQueue");
        q.g(downsampleMode, "downsampleMode");
        q.g(imageTranscoderFactory, "imageTranscoderFactory");
        this.f28406a = contentResolver;
        this.f28407b = producerFactory;
        this.f28408c = networkFetcher;
        this.f28409d = z10;
        this.f28410e = z11;
        this.f28411f = threadHandoffProducerQueue;
        this.f28412g = downsampleMode;
        this.f28413h = z12;
        this.f28414i = z13;
        this.f28415j = z14;
        this.f28416k = imageTranscoderFactory;
        this.f28417l = z15;
        this.f28418m = z16;
        this.f28419n = z17;
        this.f28420o = set;
        this.f28421p = new LinkedHashMap();
        this.f28422q = new LinkedHashMap();
        this.f28423r = new LinkedHashMap();
        this.f28424s = p293vb.k.a(new Function0() { // from class: g4.C
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.b0(this.f28377a);
            }
        });
        this.f28425t = p293vb.k.a(new Function0() { // from class: g4.U
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.V(this.f28394a);
            }
        });
        this.f28426u = p293vb.k.a(new Function0() { // from class: g4.D
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.T(this.f28378a);
            }
        });
        this.f28427v = p293vb.k.a(new Function0() { // from class: g4.E
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.c0(this.f28379a);
            }
        });
        this.f28428w = p293vb.k.a(new Function0() { // from class: g4.F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.u(this.f28380a);
            }
        });
        this.f28429x = p293vb.k.a(new Function0() { // from class: g4.G
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.d0(this.f28381a);
            }
        });
        this.f28430y = p293vb.k.a(new Function0() { // from class: g4.H
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.v(this.f28382a);
            }
        });
        this.f28431z = p293vb.k.a(new Function0() { // from class: g4.I
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.W(this.f28383a);
            }
        });
        this.f28396A = p293vb.k.a(new Function0() { // from class: g4.J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.t(this.f28384a);
            }
        });
        this.f28397B = p293vb.k.a(new Function0() { // from class: g4.K
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.s(this.f28385a);
            }
        });
        this.f28398C = p293vb.k.a(new Function0() { // from class: g4.L
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.X(this.f28386a);
            }
        });
        this.f28399D = p293vb.k.a(new Function0() { // from class: g4.M
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.a0(this.f28387a);
            }
        });
        this.f28400E = p293vb.k.a(new Function0() { // from class: g4.N
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.U(this.f28388a);
            }
        });
        this.f28401F = p293vb.k.a(new Function0() { // from class: g4.O
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.Z(this.f28389a);
            }
        });
        this.f28402G = p293vb.k.a(new Function0() { // from class: g4.P
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.n0(this.f28390a);
            }
        });
        this.f28403H = p293vb.k.a(new Function0() { // from class: g4.Q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.Y(this.f28391a);
            }
        });
        this.f28404I = p293vb.k.a(new Function0() { // from class: g4.S
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.S(this.f28392a);
            }
        });
        this.f28405J = p293vb.k.a(new Function0() { // from class: g4.T
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V.w(this.f28393a);
            }
        });
    }

    private final d0 A(b bVar) {
        d0 d0VarO;
        if (!p221q4.b.d()) {
            Uri sourceUri = bVar.getSourceUri();
            q.f(sourceUri, "getSourceUri(...)");
            if (sourceUri == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int sourceUriType = bVar.getSourceUriType();
            if (sourceUriType == 0) {
                return O();
            }
            switch (sourceUriType) {
                case 2:
                    return bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ() ? M() : N();
                case 3:
                    return bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ() ? M() : K();
                case 4:
                    if (bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                        return M();
                    }
                    return p311x3.a.c(this.f28406a.getType(sourceUri)) ? N() : I();
                case 5:
                    return H();
                case 6:
                    return L();
                case 7:
                    return D();
                case 8:
                    return R();
                default:
                    Set set = this.f28420o;
                    if (set != null) {
                        Iterator it = set.iterator();
                        if (it.hasNext()) {
                            android.support.v4.media.session.b.a(it.next());
                            throw null;
                        }
                    }
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + f28395K.c(sourceUri));
            }
        }
        p221q4.b.a("ProducerSequenceFactory#getBasicDecodedImageSequence");
        try {
            Uri sourceUri2 = bVar.getSourceUri();
            q.f(sourceUri2, "getSourceUri(...)");
            if (sourceUri2 == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int sourceUriType2 = bVar.getSourceUriType();
            if (sourceUriType2 != 0) {
                switch (sourceUriType2) {
                    case 2:
                        if (bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                            d0 d0VarM = M();
                            p221q4.b.b();
                            return d0VarM;
                        }
                        d0VarO = N();
                        break;
                    case 3:
                        if (bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                            d0 d0VarM2 = M();
                            p221q4.b.b();
                            return d0VarM2;
                        }
                        d0VarO = K();
                        break;
                    case 4:
                        if (bVar.getLoadThumbnailOnlyForAndroidSdkAboveQ()) {
                            d0 d0VarM3 = M();
                            p221q4.b.b();
                            return d0VarM3;
                        }
                        if (p311x3.a.c(this.f28406a.getType(sourceUri2))) {
                            d0 d0VarN = N();
                            p221q4.b.b();
                            return d0VarN;
                        }
                        d0VarO = I();
                        break;
                    case 5:
                        d0VarO = H();
                        break;
                    case 6:
                        d0VarO = L();
                        break;
                    case 7:
                        d0VarO = D();
                        break;
                    case 8:
                        d0VarO = R();
                        break;
                    default:
                        Set set2 = this.f28420o;
                        if (set2 != null) {
                            Iterator it2 = set2.iterator();
                            if (it2.hasNext()) {
                                android.support.v4.media.session.b.a(it2.next());
                                throw null;
                            }
                        }
                        throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + f28395K.c(sourceUri2));
                }
            } else {
                d0VarO = O();
            }
            p221q4.b.b();
            return d0VarO;
        } catch (Throwable th) {
            p221q4.b.b();
            throw th;
        }
    }

    private final synchronized d0 B(d0 d0Var) {
        d0 d0VarF;
        d0VarF = (d0) this.f28423r.get(d0Var);
        if (d0VarF == null) {
            d0VarF = this.f28407b.f(d0Var);
            this.f28423r.put(d0Var, d0VarF);
        }
        return d0VarF;
    }

    private final synchronized d0 F(d0 d0Var) {
        C1410s c1410sK;
        c1410sK = this.f28407b.k(d0Var);
        q.f(c1410sK, "newDelayProducer(...)");
        return c1410sK;
    }

    private final synchronized d0 Q(d0 d0Var) {
        d0 d0VarA;
        d0VarA = (d0) this.f28421p.get(d0Var);
        if (d0VarA == null) {
            b0 b0VarB = this.f28407b.B(d0Var);
            q.f(b0VarB, "newPostprocessorProducer(...)");
            d0VarA = this.f28407b.A(b0VarB);
            this.f28421p.put(d0Var, d0VarA);
        }
        return d0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 S(V this$0) {
        q.g(this$0, "this$0");
        H hQ = this$0.f28407b.q();
        q.f(hQ, "newLocalAssetFetchProducer(...)");
        return this$0.g0(hQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            return new j0(this$0.x());
        }
        p221q4.b.a("ProducerSequenceFactory#getLocalContentUriFetchEncodedImageProducerSequence:init");
        try {
            return new j0(this$0.x());
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 U(V this$0) {
        q.g(this$0, "this$0");
        I iR = this$0.f28407b.r();
        q.f(iR, "newLocalContentUriFetchProducer(...)");
        return this$0.h0(iR, new u0[]{this$0.f28407b.s(), this$0.f28407b.t()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            return new j0(this$0.y());
        }
        p221q4.b.a("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence:init");
        try {
            return new j0(this$0.y());
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 W(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            return this$0.f28407b.E(this$0.y());
        }
        p221q4.b.a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init");
        try {
            return this$0.f28407b.E(this$0.y());
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 X(V this$0) {
        q.g(this$0, "this$0");
        M mU = this$0.f28407b.u();
        q.f(mU, "newLocalFileFetchProducer(...)");
        return this$0.g0(mU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 Y(V this$0) {
        q.g(this$0, "this$0");
        N nV = this$0.f28407b.v();
        q.f(nV, "newLocalResourceFetchProducer(...)");
        return this$0.g0(nV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 Z(V this$0) throws Throwable {
        q.g(this$0, "this$0");
        if (Build.VERSION.SDK_INT < 29) {
            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
        }
        S sW = this$0.f28407b.w();
        q.f(sW, "newLocalThumbnailBitmapSdk29Producer(...)");
        return this$0.e0(sW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 a0(V this$0) {
        q.g(this$0, "this$0");
        T tX = this$0.f28407b.x();
        q.f(tX, "newLocalVideoThumbnailProducer(...)");
        return this$0.e0(tX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            return new j0(this$0.z());
        }
        p221q4.b.a("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence:init");
        try {
            return new j0(this$0.z());
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 c0(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            return this$0.f0(this$0.C());
        }
        p221q4.b.a("ProducerSequenceFactory#getNetworkFetchSequence:init");
        try {
            return this$0.f0(this$0.C());
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 d0(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            return this$0.f28407b.E(this$0.z());
        }
        p221q4.b.a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence");
        try {
            return this$0.f28407b.E(this$0.z());
        } finally {
            p221q4.b.b();
        }
    }

    private final d0 e0(d0 d0Var) {
        C1401i c1401iE = this.f28407b.e(d0Var);
        q.f(c1401iE, "newBitmapMemoryCacheProducer(...)");
        C1400h c1400hD = this.f28407b.d(c1401iE);
        q.f(c1400hD, "newBitmapMemoryCacheKeyMultiplexProducer(...)");
        d0 d0VarB = this.f28407b.b(c1400hD, this.f28411f);
        q.f(d0VarB, "newBackgroundThreadHandoffProducer(...)");
        if (!this.f28417l && !this.f28418m) {
            C1399g c1399gC = this.f28407b.c(d0VarB);
            q.f(c1399gC, "newBitmapMemoryCacheGetProducer(...)");
            return c1399gC;
        }
        C1399g c1399gC2 = this.f28407b.c(d0VarB);
        q.f(c1399gC2, "newBitmapMemoryCacheGetProducer(...)");
        C1403k c1403kG = this.f28407b.g(c1399gC2);
        q.f(c1403kG, "newBitmapProbeProducer(...)");
        return c1403kG;
    }

    private final d0 g0(d0 d0Var) {
        return h0(d0Var, new u0[]{this.f28407b.t()});
    }

    private final d0 h0(d0 d0Var, u0[] u0VarArr) {
        return f0(m0(k0(d0Var), u0VarArr));
    }

    private final d0 j0(d0 d0Var) {
        C1414w c1414wM;
        C1414w c1414wM2;
        if (!p221q4.b.d()) {
            if (this.f28414i) {
                Y yZ = this.f28407b.z(d0Var);
                q.f(yZ, "newPartialDiskCacheProducer(...)");
                c1414wM2 = this.f28407b.m(yZ);
            } else {
                c1414wM2 = this.f28407b.m(d0Var);
            }
            q.d(c1414wM2);
            C1413v c1413vL = this.f28407b.l(c1414wM2);
            q.f(c1413vL, "newDiskCacheReadProducer(...)");
            return c1413vL;
        }
        p221q4.b.a("ProducerSequenceFactory#newDiskCacheSequence");
        try {
            if (this.f28414i) {
                Y yZ2 = this.f28407b.z(d0Var);
                q.f(yZ2, "newPartialDiskCacheProducer(...)");
                c1414wM = this.f28407b.m(yZ2);
            } else {
                c1414wM = this.f28407b.m(d0Var);
            }
            q.d(c1414wM);
            C1413v c1413vL2 = this.f28407b.l(c1414wM);
            q.f(c1413vL2, "newDiskCacheReadProducer(...)");
            return c1413vL2;
        } finally {
            p221q4.b.b();
        }
    }

    private final d0 k0(d0 d0Var) {
        if (this.f28415j) {
            d0Var = j0(d0Var);
        }
        d0 d0VarO = this.f28407b.o(d0Var);
        q.f(d0VarO, "newEncodedMemoryCacheProducer(...)");
        if (!this.f28418m) {
            C1416y c1416yN = this.f28407b.n(d0VarO);
            q.f(c1416yN, "newEncodedCacheKeyMultiplexProducer(...)");
            return c1416yN;
        }
        A aP = this.f28407b.p(d0VarO);
        q.f(aP, "newEncodedProbeProducer(...)");
        C1416y c1416yN2 = this.f28407b.n(aP);
        q.f(c1416yN2, "newEncodedCacheKeyMultiplexProducer(...)");
        return c1416yN2;
    }

    private final d0 l0(u0[] u0VarArr) {
        t0 t0VarG = this.f28407b.G(u0VarArr);
        q.f(t0VarG, "newThumbnailBranchProducer(...)");
        k0 k0VarD = this.f28407b.D(t0VarG, true, this.f28416k);
        q.f(k0VarD, "newResizeAndRotateProducer(...)");
        return k0VarD;
    }

    private final d0 m0(d0 d0Var, u0[] u0VarArr) {
        C1393a c1393aA = B.a(d0Var);
        q.f(c1393aA, "newAddImageTransformMetaDataProducer(...)");
        r0 r0VarF = this.f28407b.F(this.f28407b.D(c1393aA, true, this.f28416k));
        q.f(r0VarF, "newThrottlingProducer(...)");
        C1404l c1404lH = B.h(l0(u0VarArr), r0VarF);
        q.f(c1404lH, "newBranchOnSeparateImagesProducer(...)");
        return c1404lH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 n0(V this$0) {
        q.g(this$0, "this$0");
        i0 i0VarC = this$0.f28407b.C();
        q.f(i0VarC, "newQualifiedResourceFetchProducer(...)");
        return this$0.g0(i0VarC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 s(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            I iR = this$0.f28407b.r();
            q.f(iR, "newLocalContentUriFetchProducer(...)");
            return this$0.f28407b.b(this$0.k0(iR), this$0.f28411f);
        }
        p221q4.b.a("ProducerSequenceFactory#getBackgroundLocalContentUriFetchToEncodeMemorySequence:init");
        try {
            I iR2 = this$0.f28407b.r();
            q.f(iR2, "newLocalContentUriFetchProducer(...)");
            return this$0.f28407b.b(this$0.k0(iR2), this$0.f28411f);
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 t(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            M mU = this$0.f28407b.u();
            q.f(mU, "newLocalFileFetchProducer(...)");
            return this$0.f28407b.b(this$0.k0(mU), this$0.f28411f);
        }
        p221q4.b.a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence");
        try {
            M mU2 = this$0.f28407b.u();
            q.f(mU2, "newLocalFileFetchProducer(...)");
            return this$0.f28407b.b(this$0.k0(mU2), this$0.f28411f);
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 u(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            return this$0.f28407b.b(this$0.C(), this$0.f28411f);
        }
        p221q4.b.a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init");
        try {
            return this$0.f28407b.b(this$0.C(), this$0.f28411f);
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 v(V this$0) {
        q.g(this$0, "this$0");
        if (!p221q4.b.d()) {
            return this$0.i0(this$0.f28408c);
        }
        p221q4.b.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        try {
            return this$0.i0(this$0.f28408c);
        } finally {
            p221q4.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 w(V this$0) {
        q.g(this$0, "this$0");
        C1407o c1407oI = this$0.f28407b.i();
        q.f(c1407oI, "newDataFetchProducer(...)");
        return this$0.f0(this$0.f28407b.D(B.a(c1407oI), true, this$0.f28416k));
    }

    public final d0 C() {
        return (d0) this.f28430y.getValue();
    }

    public final d0 D() {
        return (d0) this.f28405J.getValue();
    }

    public final d0 E(b imageRequest) {
        q.g(imageRequest, "imageRequest");
        if (!p221q4.b.d()) {
            d0 d0VarA = A(imageRequest);
            if (imageRequest.getPostprocessor() != null) {
                d0VarA = Q(d0VarA);
            }
            if (this.f28413h) {
                d0VarA = B(d0VarA);
            }
            return (!this.f28419n || imageRequest.getDelayMs() <= 0) ? d0VarA : F(d0VarA);
        }
        p221q4.b.a("ProducerSequenceFactory#getDecodedImageProducerSequence");
        try {
            d0 d0VarA2 = A(imageRequest);
            if (imageRequest.getPostprocessor() != null) {
                d0VarA2 = Q(d0VarA2);
            }
            if (this.f28413h) {
                d0VarA2 = B(d0VarA2);
            }
            if (this.f28419n && imageRequest.getDelayMs() > 0) {
                d0VarA2 = F(d0VarA2);
            }
            return d0VarA2;
        } finally {
            p221q4.b.b();
        }
    }

    public final d0 G(b imageRequest) {
        q.g(imageRequest, "imageRequest");
        a aVar = f28395K;
        aVar.d(imageRequest);
        int sourceUriType = imageRequest.getSourceUriType();
        if (sourceUriType == 0) {
            return P();
        }
        if (sourceUriType == 2 || sourceUriType == 3) {
            return J();
        }
        Uri sourceUri = imageRequest.getSourceUri();
        q.f(sourceUri, "getSourceUri(...)");
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + aVar.c(sourceUri));
    }

    public final d0 H() {
        return (d0) this.f28404I.getValue();
    }

    public final d0 I() {
        return (d0) this.f28400E.getValue();
    }

    public final d0 J() {
        Object value = this.f28431z.getValue();
        q.f(value, "getValue(...)");
        return (d0) value;
    }

    public final d0 K() {
        return (d0) this.f28398C.getValue();
    }

    public final d0 L() {
        return (d0) this.f28403H.getValue();
    }

    public final d0 M() {
        return (d0) this.f28401F.getValue();
    }

    public final d0 N() {
        return (d0) this.f28399D.getValue();
    }

    public final d0 O() {
        return (d0) this.f28427v.getValue();
    }

    public final d0 P() {
        Object value = this.f28429x.getValue();
        q.f(value, "getValue(...)");
        return (d0) value;
    }

    public final d0 R() {
        return (d0) this.f28402G.getValue();
    }

    public final d0 f0(d0 inputProducer) {
        q.g(inputProducer, "inputProducer");
        if (!p221q4.b.d()) {
            C1408p c1408pJ = this.f28407b.j(inputProducer);
            q.f(c1408pJ, "newDecodeProducer(...)");
            return e0(c1408pJ);
        }
        p221q4.b.a("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        try {
            C1408p c1408pJ2 = this.f28407b.j(inputProducer);
            q.f(c1408pJ2, "newDecodeProducer(...)");
            return e0(c1408pJ2);
        } finally {
            p221q4.b.b();
        }
    }

    public final synchronized d0 i0(X networkFetcher) {
        try {
            q.g(networkFetcher, "networkFetcher");
            boolean z10 = false;
            if (!p221q4.b.d()) {
                d0 d0VarY = this.f28407b.y(networkFetcher);
                q.f(d0VarY, "newNetworkFetchProducer(...)");
                C1393a c1393aA = B.a(k0(d0VarY));
                q.f(c1393aA, "newAddImageTransformMetaDataProducer(...)");
                B b10 = this.f28407b;
                if (this.f28409d && this.f28412g != EnumC2010n.NEVER) {
                    z10 = true;
                }
                return b10.D(c1393aA, z10, this.f28416k);
            }
            p221q4.b.a("ProducerSequenceFactory#createCommonNetworkFetchToEncodedMemorySequence");
            try {
                d0 d0VarY2 = this.f28407b.y(networkFetcher);
                q.f(d0VarY2, "newNetworkFetchProducer(...)");
                C1393a c1393aA2 = B.a(k0(d0VarY2));
                q.f(c1393aA2, "newAddImageTransformMetaDataProducer(...)");
                B b11 = this.f28407b;
                if (this.f28409d && this.f28412g != EnumC2010n.NEVER) {
                    z10 = true;
                }
                k0 k0VarD = b11.D(c1393aA2, z10, this.f28416k);
                p221q4.b.b();
                return k0VarD;
            } catch (Throwable th) {
                p221q4.b.b();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final d0 x() {
        Object value = this.f28397B.getValue();
        q.f(value, "getValue(...)");
        return (d0) value;
    }

    public final d0 y() {
        Object value = this.f28396A.getValue();
        q.f(value, "getValue(...)");
        return (d0) value;
    }

    public final d0 z() {
        Object value = this.f28428w.getValue();
        q.f(value, "getValue(...)");
        return (d0) value;
    }
}
