package p256t0;

import K6.n;
import android.net.Uri;
import com.facebook.react.animated.InterpolationAnimatedNode;
import com.google.common.util.concurrent.w;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import nc.B;
import nc.C2234d;
import nc.D;
import nc.E;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import nc.u;
import nc.x;
import p152l0.y;
import p191o0.AbstractC2240a;
import p191o0.N;
import p230r0.AbstractC2287b;
import p230r0.C;
import p230r0.g;
import p230r0.h;
import p230r0.k;
import p230r0.r;
import p230r0.s;
import p230r0.t;
import p230r0.v;

/* JADX INFO: loaded from: classes.dex */
public class a extends AbstractC2287b implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC2235e.a f35817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v f35818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f35819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2234d f35820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final v f35821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n f35822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private k f35823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private D f35824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private InputStream f35825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f35826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f35828p;

    /* JADX INFO: renamed from: t0.a$a, reason: collision with other inner class name */
    class C0630a implements InterfaceC2236f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f35829a;

        C0630a(w wVar) {
            this.f35829a = wVar;
        }

        @Override // nc.InterfaceC2236f
        public void onFailure(InterfaceC2235e interfaceC2235e, IOException iOException) {
            this.f35829a.E(iOException);
        }

        @Override // nc.InterfaceC2236f
        public void onResponse(InterfaceC2235e interfaceC2235e, D d10) {
            this.f35829a.D(d10);
        }
    }

    public static final class b implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f35831a = new v();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC2235e.a f35832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f35833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C f35834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C2234d f35835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private n f35836f;

        public b(InterfaceC2235e.a aVar) {
            this.f35832b = aVar;
        }

        @Override // r0.g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a a() {
            a aVar = new a(this.f35832b, this.f35833c, this.f35835e, this.f35831a, this.f35836f, null);
            C c10 = this.f35834d;
            if (c10 != null) {
                aVar.m(c10);
            }
            return aVar;
        }

        public final b c(Map map) {
            this.f35831a.a(map);
            return this;
        }

        public b d(C c10) {
            this.f35834d = c10;
            return this;
        }

        public b e(String str) {
            this.f35833c = str;
            return this;
        }
    }

    static {
        y.a("media3.datasource.okhttp");
    }

    /* synthetic */ a(InterfaceC2235e.a aVar, String str, C2234d c2234d, v vVar, n nVar, C0630a c0630a) {
        this(aVar, str, c2234d, vVar, nVar);
    }

    private void s() {
        D d10 = this.f35824l;
        if (d10 != null) {
            ((E) AbstractC2240a.e(d10.a())).close();
            this.f35824l = null;
        }
        this.f35825m = null;
    }

    private D t(InterfaceC2235e interfaceC2235e) throws IOException {
        w wVarH = w.H();
        interfaceC2235e.Y(new C0630a(wVarH));
        try {
            return (D) wVarH.get();
        } catch (InterruptedException unused) {
            interfaceC2235e.cancel();
            throw new InterruptedIOException();
        } catch (ExecutionException e10) {
            throw new IOException(e10);
        }
    }

    private B u(k kVar) throws s {
        long j10 = kVar.f34937g;
        long j11 = kVar.f34938h;
        u uVarM = u.m(kVar.f34931a.toString());
        if (uVarM == null) {
            throw new s("Malformed URL", kVar, 1004, 1);
        }
        B.a aVarN = new B.a().n(uVarM);
        C2234d c2234d = this.f35820h;
        if (c2234d != null) {
            aVarN.c(c2234d);
        }
        HashMap map = new HashMap();
        v vVar = this.f35821i;
        if (vVar != null) {
            map.putAll(vVar.b());
        }
        map.putAll(this.f35818f.b());
        map.putAll(kVar.f34935e);
        for (Map.Entry entry : map.entrySet()) {
            aVarN.e((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = p230r0.w.a(j10, j11);
        if (strA != null) {
            aVarN.a("Range", strA);
        }
        String str = this.f35819g;
        if (str != null) {
            aVarN.a("User-Agent", str);
        }
        if (!kVar.d(1)) {
            aVarN.a("Accept-Encoding", InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY);
        }
        byte[] bArr = kVar.f34934d;
        aVarN.g(kVar.b(), bArr != null ? nc.C.create(bArr) : kVar.f34933c == 2 ? nc.C.create(N.f33114f) : null);
        return aVarN.b();
    }

    private int v(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f35827o;
        if (j10 != -1) {
            long j11 = j10 - this.f35828p;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) N.i(this.f35825m)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f35828p += (long) i12;
        o(i12);
        return i12;
    }

    private void w(long j10, k kVar) throws s {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            try {
                int i10 = ((InputStream) N.i(this.f35825m)).read(bArr, 0, (int) Math.min(j10, 4096));
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (i10 == -1) {
                    throw new s(kVar, 2008, 1);
                }
                j10 -= (long) i10;
                o(i10);
            } catch (IOException e10) {
                if (!(e10 instanceof s)) {
                    throw new s(kVar, 2000, 1);
                }
                throw ((s) e10);
            }
        }
    }

    @Override // p230r0.g
    public long a(k kVar) throws s {
        byte[] bArrB;
        this.f35823k = kVar;
        long j10 = 0;
        this.f35828p = 0L;
        this.f35827o = 0L;
        q(kVar);
        try {
            D dT = t(this.f35817e.a(u(kVar)));
            this.f35824l = dT;
            E e10 = (E) AbstractC2240a.e(dT.a());
            this.f35825m = e10.byteStream();
            int iJ = dT.j();
            if (!dT.isSuccessful()) {
                if (iJ == 416) {
                    if (kVar.f34937g == p230r0.w.c(dT.X().b("Content-Range"))) {
                        this.f35826n = true;
                        r(kVar);
                        long j11 = kVar.f34938h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                try {
                    bArrB = L6.a.b((InputStream) AbstractC2240a.e(this.f35825m));
                } catch (IOException unused) {
                    bArrB = N.f33114f;
                }
                byte[] bArr = bArrB;
                Map mapH = dT.X().h();
                s();
                throw new p230r0.u(iJ, dT.Y(), iJ == 416 ? new h(2008) : null, mapH, kVar, bArr);
            }
            x xVarContentType = e10.contentType();
            String string = xVarContentType != null ? xVarContentType.toString() : "";
            n nVar = this.f35822j;
            if (nVar != null && !nVar.apply(string)) {
                s();
                throw new t(string, kVar);
            }
            if (iJ == 200) {
                long j12 = kVar.f34937g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            long j13 = kVar.f34938h;
            if (j13 != -1) {
                this.f35827o = j13;
            } else {
                long jContentLength = e10.contentLength();
                this.f35827o = jContentLength != -1 ? jContentLength - j10 : -1L;
            }
            this.f35826n = true;
            r(kVar);
            try {
                w(j10, kVar);
                return this.f35827o;
            } catch (s e11) {
                s();
                throw e11;
            }
        } catch (IOException e12) {
            throw s.c(e12, kVar, 1);
        }
    }

    @Override // p230r0.g
    public void close() {
        if (this.f35826n) {
            this.f35826n = false;
            p();
            s();
        }
    }

    @Override // p230r0.g
    public Map d() {
        D d10 = this.f35824l;
        return d10 == null ? Collections.EMPTY_MAP : d10.X().h();
    }

    @Override // p230r0.g
    public Uri l() {
        D d10 = this.f35824l;
        if (d10 == null) {
            return null;
        }
        return Uri.parse(d10.j0().l().toString());
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) throws s {
        try {
            return v(bArr, i10, i11);
        } catch (IOException e10) {
            throw s.c(e10, (k) N.i(this.f35823k), 2);
        }
    }

    private a(InterfaceC2235e.a aVar, String str, C2234d c2234d, v vVar, n nVar) {
        super(true);
        this.f35817e = (InterfaceC2235e.a) AbstractC2240a.e(aVar);
        this.f35819g = str;
        this.f35820h = c2234d;
        this.f35821i = vVar;
        this.f35822j = nVar;
        this.f35818f = new v();
    }
}
