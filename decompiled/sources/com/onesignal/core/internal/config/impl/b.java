package com.onesignal.core.internal.config.impl;

import L7.f;
import M7.g;
import Tb.AbstractC0964y0;
import Tb.InterfaceC0956u0;
import Tb.U;
import com.onesignal.common.modeling.h;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.o;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.onesignal.core.internal.startup.b, L7.e, com.onesignal.common.modeling.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f23944g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f23945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f23946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final M7.b f23947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f23948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InterfaceC0956u0 f23949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f23950f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.config.impl.b$b, reason: collision with other inner class name */
    static final class C0407b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f23952b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f23954d;

        C0407b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23952b = obj;
            this.f23954d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.i(null, this);
        }
    }

    static final class c extends r implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m42invoke();
            return H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m42invoke() {
            b.this.m();
        }
    }

    static final class d extends r implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m43invoke();
            return H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m43invoke() {
            b bVar = b.this;
            synchronized (bVar) {
                try {
                    InterfaceC0956u0 interfaceC0956u0 = bVar.f23949e;
                    if (interfaceC0956u0 != null) {
                        InterfaceC0956u0.a.a(interfaceC0956u0, null, 1, null);
                    }
                    bVar.f23949e = null;
                    bVar.f23950f = null;
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    static final class e extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23957a;

        e(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return b.this.new e(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((e) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0022  */
        /* JADX WARN: Code duplicated, block: B:18:0x002c  */
        /* JADX WARN: Code duplicated, block: B:28:0x0061  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x006d -> B:16:0x0022). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f23957a;
            if (i10 != 0) {
                if (i10 == 1) {
                    try {
                        s.b(obj);
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception e11) {
                        com.onesignal.debug.internal.logging.a.w("FeatureFlagsRefreshService: fetch failed", e11);
                    }
                    long jK = b.this.k();
                    this.f23957a = 2;
                    if (U.a(jK, this) != objE) {
                        if (AbstractC0964y0.i(getContext()) || !b.this.f23945a.a()) {
                            return H.f36859a;
                        }
                        String appId = ((com.onesignal.core.internal.config.a) b.this.f23946b.a()).getAppId();
                        if (appId.length() > 0) {
                            b bVar = b.this;
                            this.f23957a = 1;
                            if (bVar.i(appId, this) != objE) {
                                long jK2 = b.this.k();
                                this.f23957a = 2;
                                if (U.a(jK2, this) != objE) {
                                    if (AbstractC0964y0.i(getContext())) {
                                    }
                                    return H.f36859a;
                                }
                            }
                        } else {
                            long jK3 = b.this.k();
                            this.f23957a = 2;
                            if (U.a(jK3, this) != objE) {
                                if (AbstractC0964y0.i(getContext())) {
                                }
                                return H.f36859a;
                            }
                        }
                    }
                    return objE;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            s.b(obj);
            if (AbstractC0964y0.i(getContext())) {
            }
            return H.f36859a;
        }
    }

    public b(f applicationService, com.onesignal.core.internal.config.b configModelStore, M7.b featureFlagsBackend) {
        q.g(applicationService, "applicationService");
        q.g(configModelStore, "configModelStore");
        q.g(featureFlagsBackend, "featureFlagsBackend");
        this.f23945a = applicationService;
        this.f23946b = configModelStore;
        this.f23947c = featureFlagsBackend;
        this.f23948d = 480000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, Ab.d dVar) {
        C0407b c0407b;
        b bVar;
        if (dVar instanceof C0407b) {
            c0407b = (C0407b) dVar;
            int i10 = c0407b.f23954d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0407b.f23954d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0407b = new C0407b(dVar);
            }
        } else {
            c0407b = new C0407b(dVar);
        }
        Object objA = c0407b.f23952b;
        Object objE = Bb.b.e();
        int i11 = c0407b.f23954d;
        if (i11 == 0) {
            s.b(objA);
            M7.b bVar2 = this.f23947c;
            c0407b.f23951a = this;
            c0407b.f23954d = 1;
            objA = bVar2.a(str, c0407b);
            if (objA == objE) {
                return objE;
            }
            bVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) c0407b.f23951a;
            s.b(objA);
        }
        M7.f fVar = (M7.f) objA;
        if (q.b(fVar, M7.f.b.f4779a)) {
            return H.f36859a;
        }
        if (!(fVar instanceof M7.f.a)) {
            throw new o();
        }
        g gVarA = ((M7.f.a) fVar).a();
        com.onesignal.core.internal.config.a aVar = (com.onesignal.core.internal.config.a) bVar.f23946b.a();
        String strB = com.onesignal.core.internal.backend.impl.b.f23851a.b(gVarA.b());
        if (q.b(AbstractC2399p.J0(gVarA.a()), AbstractC2399p.J0(aVar.getSdkRemoteFeatureFlags())) && q.b(strB, aVar.getSdkRemoteFeatureFlagMetadata())) {
            return H.f36859a;
        }
        com.onesignal.common.modeling.g.z0(aVar, "sdkRemoteFeatureFlags", gVarA.a(), "REMOTE_FEATURE_FLAGS", false, 8, null);
        com.onesignal.common.modeling.g.R0(aVar, "sdkRemoteFeatureFlagMetadata", strB, "REMOTE_FEATURE_FLAGS", false, 8, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        synchronized (this) {
            try {
                String appId = ((com.onesignal.core.internal.config.a) this.f23946b.a()).getAppId();
                if (appId.length() == 0) {
                    InterfaceC0956u0 interfaceC0956u0 = this.f23949e;
                    if (interfaceC0956u0 != null) {
                        InterfaceC0956u0.a.a(interfaceC0956u0, null, 1, null);
                    }
                    this.f23949e = null;
                    this.f23950f = null;
                    return;
                }
                if (q.b(this.f23950f, appId)) {
                    return;
                }
                InterfaceC0956u0 interfaceC0956u1 = this.f23949e;
                if (interfaceC0956u1 != null) {
                    InterfaceC0956u0.a.a(interfaceC0956u1, null, 1, null);
                }
                this.f23950f = appId;
                this.f23949e = com.onesignal.common.threading.b.f23724a.d(new e(null));
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.onesignal.common.modeling.e
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        if (q.b(args.e(), "appId") && this.f23945a.a()) {
            m();
        }
    }

    @Override // L7.e
    public void j() {
        com.onesignal.common.threading.c.b(new d());
    }

    public final long k() {
        return this.f23948d;
    }

    @Override // com.onesignal.common.modeling.e
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void M(com.onesignal.core.internal.config.a model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        if ((q.b(tag, "HYDRATE") || q.b(tag, "NORMAL")) && model.getAppId().length() > 0 && this.f23945a.a()) {
            m();
        }
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f23945a.j(this);
        this.f23946b.B(this);
    }

    @Override // L7.e
    public void v(boolean z10) {
        com.onesignal.common.threading.c.b(new c());
    }
}
