package Xb;

import Wb.InterfaceC1025e;
import Yb.J;
import kotlin.jvm.functions.Function2;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
final class w implements InterfaceC1025e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ab.g f9608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function2 f9610c;

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1025e f9613c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            super(2, dVar);
            this.f9613c = interfaceC1025e;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Ab.d dVar) {
            return ((a) create(obj, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = new a(this.f9613c, dVar);
            aVar.f9612b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f9611a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                Object obj2 = this.f9612b;
                InterfaceC1025e interfaceC1025e = this.f9613c;
                this.f9611a = 1;
                if (interfaceC1025e.m(obj2, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
            }
            return H.f36859a;
        }
    }

    public w(InterfaceC1025e interfaceC1025e, Ab.g gVar) {
        this.f9608a = gVar;
        this.f9609b = J.b(gVar);
        this.f9610c = new a(interfaceC1025e, null);
    }

    @Override // Wb.InterfaceC1025e
    public Object m(Object obj, Ab.d dVar) {
        Object objB = f.b(this.f9608a, obj, this.f9609b, this.f9610c, dVar);
        return objB == Bb.b.e() ? objB : H.f36859a;
    }
}
