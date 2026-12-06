package Z1;

import androidx.work.impl.E;

/* JADX INFO: loaded from: classes.dex */
public class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E f10016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.o f10017b = new androidx.work.impl.o();

    public s(E e10) {
        this.f10016a = e10;
    }

    public T1.n a() {
        return this.f10017b;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f10016a.v().J().c();
            this.f10017b.a(T1.n.f7602a);
        } catch (Throwable th) {
            this.f10017b.a(new T1.n.b.a(th));
        }
    }
}
