package ic;

import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ic.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2035a implements p069ec.b {
    public /* synthetic */ AbstractC2035a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void i(AbstractC2035a abstractC2035a, p111hc.c cVar, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        abstractC2035a.h(cVar, i10, obj, z10);
    }

    private final int j(p111hc.c cVar, Object obj) {
        int iE = cVar.e(getDescriptor());
        c(obj, iE);
        return iE;
    }

    protected abstract Object a();

    protected abstract int b(Object obj);

    protected abstract void c(Object obj, int i10);

    protected abstract Iterator d(Object obj);

    @Override // p069ec.a
    public Object deserialize(p111hc.e decoder) {
        kotlin.jvm.internal.q.g(decoder, "decoder");
        return f(decoder, null);
    }

    protected abstract int e(Object obj);

    public final Object f(p111hc.e decoder, Object obj) {
        Object objA;
        kotlin.jvm.internal.q.g(decoder, "decoder");
        if (obj == null || (objA = k(obj)) == null) {
            objA = a();
        }
        Object obj2 = objA;
        int iB = b(obj2);
        p111hc.c cVarB = decoder.b(getDescriptor());
        if (!cVarB.o()) {
            while (true) {
                int iQ = cVarB.q(getDescriptor());
                if (iQ == -1) {
                    break;
                }
                i(this, cVarB, iB + iQ, obj2, false, 8, null);
            }
        } else {
            g(cVarB, obj2, iB, j(cVarB, obj2));
        }
        cVarB.c(getDescriptor());
        return l(obj2);
    }

    protected abstract void g(p111hc.c cVar, Object obj, int i10, int i11);

    protected abstract void h(p111hc.c cVar, int i10, Object obj, boolean z10);

    protected abstract Object k(Object obj);

    protected abstract Object l(Object obj);

    private AbstractC2035a() {
    }
}
