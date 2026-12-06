package O0;

import N0.x;
import android.net.Uri;
import android.text.TextUtils;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.AbstractC1770z;
import com.google.common.collect.C1752g;
import com.google.common.collect.C1769y;
import com.google.common.collect.c0;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import p152l0.B;
import p152l0.L;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final K6.g f5230f = K6.g.g(com.amazon.a.a.o.b.f.f17904a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f5231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f5232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f5233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f5234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5235e;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5239d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AbstractC1768x f5240e;

        public static final class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private String f5244d;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f5241a = -2147483647;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f5242b = -2147483647;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f5243c = -9223372036854775807L;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private AbstractC1768x f5245e = AbstractC1768x.w();

            public b f() {
                return new b(this);
            }

            public a g(int i10) {
                AbstractC2240a.a(i10 >= 0 || i10 == -2147483647);
                this.f5241a = i10;
                return this;
            }

            public a h(List list) {
                this.f5245e = AbstractC1768x.r(list);
                return this;
            }

            public a i(long j10) {
                AbstractC2240a.a(j10 >= 0 || j10 == -9223372036854775807L);
                this.f5243c = j10;
                return this;
            }

            public a j(String str) {
                this.f5244d = str;
                return this;
            }

            public a k(int i10) {
                AbstractC2240a.a(i10 >= 0 || i10 == -2147483647);
                this.f5242b = i10;
                return this;
            }
        }

        public void a(C1752g c1752g) {
            ArrayList arrayList = new ArrayList();
            if (this.f5236a != -2147483647) {
                arrayList.add("br=" + this.f5236a);
            }
            if (this.f5237b != -2147483647) {
                arrayList.add("tb=" + this.f5237b);
            }
            if (this.f5238c != -9223372036854775807L) {
                arrayList.add("d=" + this.f5238c);
            }
            if (!TextUtils.isEmpty(this.f5239d)) {
                arrayList.add("ot=" + this.f5239d);
            }
            arrayList.addAll(this.f5240e);
            if (arrayList.isEmpty()) {
                return;
            }
            c1752g.j("CMCD-Object", arrayList);
        }

        private b(a aVar) {
            this.f5236a = aVar.f5241a;
            this.f5237b = aVar.f5242b;
            this.f5238c = aVar.f5243c;
            this.f5239d = aVar.f5244d;
            this.f5240e = aVar.f5245e;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5247b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5248c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f5249d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f5250e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f5251f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AbstractC1768x f5252g;

        public static final class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f5256d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f5257e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private String f5258f;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f5253a = -9223372036854775807L;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f5254b = -2147483647L;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f5255c = -9223372036854775807L;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private AbstractC1768x f5259g = AbstractC1768x.w();

            public c h() {
                return new c(this);
            }

            public a i(long j10) {
                AbstractC2240a.a(j10 >= 0 || j10 == -9223372036854775807L);
                this.f5253a = ((j10 + 50) / 100) * 100;
                return this;
            }

            public a j(List list) {
                this.f5259g = AbstractC1768x.r(list);
                return this;
            }

            public a k(long j10) {
                AbstractC2240a.a(j10 >= 0 || j10 == -9223372036854775807L);
                this.f5255c = ((j10 + 50) / 100) * 100;
                return this;
            }

            public a l(long j10) {
                AbstractC2240a.a(j10 >= 0 || j10 == -2147483647L);
                this.f5254b = ((j10 + 50) / 100) * 100;
                return this;
            }

            public a m(String str) {
                this.f5257e = str == null ? null : Uri.encode(str);
                return this;
            }

            public a n(String str) {
                this.f5258f = str;
                return this;
            }

            public a o(boolean z10) {
                this.f5256d = z10;
                return this;
            }
        }

        public void a(C1752g c1752g) {
            ArrayList arrayList = new ArrayList();
            if (this.f5246a != -9223372036854775807L) {
                arrayList.add("bl=" + this.f5246a);
            }
            if (this.f5247b != -2147483647L) {
                arrayList.add("mtp=" + this.f5247b);
            }
            if (this.f5248c != -9223372036854775807L) {
                arrayList.add("dl=" + this.f5248c);
            }
            if (this.f5249d) {
                arrayList.add("su");
            }
            if (!TextUtils.isEmpty(this.f5250e)) {
                arrayList.add(N.H("%s=\"%s\"", "nor", this.f5250e));
            }
            if (!TextUtils.isEmpty(this.f5251f)) {
                arrayList.add(N.H("%s=\"%s\"", "nrr", this.f5251f));
            }
            arrayList.addAll(this.f5252g);
            if (arrayList.isEmpty()) {
                return;
            }
            c1752g.j("CMCD-Request", arrayList);
        }

        private c(a aVar) {
            this.f5246a = aVar.f5253a;
            this.f5247b = aVar.f5254b;
            this.f5248c = aVar.f5255c;
            this.f5249d = aVar.f5256d;
            this.f5250e = aVar.f5257e;
            this.f5251f = aVar.f5258f;
            this.f5252g = aVar.f5259g;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5262c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5263d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f5264e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AbstractC1768x f5265f;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private String f5266a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private String f5267b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f5268c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private String f5269d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private float f5270e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private AbstractC1768x f5271f = AbstractC1768x.w();

            public d g() {
                return new d(this);
            }

            public a h(String str) {
                AbstractC2240a.a(str == null || str.length() <= 64);
                this.f5266a = str;
                return this;
            }

            public a i(List list) {
                this.f5271f = AbstractC1768x.r(list);
                return this;
            }

            public a j(float f10) {
                AbstractC2240a.a(f10 > 0.0f || f10 == -3.4028235E38f);
                this.f5270e = f10;
                return this;
            }

            public a k(String str) {
                AbstractC2240a.a(str == null || str.length() <= 64);
                this.f5267b = str;
                return this;
            }

            public a l(String str) {
                this.f5269d = str;
                return this;
            }

            public a m(String str) {
                this.f5268c = str;
                return this;
            }
        }

        public void a(C1752g c1752g) {
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(this.f5260a)) {
                arrayList.add(N.H("%s=\"%s\"", "cid", this.f5260a));
            }
            if (!TextUtils.isEmpty(this.f5261b)) {
                arrayList.add(N.H("%s=\"%s\"", Session.JsonKeys.SID, this.f5261b));
            }
            if (!TextUtils.isEmpty(this.f5262c)) {
                arrayList.add("sf=" + this.f5262c);
            }
            if (!TextUtils.isEmpty(this.f5263d)) {
                arrayList.add("st=" + this.f5263d);
            }
            float f10 = this.f5264e;
            if (f10 != -3.4028235E38f && f10 != 1.0f) {
                arrayList.add(N.H("%s=%.2f", "pr", Float.valueOf(f10)));
            }
            arrayList.addAll(this.f5265f);
            if (arrayList.isEmpty()) {
                return;
            }
            c1752g.j("CMCD-Session", arrayList);
        }

        private d(a aVar) {
            this.f5260a = aVar.f5266a;
            this.f5261b = aVar.f5267b;
            this.f5262c = aVar.f5268c;
            this.f5263d = aVar.f5269d;
            this.f5264e = aVar.f5270e;
            this.f5265f = aVar.f5271f;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AbstractC1768x f5274c;

        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f5276b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f5275a = -2147483647;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private AbstractC1768x f5277c = AbstractC1768x.w();

            public e d() {
                return new e(this);
            }

            public a e(boolean z10) {
                this.f5276b = z10;
                return this;
            }

            public a f(List list) {
                this.f5277c = AbstractC1768x.r(list);
                return this;
            }

            public a g(int i10) {
                AbstractC2240a.a(i10 >= 0 || i10 == -2147483647);
                if (i10 != -2147483647) {
                    i10 = ((i10 + 50) / 100) * 100;
                }
                this.f5275a = i10;
                return this;
            }
        }

        public void a(C1752g c1752g) {
            ArrayList arrayList = new ArrayList();
            if (this.f5272a != -2147483647) {
                arrayList.add("rtp=" + this.f5272a);
            }
            if (this.f5273b) {
                arrayList.add("bs");
            }
            arrayList.addAll(this.f5274c);
            if (arrayList.isEmpty()) {
                return;
            }
            c1752g.j("CMCD-Status", arrayList);
        }

        private e(a aVar) {
            this.f5272a = aVar.f5275a;
            this.f5273b = aVar.f5276b;
            this.f5274c = aVar.f5277c;
        }
    }

    /* JADX INFO: renamed from: O0.f$f, reason: collision with other inner class name */
    public static final class C0109f {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final Pattern f5278m = Pattern.compile(".*-.*");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final O0.e f5279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x f5280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f5281c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f5282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f5283e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f5284f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f5285g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f5286h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f5287i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f5288j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f5289k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f5290l;

        public C0109f(O0.e eVar, x xVar, long j10, float f10, String str, boolean z10, boolean z11, boolean z12) {
            AbstractC2240a.a(j10 >= 0);
            AbstractC2240a.a(f10 == -3.4028235E38f || f10 > 0.0f);
            this.f5279a = eVar;
            this.f5280b = xVar;
            this.f5281c = j10;
            this.f5282d = f10;
            this.f5283e = str;
            this.f5284f = z10;
            this.f5285g = z11;
            this.f5286h = z12;
            this.f5287i = -9223372036854775807L;
        }

        private boolean b() {
            String str = this.f5288j;
            return str != null && str.equals("i");
        }

        public static String c(x xVar) {
            AbstractC2240a.a(xVar != null);
            int iK = B.k(xVar.q().f31420n);
            if (iK == -1) {
                iK = B.k(xVar.q().f31419m);
            }
            if (iK == 1) {
                return "a";
            }
            if (iK == 2) {
                return "v";
            }
            return null;
        }

        private void h(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC2240a.g(f5278m.matcher(N.r1((String) it.next(), com.amazon.a.a.o.b.f.f17905b)[0]).matches());
            }
        }

        public f a() {
            C1769y c1769yC = this.f5279a.f5228c.c();
            c0 it = c1769yC.r().iterator();
            while (it.hasNext()) {
                h(c1769yC.get((String) it.next()));
            }
            int iK = N.k(this.f5280b.q().f31415i, 1000);
            b.a aVar = new b.a();
            if (!b()) {
                if (this.f5279a.a()) {
                    aVar.g(iK);
                }
                if (this.f5279a.q()) {
                    L lM = this.f5280b.m();
                    int iMax = this.f5280b.q().f31415i;
                    for (int i10 = 0; i10 < lM.f31122a; i10++) {
                        iMax = Math.max(iMax, lM.a(i10).f31415i);
                    }
                    aVar.k(N.k(iMax, 1000));
                }
                if (this.f5279a.j()) {
                    aVar.i(N.A1(this.f5287i));
                }
            }
            if (this.f5279a.k()) {
                aVar.j(this.f5288j);
            }
            if (c1769yC.m("CMCD-Object")) {
                aVar.h(c1769yC.get("CMCD-Object"));
            }
            c.a aVar2 = new c.a();
            if (!b() && this.f5279a.b()) {
                aVar2.i(N.A1(this.f5281c));
            }
            if (this.f5279a.g() && this.f5280b.a() != -2147483647L) {
                aVar2.l(N.l(this.f5280b.a(), 1000L));
            }
            if (this.f5279a.e()) {
                aVar2.k(N.A1((long) (this.f5281c / this.f5282d)));
            }
            if (this.f5279a.n()) {
                aVar2.o(this.f5285g || this.f5286h);
            }
            if (this.f5279a.h()) {
                aVar2.m(this.f5289k);
            }
            if (this.f5279a.i()) {
                aVar2.n(this.f5290l);
            }
            if (c1769yC.m("CMCD-Request")) {
                aVar2.j(c1769yC.get("CMCD-Request"));
            }
            d.a aVar3 = new d.a();
            if (this.f5279a.d()) {
                aVar3.h(this.f5279a.f5227b);
            }
            if (this.f5279a.m()) {
                aVar3.k(this.f5279a.f5226a);
            }
            if (this.f5279a.p()) {
                aVar3.m(this.f5283e);
            }
            if (this.f5279a.o()) {
                aVar3.l(this.f5284f ? "l" : "v");
            }
            if (this.f5279a.l()) {
                aVar3.j(this.f5282d);
            }
            if (c1769yC.m("CMCD-Session")) {
                aVar3.i(c1769yC.get("CMCD-Session"));
            }
            e.a aVar4 = new e.a();
            if (this.f5279a.f()) {
                aVar4.g(this.f5279a.f5228c.b(iK));
            }
            if (this.f5279a.c()) {
                aVar4.e(this.f5285g);
            }
            if (c1769yC.m("CMCD-Status")) {
                aVar4.f(c1769yC.get("CMCD-Status"));
            }
            return new f(aVar.f(), aVar2.h(), aVar3.g(), aVar4.d(), this.f5279a.f5229d);
        }

        public C0109f d(long j10) {
            AbstractC2240a.a(j10 >= 0);
            this.f5287i = j10;
            return this;
        }

        public C0109f e(String str) {
            this.f5289k = str;
            return this;
        }

        public C0109f f(String str) {
            this.f5290l = str;
            return this;
        }

        public C0109f g(String str) {
            this.f5288j = str;
            return this;
        }
    }

    public p230r0.k a(p230r0.k kVar) {
        C1752g c1752gE = C1752g.E();
        this.f5231a.a(c1752gE);
        this.f5232b.a(c1752gE);
        this.f5233c.a(c1752gE);
        this.f5234d.a(c1752gE);
        if (this.f5235e != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = c1752gE.asMap().values().iterator();
            while (it.hasNext()) {
                arrayList.addAll((Collection) it.next());
            }
            Collections.sort(arrayList);
            return kVar.a().i(kVar.f34931a.buildUpon().appendQueryParameter("CMCD", f5230f.d(arrayList)).build()).a();
        }
        AbstractC1770z.a aVarA = AbstractC1770z.a();
        for (String str : c1752gE.i()) {
            List list = c1752gE.get(str);
            Collections.sort(list);
            aVarA.f(str, f5230f.d(list));
        }
        return kVar.g(aVarA.c());
    }

    private f(b bVar, c cVar, d dVar, e eVar, int i10) {
        this.f5231a = bVar;
        this.f5232b = cVar;
        this.f5233c = dVar;
        this.f5234d = eVar;
        this.f5235e = i10;
    }
}
