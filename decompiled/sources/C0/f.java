package C0;

import android.net.Uri;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.AbstractC1770z;
import com.google.common.collect.C;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p152l0.C2208o;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f967h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f968i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f969j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f970k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f972m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C2208o f976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f977r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f978s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Map f979t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f980u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0021f f981v;

    public static final class b extends e {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f982l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f983m;

        public b(String str, d dVar, long j10, int i10, long j11, C2208o c2208o, String str2, String str3, long j12, long j13, boolean z10, boolean z11, boolean z12) {
            super(str, dVar, j10, i10, j11, c2208o, str2, str3, j12, j13, z10);
            this.f982l = z11;
            this.f983m = z12;
        }

        public b b(long j10, int i10) {
            return new b(this.f989a, this.f990b, this.f991c, i10, j10, this.f994f, this.f995g, this.f996h, this.f997i, this.f998j, this.f999k, this.f982l, this.f983m);
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f986c;

        public c(Uri uri, long j10, int i10) {
            this.f984a = uri;
            this.f985b = j10;
            this.f986c = i10;
        }
    }

    public static class e implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f992d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f993e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C2208o f994f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f995g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f996h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f997i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f998j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f999k;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l10) {
            if (this.f993e > l10.longValue()) {
                return 1;
            }
            return this.f993e < l10.longValue() ? -1 : 0;
        }

        private e(String str, d dVar, long j10, int i10, long j11, C2208o c2208o, String str2, String str3, long j12, long j13, boolean z10) {
            this.f989a = str;
            this.f990b = dVar;
            this.f991c = j10;
            this.f992d = i10;
            this.f993e = j11;
            this.f994f = c2208o;
            this.f995g = str2;
            this.f996h = str3;
            this.f997i = j12;
            this.f998j = j13;
            this.f999k = z10;
        }
    }

    /* JADX INFO: renamed from: C0.f$f, reason: collision with other inner class name */
    public static final class C0021f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f1002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f1003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f1004e;

        public C0021f(long j10, boolean z10, long j11, long j12, boolean z11) {
            this.f1000a = j10;
            this.f1001b = z10;
            this.f1002c = j11;
            this.f1003d = j12;
            this.f1004e = z11;
        }
    }

    public f(int i10, String str, List list, long j10, boolean z10, long j11, boolean z11, int i11, long j12, int i12, long j13, long j14, boolean z12, boolean z13, boolean z14, C2208o c2208o, List list2, List list3, C0021f c0021f, Map map) {
        super(str, list, z12);
        this.f963d = i10;
        this.f967h = j11;
        this.f966g = z10;
        this.f968i = z11;
        this.f969j = i11;
        this.f970k = j12;
        this.f971l = i12;
        this.f972m = j13;
        this.f973n = j14;
        this.f974o = z13;
        this.f975p = z14;
        this.f976q = c2208o;
        this.f977r = AbstractC1768x.r(list2);
        this.f978s = AbstractC1768x.r(list3);
        this.f979t = AbstractC1770z.c(map);
        if (!list3.isEmpty()) {
            b bVar = (b) C.d(list3);
            this.f980u = bVar.f993e + bVar.f991c;
        } else if (list2.isEmpty()) {
            this.f980u = 0L;
        } else {
            d dVar = (d) C.d(list2);
            this.f980u = dVar.f993e + dVar.f991c;
        }
        this.f964e = j10 != -9223372036854775807L ? j10 >= 0 ? Math.min(this.f980u, j10) : Math.max(0L, this.f980u + j10) : -9223372036854775807L;
        this.f965f = j10 >= 0;
        this.f981v = c0021f;
    }

    public f c(long j10, int i10) {
        return new f(this.f963d, this.f1026a, this.f1027b, this.f964e, this.f966g, j10, true, i10, this.f970k, this.f971l, this.f972m, this.f973n, this.f1028c, this.f974o, this.f975p, this.f976q, this.f977r, this.f978s, this.f981v, this.f979t);
    }

    public f d() {
        return this.f974o ? this : new f(this.f963d, this.f1026a, this.f1027b, this.f964e, this.f966g, this.f967h, this.f968i, this.f969j, this.f970k, this.f971l, this.f972m, this.f973n, this.f1028c, true, this.f975p, this.f976q, this.f977r, this.f978s, this.f981v, this.f979t);
    }

    public long e() {
        return this.f967h + this.f980u;
    }

    public boolean f(f fVar) {
        if (fVar != null) {
            long j10 = this.f970k;
            long j11 = fVar.f970k;
            if (j10 <= j11) {
                if (j10 < j11) {
                    return false;
                }
                int size = this.f977r.size() - fVar.f977r.size();
                if (size != 0) {
                    return size > 0;
                }
                int size2 = this.f978s.size();
                int size3 = fVar.f978s.size();
                if (size2 <= size3 && (size2 != size3 || !this.f974o || fVar.f974o)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final class d extends e {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f987l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final List f988m;

        public d(String str, long j10, long j11, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j10, j11, false, AbstractC1768x.w());
        }

        public d b(long j10, int i10) {
            ArrayList arrayList = new ArrayList();
            long j11 = j10;
            for (int i11 = 0; i11 < this.f988m.size(); i11++) {
                b bVar = (b) this.f988m.get(i11);
                arrayList.add(bVar.b(j11, i10));
                j11 += bVar.f991c;
            }
            return new d(this.f989a, this.f990b, this.f987l, this.f991c, i10, j10, this.f994f, this.f995g, this.f996h, this.f997i, this.f998j, this.f999k, arrayList);
        }

        public d(String str, d dVar, String str2, long j10, int i10, long j11, C2208o c2208o, String str3, String str4, long j12, long j13, boolean z10, List list) {
            super(str, dVar, j10, i10, j11, c2208o, str3, str4, j12, j13, z10);
            this.f987l = str2;
            this.f988m = AbstractC1768x.r(list);
        }
    }

    @Override // G0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(List list) {
        return this;
    }
}
