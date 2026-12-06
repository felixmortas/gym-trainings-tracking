package L5;

import R5.InterfaceC0859l;
import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends p126j0.a implements InterfaceC0859l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Semaphore f4535o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Set f4536p;

    public g(Context context, Set set) {
        super(context);
        this.f4535o = new Semaphore(0);
        this.f4536p = set;
    }

    @Override // p126j0.a
    public final /* bridge */ /* synthetic */ Object G() {
        Iterator it = this.f4536p.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((Q5.f) it.next()).l(this)) {
                i10++;
            }
        }
        try {
            this.f4535o.tryAcquire(i10, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e10) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e10);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // R5.InterfaceC0859l
    public final void a() {
        this.f4535o.release();
    }

    @Override // p126j0.c
    protected final void s() {
        this.f4535o.drainPermits();
        i();
    }
}
