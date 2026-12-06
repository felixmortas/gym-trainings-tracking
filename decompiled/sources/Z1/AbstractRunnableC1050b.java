package Z1;

import Y1.InterfaceC1033b;
import androidx.work.impl.E;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: renamed from: Z1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC1050b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.work.impl.o f9997a = new androidx.work.impl.o();

    /* JADX INFO: renamed from: Z1.b$a */
    class a extends AbstractRunnableC1050b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ E f9998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UUID f9999c;

        a(E e10, UUID uuid) {
            this.f9998b = e10;
            this.f9999c = uuid;
        }

        @Override // Z1.AbstractRunnableC1050b
        void h() {
            WorkDatabase workDatabaseV = this.f9998b.v();
            workDatabaseV.e();
            try {
                a(this.f9998b, this.f9999c.toString());
                workDatabaseV.B();
                workDatabaseV.i();
                g(this.f9998b);
            } catch (Throwable th) {
                workDatabaseV.i();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Z1.b$b, reason: collision with other inner class name */
    class C0202b extends AbstractRunnableC1050b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ E f10000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10001c;

        C0202b(E e10, String str) {
            this.f10000b = e10;
            this.f10001c = str;
        }

        @Override // Z1.AbstractRunnableC1050b
        void h() {
            WorkDatabase workDatabaseV = this.f10000b.v();
            workDatabaseV.e();
            try {
                Iterator it = workDatabaseV.J().l(this.f10001c).iterator();
                while (it.hasNext()) {
                    a(this.f10000b, (String) it.next());
                }
                workDatabaseV.B();
                workDatabaseV.i();
                g(this.f10000b);
            } catch (Throwable th) {
                workDatabaseV.i();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Z1.b$c */
    class c extends AbstractRunnableC1050b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ E f10002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f10004d;

        c(E e10, String str, boolean z10) {
            this.f10002b = e10;
            this.f10003c = str;
            this.f10004d = z10;
        }

        @Override // Z1.AbstractRunnableC1050b
        void h() {
            WorkDatabase workDatabaseV = this.f10002b.v();
            workDatabaseV.e();
            try {
                Iterator it = workDatabaseV.J().g(this.f10003c).iterator();
                while (it.hasNext()) {
                    a(this.f10002b, (String) it.next());
                }
                workDatabaseV.B();
                workDatabaseV.i();
                if (this.f10004d) {
                    g(this.f10002b);
                }
            } catch (Throwable th) {
                workDatabaseV.i();
                throw th;
            }
        }
    }

    public static AbstractRunnableC1050b b(UUID uuid, E e10) {
        return new a(e10, uuid);
    }

    public static AbstractRunnableC1050b c(String str, E e10, boolean z10) {
        return new c(e10, str, z10);
    }

    public static AbstractRunnableC1050b d(String str, E e10) {
        return new C0202b(e10, str);
    }

    private void f(WorkDatabase workDatabase, String str) {
        Y1.v vVarJ = workDatabase.J();
        InterfaceC1033b interfaceC1033bE = workDatabase.E();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            T1.u uVarH = vVarJ.h(str2);
            if (uVarH != T1.u.SUCCEEDED && uVarH != T1.u.FAILED) {
                vVarJ.t(T1.u.CANCELLED, str2);
            }
            linkedList.addAll(interfaceC1033bE.b(str2));
        }
    }

    void a(E e10, String str) {
        f(e10.v(), str);
        e10.s().p(str);
        Iterator it = e10.t().iterator();
        while (it.hasNext()) {
            ((androidx.work.impl.t) it.next()).b(str);
        }
    }

    public T1.n e() {
        return this.f9997a;
    }

    void g(E e10) {
        androidx.work.impl.u.b(e10.o(), e10.v(), e10.t());
    }

    abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            h();
            this.f9997a.a(T1.n.f7602a);
        } catch (Throwable th) {
            this.f9997a.a(new T1.n.b.a(th));
        }
    }
}
