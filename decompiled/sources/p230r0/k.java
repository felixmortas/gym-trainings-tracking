package p230r0;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p152l0.y;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f34931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f34932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f34934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f34935e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f34936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f34937g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f34938h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f34939i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34940j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f34941k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Uri f34942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f34943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f34944c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f34945d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map f34946e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f34947f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f34948g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f34949h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f34950i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f34951j;

        public k a() {
            AbstractC2240a.j(this.f34942a, "The uri must be set.");
            return new k(this.f34942a, this.f34943b, this.f34944c, this.f34945d, this.f34946e, this.f34947f, this.f34948g, this.f34949h, this.f34950i, this.f34951j);
        }

        public b b(int i10) {
            this.f34950i = i10;
            return this;
        }

        public b c(byte[] bArr) {
            this.f34945d = bArr;
            return this;
        }

        public b d(int i10) {
            this.f34944c = i10;
            return this;
        }

        public b e(Map map) {
            this.f34946e = map;
            return this;
        }

        public b f(String str) {
            this.f34949h = str;
            return this;
        }

        public b g(long j10) {
            this.f34948g = j10;
            return this;
        }

        public b h(long j10) {
            this.f34947f = j10;
            return this;
        }

        public b i(Uri uri) {
            this.f34942a = uri;
            return this;
        }

        public b j(String str) {
            this.f34942a = Uri.parse(str);
            return this;
        }

        public b k(long j10) {
            this.f34943b = j10;
            return this;
        }

        public b() {
            this.f34944c = 1;
            this.f34946e = Collections.EMPTY_MAP;
            this.f34948g = -1L;
        }

        private b(k kVar) {
            this.f34942a = kVar.f34931a;
            this.f34943b = kVar.f34932b;
            this.f34944c = kVar.f34933c;
            this.f34945d = kVar.f34934d;
            this.f34946e = kVar.f34935e;
            this.f34947f = kVar.f34937g;
            this.f34948g = kVar.f34938h;
            this.f34949h = kVar.f34939i;
            this.f34950i = kVar.f34940j;
            this.f34951j = kVar.f34941k;
        }
    }

    static {
        y.a("media3.datasource");
    }

    public static String c(int i10) {
        if (i10 == 1) {
            return "GET";
        }
        if (i10 == 2) {
            return "POST";
        }
        if (i10 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f34933c);
    }

    public boolean d(int i10) {
        return (this.f34940j & i10) == i10;
    }

    public k e(long j10) {
        long j11 = this.f34938h;
        return f(j10, j11 != -1 ? j11 - j10 : -1L);
    }

    public k f(long j10, long j11) {
        return (j10 == 0 && this.f34938h == j11) ? this : new k(this.f34931a, this.f34932b, this.f34933c, this.f34934d, this.f34935e, this.f34937g + j10, j11, this.f34939i, this.f34940j, this.f34941k);
    }

    public k g(Map map) {
        HashMap map2 = new HashMap(this.f34935e);
        map2.putAll(map);
        return new k(this.f34931a, this.f34932b, this.f34933c, this.f34934d, map2, this.f34937g, this.f34938h, this.f34939i, this.f34940j, this.f34941k);
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.f34931a + ", " + this.f34937g + ", " + this.f34938h + ", " + this.f34939i + ", " + this.f34940j + "]";
    }

    public k(Uri uri) {
        this(uri, 0L, -1L);
    }

    public k(Uri uri, long j10, long j11) {
        this(uri, j10, j11, null);
    }

    public k(Uri uri, long j10, long j11, String str) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j10, j11, str, 0, null);
    }

    private k(Uri uri, long j10, int i10, byte[] bArr, Map map, long j11, long j12, String str, int i11, Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        AbstractC2240a.a(j13 >= 0);
        AbstractC2240a.a(j11 >= 0);
        AbstractC2240a.a(j12 > 0 || j12 == -1);
        this.f34931a = (Uri) AbstractC2240a.e(uri);
        this.f34932b = j10;
        this.f34933c = i10;
        this.f34934d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f34935e = Collections.unmodifiableMap(new HashMap(map));
        this.f34937g = j11;
        this.f34936f = j13;
        this.f34938h = j12;
        this.f34939i = str;
        this.f34940j = i11;
        this.f34941k = obj;
    }
}
