package Xb;

import Tb.InterfaceC0956u0;
import Yb.B;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    static final class a extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f9604a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q qVar) {
            super(2);
            this.f9604a = qVar;
        }

        public final Integer a(int i10, Ab.g.b bVar) {
            Ab.g.c key = bVar.getKey();
            Ab.g.b bVarD = this.f9604a.f9597b.d(key);
            if (key != InterfaceC0956u0.f7773N) {
                return Integer.valueOf(bVar != bVarD ? androidx.customview.widget.a.INVALID_ID : i10 + 1);
            }
            InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) bVarD;
            kotlin.jvm.internal.q.e(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
            InterfaceC0956u0 interfaceC0956u0B = s.b((InterfaceC0956u0) bVar, interfaceC0956u0);
            if (interfaceC0956u0B == interfaceC0956u0) {
                if (interfaceC0956u0 != null) {
                    i10++;
                }
                return Integer.valueOf(i10);
            }
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC0956u0B + ", expected child of " + interfaceC0956u0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (Ab.g.b) obj2);
        }
    }

    public static final void a(q qVar, Ab.g gVar) {
        if (((Number) gVar.g1(0, new a(qVar))).intValue() == qVar.f9598c) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + qVar.f9597b + ",\n\t\tbut emission happened in " + gVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    public static final InterfaceC0956u0 b(InterfaceC0956u0 interfaceC0956u0, InterfaceC0956u0 interfaceC0956u1) {
        while (interfaceC0956u0 != null) {
            if (interfaceC0956u0 == interfaceC0956u1 || !(interfaceC0956u0 instanceof B)) {
                return interfaceC0956u0;
            }
            interfaceC0956u0 = interfaceC0956u0.getParent();
        }
        return null;
    }
}
