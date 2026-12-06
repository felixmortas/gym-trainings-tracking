package p230r0;

import K6.n;
import android.net.Uri;
import com.facebook.react.animated.InterpolationAnimatedNode;
import com.google.common.collect.AbstractC1763s;
import com.google.common.collect.AbstractC1770z;
import com.google.common.collect.Y;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import p191o0.AbstractC2240a;
import p191o0.N;
import p191o0.q;

/* JADX INFO: loaded from: classes.dex */
public class m extends AbstractC2287b implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f34966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f34967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f34968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f34969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f34970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f34971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v f34972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n f34973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f34974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f34975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private HttpURLConnection f34976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private InputStream f34977p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f34978q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f34979r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f34980s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f34981t;

    public static final class b implements r {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private C f34983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n f34984c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f34985d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f34988g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f34989h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f34990i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f34982a = new v();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f34986e = 8000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f34987f = 8000;

        @Override // r0.g.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m a() {
            m mVar = new m(this.f34985d, this.f34986e, this.f34987f, this.f34988g, this.f34989h, this.f34982a, this.f34984c, this.f34990i);
            C c10 = this.f34983b;
            if (c10 != null) {
                mVar.m(c10);
            }
            return mVar;
        }

        public b c(String str) {
            this.f34985d = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends AbstractC1763s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f34991a;

        public c(Map map) {
            this.f34991a = map;
        }

        public static /* synthetic */ boolean h(Map.Entry entry) {
            return entry.getKey() != null;
        }

        public static /* synthetic */ boolean k(String str) {
            return str != null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.AbstractC1764t
        public Map c() {
            return this.f34991a;
        }

        @Override // com.google.common.collect.AbstractC1763s, java.util.Map
        public boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return super.e(obj);
        }

        @Override // com.google.common.collect.AbstractC1763s, java.util.Map
        public Set entrySet() {
            return Y.b(super.entrySet(), new n() { // from class: r0.n
                @Override // K6.n
                public final boolean apply(Object obj) {
                    return m.c.h((Map.Entry) obj);
                }
            });
        }

        @Override // java.util.Map
        public boolean equals(Object obj) {
            return obj != null && super.f(obj);
        }

        @Override // java.util.Map
        public int hashCode() {
            return super.g();
        }

        @Override // com.google.common.collect.AbstractC1763s, java.util.Map
        public boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
        }

        @Override // com.google.common.collect.AbstractC1763s, java.util.Map
        public Set keySet() {
            return Y.b(super.keySet(), new n() { // from class: r0.o
                @Override // K6.n
                public final boolean apply(Object obj) {
                    return m.c.k((String) obj);
                }
            });
        }

        @Override // com.google.common.collect.AbstractC1763s, java.util.Map
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public List get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // com.google.common.collect.AbstractC1763s, java.util.Map
        public int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    private void A(long j10, k kVar) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int i10 = ((InputStream) N.i(this.f34977p)).read(bArr, 0, (int) Math.min(j10, 4096));
            if (Thread.currentThread().isInterrupted()) {
                throw new s(new InterruptedIOException(), kVar, 2000, 1);
            }
            if (i10 == -1) {
                throw new s(kVar, 2008, 1);
            }
            j10 -= (long) i10;
            o(i10);
        }
    }

    private void s() {
        HttpURLConnection httpURLConnection = this.f34976o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                q.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.f34976o = null;
        }
    }

    private URL t(URL url, String str, k kVar) throws s {
        if (str == null) {
            throw new s("Null location redirect", kVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new s("Unsupported protocol redirect: " + protocol, kVar, 2001, 1);
            }
            if (this.f34966e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            if (this.f34967f) {
                try {
                    return new URL(url2.toString().replaceFirst(protocol, url.getProtocol()));
                } catch (MalformedURLException e10) {
                    throw new s(e10, kVar, 2001, 1);
                }
            }
            throw new s("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", kVar, 2001, 1);
        } catch (MalformedURLException e11) {
            throw new s(e11, kVar, 2001, 1);
        }
    }

    private static boolean u(HttpURLConnection httpURLConnection) {
        return "gzip".equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    private HttpURLConnection v(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map map) throws IOException {
        HttpURLConnection httpURLConnectionY = y(url);
        httpURLConnectionY.setConnectTimeout(this.f34968g);
        httpURLConnectionY.setReadTimeout(this.f34969h);
        HashMap map2 = new HashMap();
        v vVar = this.f34971j;
        if (vVar != null) {
            map2.putAll(vVar.b());
        }
        map2.putAll(this.f34972k.b());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnectionY.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = w.a(j10, j11);
        if (strA != null) {
            httpURLConnectionY.setRequestProperty("Range", strA);
        }
        String str = this.f34970i;
        if (str != null) {
            httpURLConnectionY.setRequestProperty("User-Agent", str);
        }
        httpURLConnectionY.setRequestProperty("Accept-Encoding", z10 ? "gzip" : InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY);
        httpURLConnectionY.setInstanceFollowRedirects(z11);
        httpURLConnectionY.setDoOutput(bArr != null);
        httpURLConnectionY.setRequestMethod(k.c(i10));
        if (bArr == null) {
            httpURLConnectionY.connect();
            return httpURLConnectionY;
        }
        httpURLConnectionY.setFixedLengthStreamingMode(bArr.length);
        httpURLConnectionY.connect();
        OutputStream outputStream = httpURLConnectionY.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnectionY;
    }

    private HttpURLConnection w(k kVar) throws IOException {
        URL url = new URL(kVar.f34931a.toString());
        int i10 = kVar.f34933c;
        byte[] bArr = kVar.f34934d;
        long j10 = kVar.f34937g;
        long j11 = kVar.f34938h;
        int i11 = 1;
        boolean zD = kVar.d(1);
        if (!this.f34966e && !this.f34967f && !this.f34974m) {
            return v(url, i10, bArr, j10, j11, zD, true, kVar.f34935e);
        }
        int i12 = 0;
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                throw new s(new NoRouteToHostException("Too many redirects: " + i13), kVar, 2001, 1);
            }
            HttpURLConnection httpURLConnectionV = v(url, i10, bArr, j10, j11, zD, false, kVar.f34935e);
            int responseCode = httpURLConnectionV.getResponseCode();
            String headerField = httpURLConnectionV.getHeaderField("Location");
            if ((i10 == i11 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionV.disconnect();
                url = t(url, headerField, kVar);
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionV;
                }
                httpURLConnectionV.disconnect();
                if (!this.f34974m || responseCode != 302) {
                    bArr = null;
                    i10 = 1;
                }
                url = t(url, headerField, kVar);
            }
            i12 = i13;
            i11 = 1;
        }
    }

    private static void x(HttpURLConnection httpURLConnection, long j10) {
        if (httpURLConnection == null || N.f33109a > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j10 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j10 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Method declaredMethod = ((Class) AbstractC2240a.e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    private int z(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        long j10 = this.f34980s;
        if (j10 != -1) {
            long j11 = j10 - this.f34981t;
            if (j11 == 0) {
                return -1;
            }
            i11 = (int) Math.min(i11, j11);
        }
        int i12 = ((InputStream) N.i(this.f34977p)).read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f34981t += (long) i12;
        o(i12);
        return i12;
    }

    @Override // p230r0.g
    public long a(k kVar) throws s {
        byte[] bArrB;
        this.f34975n = kVar;
        long j10 = 0;
        this.f34981t = 0L;
        this.f34980s = 0L;
        q(kVar);
        try {
            HttpURLConnection httpURLConnectionW = w(kVar);
            this.f34976o = httpURLConnectionW;
            this.f34979r = httpURLConnectionW.getResponseCode();
            String responseMessage = httpURLConnectionW.getResponseMessage();
            int i10 = this.f34979r;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionW.getHeaderFields();
                if (this.f34979r == 416) {
                    if (kVar.f34937g == w.c(httpURLConnectionW.getHeaderField("Content-Range"))) {
                        this.f34978q = true;
                        r(kVar);
                        long j11 = kVar.f34938h;
                        if (j11 != -1) {
                            return j11;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionW.getErrorStream();
                try {
                    bArrB = errorStream != null ? L6.a.b(errorStream) : N.f33114f;
                } catch (IOException unused) {
                    bArrB = N.f33114f;
                }
                byte[] bArr = bArrB;
                s();
                throw new u(this.f34979r, responseMessage, this.f34979r == 416 ? new h(2008) : null, headerFields, kVar, bArr);
            }
            String contentType = httpURLConnectionW.getContentType();
            n nVar = this.f34973l;
            if (nVar != null && !nVar.apply(contentType)) {
                s();
                throw new t(contentType, kVar);
            }
            if (this.f34979r == 200) {
                long j12 = kVar.f34937g;
                if (j12 != 0) {
                    j10 = j12;
                }
            }
            boolean zU = u(httpURLConnectionW);
            if (zU) {
                this.f34980s = kVar.f34938h;
            } else {
                long j13 = kVar.f34938h;
                if (j13 != -1) {
                    this.f34980s = j13;
                } else {
                    long jB = w.b(httpURLConnectionW.getHeaderField("Content-Length"), httpURLConnectionW.getHeaderField("Content-Range"));
                    this.f34980s = jB != -1 ? jB - j10 : -1L;
                }
            }
            try {
                this.f34977p = httpURLConnectionW.getInputStream();
                if (zU) {
                    this.f34977p = new GZIPInputStream(this.f34977p);
                }
                this.f34978q = true;
                r(kVar);
                try {
                    A(j10, kVar);
                    return this.f34980s;
                } catch (IOException e10) {
                    s();
                    if (e10 instanceof s) {
                        throw ((s) e10);
                    }
                    throw new s(e10, kVar, 2000, 1);
                }
            } catch (IOException e11) {
                s();
                throw new s(e11, kVar, 2000, 1);
            }
        } catch (IOException e12) {
            s();
            throw s.c(e12, kVar, 1);
        }
    }

    @Override // p230r0.g
    public void close() {
        try {
            InputStream inputStream = this.f34977p;
            if (inputStream != null) {
                long j10 = this.f34980s;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.f34981t;
                }
                x(this.f34976o, j11);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    throw new s(e10, (k) N.i(this.f34975n), 2000, 3);
                }
            }
            this.f34977p = null;
            s();
            if (this.f34978q) {
                this.f34978q = false;
                p();
            }
        } catch (Throwable th) {
            this.f34977p = null;
            s();
            if (this.f34978q) {
                this.f34978q = false;
                p();
            }
            throw th;
        }
    }

    @Override // p230r0.g
    public Map d() {
        HttpURLConnection httpURLConnection = this.f34976o;
        return httpURLConnection == null ? AbstractC1770z.j() : new c(httpURLConnection.getHeaderFields());
    }

    @Override // p230r0.g
    public Uri l() {
        HttpURLConnection httpURLConnection = this.f34976o;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) throws s {
        try {
            return z(bArr, i10, i11);
        } catch (IOException e10) {
            throw s.c(e10, (k) N.i(this.f34975n), 2);
        }
    }

    HttpURLConnection y(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    private m(String str, int i10, int i11, boolean z10, boolean z11, v vVar, n nVar, boolean z12) {
        super(true);
        this.f34970i = str;
        this.f34968g = i10;
        this.f34969h = i11;
        this.f34966e = z10;
        this.f34967f = z11;
        if (z10 && z11) {
            throw new IllegalArgumentException("crossProtocolRedirectsForceOriginal should not be set if allowCrossProtocolRedirects is true");
        }
        this.f34971j = vVar;
        this.f34973l = nVar;
        this.f34972k = new v();
        this.f34974m = z12;
    }
}
