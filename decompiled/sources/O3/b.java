package O3;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class b extends O3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5398b = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f5402f = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f5400d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f5401e = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f5399c = new Handler(Looper.getMainLooper());

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (b.this.f5398b) {
                ArrayList arrayList = b.this.f5401e;
                b bVar = b.this;
                bVar.f5401e = bVar.f5400d;
                b.this.f5400d = arrayList;
            }
            int size = b.this.f5401e.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((O3.a.InterfaceC0111a) b.this.f5401e.get(i10)).release();
            }
            b.this.f5401e.clear();
        }
    }

    @Override // O3.a
    public void a(O3.a.InterfaceC0111a interfaceC0111a) {
        synchronized (this.f5398b) {
            this.f5400d.remove(interfaceC0111a);
        }
    }

    @Override // O3.a
    public void d(O3.a.InterfaceC0111a interfaceC0111a) {
        if (!O3.a.c()) {
            interfaceC0111a.release();
            return;
        }
        synchronized (this.f5398b) {
            try {
                if (this.f5400d.contains(interfaceC0111a)) {
                    return;
                }
                this.f5400d.add(interfaceC0111a);
                boolean z10 = true;
                if (this.f5400d.size() != 1) {
                    z10 = false;
                }
                if (z10) {
                    this.f5399c.post(this.f5402f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
