package Y;

import Wb.InterfaceC1024d;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes.dex */
public final class d implements T.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T.h f9618a;

    static final class a extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f9621c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, Ab.d dVar) {
            super(2, dVar);
            this.f9621c = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, Ab.d dVar) {
            return ((a) create(fVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = new a(this.f9621c, dVar);
            aVar.f9620b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f9619a;
            if (i10 == 0) {
                s.b(obj);
                f fVar = (f) this.f9620b;
                Function2 function2 = this.f9621c;
                this.f9619a = 1;
                obj = function2.invoke(fVar, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            f fVar2 = (f) obj;
            q.e(fVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((c) fVar2).f();
            return fVar2;
        }
    }

    public d(T.h delegate) {
        q.g(delegate, "delegate");
        this.f9618a = delegate;
    }

    @Override // T.h
    public Object a(Function2 function2, Ab.d dVar) {
        return this.f9618a.a(new a(function2, null), dVar);
    }

    @Override // T.h
    public InterfaceC1024d getData() {
        return this.f9618a.getData();
    }
}
