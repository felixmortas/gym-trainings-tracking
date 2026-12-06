package S5;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f7180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7181b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0891c f7182c;

    public i0(AbstractC0891c abstractC0891c, Object obj) {
        this.f7182c = abstractC0891c;
        this.f7180a = obj;
    }

    protected abstract void a(Object obj);

    protected abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f7180a;
                if (this.f7181b) {
                    Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f7181b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f7180a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f7182c.f7117r) {
            this.f7182c.f7117r.remove(this);
        }
    }
}
