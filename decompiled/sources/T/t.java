package T;

import Tb.AbstractC0932i;
import Tb.InterfaceC0956u0;
import Tb.J;
import com.facebook.react.uimanager.ViewDefaults;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final J f7499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f7500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Vb.d f7501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0914a f7502d;

    static final class a extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f7503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f7504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f7505c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, t tVar, Function2 function2) {
            super(1);
            this.f7503a = function1;
            this.f7504b = tVar;
            this.f7505c = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return H.f36859a;
        }

        public final void invoke(Throwable th) {
            H h10;
            this.f7503a.invoke(th);
            this.f7504b.f7501c.m(th);
            do {
                Object objD = Vb.h.d(this.f7504b.f7501c.j());
                if (objD != null) {
                    this.f7505c.invoke(objD, th);
                    h10 = H.f36859a;
                } else {
                    h10 = null;
                }
            } while (h10 != null);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f7506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f7507b;

        b(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return t.this.new b(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0051 A[PHI: r1 r6
          0x0051: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v2 kotlin.jvm.functions.Function2), (r1v4 kotlin.jvm.functions.Function2) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
          0x0051: PHI (r6v5 java.lang.Object) = (r6v12 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r5.f7507b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r6)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f7506a
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                p293vb.s.b(r6)
                goto L51
            L22:
                p293vb.s.b(r6)
                T.t r6 = T.t.this
                T.a r6 = T.t.c(r6)
                int r6 = r6.b()
                if (r6 <= 0) goto L6c
            L31:
                T.t r6 = T.t.this
                Tb.J r6 = T.t.d(r6)
                Tb.K.g(r6)
                T.t r6 = T.t.this
                kotlin.jvm.functions.Function2 r1 = T.t.a(r6)
                T.t r6 = T.t.this
                Vb.d r6 = T.t.b(r6)
                r5.f7506a = r1
                r5.f7507b = r3
                java.lang.Object r6 = r6.c(r5)
                if (r6 != r0) goto L51
                goto L5c
            L51:
                r4 = 0
                r5.f7506a = r4
                r5.f7507b = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                T.t r6 = T.t.this
                T.a r6 = T.t.c(r6)
                int r6 = r6.a()
                if (r6 != 0) goto L31
                vb.H r6 = p293vb.H.f36859a
                return r6
            L6c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: T.t.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public t(J scope, Function1 onComplete, Function2 onUndeliveredElement, Function2 consumeMessage) {
        kotlin.jvm.internal.q.g(scope, "scope");
        kotlin.jvm.internal.q.g(onComplete, "onComplete");
        kotlin.jvm.internal.q.g(onUndeliveredElement, "onUndeliveredElement");
        kotlin.jvm.internal.q.g(consumeMessage, "consumeMessage");
        this.f7499a = scope;
        this.f7500b = consumeMessage;
        this.f7501c = Vb.g.b(ViewDefaults.NUMBER_OF_LINES, null, null, 6, null);
        this.f7502d = new C0914a(0);
        InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) scope.X().d(InterfaceC0956u0.f7773N);
        if (interfaceC0956u0 != null) {
            interfaceC0956u0.M(new a(onComplete, this, onUndeliveredElement));
        }
    }

    public final void e(Object obj) throws Throwable {
        Object objE = this.f7501c.e(obj);
        if (objE instanceof Vb.h.a) {
            Throwable thC = Vb.h.c(objE);
            if (thC != null) {
                throw thC;
            }
            throw new Vb.n("Channel was closed normally");
        }
        if (!Vb.h.g(objE)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f7502d.c() == 0) {
            AbstractC0932i.d(this.f7499a, null, null, new b(null), 3, null);
        }
    }
}
