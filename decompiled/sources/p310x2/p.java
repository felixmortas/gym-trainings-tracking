package p310x2;

import A2.j;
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
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import p323y2.f;
import p323y2.h;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final h f38159s = h.f("com.bumptech.glide.integration.webp.decoder.WebpFrameLoader.CacheStrategy", o.f38148d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f38160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f38161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f38162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final m f38163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final B2.d f38164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f38167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f38168i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f38169j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38170k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a f38171l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f38172m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p323y2.m f38173n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f38174o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f38175p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38176q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f38177r;

    static class a extends P2.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Handler f38178d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f38179e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f38180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap f38181g;

        a(Handler handler, int i10, long j10) {
            this.f38178d = handler;
            this.f38179e = i10;
            this.f38180f = j10;
        }

        Bitmap b() {
            return this.f38181g;
        }

        @Override // P2.j
        public void d(Drawable drawable) {
            this.f38181g = null;
        }

        @Override // P2.j
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void h(Bitmap bitmap, Q2.d dVar) {
            this.f38181g = bitmap;
            this.f38178d.sendMessageAtTime(this.f38178d.obtainMessage(1, this), this.f38180f);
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
                p.this.n((a) message.obj);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            p.this.f38163d.clear((a) message.obj);
            return false;
        }
    }

    private static class d implements f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f38183b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f38184c;

        d(f fVar, int i10) {
            this.f38183b = fVar;
            this.f38184c = i10;
        }

        @Override // p323y2.f
        public boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f38183b.equals(dVar.f38183b) && this.f38184c == dVar.f38184c) {
                    return true;
                }
            }
            return false;
        }

        @Override // p323y2.f
        public int hashCode() {
            return (this.f38183b.hashCode() * 31) + this.f38184c;
        }

        @Override // p323y2.f
        public void updateDiskCacheKey(MessageDigest messageDigest) {
            messageDigest.update(ByteBuffer.allocate(12).putInt(this.f38184c).array());
            this.f38183b.updateDiskCacheKey(messageDigest);
        }
    }

    public p(com.bumptech.glide.c cVar, i iVar, int i10, int i11, p323y2.m mVar, Bitmap bitmap) {
        this(cVar.h(), com.bumptech.glide.c.D(cVar.j()), iVar, null, j(com.bumptech.glide.c.D(cVar.j()), i10, i11), mVar, bitmap);
    }

    private f g(int i10) {
        return new d(new R2.d(this.f38160a), i10);
    }

    private static l j(m mVar, int i10, int i11) {
        return mVar.asBitmap().apply(((com.bumptech.glide.request.h) ((com.bumptech.glide.request.h) com.bumptech.glide.request.h.diskCacheStrategyOf(j.f338b).useAnimationPool(true)).skipMemoryCache(true)).override(i10, i11));
    }

    private void m() {
        if (!this.f38165f || this.f38166g) {
            return;
        }
        if (this.f38167h) {
            k.a(this.f38174o == null, "Pending target must be null when starting from the first frame");
            this.f38160a.f();
            this.f38167h = false;
        }
        a aVar = this.f38174o;
        if (aVar != null) {
            this.f38174o = null;
            n(aVar);
            return;
        }
        this.f38166g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f38160a.e());
        this.f38160a.b();
        int iG = this.f38160a.g();
        this.f38171l = new a(this.f38161b, iG, jUptimeMillis);
        this.f38168i.apply(com.bumptech.glide.request.h.signatureOf(g(iG)).skipMemoryCache(this.f38160a.l().c())).load(this.f38160a).into(this.f38171l);
    }

    private void o() {
        Bitmap bitmap = this.f38172m;
        if (bitmap != null) {
            this.f38164e.c(bitmap);
            this.f38172m = null;
        }
    }

    private void q() {
        if (this.f38165f) {
            return;
        }
        this.f38165f = true;
        this.f38170k = false;
        m();
    }

    private void r() {
        this.f38165f = false;
    }

    void a() {
        this.f38162c.clear();
        o();
        r();
        a aVar = this.f38169j;
        if (aVar != null) {
            this.f38163d.clear(aVar);
            this.f38169j = null;
        }
        a aVar2 = this.f38171l;
        if (aVar2 != null) {
            this.f38163d.clear(aVar2);
            this.f38171l = null;
        }
        a aVar3 = this.f38174o;
        if (aVar3 != null) {
            this.f38163d.clear(aVar3);
            this.f38174o = null;
        }
        this.f38160a.clear();
        this.f38170k = true;
    }

    ByteBuffer b() {
        return this.f38160a.getData().asReadOnlyBuffer();
    }

    Bitmap c() {
        a aVar = this.f38169j;
        return aVar != null ? aVar.b() : this.f38172m;
    }

    int d() {
        a aVar = this.f38169j;
        if (aVar != null) {
            return aVar.f38179e;
        }
        return -1;
    }

    Bitmap e() {
        return this.f38172m;
    }

    int f() {
        return this.f38160a.c();
    }

    int h() {
        return this.f38177r;
    }

    int i() {
        return this.f38160a.n();
    }

    int k() {
        return this.f38160a.h() + this.f38175p;
    }

    int l() {
        return this.f38176q;
    }

    void n(a aVar) {
        this.f38166g = false;
        if (this.f38170k) {
            this.f38161b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f38165f) {
            if (this.f38167h) {
                this.f38161b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f38174o = aVar;
                return;
            }
        }
        if (aVar.b() != null) {
            o();
            a aVar2 = this.f38169j;
            this.f38169j = aVar;
            for (int size = this.f38162c.size() - 1; size >= 0; size--) {
                try {
                    b bVar = (b) this.f38162c.get(size);
                    if (bVar != null) {
                        bVar.a();
                    }
                } catch (IndexOutOfBoundsException e10) {
                    e10.printStackTrace();
                }
            }
            if (aVar2 != null) {
                this.f38161b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m();
    }

    void p(p323y2.m mVar, Bitmap bitmap) {
        this.f38173n = (p323y2.m) k.d(mVar);
        this.f38172m = (Bitmap) k.d(bitmap);
        this.f38168i = this.f38168i.apply(new com.bumptech.glide.request.h().transform(mVar));
        this.f38175p = S2.l.i(bitmap);
        this.f38176q = bitmap.getWidth();
        this.f38177r = bitmap.getHeight();
    }

    void s(b bVar) {
        if (this.f38170k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f38162c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f38162c.isEmpty();
        this.f38162c.add(bVar);
        if (zIsEmpty) {
            q();
        }
    }

    void t(b bVar) {
        this.f38162c.remove(bVar);
        if (this.f38162c.isEmpty()) {
            r();
        }
    }

    p(B2.d dVar, m mVar, i iVar, Handler handler, l lVar, p323y2.m mVar2, Bitmap bitmap) {
        this.f38162c = new ArrayList();
        this.f38165f = false;
        this.f38166g = false;
        this.f38167h = false;
        this.f38163d = mVar;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f38164e = dVar;
        this.f38161b = handler;
        this.f38168i = lVar;
        this.f38160a = iVar;
        p(mVar2, bitmap);
    }
}
