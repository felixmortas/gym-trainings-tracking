package p334z0;

import android.net.Uri;
import com.google.common.collect.AbstractC1768x;
import java.util.Collections;
import java.util.List;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p321y0.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2212t f39019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC1768x f39020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f39021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f39022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f39023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f39024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i f39025h;

    public static class c extends j {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Uri f39027i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f39028j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f39029k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final i f39030l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final m f39031m;

        public c(long j10, C2212t c2212t, List list, k.e eVar, List list2, List list3, List list4, String str, long j11) {
            super(j10, c2212t, list, eVar, list2, list3, list4);
            this.f39027i = Uri.parse(((p334z0.b) list.get(0)).f38965a);
            i iVarC = eVar.c();
            this.f39030l = iVarC;
            this.f39029k = str;
            this.f39028j = j11;
            this.f39031m = iVarC != null ? null : new m(new i(null, 0L, j11));
        }

        @Override // p334z0.j
        public String k() {
            return this.f39029k;
        }

        @Override // p334z0.j
        public f l() {
            return this.f39031m;
        }

        @Override // p334z0.j
        public i m() {
            return this.f39030l;
        }
    }

    public static j o(long j10, C2212t c2212t, List list, k kVar, List list2, List list3, List list4, String str) {
        if (kVar instanceof k.e) {
            return new c(j10, c2212t, list, (k.e) kVar, list2, list3, list4, str, -1L);
        }
        if (kVar instanceof k.a) {
            return new b(j10, c2212t, list, (k.a) kVar, list2, list3, list4);
        }
        throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
    }

    public abstract String k();

    public abstract f l();

    public abstract i m();

    public i n() {
        return this.f39025h;
    }

    private j(long j10, C2212t c2212t, List list, k kVar, List list2, List list3, List list4) {
        AbstractC2240a.a(!list.isEmpty());
        this.f39018a = j10;
        this.f39019b = c2212t;
        this.f39020c = AbstractC1768x.r(list);
        this.f39022e = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.f39023f = list3;
        this.f39024g = list4;
        this.f39025h = kVar.a(this);
        this.f39021d = kVar.b();
    }

    public static class b extends j implements f {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final k.a f39026i;

        public b(long j10, C2212t c2212t, List list, k.a aVar, List list2, List list3, List list4) {
            super(j10, c2212t, list, aVar, list2, list3, list4);
            this.f39026i = aVar;
        }

        @Override // p321y0.f
        public long a(long j10, long j11) {
            return this.f39026i.h(j10, j11);
        }

        @Override // p321y0.f
        public long b(long j10, long j11) {
            return this.f39026i.d(j10, j11);
        }

        @Override // p321y0.f
        public long c(long j10) {
            return this.f39026i.j(j10);
        }

        @Override // p321y0.f
        public long d(long j10, long j11) {
            return this.f39026i.f(j10, j11);
        }

        @Override // p321y0.f
        public i e(long j10) {
            return this.f39026i.k(this, j10);
        }

        @Override // p321y0.f
        public long f(long j10, long j11) {
            return this.f39026i.i(j10, j11);
        }

        @Override // p321y0.f
        public long g(long j10) {
            return this.f39026i.g(j10);
        }

        @Override // p321y0.f
        public boolean h() {
            return this.f39026i.l();
        }

        @Override // p321y0.f
        public long i() {
            return this.f39026i.e();
        }

        @Override // p321y0.f
        public long j(long j10, long j11) {
            return this.f39026i.c(j10, j11);
        }

        @Override // p334z0.j
        public String k() {
            return null;
        }

        @Override // p334z0.j
        public i m() {
            return null;
        }

        @Override // p334z0.j
        public f l() {
            return this;
        }
    }
}
