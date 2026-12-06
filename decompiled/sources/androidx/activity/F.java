package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f10547b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Function0 f10548c;

    public F(boolean z10) {
        this.f10546a = z10;
    }

    public final void a(InterfaceC1058c cancellable) {
        kotlin.jvm.internal.q.g(cancellable, "cancellable");
        this.f10547b.add(cancellable);
    }

    public final Function0 b() {
        return this.f10548c;
    }

    public void c() {
    }

    public abstract void d();

    public void e(C1057b backEvent) {
        kotlin.jvm.internal.q.g(backEvent, "backEvent");
    }

    public void f(C1057b backEvent) {
        kotlin.jvm.internal.q.g(backEvent, "backEvent");
    }

    public final boolean g() {
        return this.f10546a;
    }

    public final void h() {
        Iterator it = this.f10547b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1058c) it.next()).cancel();
        }
    }

    public final void i(InterfaceC1058c cancellable) {
        kotlin.jvm.internal.q.g(cancellable, "cancellable");
        this.f10547b.remove(cancellable);
    }

    public final void j(boolean z10) {
        this.f10546a = z10;
        Function0 function0 = this.f10548c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void k(Function0 function0) {
        this.f10548c = function0;
    }
}
