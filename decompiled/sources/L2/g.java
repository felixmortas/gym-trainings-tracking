package L2;

import S2.k;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.l;
import com.bumptech.glide.m;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p271u2.a f4451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f4452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f4453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final m f4454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B2.d f4455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f4457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f4458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f4459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f4460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f4462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f4463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p323y2.m f4464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f4465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4466p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4467q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4468r;

    static class a extends P2.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f4469d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f4470e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f4471f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap f4472g;

        a(Handler handler, int i10, long j10) {
            this.f4469d = handler;
            this.f4470e = i10;
            this.f4471f = j10;
        }

        Bitmap b() {
            return this.f4472g;
        }

        @Override // P2.j
        public void d(Drawable drawable) {
            this.f4472g = null;
        }

        @Override // P2.j
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void h(Bitmap bitmap, Q2.d dVar) {
            this.f4472g = bitmap;
            this.f4469d.sendMessageAtTime(this.f4469d.obtainMessage(1, this), this.f4471f);
        }
    }

    public interface b {
        void a();
    }

    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                g.this.m((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            g.this.f4454d.clear((a) message.obj);
            return false;
        }
    }

    g(com.bumptech.glide.c cVar, p271u2.a aVar, int i10, int i11, p323y2.m mVar, Bitmap bitmap) {
        this(cVar.h(), com.bumptech.glide.c.D(cVar.j()), aVar, null, i(com.bumptech.glide.c.D(cVar.j()), i10, i11), mVar, bitmap);
    }

    private static p323y2.f g() {
        return new R2.d(Double.valueOf(Math.random()));
    }

    private static l i(m mVar, int i10, int i11) {
        return mVar.asBitmap().apply(((com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) com.bumptech.glide.request.h.diskCacheStrategyOf(A2.j.f338b).useAnimationPool(true)).skipMemoryCache(true)).override(i10, i11));
    }

    private void l() {
        if (!this.f4456f || this.f4457g) {
            return;
        }
        if (this.f4458h) {
            k.a(this.f4465o == null, "Pending target must be null when starting from the first frame");
            this.f4451a.f();
            this.f4458h = false;
        }
        a aVar = this.f4465o;
        if (aVar != null) {
            this.f4465o = null;
            m(aVar);
            return;
        }
        this.f4457g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f4451a.e());
        this.f4451a.b();
        this.f4462l = new a(this.f4452b, this.f4451a.g(), jUptimeMillis);
        this.f4459i.apply((com.bumptech.glide.request.a) com.bumptech.glide.request.h.signatureOf(g())).m16load(this.f4451a).into(this.f4462l);
    }

    private void n() {
        Bitmap bitmap = this.f4463m;
        if (bitmap != null) {
            this.f4455e.c(bitmap);
            this.f4463m = null;
        }
    }

    private void p() {
        if (this.f4456f) {
            return;
        }
        this.f4456f = true;
        this.f4461k = false;
        l();
    }

    private void q() {
        this.f4456f = false;
    }

    void a() {
        this.f4453c.clear();
        n();
        q();
        a aVar = this.f4460j;
        if (aVar != null) {
            this.f4454d.clear(aVar);
            this.f4460j = null;
        }
        a aVar2 = this.f4462l;
        if (aVar2 != null) {
            this.f4454d.clear(aVar2);
            this.f4462l = null;
        }
        a aVar3 = this.f4465o;
        if (aVar3 != null) {
            this.f4454d.clear(aVar3);
            this.f4465o = null;
        }
        this.f4451a.clear();
        this.f4461k = true;
    }

    ByteBuffer b() {
        return this.f4451a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f4460j;
        return aVar != null ? aVar.b() : this.f4463m;
    }

    int d() {
        a aVar = this.f4460j;
        if (aVar != null) {
            return aVar.f4470e;
        }
        return -1;
    }

    Bitmap e() {
        return this.f4463m;
    }

    int f() {
        return this.f4451a.c();
    }

    int h() {
        return this.f4468r;
    }

    int j() {
        return this.f4451a.h() + this.f4466p;
    }

    int k() {
        return this.f4467q;
    }

    void m(a aVar) {
        this.f4457g = false;
        if (this.f4461k) {
            this.f4452b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f4456f) {
            if (this.f4458h) {
                this.f4452b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f4465o = aVar;
                return;
            }
        }
        if (aVar.b() != null) {
            n();
            a aVar2 = this.f4460j;
            this.f4460j = aVar;
            for (int size = this.f4453c.size() - 1; size >= 0; size--) {
                ((b) this.f4453c.get(size)).a();
            }
            if (aVar2 != null) {
                this.f4452b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        l();
    }

    void o(p323y2.m mVar, Bitmap bitmap) {
        this.f4464n = (p323y2.m) k.d(mVar);
        this.f4463m = (Bitmap) k.d(bitmap);
        this.f4459i = this.f4459i.apply(new com.bumptech.glide.request.h().transform(mVar));
        this.f4466p = S2.l.i(bitmap);
        this.f4467q = bitmap.getWidth();
        this.f4468r = bitmap.getHeight();
    }

    void r(b bVar) {
        if (this.f4461k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f4453c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f4453c.isEmpty();
        this.f4453c.add(bVar);
        if (zIsEmpty) {
            p();
        }
    }

    void s(b bVar) {
        this.f4453c.remove(bVar);
        if (this.f4453c.isEmpty()) {
            q();
        }
    }

    g(B2.d dVar, m mVar, p271u2.a aVar, Handler handler, l lVar, p323y2.m mVar2, Bitmap bitmap) {
        this.f4453c = new ArrayList();
        this.f4454d = mVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f4455e = dVar;
        this.f4452b = handler;
        this.f4459i = lVar;
        this.f4451a = aVar;
        o(mVar2, bitmap);
    }
}
