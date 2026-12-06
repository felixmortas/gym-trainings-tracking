package Tb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class F {

    static final class a extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7682a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Ab.g invoke(Ab.g gVar, Ab.g.b bVar) {
            return gVar.i0(bVar);
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f7683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f7684b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlin.jvm.internal.J j10, boolean z10) {
            super(2);
            this.f7683a = j10;
            this.f7684b = z10;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Ab.g invoke(Ab.g gVar, Ab.g.b bVar) {
            return gVar.i0(bVar);
        }
    }

    static final class c extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f7685a = new c();

        c() {
            super(2);
        }

        public final Boolean a(boolean z10, Ab.g.b bVar) {
            return Boolean.valueOf(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Boolean) obj).booleanValue(), (Ab.g.b) obj2);
        }
    }

    private static final Ab.g a(Ab.g gVar, Ab.g gVar2, boolean z10) {
        boolean zC = c(gVar);
        boolean zC2 = c(gVar2);
        if (!zC && !zC2) {
            return gVar.i0(gVar2);
        }
        kotlin.jvm.internal.J j10 = new kotlin.jvm.internal.J();
        j10.f30994a = gVar2;
        Ab.h hVar = Ab.h.f580a;
        Ab.g gVar3 = (Ab.g) gVar.g1(hVar, new b(j10, z10));
        if (zC2) {
            j10.f30994a = ((Ab.g) j10.f30994a).g1(hVar, a.f7682a);
        }
        return gVar3.i0((Ab.g) j10.f30994a);
    }

    public static final String b(Ab.g gVar) {
        return null;
    }

    private static final boolean c(Ab.g gVar) {
        return ((Boolean) gVar.g1(Boolean.FALSE, c.f7685a)).booleanValue();
    }

    public static final Ab.g d(Ab.g gVar, Ab.g gVar2) {
        return !c(gVar2) ? gVar.i0(gVar2) : a(gVar, gVar2, false);
    }

    public static final Ab.g e(J j10, Ab.g gVar) {
        Ab.g gVarA = a(j10.X(), gVar, true);
        return (gVarA == Y.a() || gVarA.d(Ab.e.f577J) != null) ? gVarA : gVarA.i0(Y.a());
    }

    public static final c1 f(kotlin.coroutines.jvm.internal.e eVar) {
        while (!(eVar instanceof V) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof c1) {
                return (c1) eVar;
            }
        }
        return null;
    }

    public static final c1 g(Ab.d dVar, Ab.g gVar, Object obj) {
        if (!(dVar instanceof kotlin.coroutines.jvm.internal.e) || gVar.d(d1.f7733a) == null) {
            return null;
        }
        c1 c1VarF = f((kotlin.coroutines.jvm.internal.e) dVar);
        if (c1VarF != null) {
            c1VarF.M0(gVar, obj);
        }
        return c1VarF;
    }
}
