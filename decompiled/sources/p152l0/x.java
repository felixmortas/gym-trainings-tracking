package p152l0;

import android.net.Uri;
import android.os.Bundle;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.AbstractC1770z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f31486i = new c().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f31487j = N.I0(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f31488k = N.I0(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f31489l = N.I0(2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f31490m = N.I0(3);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f31491n = N.I0(4);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f31492o = N.I0(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f31494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f31495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f31496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f31497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f31498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f31499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f31500h;

    public static final class b {
        public abstract int hashCode();
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f31501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f31502b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f31503c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d.a f31504d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f.a f31505e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f31506f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f31507g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private AbstractC1768x f31508h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b f31509i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Object f31510j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f31511k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private z f31512l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private g.a f31513m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private i f31514n;

        public x a() {
            h hVar;
            AbstractC2240a.g(this.f31505e.f31556b == null || this.f31505e.f31555a != null);
            Uri uri = this.f31502b;
            if (uri != null) {
                hVar = new h(uri, this.f31503c, this.f31505e.f31555a != null ? this.f31505e.i() : null, this.f31509i, this.f31506f, this.f31507g, this.f31508h, this.f31510j, this.f31511k);
            } else {
                hVar = null;
            }
            String str = this.f31501a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarG = this.f31504d.g();
            g gVarF = this.f31513m.f();
            z zVar = this.f31512l;
            if (zVar == null) {
                zVar = z.f31630H;
            }
            return new x(str2, eVarG, hVar, gVarF, zVar, this.f31514n);
        }

        public c b(g gVar) {
            this.f31513m = gVar.a();
            return this;
        }

        public c c(String str) {
            this.f31501a = (String) AbstractC2240a.e(str);
            return this;
        }

        public c d(z zVar) {
            this.f31512l = zVar;
            return this;
        }

        public c e(List list) {
            this.f31506f = (list == null || list.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        public c f(List list) {
            this.f31508h = AbstractC1768x.r(list);
            return this;
        }

        public c g(Object obj) {
            this.f31510j = obj;
            return this;
        }

        public c h(Uri uri) {
            this.f31502b = uri;
            return this;
        }

        public c i(String str) {
            return h(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f31504d = new d.a();
            this.f31505e = new f.a();
            this.f31506f = Collections.EMPTY_LIST;
            this.f31508h = AbstractC1768x.w();
            this.f31513m = new g.a();
            this.f31514n = i.f31597d;
            this.f31511k = -9223372036854775807L;
        }

        private c(x xVar) {
            f.a aVar;
            this();
            this.f31504d = xVar.f31498f.a();
            this.f31501a = xVar.f31493a;
            this.f31512l = xVar.f31497e;
            this.f31513m = xVar.f31496d.a();
            this.f31514n = xVar.f31500h;
            h hVar = xVar.f31494b;
            if (hVar != null) {
                this.f31507g = hVar.f31592f;
                this.f31503c = hVar.f31588b;
                this.f31502b = hVar.f31587a;
                this.f31506f = hVar.f31591e;
                this.f31508h = hVar.f31593g;
                this.f31510j = hVar.f31595i;
                f fVar = hVar.f31589c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.f31505e = aVar;
                this.f31509i = hVar.f31590d;
                this.f31511k = hVar.f31596j;
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final d f31515h = new a().f();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f31516i = N.I0(0);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f31517j = N.I0(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f31518k = N.I0(2);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31519l = N.I0(3);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f31520m = N.I0(4);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final String f31521n = N.I0(5);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final String f31522o = N.I0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f31523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f31524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f31525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f31526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f31527e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f31528f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f31529g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f31530a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f31531b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f31532c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f31533d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f31534e;

            public d f() {
                return new d(this);
            }

            public e g() {
                return new e(this);
            }

            public a() {
                this.f31531b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f31530a = dVar.f31524b;
                this.f31531b = dVar.f31526d;
                this.f31532c = dVar.f31527e;
                this.f31533d = dVar.f31528f;
                this.f31534e = dVar.f31529g;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f31524b == dVar.f31524b && this.f31526d == dVar.f31526d && this.f31527e == dVar.f31527e && this.f31528f == dVar.f31528f && this.f31529g == dVar.f31529g;
        }

        public int hashCode() {
            long j10 = this.f31524b;
            int i10 = ((int) (j10 ^ (j10 >>> 32))) * 31;
            long j11 = this.f31526d;
            return ((((((i10 + ((int) ((j11 >>> 32) ^ j11))) * 31) + (this.f31527e ? 1 : 0)) * 31) + (this.f31528f ? 1 : 0)) * 31) + (this.f31529g ? 1 : 0);
        }

        private d(a aVar) {
            this.f31523a = N.A1(aVar.f31530a);
            this.f31525c = N.A1(aVar.f31531b);
            this.f31524b = aVar.f31530a;
            this.f31526d = aVar.f31531b;
            this.f31527e = aVar.f31532c;
            this.f31528f = aVar.f31533d;
            this.f31529g = aVar.f31534e;
        }
    }

    public static final class e extends d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final e f31535p = new d.a().g();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31536l = N.I0(0);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f31537m = N.I0(1);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f31538n = N.I0(2);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f31539o = N.I0(3);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final String f31540p = N.I0(4);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f31541q = N.I0(5);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f31542r = N.I0(6);

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f31543s = N.I0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f31544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final UUID f31545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri f31546c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AbstractC1770z f31547d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AbstractC1770z f31548e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f31549f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f31550g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f31551h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final AbstractC1768x f31552i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final AbstractC1768x f31553j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final byte[] f31554k;

        public a b() {
            return new a();
        }

        public byte[] c() {
            byte[] bArr = this.f31554k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f31544a.equals(fVar.f31544a) && N.c(this.f31546c, fVar.f31546c) && N.c(this.f31548e, fVar.f31548e) && this.f31549f == fVar.f31549f && this.f31551h == fVar.f31551h && this.f31550g == fVar.f31550g && this.f31553j.equals(fVar.f31553j) && Arrays.equals(this.f31554k, fVar.f31554k);
        }

        public int hashCode() {
            int iHashCode = this.f31544a.hashCode() * 31;
            Uri uri = this.f31546c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f31548e.hashCode()) * 31) + (this.f31549f ? 1 : 0)) * 31) + (this.f31551h ? 1 : 0)) * 31) + (this.f31550g ? 1 : 0)) * 31) + this.f31553j.hashCode()) * 31) + Arrays.hashCode(this.f31554k);
        }

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private UUID f31555a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Uri f31556b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private AbstractC1770z f31557c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f31558d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f31559e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f31560f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private AbstractC1768x f31561g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private byte[] f31562h;

            public f i() {
                return new f(this);
            }

            private a() {
                this.f31557c = AbstractC1770z.j();
                this.f31559e = true;
                this.f31561g = AbstractC1768x.w();
            }

            private a(f fVar) {
                this.f31555a = fVar.f31544a;
                this.f31556b = fVar.f31546c;
                this.f31557c = fVar.f31548e;
                this.f31558d = fVar.f31549f;
                this.f31559e = fVar.f31550g;
                this.f31560f = fVar.f31551h;
                this.f31561g = fVar.f31553j;
                this.f31562h = fVar.f31554k;
            }
        }

        private f(a aVar) {
            AbstractC2240a.g((aVar.f31560f && aVar.f31556b == null) ? false : true);
            UUID uuid = (UUID) AbstractC2240a.e(aVar.f31555a);
            this.f31544a = uuid;
            this.f31545b = uuid;
            this.f31546c = aVar.f31556b;
            this.f31547d = aVar.f31557c;
            this.f31548e = aVar.f31557c;
            this.f31549f = aVar.f31558d;
            this.f31551h = aVar.f31560f;
            this.f31550g = aVar.f31559e;
            this.f31552i = aVar.f31561g;
            this.f31553j = aVar.f31561g;
            this.f31554k = aVar.f31562h != null ? Arrays.copyOf(aVar.f31562h, aVar.f31562h.length) : null;
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final g f31563f = new a().f();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f31564g = N.I0(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f31565h = N.I0(1);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f31566i = N.I0(2);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f31567j = N.I0(3);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f31568k = N.I0(4);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f31569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f31570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f31571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f31572d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f31573e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f31574a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f31575b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f31576c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private float f31577d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f31578e;

            public g f() {
                return new g(this);
            }

            public a g(long j10) {
                this.f31576c = j10;
                return this;
            }

            public a h(float f10) {
                this.f31578e = f10;
                return this;
            }

            public a i(long j10) {
                this.f31575b = j10;
                return this;
            }

            public a j(float f10) {
                this.f31577d = f10;
                return this;
            }

            public a k(long j10) {
                this.f31574a = j10;
                return this;
            }

            public a() {
                this.f31574a = -9223372036854775807L;
                this.f31575b = -9223372036854775807L;
                this.f31576c = -9223372036854775807L;
                this.f31577d = -3.4028235E38f;
                this.f31578e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f31574a = gVar.f31569a;
                this.f31575b = gVar.f31570b;
                this.f31576c = gVar.f31571c;
                this.f31577d = gVar.f31572d;
                this.f31578e = gVar.f31573e;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f31569a == gVar.f31569a && this.f31570b == gVar.f31570b && this.f31571c == gVar.f31571c && this.f31572d == gVar.f31572d && this.f31573e == gVar.f31573e;
        }

        public int hashCode() {
            long j10 = this.f31569a;
            long j11 = this.f31570b;
            int i10 = ((((int) (j10 ^ (j10 >>> 32))) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f31571c;
            int i11 = (i10 + ((int) ((j12 >>> 32) ^ j12))) * 31;
            float f10 = this.f31572d;
            int iFloatToIntBits = (i11 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
            float f11 = this.f31573e;
            return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
        }

        private g(a aVar) {
            this(aVar.f31574a, aVar.f31575b, aVar.f31576c, aVar.f31577d, aVar.f31578e);
        }

        public g(long j10, long j11, long j12, float f10, float f11) {
            this.f31569a = j10;
            this.f31570b = j11;
            this.f31571c = j12;
            this.f31572d = f10;
            this.f31573e = f11;
        }
    }

    public static final class h {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f31579k = N.I0(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31580l = N.I0(1);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f31581m = N.I0(2);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f31582n = N.I0(3);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f31583o = N.I0(4);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f31584p = N.I0(5);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f31585q = N.I0(6);

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f31586r = N.I0(7);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f31587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f31588b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f f31589c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f31590d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f31591e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f31592f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AbstractC1768x f31593g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final List f31594h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Object f31595i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f31596j;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f31587a.equals(hVar.f31587a) && N.c(this.f31588b, hVar.f31588b) && N.c(this.f31589c, hVar.f31589c) && N.c(this.f31590d, hVar.f31590d) && this.f31591e.equals(hVar.f31591e) && N.c(this.f31592f, hVar.f31592f) && this.f31593g.equals(hVar.f31593g) && N.c(this.f31595i, hVar.f31595i) && N.c(Long.valueOf(this.f31596j), Long.valueOf(hVar.f31596j));
        }

        public int hashCode() {
            int iHashCode = this.f31587a.hashCode() * 31;
            String str = this.f31588b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f31589c;
            int iHashCode3 = (((((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31) + 0) * 31) + this.f31591e.hashCode()) * 31;
            String str2 = this.f31592f;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f31593g.hashCode()) * 31;
            Object obj = this.f31595i;
            return (int) ((((long) (iHashCode4 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f31596j);
        }

        private h(Uri uri, String str, f fVar, b bVar, List list, String str2, AbstractC1768x abstractC1768x, Object obj, long j10) {
            this.f31587a = uri;
            this.f31588b = B.t(str);
            this.f31589c = fVar;
            this.f31590d = bVar;
            this.f31591e = list;
            this.f31592f = str2;
            this.f31593g = abstractC1768x;
            AbstractC1768x.a aVarN = AbstractC1768x.n();
            for (int i10 = 0; i10 < abstractC1768x.size(); i10++) {
                aVarN.a(((k) abstractC1768x.get(i10)).a().j());
            }
            this.f31594h = aVarN.k();
            this.f31595i = obj;
            this.f31596j = j10;
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final i f31597d = new a().d();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f31598e = N.I0(0);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f31599f = N.I0(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f31600g = N.I0(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f31601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f31602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f31603c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f31604a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f31605b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Bundle f31606c;

            public i d() {
                return new i(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (N.c(this.f31601a, iVar.f31601a) && N.c(this.f31602b, iVar.f31602b)) {
                if ((this.f31603c == null) == (iVar.f31603c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f31601a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f31602b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f31603c != null ? 1 : 0);
        }

        private i(a aVar) {
            this.f31601a = aVar.f31604a;
            this.f31602b = aVar.f31605b;
            this.f31603c = aVar.f31606c;
        }
    }

    public static final class j extends k {
        private j(k.a aVar) {
            super(aVar);
        }
    }

    public static class k {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f31607h = N.I0(0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f31608i = N.I0(1);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f31609j = N.I0(2);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f31610k = N.I0(3);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f31611l = N.I0(4);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f31612m = N.I0(5);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f31613n = N.I0(6);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f31614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f31615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f31616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f31617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f31618e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f31619f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f31620g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f31621a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f31622b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f31623c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f31624d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f31625e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f31626f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f31627g;

            /* JADX INFO: Access modifiers changed from: private */
            public j j() {
                return new j(this);
            }

            public k i() {
                return new k(this);
            }

            public a k(String str) {
                this.f31627g = str;
                return this;
            }

            public a l(String str) {
                this.f31626f = str;
                return this;
            }

            public a m(String str) {
                this.f31623c = str;
                return this;
            }

            public a n(String str) {
                this.f31622b = B.t(str);
                return this;
            }

            public a o(int i10) {
                this.f31625e = i10;
                return this;
            }

            public a p(int i10) {
                this.f31624d = i10;
                return this;
            }

            public a(Uri uri) {
                this.f31621a = uri;
            }

            private a(k kVar) {
                this.f31621a = kVar.f31614a;
                this.f31622b = kVar.f31615b;
                this.f31623c = kVar.f31616c;
                this.f31624d = kVar.f31617d;
                this.f31625e = kVar.f31618e;
                this.f31626f = kVar.f31619f;
                this.f31627g = kVar.f31620g;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f31614a.equals(kVar.f31614a) && N.c(this.f31615b, kVar.f31615b) && N.c(this.f31616c, kVar.f31616c) && this.f31617d == kVar.f31617d && this.f31618e == kVar.f31618e && N.c(this.f31619f, kVar.f31619f) && N.c(this.f31620g, kVar.f31620g);
        }

        public int hashCode() {
            int iHashCode = this.f31614a.hashCode() * 31;
            String str = this.f31615b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f31616c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f31617d) * 31) + this.f31618e) * 31;
            String str3 = this.f31619f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f31620g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private k(a aVar) {
            this.f31614a = aVar.f31621a;
            this.f31615b = aVar.f31622b;
            this.f31616c = aVar.f31623c;
            this.f31617d = aVar.f31624d;
            this.f31618e = aVar.f31625e;
            this.f31619f = aVar.f31626f;
            this.f31620g = aVar.f31627g;
        }
    }

    public static x b(String str) {
        return new c().i(str).a();
    }

    public c a() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return N.c(this.f31493a, xVar.f31493a) && this.f31498f.equals(xVar.f31498f) && N.c(this.f31494b, xVar.f31494b) && N.c(this.f31496d, xVar.f31496d) && N.c(this.f31497e, xVar.f31497e) && N.c(this.f31500h, xVar.f31500h);
    }

    public int hashCode() {
        int iHashCode = this.f31493a.hashCode() * 31;
        h hVar = this.f31494b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f31496d.hashCode()) * 31) + this.f31498f.hashCode()) * 31) + this.f31497e.hashCode()) * 31) + this.f31500h.hashCode();
    }

    private x(String str, e eVar, h hVar, g gVar, z zVar, i iVar) {
        this.f31493a = str;
        this.f31494b = hVar;
        this.f31495c = hVar;
        this.f31496d = gVar;
        this.f31497e = zVar;
        this.f31498f = eVar;
        this.f31499g = eVar;
        this.f31500h = iVar;
    }
}
