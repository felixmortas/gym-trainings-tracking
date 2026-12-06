package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p089g4.C1997a;
import p089g4.EnumC2010n;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1408p implements d0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f19909m = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p324y3.a f19910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f19911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p130j4.c f19912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p130j4.f f19913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EnumC2010n f19914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f19915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f19916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d0 f19917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f19918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C1997a f19919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f19920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p285v3.n f19921l;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(com.facebook.imagepipeline.image.h hVar, p075f4.d dVar) {
            return (((long) hVar.getWidth()) * ((long) hVar.getHeight())) * ((long) p260t4.c.h(dVar.f28036h)) > 104857600;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$b */
    private final class b extends d {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ C1408p f19922k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1408p c1408p, InterfaceC1406n consumer, e0 producerContext, boolean z10, int i10) {
            super(c1408p, consumer, producerContext, z10, i10);
            kotlin.jvm.internal.q.g(consumer, "consumer");
            kotlin.jvm.internal.q.g(producerContext, "producerContext");
            this.f19922k = c1408p;
        }

        @Override // com.facebook.imagepipeline.producers.C1408p.d
        protected synchronized boolean I(com.facebook.imagepipeline.image.h hVar, int i10) {
            return AbstractC1395c.e(i10) ? false : super.I(hVar, i10);
        }

        @Override // com.facebook.imagepipeline.producers.C1408p.d
        protected int w(com.facebook.imagepipeline.image.h encodedImage) {
            kotlin.jvm.internal.q.g(encodedImage, "encodedImage");
            return encodedImage.a0();
        }

        @Override // com.facebook.imagepipeline.producers.C1408p.d
        protected com.facebook.imagepipeline.image.m y() {
            com.facebook.imagepipeline.image.m mVarD = com.facebook.imagepipeline.image.l.d(0, false, false);
            kotlin.jvm.internal.q.f(mVarD, "of(...)");
            return mVarD;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$c */
    private final class c extends d {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final p130j4.g f19923k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final p130j4.f f19924l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C1408p f19925m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1408p c1408p, InterfaceC1406n consumer, e0 producerContext, p130j4.g progressiveJpegParser, p130j4.f progressiveJpegConfig, boolean z10, int i10) {
            super(c1408p, consumer, producerContext, z10, i10);
            kotlin.jvm.internal.q.g(consumer, "consumer");
            kotlin.jvm.internal.q.g(producerContext, "producerContext");
            kotlin.jvm.internal.q.g(progressiveJpegParser, "progressiveJpegParser");
            kotlin.jvm.internal.q.g(progressiveJpegConfig, "progressiveJpegConfig");
            this.f19925m = c1408p;
            this.f19923k = progressiveJpegParser;
            this.f19924l = progressiveJpegConfig;
            H(0);
        }

        @Override // com.facebook.imagepipeline.producers.C1408p.d
        protected synchronized boolean I(com.facebook.imagepipeline.image.h hVar, int i10) {
            if (hVar == null) {
                return false;
            }
            try {
                boolean zI = super.I(hVar, i10);
                if (AbstractC1395c.e(i10) || AbstractC1395c.m(i10, 8)) {
                    if (!AbstractC1395c.m(i10, 4) && com.facebook.imagepipeline.image.h.B0(hVar) && hVar.M() == p019b4.b.f16848b) {
                        if (!this.f19923k.g(hVar)) {
                            return false;
                        }
                        int iD = this.f19923k.d();
                        if (iD <= x()) {
                            return false;
                        }
                        if (iD < this.f19924l.a(x()) && !this.f19923k.e()) {
                            return false;
                        }
                        H(iD);
                    }
                }
                return zI;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.facebook.imagepipeline.producers.C1408p.d
        protected int w(com.facebook.imagepipeline.image.h encodedImage) {
            kotlin.jvm.internal.q.g(encodedImage, "encodedImage");
            return this.f19923k.c();
        }

        @Override // com.facebook.imagepipeline.producers.C1408p.d
        protected com.facebook.imagepipeline.image.m y() {
            com.facebook.imagepipeline.image.m mVarB = this.f19924l.b(this.f19923k.d());
            kotlin.jvm.internal.q.f(mVarB, "getQualityInfo(...)");
            return mVarB;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$d */
    abstract class d extends AbstractC1411t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f19926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f19927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final g0 f19928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p075f4.d f19929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f19930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final G f19931h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f19932i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ C1408p f19933j;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$d$a */
        public static final class a extends AbstractC1398f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f19935b;

            a(boolean z10) {
                this.f19935b = z10;
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC1398f, com.facebook.imagepipeline.producers.f0
            public void a() {
                if (d.this.f19926c.M()) {
                    d.this.f19931h.h();
                }
            }

            @Override // com.facebook.imagepipeline.producers.f0
            public void b() {
                if (this.f19935b) {
                    d.this.z();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final C1408p c1408p, InterfaceC1406n consumer, e0 producerContext, boolean z10, final int i10) {
            super(consumer);
            kotlin.jvm.internal.q.g(consumer, "consumer");
            kotlin.jvm.internal.q.g(producerContext, "producerContext");
            this.f19933j = c1408p;
            this.f19926c = producerContext;
            this.f19927d = "ProgressiveDecoder";
            this.f19928e = producerContext.v();
            p075f4.d imageDecodeOptions = producerContext.V().getImageDecodeOptions();
            kotlin.jvm.internal.q.f(imageDecodeOptions, "getImageDecodeOptions(...)");
            this.f19929f = imageDecodeOptions;
            this.f19931h = new G(c1408p.f(), new G.d() { // from class: com.facebook.imagepipeline.producers.q
                @Override // com.facebook.imagepipeline.producers.G.d
                public final void a(com.facebook.imagepipeline.image.h hVar, int i11) throws Throwable {
                    C1408p.d.q(this.f19936a, c1408p, i10, hVar, i11);
                }
            }, imageDecodeOptions.f28029a);
            producerContext.d(new a(z10));
        }

        private final void A(Throwable th) {
            D(true);
            o().onFailure(th);
        }

        private final void B(com.facebook.imagepipeline.image.d dVar, int i10) {
            p337z3.a aVarB = this.f19933j.c().b(dVar);
            try {
                D(AbstractC1395c.d(i10));
                o().b(aVarB, i10);
            } finally {
                p337z3.a.o(aVarB);
            }
        }

        private final com.facebook.imagepipeline.image.d C(com.facebook.imagepipeline.image.h hVar, int i10, com.facebook.imagepipeline.image.m mVar) {
            boolean z10 = this.f19933j.h() != null && ((Boolean) this.f19933j.i().get()).booleanValue();
            try {
                return this.f19933j.g().decode(hVar, i10, mVar, this.f19929f);
            } catch (OutOfMemoryError e10) {
                if (!z10) {
                    throw e10;
                }
                Runnable runnableH = this.f19933j.h();
                if (runnableH != null) {
                    runnableH.run();
                }
                System.gc();
                return this.f19933j.g().decode(hVar, i10, mVar, this.f19929f);
            }
        }

        private final void D(boolean z10) {
            synchronized (this) {
                if (z10) {
                    if (!this.f19930g) {
                        o().c(1.0f);
                        this.f19930g = true;
                        p293vb.H h10 = p293vb.H.f36859a;
                        this.f19931h.c();
                    }
                }
            }
        }

        private final void E(com.facebook.imagepipeline.image.h hVar) {
            if (hVar.M() != p019b4.b.f16848b) {
                return;
            }
            hVar.r1(p234r4.a.c(hVar, p260t4.c.h(this.f19929f.f28036h), 104857600));
        }

        private final void G(com.facebook.imagepipeline.image.h hVar, com.facebook.imagepipeline.image.d dVar, int i10) {
            this.f19926c.putExtra("encoded_width", Integer.valueOf(hVar.getWidth()));
            this.f19926c.putExtra("encoded_height", Integer.valueOf(hVar.getHeight()));
            this.f19926c.putExtra("encoded_size", Integer.valueOf(hVar.a0()));
            this.f19926c.putExtra("image_color_space", hVar.o());
            if (dVar instanceof com.facebook.imagepipeline.image.c) {
                this.f19926c.putExtra("bitmap_config", String.valueOf(((com.facebook.imagepipeline.image.c) dVar).Y0().getConfig()));
            }
            if (dVar != null) {
                dVar.putExtras(this.f19926c.getExtras());
            }
            this.f19926c.putExtra("last_scan_num", Integer.valueOf(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void q(d this$0, C1408p this$1, int i10, com.facebook.imagepipeline.image.h hVar, int i11) throws Throwable {
            kotlin.jvm.internal.q.g(this$0, "this$0");
            kotlin.jvm.internal.q.g(this$1, "this$1");
            if (hVar != null) {
                com.facebook.imagepipeline.request.b bVarV = this$0.f19926c.V();
                this$0.f19926c.putExtra("image_format", hVar.M().a());
                Uri sourceUri = bVarV.getSourceUri();
                hVar.s1(sourceUri != null ? sourceUri.toString() : null);
                EnumC2010n downsampleOverride = bVarV.getDownsampleOverride();
                if (downsampleOverride == null) {
                    downsampleOverride = this$1.e();
                }
                boolean zM = AbstractC1395c.m(i11, 16);
                if ((downsampleOverride == EnumC2010n.ALWAYS || (downsampleOverride == EnumC2010n.AUTO && !zM)) && (this$1.d() || !D3.f.o(bVarV.getSourceUri()))) {
                    p075f4.h rotationOptions = bVarV.getRotationOptions();
                    kotlin.jvm.internal.q.f(rotationOptions, "getRotationOptions(...)");
                    hVar.r1(p234r4.a.b(rotationOptions, bVarV.getResizeOptions(), hVar, i10));
                }
                if (this$0.f19926c.i().G().i()) {
                    this$0.E(hVar);
                }
                this$0.u(hVar, i11, this$0.f19932i);
            }
        }

        private final void u(com.facebook.imagepipeline.image.h hVar, int i10, int i11) throws Throwable {
            com.facebook.imagepipeline.image.d dVarC;
            int i12 = i10;
            if ((hVar.M() != p019b4.b.f16848b && AbstractC1395c.e(i12)) || this.f19930g || !com.facebook.imagepipeline.image.h.B0(hVar)) {
                return;
            }
            if (kotlin.jvm.internal.q.b(hVar.M(), p019b4.b.f16850d) && C1408p.f19909m.b(hVar, this.f19929f)) {
                IllegalStateException illegalStateException = new IllegalStateException("Image is too big to attempt decoding: w = " + hVar.getWidth() + ", h = " + hVar.getHeight() + ", pixel config = " + this.f19929f.f28036h + ", max bitmap size = 104857600");
                this.f19928e.k(this.f19926c, "DecodeProducer", illegalStateException, null);
                A(illegalStateException);
                return;
            }
            p019b4.c cVarM = hVar.M();
            kotlin.jvm.internal.q.f(cVarM, "getImageFormat(...)");
            String strA = cVarM.a();
            String str = "unknown";
            String str2 = strA == null ? "unknown" : strA;
            String str3 = hVar.getWidth() + "x" + hVar.getHeight();
            String strValueOf = String.valueOf(hVar.Y());
            boolean zD = AbstractC1395c.d(i12);
            boolean z10 = zD && !AbstractC1395c.m(i12, 8);
            boolean zM = AbstractC1395c.m(i12, 4);
            p075f4.g resizeOptions = this.f19926c.V().getResizeOptions();
            if (resizeOptions != null) {
                str = resizeOptions.f28060a + "x" + resizeOptions.f28061b;
            }
            try {
                long jF = this.f19931h.f();
                String string = this.f19926c.V().getSourceUri().toString();
                kotlin.jvm.internal.q.f(string, "toString(...)");
                int iA0 = (z10 || zM) ? hVar.a0() : w(hVar);
                com.facebook.imagepipeline.image.m mVarY = (z10 || zM) ? com.facebook.imagepipeline.image.l.f19622d : y();
                this.f19928e.d(this.f19926c, "DecodeProducer");
                try {
                    kotlin.jvm.internal.q.d(mVarY);
                    dVarC = C(hVar, iA0, mVarY);
                    try {
                        if (hVar.Y() != 1) {
                            i12 |= 16;
                        }
                        this.f19928e.j(this.f19926c, "DecodeProducer", v(dVarC, jF, mVarY, zD, str2, str3, str, strValueOf));
                        G(hVar, dVarC, i11);
                        B(dVarC, i12);
                        com.facebook.imagepipeline.image.h.d(hVar);
                    } catch (Exception e10) {
                        e = e10;
                        mVarY = mVarY;
                        str = str;
                        jF = jF;
                        kotlin.jvm.internal.q.d(mVarY);
                        this.f19928e.k(this.f19926c, "DecodeProducer", e, v(dVarC, jF, mVarY, zD, str2, str3, str, strValueOf));
                        A(e);
                        com.facebook.imagepipeline.image.h.d(hVar);
                    }
                } catch (p130j4.a e11) {
                    try {
                        try {
                            com.facebook.imagepipeline.image.h hVarA = e11.a();
                            p298w3.a.K(this.f19927d, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e11.getMessage(), string, hVarA.v(10), Integer.valueOf(hVarA.a0()));
                            throw e11;
                        } catch (Exception e12) {
                            e = e12;
                            dVarC = null;
                            kotlin.jvm.internal.q.d(mVarY);
                            this.f19928e.k(this.f19926c, "DecodeProducer", e, v(dVarC, jF, mVarY, zD, str2, str3, str, strValueOf));
                            A(e);
                            com.facebook.imagepipeline.image.h.d(hVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        com.facebook.imagepipeline.image.h.d(hVar);
                        throw th;
                    }
                } catch (Exception e13) {
                    e = e13;
                    dVarC = null;
                    kotlin.jvm.internal.q.d(mVarY);
                    this.f19928e.k(this.f19926c, "DecodeProducer", e, v(dVarC, jF, mVarY, zD, str2, str3, str, strValueOf));
                    A(e);
                    com.facebook.imagepipeline.image.h.d(hVar);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private final Map v(com.facebook.imagepipeline.image.d dVar, long j10, com.facebook.imagepipeline.image.m mVar, boolean z10, String str, String str2, String str3, String str4) {
            Map extras;
            Object obj;
            String string = null;
            if (!this.f19928e.f(this.f19926c, "DecodeProducer")) {
                return null;
            }
            String strValueOf = String.valueOf(j10);
            String strValueOf2 = String.valueOf(mVar.b());
            String strValueOf3 = String.valueOf(z10);
            if (dVar != null && (extras = dVar.getExtras()) != null && (obj = extras.get("non_fatal_decode_error")) != null) {
                string = obj.toString();
            }
            if (!(dVar instanceof com.facebook.imagepipeline.image.e)) {
                String str5 = string;
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", str2);
                map.put("imageFormat", str);
                map.put("requestedImageSize", str3);
                map.put("sampleSize", str4);
                if (str5 != null) {
                    map.put("non_fatal_decode_error", str5);
                }
                return p285v3.g.a(map);
            }
            String str6 = string;
            Bitmap bitmapY0 = ((com.facebook.imagepipeline.image.e) dVar).Y0();
            kotlin.jvm.internal.q.f(bitmapY0, "getUnderlyingBitmap(...)");
            String str7 = bitmapY0.getWidth() + "x" + bitmapY0.getHeight();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", str7);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            int byteCount = bitmapY0.getByteCount();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(byteCount);
            map2.put("byteCount", sb2.toString());
            if (str6 != null) {
                map2.put("non_fatal_decode_error", str6);
            }
            return p285v3.g.a(map2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void z() {
            D(true);
            o().a();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1395c
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.h hVar, int i10) {
            if (!p221q4.b.d()) {
                boolean zD = AbstractC1395c.d(i10);
                if (zD) {
                    if (hVar == null) {
                        boolean zB = kotlin.jvm.internal.q.b(this.f19926c.getExtra("cached_value_found"), Boolean.TRUE);
                        if (!this.f19926c.i().G().h() || this.f19926c.Y() == com.facebook.imagepipeline.request.b.c.FULL_FETCH || zB) {
                            A(new D3.a("Encoded image is null."));
                            return;
                        }
                    } else if (!hVar.q0()) {
                        A(new D3.a("Encoded image is not valid."));
                        return;
                    }
                }
                if (I(hVar, i10)) {
                    boolean zM = AbstractC1395c.m(i10, 4);
                    if (zD || zM || this.f19926c.M()) {
                        this.f19931h.h();
                        return;
                    }
                    return;
                }
                return;
            }
            p221q4.b.a("DecodeProducer#onNewResultImpl");
            try {
                boolean zD2 = AbstractC1395c.d(i10);
                if (zD2) {
                    if (hVar == null) {
                        boolean zB2 = kotlin.jvm.internal.q.b(this.f19926c.getExtra("cached_value_found"), Boolean.TRUE);
                        if (this.f19926c.i().G().h()) {
                            if (this.f19926c.Y() != com.facebook.imagepipeline.request.b.c.FULL_FETCH) {
                                if (zB2) {
                                }
                            }
                        }
                        A(new D3.a("Encoded image is null."));
                        return;
                    }
                    if (!hVar.q0()) {
                        A(new D3.a("Encoded image is not valid."));
                        return;
                    }
                }
                if (I(hVar, i10)) {
                    boolean zM2 = AbstractC1395c.m(i10, 4);
                    if (zD2 || zM2 || this.f19926c.M()) {
                        this.f19931h.h();
                    }
                    p293vb.H h10 = p293vb.H.f36859a;
                }
            } finally {
                p221q4.b.b();
            }
        }

        protected final void H(int i10) {
            this.f19932i = i10;
        }

        protected boolean I(com.facebook.imagepipeline.image.h hVar, int i10) {
            return this.f19931h.k(hVar, i10);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        public void f() {
            z();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        public void g(Throwable t10) {
            kotlin.jvm.internal.q.g(t10, "t");
            A(t10);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC1411t, com.facebook.imagepipeline.producers.AbstractC1395c
        protected void i(float f10) {
            super.i(f10 * 0.99f);
        }

        protected abstract int w(com.facebook.imagepipeline.image.h hVar);

        protected final int x() {
            return this.f19932i;
        }

        protected abstract com.facebook.imagepipeline.image.m y();
    }

    public C1408p(p324y3.a byteArrayPool, Executor executor, p130j4.c imageDecoder, p130j4.f progressiveJpegConfig, EnumC2010n downsampleMode, boolean z10, boolean z11, d0 inputProducer, int i10, C1997a closeableReferenceFactory, Runnable runnable, p285v3.n recoverFromDecoderOOM) {
        kotlin.jvm.internal.q.g(byteArrayPool, "byteArrayPool");
        kotlin.jvm.internal.q.g(executor, "executor");
        kotlin.jvm.internal.q.g(imageDecoder, "imageDecoder");
        kotlin.jvm.internal.q.g(progressiveJpegConfig, "progressiveJpegConfig");
        kotlin.jvm.internal.q.g(downsampleMode, "downsampleMode");
        kotlin.jvm.internal.q.g(inputProducer, "inputProducer");
        kotlin.jvm.internal.q.g(closeableReferenceFactory, "closeableReferenceFactory");
        kotlin.jvm.internal.q.g(recoverFromDecoderOOM, "recoverFromDecoderOOM");
        this.f19910a = byteArrayPool;
        this.f19911b = executor;
        this.f19912c = imageDecoder;
        this.f19913d = progressiveJpegConfig;
        this.f19914e = downsampleMode;
        this.f19915f = z10;
        this.f19916g = z11;
        this.f19917h = inputProducer;
        this.f19918i = i10;
        this.f19919j = closeableReferenceFactory;
        this.f19920k = runnable;
        this.f19921l = recoverFromDecoderOOM;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void a(InterfaceC1406n consumer, e0 context) {
        C1408p c1408p;
        e0 e0Var;
        InterfaceC1406n cVar;
        kotlin.jvm.internal.q.g(consumer, "consumer");
        kotlin.jvm.internal.q.g(context, "context");
        if (p221q4.b.d()) {
            p221q4.b.a("DecodeProducer#produceResults");
            try {
                com.facebook.imagepipeline.request.b bVarV = context.V();
                this.f19917h.a((D3.f.o(bVarV.getSourceUri()) || com.facebook.imagepipeline.request.c.s(bVarV.getSourceUri())) ? new c(this, consumer, context, new p130j4.g(this.f19910a), this.f19913d, this.f19916g, this.f19918i) : new b(this, consumer, context, this.f19916g, this.f19918i), context);
                p293vb.H h10 = p293vb.H.f36859a;
                return;
            } finally {
                p221q4.b.b();
            }
        }
        com.facebook.imagepipeline.request.b bVarV2 = context.V();
        if (D3.f.o(bVarV2.getSourceUri()) || com.facebook.imagepipeline.request.c.s(bVarV2.getSourceUri())) {
            c1408p = this;
            e0Var = context;
            cVar = new c(c1408p, consumer, e0Var, new p130j4.g(c1408p.f19910a), c1408p.f19913d, c1408p.f19916g, c1408p.f19918i);
        } else {
            cVar = new b(this, consumer, context, this.f19916g, this.f19918i);
            c1408p = this;
            e0Var = context;
        }
        c1408p.f19917h.a(cVar, e0Var);
    }

    public final C1997a c() {
        return this.f19919j;
    }

    public final boolean d() {
        return this.f19915f;
    }

    public final EnumC2010n e() {
        return this.f19914e;
    }

    public final Executor f() {
        return this.f19911b;
    }

    public final p130j4.c g() {
        return this.f19912c;
    }

    public final Runnable h() {
        return this.f19920k;
    }

    public final p285v3.n i() {
        return this.f19921l;
    }
}
