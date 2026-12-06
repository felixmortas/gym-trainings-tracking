package Wb;

import com.facebook.react.uimanager.ViewDefaults;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f9188a = Yb.G.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, ViewDefaults.NUMBER_OF_LINES);

    static final class a extends kotlin.coroutines.jvm.internal.l implements Jb.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2 f9192d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, Ab.d dVar) {
            super(3, dVar);
            this.f9192d = function2;
        }

        @Override // Jb.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1025e interfaceC1025e, Object obj, Ab.d dVar) {
            a aVar = new a(this.f9192d, dVar);
            aVar.f9190b = interfaceC1025e;
            aVar.f9191c = obj;
            return aVar.invokeSuspend(p293vb.H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
        
            if (r1.m(r6, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r5.f9189a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p293vb.s.b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f9190b
                Wb.e r1 = (Wb.InterfaceC1025e) r1
                p293vb.s.b(r6)
                goto L39
            L22:
                p293vb.s.b(r6)
                java.lang.Object r6 = r5.f9190b
                r1 = r6
                Wb.e r1 = (Wb.InterfaceC1025e) r1
                java.lang.Object r6 = r5.f9191c
                kotlin.jvm.functions.Function2 r4 = r5.f9192d
                r5.f9190b = r1
                r5.f9189a = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L39
                goto L44
            L39:
                r3 = 0
                r5.f9190b = r3
                r5.f9189a = r2
                java.lang.Object r6 = r1.m(r6, r5)
                if (r6 != r0) goto L45
            L44:
                return r0
            L45:
                vb.H r6 = p293vb.H.f36859a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: Wb.n.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final InterfaceC1024d a(InterfaceC1024d interfaceC1024d, Function2 function2) {
        return AbstractC1026f.v(interfaceC1024d, new a(function2, null));
    }

    public static final InterfaceC1024d b(InterfaceC1024d interfaceC1024d, Jb.n nVar) {
        return new Xb.i(nVar, interfaceC1024d, null, 0, null, 28, null);
    }
}
