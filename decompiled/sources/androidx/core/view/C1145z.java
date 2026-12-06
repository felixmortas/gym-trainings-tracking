package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.AbstractC1203g;
import androidx.lifecycle.InterfaceC1207k;
import androidx.lifecycle.InterfaceC1211o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.core.view.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1145z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f13072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f13073b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f13074c = new HashMap();

    /* JADX INFO: renamed from: androidx.core.view.z$a */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractC1203g f13075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private InterfaceC1207k f13076b;

        a(AbstractC1203g abstractC1203g, InterfaceC1207k interfaceC1207k) {
            this.f13075a = abstractC1203g;
            this.f13076b = interfaceC1207k;
            abstractC1203g.a(interfaceC1207k);
        }

        void a() {
            this.f13075a.d(this.f13076b);
            this.f13076b = null;
        }
    }

    public C1145z(Runnable runnable) {
        this.f13072a = runnable;
    }

    public static /* synthetic */ void a(C1145z c1145z, AbstractC1203g.b bVar, B b10, InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar) {
        c1145z.getClass();
        if (aVar == AbstractC1203g.a.e(bVar)) {
            c1145z.c(b10);
            return;
        }
        if (aVar == AbstractC1203g.a.ON_DESTROY) {
            c1145z.j(b10);
        } else if (aVar == AbstractC1203g.a.b(bVar)) {
            c1145z.f13073b.remove(b10);
            c1145z.f13072a.run();
        }
    }

    public static /* synthetic */ void b(C1145z c1145z, B b10, InterfaceC1211o interfaceC1211o, AbstractC1203g.a aVar) {
        c1145z.getClass();
        if (aVar == AbstractC1203g.a.ON_DESTROY) {
            c1145z.j(b10);
        }
    }

    public void c(B b10) {
        this.f13073b.add(b10);
        this.f13072a.run();
    }

    public void d(final B b10, InterfaceC1211o interfaceC1211o) {
        c(b10);
        AbstractC1203g lifecycle = interfaceC1211o.getLifecycle();
        a aVar = (a) this.f13074c.remove(b10);
        if (aVar != null) {
            aVar.a();
        }
        this.f13074c.put(b10, new a(lifecycle, new InterfaceC1207k() { // from class: androidx.core.view.y
            @Override // androidx.lifecycle.InterfaceC1207k
            public final void a(InterfaceC1211o interfaceC1211o2, AbstractC1203g.a aVar2) {
                C1145z.b(this.f13070a, b10, interfaceC1211o2, aVar2);
            }
        }));
    }

    public void e(final B b10, InterfaceC1211o interfaceC1211o, final AbstractC1203g.b bVar) {
        AbstractC1203g lifecycle = interfaceC1211o.getLifecycle();
        a aVar = (a) this.f13074c.remove(b10);
        if (aVar != null) {
            aVar.a();
        }
        this.f13074c.put(b10, new a(lifecycle, new InterfaceC1207k() { // from class: androidx.core.view.x
            @Override // androidx.lifecycle.InterfaceC1207k
            public final void a(InterfaceC1211o interfaceC1211o2, AbstractC1203g.a aVar2) {
                C1145z.a(this.f13067a, bVar, b10, interfaceC1211o2, aVar2);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f13073b.iterator();
        while (it.hasNext()) {
            ((B) it.next()).d(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator it = this.f13073b.iterator();
        while (it.hasNext()) {
            ((B) it.next()).a(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator it = this.f13073b.iterator();
        while (it.hasNext()) {
            if (((B) it.next()).c(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator it = this.f13073b.iterator();
        while (it.hasNext()) {
            ((B) it.next()).b(menu);
        }
    }

    public void j(B b10) {
        this.f13073b.remove(b10);
        a aVar = (a) this.f13074c.remove(b10);
        if (aVar != null) {
            aVar.a();
        }
        this.f13072a.run();
    }
}
