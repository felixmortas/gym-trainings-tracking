package Y;

import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    static final class a extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f9627c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, Ab.d dVar) {
            super(2, dVar);
            this.f9627c = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, Ab.d dVar) {
            return ((a) create(fVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = new a(this.f9627c, dVar);
            aVar.f9626b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f9625a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c cVar = (c) this.f9626b;
                s.b(obj);
                return cVar;
            }
            s.b(obj);
            c cVarC = ((f) this.f9626b).c();
            Function2 function2 = this.f9627c;
            this.f9626b = cVarC;
            this.f9625a = 1;
            return function2.invoke(cVarC, this) == objE ? objE : cVarC;
        }
    }

    public static final Object a(T.h hVar, Function2 function2, Ab.d dVar) {
        return hVar.a(new a(function2, null), dVar);
    }
}
