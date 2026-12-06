package androidx.work.impl;

import Y1.InterfaceC1033b;
import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends F1.u {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f16569p = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final J1.h c(Context context, J1.h.b configuration) {
            kotlin.jvm.internal.q.g(context, "$context");
            kotlin.jvm.internal.q.g(configuration, "configuration");
            J1.h.b.a aVarA = J1.h.b.f4130f.a(context);
            aVarA.d(configuration.f4132b).c(configuration.f4133c).e(true).a(true);
            return new K1.f().a(aVarA.b());
        }

        public final WorkDatabase b(final Context context, Executor queryExecutor, boolean z10) {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(queryExecutor, "queryExecutor");
            return (WorkDatabase) (z10 ? F1.t.c(context, WorkDatabase.class).c() : F1.t.a(context, WorkDatabase.class, "androidx.work.workdb").f(new J1.h.c() { // from class: androidx.work.impl.y
                @Override // J1.h.c
                public final J1.h a(J1.h.b bVar) {
                    return WorkDatabase.a.c(context, bVar);
                }
            })).g(queryExecutor).a(C1271c.f16643a).b(C1277i.f16677c).b(new s(context, 2, 3)).b(C1278j.f16678c).b(C1279k.f16679c).b(new s(context, 5, 6)).b(l.f16680c).b(m.f16681c).b(n.f16682c).b(new F(context)).b(new s(context, 10, 11)).b(C1274f.f16646c).b(C1275g.f16675c).b(C1276h.f16676c).e().d();
        }

        private a() {
        }
    }

    public static final WorkDatabase D(Context context, Executor executor, boolean z10) {
        return f16569p.b(context, executor, z10);
    }

    public abstract InterfaceC1033b E();

    public abstract Y1.e F();

    public abstract Y1.j G();

    public abstract Y1.o H();

    public abstract Y1.r I();

    public abstract Y1.v J();

    public abstract Y1.z K();
}
