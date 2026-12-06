package Yb;

import Tb.S0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F f9898a = new F("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2 f9899b = a.f9902a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Function2 f9900c = b.f9903a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Function2 f9901d = c.f9904a;

    static final class a extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9902a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, Ab.g.b bVar) {
            if (!(bVar instanceof S0)) {
                return obj;
            }
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 1;
            return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9903a = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final S0 invoke(S0 s10, Ab.g.b bVar) {
            if (s10 != null) {
                return s10;
            }
            if (bVar instanceof S0) {
                return (S0) bVar;
            }
            return null;
        }
    }

    static final class c extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f9904a = new c();

        c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final N invoke(N n10, Ab.g.b bVar) {
            if (bVar instanceof S0) {
                S0 s10 = (S0) bVar;
                n10.a(s10, s10.B0(n10.f9907a));
            }
            return n10;
        }
    }

    public static final void a(Ab.g gVar, Object obj) {
        if (obj == f9898a) {
            return;
        }
        if (obj instanceof N) {
            ((N) obj).b(gVar);
            return;
        }
        Object objG1 = gVar.g1(null, f9900c);
        kotlin.jvm.internal.q.e(objG1, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((S0) objG1).j0(gVar, obj);
    }

    public static final Object b(Ab.g gVar) {
        Object objG1 = gVar.g1(0, f9899b);
        kotlin.jvm.internal.q.d(objG1);
        return objG1;
    }

    public static final Object c(Ab.g gVar, Object obj) {
        if (obj == null) {
            obj = b(gVar);
        }
        if (obj == 0) {
            return f9898a;
        }
        if (obj instanceof Integer) {
            return gVar.g1(new N(gVar, ((Number) obj).intValue()), f9901d);
        }
        kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((S0) obj).B0(gVar);
    }
}
