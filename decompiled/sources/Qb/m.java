package Qb;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m extends l {

    public static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f6246a;

        public a(Iterator it) {
            this.f6246a = it;
        }

        @Override // Qb.g
        public Iterator iterator() {
            return this.f6246a;
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f6247a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function0 function0) {
            super(1);
            this.f6247a = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object it) {
            kotlin.jvm.internal.q.g(it, "it");
            return this.f6247a.invoke();
        }
    }

    public static g c(Iterator it) {
        kotlin.jvm.internal.q.g(it, "<this>");
        return d(new a(it));
    }

    public static g d(g gVar) {
        kotlin.jvm.internal.q.g(gVar, "<this>");
        return gVar instanceof Qb.a ? gVar : new Qb.a(gVar);
    }

    public static g e() {
        return d.f6228a;
    }

    public static g f(Function0 nextFunction) {
        kotlin.jvm.internal.q.g(nextFunction, "nextFunction");
        return d(new f(nextFunction, new b(nextFunction)));
    }
}
