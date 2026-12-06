package com.onesignal.debug.internal.crash;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements com.onesignal.core.internal.startup.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f24178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.features.d f24179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f24180c;

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24181a;

        a(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return h.this.new a(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24181a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    com.onesignal.otel.crash.e eVarD = h.this.d();
                    this.f24181a = 1;
                    if (eVarD.d(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.a.w("OneSignal: Crash uploader failed to start: " + th.getMessage(), th);
            }
            return H.f36859a;
        }
    }

    static final class b extends r implements Function0 {

        static final class a extends r implements Function0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f24184a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h hVar) {
                super(0);
                this.f24184a = hVar;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final com.onesignal.core.internal.features.d invoke() {
                return this.f24184a.f24179b;
            }
        }

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.otel.crash.e invoke() {
            return com.onesignal.otel.l.f25742a.d(com.onesignal.debug.internal.logging.otel.android.e.a(h.this.f24178a.g(), new a(h.this)), new com.onesignal.debug.internal.logging.otel.android.a());
        }
    }

    public h(L7.f applicationService, com.onesignal.core.internal.features.d featureManager) {
        q.g(applicationService, "applicationService");
        q.g(featureManager, "featureManager");
        this.f24178a = applicationService;
        this.f24179b = featureManager;
        this.f24180c = p293vb.k.a(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.onesignal.otel.crash.e d() {
        return (com.onesignal.otel.crash.e) this.f24180c.getValue();
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        if (m.f24210a.a()) {
            com.onesignal.common.threading.b.f23724a.d(new a(null));
        }
    }
}
