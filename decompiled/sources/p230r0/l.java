package p230r0;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public final class l implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f34953b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f34954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f34955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f34956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private g f34957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f34958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f34959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f34960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f34961j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private g f34962k;

    public static final class a implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f34963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g.a f34964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C f34965c;

        public a(Context context) {
            this(context, new m.b());
        }

        @Override // r0.g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l a() {
            l lVar = new l(this.f34963a, this.f34964b.a());
            C c10 = this.f34965c;
            if (c10 != null) {
                lVar.m(c10);
            }
            return lVar;
        }

        public a(Context context, g.a aVar) {
            this.f34963a = context.getApplicationContext();
            this.f34964b = aVar;
        }
    }

    public l(Context context, g gVar) {
        this.f34952a = context.getApplicationContext();
        this.f34954c = (g) AbstractC2240a.e(gVar);
    }

    private void o(g gVar) {
        for (int i10 = 0; i10 < this.f34953b.size(); i10++) {
            gVar.m((C) this.f34953b.get(i10));
        }
    }

    private g p() {
        if (this.f34956e == null) {
            C2286a c2286a = new C2286a(this.f34952a);
            this.f34956e = c2286a;
            o(c2286a);
        }
        return this.f34956e;
    }

    private g q() {
        if (this.f34957f == null) {
            C2289d c2289d = new C2289d(this.f34952a);
            this.f34957f = c2289d;
            o(c2289d);
        }
        return this.f34957f;
    }

    private g r() {
        if (this.f34960i == null) {
            e eVar = new e();
            this.f34960i = eVar;
            o(eVar);
        }
        return this.f34960i;
    }

    private g s() {
        if (this.f34955d == null) {
            p pVar = new p();
            this.f34955d = pVar;
            o(pVar);
        }
        return this.f34955d;
    }

    private g t() {
        if (this.f34961j == null) {
            z zVar = new z(this.f34952a);
            this.f34961j = zVar;
            o(zVar);
        }
        return this.f34961j;
    }

    private g u() {
        if (this.f34958g == null) {
            try {
                g gVar = (g) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                this.f34958g = gVar;
                o(gVar);
            } catch (ClassNotFoundException unused) {
                q.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.f34958g == null) {
                this.f34958g = this.f34954c;
            }
        }
        return this.f34958g;
    }

    private g v() {
        if (this.f34959h == null) {
            D d10 = new D();
            this.f34959h = d10;
            o(d10);
        }
        return this.f34959h;
    }

    private void w(g gVar, C c10) {
        if (gVar != null) {
            gVar.m(c10);
        }
    }

    @Override // p230r0.g
    public long a(k kVar) {
        AbstractC2240a.g(this.f34962k == null);
        String scheme = kVar.f34931a.getScheme();
        if (N.P0(kVar.f34931a)) {
            String path = kVar.f34931a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f34962k = s();
            } else {
                this.f34962k = p();
            }
        } else if ("asset".equals(scheme)) {
            this.f34962k = p();
        } else if ("content".equals(scheme)) {
            this.f34962k = q();
        } else if ("rtmp".equals(scheme)) {
            this.f34962k = u();
        } else if ("udp".equals(scheme)) {
            this.f34962k = v();
        } else if ("data".equals(scheme)) {
            this.f34962k = r();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f34962k = t();
        } else {
            this.f34962k = this.f34954c;
        }
        return this.f34962k.a(kVar);
    }

    @Override // p230r0.g
    public void close() {
        g gVar = this.f34962k;
        if (gVar != null) {
            try {
                gVar.close();
            } finally {
                this.f34962k = null;
            }
        }
    }

    @Override // p230r0.g
    public Map d() {
        g gVar = this.f34962k;
        return gVar == null ? Collections.EMPTY_MAP : gVar.d();
    }

    @Override // p230r0.g
    public Uri l() {
        g gVar = this.f34962k;
        if (gVar == null) {
            return null;
        }
        return gVar.l();
    }

    @Override // p230r0.g
    public void m(C c10) {
        AbstractC2240a.e(c10);
        this.f34954c.m(c10);
        this.f34953b.add(c10);
        w(this.f34955d, c10);
        w(this.f34956e, c10);
        w(this.f34957f, c10);
        w(this.f34958g, c10);
        w(this.f34959h, c10);
        w(this.f34960i, c10);
        w(this.f34961j, c10);
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) {
        return ((g) AbstractC2240a.e(this.f34962k)).read(bArr, i10, i11);
    }
}
