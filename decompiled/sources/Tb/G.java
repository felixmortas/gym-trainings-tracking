package Tb;

import Yb.AbstractC1047n;
import Yb.C1043j;
import Yb.C1046m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public abstract class G extends Ab.a implements Ab.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7687b = new a(null);

    public static final class a extends Ab.b {

        /* JADX INFO: renamed from: Tb.G$a$a, reason: collision with other inner class name */
        static final class C0165a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0165a f7688a = new C0165a();

            C0165a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final G invoke(Ab.g.b bVar) {
                if (bVar instanceof G) {
                    return (G) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
            super(Ab.e.f577J, C0165a.f7688a);
        }
    }

    public G() {
        super(Ab.e.f577J);
    }

    @Override // Ab.a, Ab.g
    public Ab.g N0(Ab.g.c cVar) {
        return Ab.e.a.b(this, cVar);
    }

    @Override // Ab.e
    public final Ab.d R0(Ab.d dVar) {
        return new C1043j(this, dVar);
    }

    @Override // Ab.e
    public final void Y(Ab.d dVar) {
        kotlin.jvm.internal.q.e(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C1043j) dVar).t();
    }

    @Override // Ab.a, Ab.g.b, Ab.g
    public Ab.g.b d(Ab.g.c cVar) {
        return Ab.e.a.a(this, cVar);
    }

    public abstract void o1(Ab.g gVar, Runnable runnable);

    public void p1(Ab.g gVar, Runnable runnable) {
        o1(gVar, runnable);
    }

    public boolean q1(Ab.g gVar) {
        return true;
    }

    public G r1(int i10) {
        AbstractC1047n.a(i10);
        return new C1046m(this, i10);
    }

    public String toString() {
        return N.a(this) + '@' + N.b(this);
    }
}
