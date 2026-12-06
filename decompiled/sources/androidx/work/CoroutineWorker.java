package androidx.work;

import Ab.d;
import T1.j;
import Tb.A0;
import Tb.AbstractC0932i;
import Tb.G;
import Tb.InterfaceC0956u0;
import Tb.InterfaceC0963y;
import Tb.J;
import Tb.K;
import Tb.Y;
import android.content.Context;
import androidx.work.CoroutineWorker;
import com.google.common.util.concurrent.p;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineWorker extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC0963y f16432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f16433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final G f16434g;

    static final class a extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f16435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f16436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f16437c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CoroutineWorker f16438d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j jVar, CoroutineWorker coroutineWorker, d dVar) {
            super(2, dVar);
            this.f16437c = jVar;
            this.f16438d = coroutineWorker;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return new a(this.f16437c, this.f16438d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((a) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            j jVar;
            Object objE = Bb.b.e();
            int i10 = this.f16436b;
            if (i10 == 0) {
                s.b(obj);
                j jVar2 = this.f16437c;
                CoroutineWorker coroutineWorker = this.f16438d;
                this.f16435a = jVar2;
                this.f16436b = 1;
                Object objU = coroutineWorker.u(this);
                if (objU == objE) {
                    return objE;
                }
                jVar = jVar2;
                obj = objU;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = (j) this.f16435a;
                s.b(obj);
            }
            jVar.c(obj);
            return H.f36859a;
        }
    }

    static final class b extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16439a;

        b(d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return CoroutineWorker.this.new b(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f16439a;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.f16439a = 1;
                    obj = coroutineWorker.s(this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                CoroutineWorker.this.w().q((c.a) obj);
            } catch (Throwable th) {
                CoroutineWorker.this.w().r(th);
            }
            return H.f36859a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        q.g(appContext, "appContext");
        q.g(params, "params");
        this.f16432e = A0.b(null, 1, null);
        androidx.work.impl.utils.futures.c cVarU = androidx.work.impl.utils.futures.c.u();
        q.f(cVarU, "create()");
        this.f16433f = cVarU;
        cVarU.b(new Runnable() { // from class: T1.c
            @Override // java.lang.Runnable
            public final void run() {
                CoroutineWorker.r(this.f7572a);
            }
        }, i().b());
        this.f16434g = Y.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(CoroutineWorker this$0) {
        q.g(this$0, "this$0");
        if (this$0.f16433f.isCancelled()) {
            InterfaceC0956u0.a.a(this$0.f16432e, null, 1, null);
        }
    }

    static /* synthetic */ Object v(CoroutineWorker coroutineWorker, d dVar) {
        throw new IllegalStateException("Not implemented");
    }

    @Override // androidx.work.c
    public final p d() {
        InterfaceC0963y interfaceC0963yB = A0.b(null, 1, null);
        J jA = K.a(t().i0(interfaceC0963yB));
        j jVar = new j(interfaceC0963yB, null, 2, null);
        AbstractC0932i.d(jA, null, null, new a(jVar, this, null), 3, null);
        return jVar;
    }

    @Override // androidx.work.c
    public final void m() {
        super.m();
        this.f16433f.cancel(false);
    }

    @Override // androidx.work.c
    public final p o() {
        AbstractC0932i.d(K.a(t().i0(this.f16432e)), null, null, new b(null), 3, null);
        return this.f16433f;
    }

    public abstract Object s(d dVar);

    public G t() {
        return this.f16434g;
    }

    public Object u(d dVar) {
        return v(this, dVar);
    }

    public final androidx.work.impl.utils.futures.c w() {
        return this.f16433f;
    }
}
