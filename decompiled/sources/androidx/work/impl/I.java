package androidx.work.impl;

import Z1.AbstractC1052d;
import Z1.RunnableC1051c;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    static final class a extends kotlin.jvm.internal.r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ T1.w f16529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ E f16530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f16531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o f16532d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(T1.w wVar, E e10, String str, o oVar) {
            super(0);
            this.f16529a = wVar;
            this.f16530b = e10;
            this.f16531c = str;
            this.f16532d = oVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m9invoke();
            return p293vb.H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m9invoke() {
            new RunnableC1051c(new x(this.f16530b, this.f16531c, T1.e.KEEP, AbstractC2399p.e(this.f16529a)), this.f16532d).run();
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16533a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Y1.u spec) {
            kotlin.jvm.internal.q.g(spec, "spec");
            return spec.j() ? "Periodic" : "OneTime";
        }
    }

    public static final T1.n c(final E e10, final String name, final T1.w workRequest) {
        kotlin.jvm.internal.q.g(e10, "<this>");
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(workRequest, "workRequest");
        final o oVar = new o();
        final a aVar = new a(workRequest, e10, name, oVar);
        e10.w().b().execute(new Runnable() { // from class: androidx.work.impl.G
            @Override // java.lang.Runnable
            public final void run() {
                I.d(e10, name, oVar, aVar, workRequest);
            }
        });
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(E this_enqueueUniquelyNamedPeriodic, String name, o operation, Function0 enqueueNew, T1.w workRequest) {
        kotlin.jvm.internal.q.g(this_enqueueUniquelyNamedPeriodic, "$this_enqueueUniquelyNamedPeriodic");
        kotlin.jvm.internal.q.g(name, "$name");
        kotlin.jvm.internal.q.g(operation, "$operation");
        kotlin.jvm.internal.q.g(enqueueNew, "$enqueueNew");
        kotlin.jvm.internal.q.g(workRequest, "$workRequest");
        Y1.v vVarJ = this_enqueueUniquelyNamedPeriodic.v().J();
        List listQ = vVarJ.q(name);
        if (listQ.size() > 1) {
            e(operation, "Can't apply UPDATE policy to the chains of work.");
            return;
        }
        Y1.u.b bVar = (Y1.u.b) AbstractC2399p.e0(listQ);
        if (bVar == null) {
            enqueueNew.invoke();
            return;
        }
        Y1.u uVarI = vVarJ.i(bVar.f9728a);
        if (uVarI == null) {
            operation.a(new T1.n.b.a(new IllegalStateException("WorkSpec with " + bVar.f9728a + ", that matches a name \"" + name + "\", wasn't found")));
            return;
        }
        if (!uVarI.j()) {
            e(operation, "Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            return;
        }
        if (bVar.f9729b == T1.u.CANCELLED) {
            vVarJ.a(bVar.f9728a);
            enqueueNew.invoke();
            return;
        }
        Y1.u uVarE = Y1.u.e(workRequest.d(), bVar.f9728a, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 1048574, null);
        try {
            r processor = this_enqueueUniquelyNamedPeriodic.s();
            kotlin.jvm.internal.q.f(processor, "processor");
            WorkDatabase workDatabase = this_enqueueUniquelyNamedPeriodic.v();
            kotlin.jvm.internal.q.f(workDatabase, "workDatabase");
            androidx.work.a configuration = this_enqueueUniquelyNamedPeriodic.o();
            kotlin.jvm.internal.q.f(configuration, "configuration");
            List schedulers = this_enqueueUniquelyNamedPeriodic.t();
            kotlin.jvm.internal.q.f(schedulers, "schedulers");
            f(processor, workDatabase, configuration, schedulers, uVarE, workRequest.c());
            operation.a(T1.n.f7602a);
        } catch (Throwable th) {
            operation.a(new T1.n.b.a(th));
        }
    }

    private static final void e(o oVar, String str) {
        oVar.a(new T1.n.b.a(new UnsupportedOperationException(str)));
    }

    private static final T1.v.a f(r rVar, final WorkDatabase workDatabase, androidx.work.a aVar, final List list, final Y1.u uVar, final Set set) {
        final String str = uVar.f9708a;
        final Y1.u uVarI = workDatabase.J().i(str);
        if (uVarI == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (uVarI.f9709b.b()) {
            return T1.v.a.NOT_APPLIED;
        }
        if (uVarI.j() ^ uVar.j()) {
            b bVar = b.f16533a;
            throw new UnsupportedOperationException("Can't update " + ((String) bVar.invoke(uVarI)) + " Worker to " + ((String) bVar.invoke(uVar)) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zK = rVar.k(str);
        if (!zK) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((t) it.next()).b(str);
            }
        }
        workDatabase.A(new Runnable() { // from class: androidx.work.impl.H
            @Override // java.lang.Runnable
            public final void run() {
                I.g(workDatabase, uVar, uVarI, list, str, set, zK);
            }
        });
        if (!zK) {
            u.b(aVar, workDatabase, list);
        }
        return zK ? T1.v.a.APPLIED_FOR_NEXT_RUN : T1.v.a.APPLIED_IMMEDIATELY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(WorkDatabase workDatabase, Y1.u newWorkSpec, Y1.u oldWorkSpec, List schedulers, String workSpecId, Set tags, boolean z10) {
        kotlin.jvm.internal.q.g(workDatabase, "$workDatabase");
        kotlin.jvm.internal.q.g(newWorkSpec, "$newWorkSpec");
        kotlin.jvm.internal.q.g(oldWorkSpec, "$oldWorkSpec");
        kotlin.jvm.internal.q.g(schedulers, "$schedulers");
        kotlin.jvm.internal.q.g(workSpecId, "$workSpecId");
        kotlin.jvm.internal.q.g(tags, "$tags");
        Y1.v vVarJ = workDatabase.J();
        Y1.z zVarK = workDatabase.K();
        vVarJ.k(AbstractC1052d.b(schedulers, Y1.u.e(newWorkSpec, null, oldWorkSpec.f9709b, null, null, null, null, 0L, 0L, 0L, null, oldWorkSpec.f9718k, null, 0L, oldWorkSpec.f9721n, 0L, 0L, false, null, 0, oldWorkSpec.f() + 1, 515069, null)));
        zVarK.b(workSpecId);
        zVarK.d(workSpecId, tags);
        if (z10) {
            return;
        }
        vVarJ.p(workSpecId, -1L);
        workDatabase.I().a(workSpecId);
    }
}
