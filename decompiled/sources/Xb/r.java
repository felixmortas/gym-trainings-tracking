package Xb;

import Wb.InterfaceC1025e;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.O;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Jb.n f9602a;

    /* synthetic */ class a extends AbstractC2192n implements Jb.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9603a = new a();

        a() {
            super(3, InterfaceC1025e.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // Jb.n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1025e interfaceC1025e, Object obj, Ab.d dVar) {
            return interfaceC1025e.m(obj, dVar);
        }
    }

    static {
        a aVar = a.f9603a;
        kotlin.jvm.internal.q.e(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f9602a = (Jb.n) O.e(aVar, 3);
    }
}
