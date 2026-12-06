package N0;

import J0.l0;
import android.content.Context;
import android.graphics.Point;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.exoplayer.t0;
import androidx.media3.exoplayer.u0;
import com.facebook.react.uimanager.ViewDefaults;
import com.google.common.collect.AbstractC1761p;
import com.google.common.collect.AbstractC1768x;
import com.google.common.collect.O;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import p152l0.C2197d;
import p152l0.C2212t;
import p152l0.K;
import p152l0.L;
import p152l0.M;
import p191o0.AbstractC2240a;
import p191o0.N;
import p308x0.U;

/* JADX INFO: loaded from: classes.dex */
public class n extends z implements u0.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final O f4997k = O.b(new Comparator() { // from class: N0.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return n.w((Integer) obj, (Integer) obj2);
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f4998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f4999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x.b f5000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f5001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f5002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private g f5003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C2197d f5004j;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends i implements Comparable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5005e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f5006f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f5007g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final e f5008h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f5009i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f5010j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f5011k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f5012l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final boolean f5013m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f5014n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final int f5015o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f5016p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f5017q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f5018r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f5019s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f5020t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f5021u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f5022v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f5023w;

        public b(int i10, L l10, int i11, e eVar, int i12, boolean z10, K6.n nVar, int i13) {
            int i14;
            int I10;
            int I11;
            super(i10, l10, i11);
            this.f5008h = eVar;
            int i15 = eVar.f5058s0 ? 24 : 16;
            this.f5013m = eVar.f5054o0 && (i13 & i15) != 0;
            this.f5007g = n.U(this.f5101d.f31410d);
            this.f5009i = u0.l(i12, false);
            int i16 = 0;
            while (true) {
                int size = eVar.f31179n.size();
                i14 = ViewDefaults.NUMBER_OF_LINES;
                if (i16 >= size) {
                    I10 = 0;
                    i16 = Integer.MAX_VALUE;
                    break;
                } else {
                    I10 = n.I(this.f5101d, (String) eVar.f31179n.get(i16), false);
                    if (I10 > 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.f5011k = i16;
            this.f5010j = I10;
            this.f5012l = n.M(this.f5101d.f31412f, eVar.f31180o);
            C2212t c2212t = this.f5101d;
            int i17 = c2212t.f31412f;
            this.f5014n = i17 == 0 || (i17 & 1) != 0;
            this.f5017q = (c2212t.f31411e & 1) != 0;
            int i18 = c2212t.f31396B;
            this.f5018r = i18;
            this.f5019s = c2212t.f31397C;
            int i19 = c2212t.f31415i;
            this.f5020t = i19;
            this.f5006f = (i19 == -1 || i19 <= eVar.f31182q) && (i18 == -1 || i18 <= eVar.f31181p) && nVar.apply(c2212t);
            String[] strArrT0 = N.t0();
            int i20 = 0;
            while (true) {
                if (i20 >= strArrT0.length) {
                    I11 = 0;
                    i20 = Integer.MAX_VALUE;
                    break;
                } else {
                    I11 = n.I(this.f5101d, strArrT0[i20], false);
                    if (I11 > 0) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
            this.f5015o = i20;
            this.f5016p = I11;
            for (int i21 = 0; i21 < eVar.f31183r.size(); i21++) {
                String str = this.f5101d.f31420n;
                if (str != null && str.equals(eVar.f31183r.get(i21))) {
                    i14 = i21;
                    break;
                }
            }
            this.f5021u = i14;
            this.f5022v = u0.k(i12) == 128;
            this.f5023w = u0.E(i12) == 64;
            this.f5005e = g(i12, z10, i15);
        }

        public static int c(List list, List list2) {
            return ((b) Collections.max(list)).compareTo((b) Collections.max(list2));
        }

        public static AbstractC1768x f(int i10, L l10, e eVar, int[] iArr, boolean z10, K6.n nVar, int i11) {
            AbstractC1768x.a aVarN = AbstractC1768x.n();
            for (int i12 = 0; i12 < l10.f31122a; i12++) {
                aVarN.a(new b(i10, l10, i12, eVar, iArr[i12], z10, nVar, i11));
            }
            return aVarN.k();
        }

        private int g(int i10, boolean z10, int i11) {
            if (!u0.l(i10, this.f5008h.f5060u0)) {
                return 0;
            }
            if (!this.f5006f && !this.f5008h.f5053n0) {
                return 0;
            }
            e eVar = this.f5008h;
            if (eVar.f31184s.f31196a == 2 && !n.V(eVar, i10, this.f5101d)) {
                return 0;
            }
            if (!u0.l(i10, false) || !this.f5006f || this.f5101d.f31415i == -1) {
                return 1;
            }
            e eVar2 = this.f5008h;
            if (eVar2.f31191z || eVar2.f31190y) {
                return 1;
            }
            return ((!eVar2.f5062w0 && z10) || eVar2.f31184s.f31196a == 2 || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // N0.n.i
        public int a() {
            return this.f5005e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            O oG = (this.f5006f && this.f5009i) ? n.f4997k : n.f4997k.g();
            AbstractC1761p abstractC1761pF = AbstractC1761p.j().g(this.f5009i, bVar.f5009i).f(Integer.valueOf(this.f5011k), Integer.valueOf(bVar.f5011k), O.d().g()).d(this.f5010j, bVar.f5010j).d(this.f5012l, bVar.f5012l).g(this.f5017q, bVar.f5017q).g(this.f5014n, bVar.f5014n).f(Integer.valueOf(this.f5015o), Integer.valueOf(bVar.f5015o), O.d().g()).d(this.f5016p, bVar.f5016p).g(this.f5006f, bVar.f5006f).f(Integer.valueOf(this.f5021u), Integer.valueOf(bVar.f5021u), O.d().g());
            if (this.f5008h.f31190y) {
                abstractC1761pF = abstractC1761pF.f(Integer.valueOf(this.f5020t), Integer.valueOf(bVar.f5020t), n.f4997k.g());
            }
            AbstractC1761p abstractC1761pF2 = abstractC1761pF.g(this.f5022v, bVar.f5022v).g(this.f5023w, bVar.f5023w).f(Integer.valueOf(this.f5018r), Integer.valueOf(bVar.f5018r), oG).f(Integer.valueOf(this.f5019s), Integer.valueOf(bVar.f5019s), oG);
            if (N.c(this.f5007g, bVar.f5007g)) {
                abstractC1761pF2 = abstractC1761pF2.f(Integer.valueOf(this.f5020t), Integer.valueOf(bVar.f5020t), oG);
            }
            return abstractC1761pF2.i();
        }

        @Override // N0.n.i
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean b(b bVar) {
            int i10;
            String str;
            int i11;
            if (!this.f5008h.f5056q0 && ((i11 = this.f5101d.f31396B) == -1 || i11 != bVar.f5101d.f31396B)) {
                return false;
            }
            if (!this.f5013m && ((str = this.f5101d.f31420n) == null || !TextUtils.equals(str, bVar.f5101d.f31420n))) {
                return false;
            }
            e eVar = this.f5008h;
            if (!eVar.f5055p0 && ((i10 = this.f5101d.f31397C) == -1 || i10 != bVar.f5101d.f31397C)) {
                return false;
            }
            if (eVar.f5057r0) {
                return true;
            }
            return this.f5022v == bVar.f5022v && this.f5023w == bVar.f5023w;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends i implements Comparable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5024e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5025f;

        public c(int i10, L l10, int i11, e eVar, int i12) {
            super(i10, l10, i11);
            this.f5024e = u0.l(i12, eVar.f5060u0) ? 1 : 0;
            this.f5025f = this.f5101d.d();
        }

        public static int c(List list, List list2) {
            return ((c) list.get(0)).compareTo((c) list2.get(0));
        }

        public static AbstractC1768x f(int i10, L l10, e eVar, int[] iArr) {
            AbstractC1768x.a aVarN = AbstractC1768x.n();
            for (int i11 = 0; i11 < l10.f31122a; i11++) {
                aVarN.a(new c(i10, l10, i11, eVar, iArr[i11]));
            }
            return aVarN.k();
        }

        @Override // N0.n.i
        public int a() {
            return this.f5024e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return Integer.compare(this.f5025f, cVar.f5025f);
        }

        @Override // N0.n.i
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean b(c cVar) {
            return false;
        }
    }

    private static final class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f5026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5027b;

        public d(C2212t c2212t, int i10) {
            this.f5026a = (c2212t.f31411e & 1) != 0;
            this.f5027b = u0.l(i10, false);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return AbstractC1761p.j().g(this.f5027b, dVar.f5027b).g(this.f5026a, dVar.f5026a).i();
        }
    }

    public static final class e extends p152l0.N {

        /* JADX INFO: renamed from: A0, reason: collision with root package name */
        public static final e f5028A0;

        /* JADX INFO: renamed from: B0, reason: collision with root package name */
        public static final e f5029B0;

        /* JADX INFO: renamed from: C0, reason: collision with root package name */
        private static final String f5030C0;

        /* JADX INFO: renamed from: D0, reason: collision with root package name */
        private static final String f5031D0;

        /* JADX INFO: renamed from: E0, reason: collision with root package name */
        private static final String f5032E0;

        /* JADX INFO: renamed from: F0, reason: collision with root package name */
        private static final String f5033F0;

        /* JADX INFO: renamed from: G0, reason: collision with root package name */
        private static final String f5034G0;

        /* JADX INFO: renamed from: H0, reason: collision with root package name */
        private static final String f5035H0;

        /* JADX INFO: renamed from: I0, reason: collision with root package name */
        private static final String f5036I0;

        /* JADX INFO: renamed from: J0, reason: collision with root package name */
        private static final String f5037J0;

        /* JADX INFO: renamed from: K0, reason: collision with root package name */
        private static final String f5038K0;

        /* JADX INFO: renamed from: L0, reason: collision with root package name */
        private static final String f5039L0;

        /* JADX INFO: renamed from: M0, reason: collision with root package name */
        private static final String f5040M0;

        /* JADX INFO: renamed from: N0, reason: collision with root package name */
        private static final String f5041N0;

        /* JADX INFO: renamed from: O0, reason: collision with root package name */
        private static final String f5042O0;

        /* JADX INFO: renamed from: P0, reason: collision with root package name */
        private static final String f5043P0;

        /* JADX INFO: renamed from: Q0, reason: collision with root package name */
        private static final String f5044Q0;

        /* JADX INFO: renamed from: R0, reason: collision with root package name */
        private static final String f5045R0;

        /* JADX INFO: renamed from: S0, reason: collision with root package name */
        private static final String f5046S0;

        /* JADX INFO: renamed from: T0, reason: collision with root package name */
        private static final String f5047T0;

        /* JADX INFO: renamed from: U0, reason: collision with root package name */
        private static final String f5048U0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public final boolean f5049j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public final boolean f5050k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public final boolean f5051l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public final boolean f5052m0;

        /* JADX INFO: renamed from: n0, reason: collision with root package name */
        public final boolean f5053n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public final boolean f5054o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final boolean f5055p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public final boolean f5056q0;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        public final boolean f5057r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final boolean f5058s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final boolean f5059t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public final boolean f5060u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final boolean f5061v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final boolean f5062w0;

        /* JADX INFO: renamed from: x0, reason: collision with root package name */
        public final boolean f5063x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        private final SparseArray f5064y0;

        /* JADX INFO: renamed from: z0, reason: collision with root package name */
        private final SparseBooleanArray f5065z0;

        public static final class a extends l0.N.c {

            /* JADX INFO: renamed from: C, reason: collision with root package name */
            private boolean f5066C;

            /* JADX INFO: renamed from: D, reason: collision with root package name */
            private boolean f5067D;

            /* JADX INFO: renamed from: E, reason: collision with root package name */
            private boolean f5068E;

            /* JADX INFO: renamed from: F, reason: collision with root package name */
            private boolean f5069F;

            /* JADX INFO: renamed from: G, reason: collision with root package name */
            private boolean f5070G;

            /* JADX INFO: renamed from: H, reason: collision with root package name */
            private boolean f5071H;

            /* JADX INFO: renamed from: I, reason: collision with root package name */
            private boolean f5072I;

            /* JADX INFO: renamed from: J, reason: collision with root package name */
            private boolean f5073J;

            /* JADX INFO: renamed from: K, reason: collision with root package name */
            private boolean f5074K;

            /* JADX INFO: renamed from: L, reason: collision with root package name */
            private boolean f5075L;

            /* JADX INFO: renamed from: M, reason: collision with root package name */
            private boolean f5076M;

            /* JADX INFO: renamed from: N, reason: collision with root package name */
            private boolean f5077N;

            /* JADX INFO: renamed from: O, reason: collision with root package name */
            private boolean f5078O;

            /* JADX INFO: renamed from: P, reason: collision with root package name */
            private boolean f5079P;

            /* JADX INFO: renamed from: Q, reason: collision with root package name */
            private boolean f5080Q;

            /* JADX INFO: renamed from: R, reason: collision with root package name */
            private final SparseArray f5081R;

            /* JADX INFO: renamed from: S, reason: collision with root package name */
            private final SparseBooleanArray f5082S;

            private static SparseArray k0(SparseArray sparseArray) {
                SparseArray sparseArray2 = new SparseArray();
                for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                    sparseArray2.put(sparseArray.keyAt(i10), new HashMap((Map) sparseArray.valueAt(i10)));
                }
                return sparseArray2;
            }

            private void l0() {
                this.f5066C = true;
                this.f5067D = false;
                this.f5068E = true;
                this.f5069F = false;
                this.f5070G = true;
                this.f5071H = false;
                this.f5072I = false;
                this.f5073J = false;
                this.f5074K = false;
                this.f5075L = true;
                this.f5076M = true;
                this.f5077N = true;
                this.f5078O = false;
                this.f5079P = true;
                this.f5080Q = false;
            }

            public a h0(M m10) {
                super.C(m10);
                return this;
            }

            @Override // l0.N.c
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public e D() {
                return new e(this);
            }

            @Override // l0.N.c
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public a E(int i10) {
                super.E(i10);
                return this;
            }

            protected a m0(p152l0.N n10) {
                super.G(n10);
                return this;
            }

            public a n0(boolean z10) {
                this.f5070G = z10;
                return this;
            }

            public a o0(boolean z10) {
                this.f5077N = z10;
                return this;
            }

            public a p0(boolean z10) {
                this.f5066C = z10;
                return this;
            }

            public a q0(boolean z10) {
                super.H(z10);
                return this;
            }

            public a r0(boolean z10) {
                super.I(z10);
                return this;
            }

            @Override // l0.N.c
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public a J(int i10) {
                super.J(i10);
                return this;
            }

            public a t0(int i10) {
                super.K(i10);
                return this;
            }

            @Override // l0.N.c
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public a L(M m10) {
                super.L(m10);
                return this;
            }

            @Override // l0.N.c
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            public a M(Context context) {
                super.M(context);
                return this;
            }

            public a w0(int i10, boolean z10) {
                if (this.f5082S.get(i10) == z10) {
                    return this;
                }
                if (z10) {
                    this.f5082S.put(i10, true);
                    return this;
                }
                this.f5082S.delete(i10);
                return this;
            }

            @Override // l0.N.c
            /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
            public a N(int i10, boolean z10) {
                super.N(i10, z10);
                return this;
            }

            @Override // l0.N.c
            /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
            public a O(int i10, int i11, boolean z10) {
                super.O(i10, i11, z10);
                return this;
            }

            @Override // l0.N.c
            /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
            public a P(Context context, boolean z10) {
                super.P(context, z10);
                return this;
            }

            public a() {
                this.f5081R = new SparseArray();
                this.f5082S = new SparseBooleanArray();
                l0();
            }

            public a(Context context) {
                super(context);
                this.f5081R = new SparseArray();
                this.f5082S = new SparseBooleanArray();
                l0();
            }

            private a(e eVar) {
                super(eVar);
                this.f5066C = eVar.f5049j0;
                this.f5067D = eVar.f5050k0;
                this.f5068E = eVar.f5051l0;
                this.f5069F = eVar.f5052m0;
                this.f5070G = eVar.f5053n0;
                this.f5071H = eVar.f5054o0;
                this.f5072I = eVar.f5055p0;
                this.f5073J = eVar.f5056q0;
                this.f5074K = eVar.f5057r0;
                this.f5075L = eVar.f5058s0;
                this.f5076M = eVar.f5059t0;
                this.f5077N = eVar.f5060u0;
                this.f5078O = eVar.f5061v0;
                this.f5079P = eVar.f5062w0;
                this.f5080Q = eVar.f5063x0;
                this.f5081R = k0(eVar.f5064y0);
                this.f5082S = eVar.f5065z0.clone();
            }
        }

        static {
            e eVarD = new a().D();
            f5028A0 = eVarD;
            f5029B0 = eVarD;
            f5030C0 = N.I0(1000);
            f5031D0 = N.I0(1001);
            f5032E0 = N.I0(1002);
            f5033F0 = N.I0(1003);
            f5034G0 = N.I0(1004);
            f5035H0 = N.I0(1005);
            f5036I0 = N.I0(1006);
            f5037J0 = N.I0(1007);
            f5038K0 = N.I0(1008);
            f5039L0 = N.I0(1009);
            f5040M0 = N.I0(1010);
            f5041N0 = N.I0(1011);
            f5042O0 = N.I0(1012);
            f5043P0 = N.I0(1013);
            f5044Q0 = N.I0(1014);
            f5045R0 = N.I0(1015);
            f5046S0 = N.I0(1016);
            f5047T0 = N.I0(1017);
            f5048U0 = N.I0(1018);
        }

        private static boolean d(SparseBooleanArray sparseBooleanArray, SparseBooleanArray sparseBooleanArray2) {
            int size = sparseBooleanArray.size();
            if (sparseBooleanArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                    return false;
                }
            }
            return true;
        }

        private static boolean e(SparseArray sparseArray, SparseArray sparseArray2) {
            int size = sparseArray.size();
            if (sparseArray2.size() != size) {
                return false;
            }
            for (int i10 = 0; i10 < size; i10++) {
                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i10));
                if (iIndexOfKey < 0 || !f((Map) sparseArray.valueAt(i10), (Map) sparseArray2.valueAt(iIndexOfKey))) {
                    return false;
                }
            }
            return true;
        }

        private static boolean f(Map map, Map map2) {
            if (map2.size() != map.size()) {
                return false;
            }
            for (Map.Entry entry : map.entrySet()) {
                l0 l0Var = (l0) entry.getKey();
                if (!map2.containsKey(l0Var) || !N.c(entry.getValue(), map2.get(l0Var))) {
                    return false;
                }
            }
            return true;
        }

        public static e h(Context context) {
            return new a(context).D();
        }

        @Override // p152l0.N
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (super.equals(eVar) && this.f5049j0 == eVar.f5049j0 && this.f5050k0 == eVar.f5050k0 && this.f5051l0 == eVar.f5051l0 && this.f5052m0 == eVar.f5052m0 && this.f5053n0 == eVar.f5053n0 && this.f5054o0 == eVar.f5054o0 && this.f5055p0 == eVar.f5055p0 && this.f5056q0 == eVar.f5056q0 && this.f5057r0 == eVar.f5057r0 && this.f5058s0 == eVar.f5058s0 && this.f5059t0 == eVar.f5059t0 && this.f5060u0 == eVar.f5060u0 && this.f5061v0 == eVar.f5061v0 && this.f5062w0 == eVar.f5062w0 && this.f5063x0 == eVar.f5063x0 && d(this.f5065z0, eVar.f5065z0) && e(this.f5064y0, eVar.f5064y0)) {
                    return true;
                }
            }
            return false;
        }

        @Override // p152l0.N
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a();
        }

        @Override // p152l0.N
        public int hashCode() {
            return ((((((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.f5049j0 ? 1 : 0)) * 31) + (this.f5050k0 ? 1 : 0)) * 31) + (this.f5051l0 ? 1 : 0)) * 31) + (this.f5052m0 ? 1 : 0)) * 31) + (this.f5053n0 ? 1 : 0)) * 31) + (this.f5054o0 ? 1 : 0)) * 31) + (this.f5055p0 ? 1 : 0)) * 31) + (this.f5056q0 ? 1 : 0)) * 31) + (this.f5057r0 ? 1 : 0)) * 31) + (this.f5058s0 ? 1 : 0)) * 31) + (this.f5059t0 ? 1 : 0)) * 31) + (this.f5060u0 ? 1 : 0)) * 31) + (this.f5061v0 ? 1 : 0)) * 31) + (this.f5062w0 ? 1 : 0)) * 31) + (this.f5063x0 ? 1 : 0);
        }

        public boolean i(int i10) {
            return this.f5065z0.get(i10);
        }

        public f j(int i10, l0 l0Var) {
            Map map = (Map) this.f5064y0.get(i10);
            if (map != null) {
                android.support.v4.media.session.b.a(map.get(l0Var));
            }
            return null;
        }

        public boolean k(int i10, l0 l0Var) {
            Map map = (Map) this.f5064y0.get(i10);
            return map != null && map.containsKey(l0Var);
        }

        private e(a aVar) {
            super(aVar);
            this.f5049j0 = aVar.f5066C;
            this.f5050k0 = aVar.f5067D;
            this.f5051l0 = aVar.f5068E;
            this.f5052m0 = aVar.f5069F;
            this.f5053n0 = aVar.f5070G;
            this.f5054o0 = aVar.f5071H;
            this.f5055p0 = aVar.f5072I;
            this.f5056q0 = aVar.f5073J;
            this.f5057r0 = aVar.f5074K;
            this.f5058s0 = aVar.f5075L;
            this.f5059t0 = aVar.f5076M;
            this.f5060u0 = aVar.f5077N;
            this.f5061v0 = aVar.f5078O;
            this.f5062w0 = aVar.f5079P;
            this.f5063x0 = aVar.f5080Q;
            this.f5064y0 = aVar.f5081R;
            this.f5065z0 = aVar.f5082S;
        }
    }

    public static final class f {
    }

    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Spatializer f5083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f5085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Spatializer$OnSpatializerStateChangedListener f5086d;

        class a implements Spatializer$OnSpatializerStateChangedListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f5087a;

            a(n nVar) {
                this.f5087a = nVar;
            }

            public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
                this.f5087a.S();
            }

            public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
                this.f5087a.S();
            }
        }

        private g(Spatializer spatializer) {
            this.f5083a = spatializer;
            this.f5084b = spatializer.getImmersiveAudioLevel() != 0;
        }

        public static g g(Context context) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager == null) {
                return null;
            }
            return new g(audioManager.getSpatializer());
        }

        public boolean a(C2197d c2197d, C2212t c2212t) {
            int iO = N.O(("audio/eac3-joc".equals(c2212t.f31420n) && c2212t.f31396B == 16) ? 12 : c2212t.f31396B);
            if (iO == 0) {
                return false;
            }
            AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iO);
            int i10 = c2212t.f31397C;
            if (i10 != -1) {
                channelMask.setSampleRate(i10);
            }
            return this.f5083a.canBeSpatialized(c2197d.a().f31300a, channelMask.build());
        }

        public void b(n nVar, Looper looper) {
            if (this.f5086d == null && this.f5085c == null) {
                this.f5086d = new a(nVar);
                Handler handler = new Handler(looper);
                this.f5085c = handler;
                Spatializer spatializer = this.f5083a;
                Objects.requireNonNull(handler);
                spatializer.addOnSpatializerStateChangedListener(new U(handler), this.f5086d);
            }
        }

        public boolean c() {
            return this.f5083a.isAvailable();
        }

        public boolean d() {
            return this.f5083a.isEnabled();
        }

        public boolean e() {
            return this.f5084b;
        }

        public void f() {
            Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.f5086d;
            if (spatializer$OnSpatializerStateChangedListener == null || this.f5085c == null) {
                return;
            }
            this.f5083a.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
            ((Handler) N.i(this.f5085c)).removeCallbacksAndMessages(null);
            this.f5085c = null;
            this.f5086d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class h extends i implements Comparable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f5089e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f5090f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f5091g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f5092h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f5093i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f5094j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f5095k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f5096l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final boolean f5097m;

        public h(int i10, L l10, int i11, e eVar, int i12, String str) {
            int I10;
            super(i10, l10, i11);
            int i13 = 0;
            this.f5090f = u0.l(i12, false);
            int i14 = this.f5101d.f31411e & (~eVar.f31187v);
            this.f5091g = (i14 & 1) != 0;
            this.f5092h = (i14 & 2) != 0;
            AbstractC1768x abstractC1768xX = eVar.f31185t.isEmpty() ? AbstractC1768x.x("") : eVar.f31185t;
            int i15 = 0;
            while (true) {
                if (i15 >= abstractC1768xX.size()) {
                    i15 = ViewDefaults.NUMBER_OF_LINES;
                    I10 = 0;
                    break;
                } else {
                    I10 = n.I(this.f5101d, (String) abstractC1768xX.get(i15), eVar.f31188w);
                    if (I10 > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f5093i = i15;
            this.f5094j = I10;
            int iM = n.M(this.f5101d.f31412f, eVar.f31186u);
            this.f5095k = iM;
            this.f5097m = (this.f5101d.f31412f & 1088) != 0;
            int I11 = n.I(this.f5101d, str, n.U(str) == null);
            this.f5096l = I11;
            boolean z10 = I10 > 0 || (eVar.f31185t.isEmpty() && iM > 0) || this.f5091g || (this.f5092h && I11 > 0);
            if (u0.l(i12, eVar.f5060u0) && z10) {
                i13 = 1;
            }
            this.f5089e = i13;
        }

        public static int c(List list, List list2) {
            return ((h) list.get(0)).compareTo((h) list2.get(0));
        }

        public static AbstractC1768x f(int i10, L l10, e eVar, int[] iArr, String str) {
            AbstractC1768x.a aVarN = AbstractC1768x.n();
            for (int i11 = 0; i11 < l10.f31122a; i11++) {
                aVarN.a(new h(i10, l10, i11, eVar, iArr[i11], str));
            }
            return aVarN.k();
        }

        @Override // N0.n.i
        public int a() {
            return this.f5089e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public int compareTo(h hVar) {
            AbstractC1761p abstractC1761pD = AbstractC1761p.j().g(this.f5090f, hVar.f5090f).f(Integer.valueOf(this.f5093i), Integer.valueOf(hVar.f5093i), O.d().g()).d(this.f5094j, hVar.f5094j).d(this.f5095k, hVar.f5095k).g(this.f5091g, hVar.f5091g).f(Boolean.valueOf(this.f5092h), Boolean.valueOf(hVar.f5092h), this.f5094j == 0 ? O.d() : O.d().g()).d(this.f5096l, hVar.f5096l);
            if (this.f5095k == 0) {
                abstractC1761pD = abstractC1761pD.h(this.f5097m, hVar.f5097m);
            }
            return abstractC1761pD.i();
        }

        @Override // N0.n.i
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public boolean b(h hVar) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final L f5099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C2212t f5101d;

        public interface a {
            List a(int i10, L l10, int[] iArr);
        }

        public i(int i10, L l10, int i11) {
            this.f5098a = i10;
            this.f5099b = l10;
            this.f5100c = i11;
            this.f5101d = l10.a(i11);
        }

        public abstract int a();

        public abstract boolean b(i iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class j extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f5102e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final e f5103f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f5104g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f5105h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f5106i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int f5107j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int f5108k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final int f5109l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f5110m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final boolean f5111n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final boolean f5112o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f5113p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f5114q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final boolean f5115r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int f5116s;

        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public j(int i10, L l10, int i11, e eVar, int i12, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            C2212t c2212t;
            int i14;
            int i15;
            int i16;
            C2212t c2212t2;
            int i17;
            int i18;
            int i19;
            super(i10, l10, i11);
            this.f5103f = eVar;
            int i20 = eVar.f5051l0 ? 24 : 16;
            this.f5112o = eVar.f5050k0 && (i13 & i20) != 0;
            if (!z10 || (((i17 = (c2212t2 = this.f5101d).f31426t) != -1 && i17 > eVar.f31166a) || ((i18 = c2212t2.f31427u) != -1 && i18 > eVar.f31167b))) {
                z11 = false;
            } else {
                float f10 = c2212t2.f31428v;
                if ((f10 == -1.0f || f10 <= eVar.f31168c) && ((i19 = c2212t2.f31415i) == -1 || i19 <= eVar.f31169d)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f5102e = z11;
            if (!z10 || (((i14 = (c2212t = this.f5101d).f31426t) != -1 && i14 < eVar.f31170e) || ((i15 = c2212t.f31427u) != -1 && i15 < eVar.f31171f))) {
                z12 = false;
            } else {
                float f11 = c2212t.f31428v;
                if ((f11 == -1.0f || f11 >= eVar.f31172g) && ((i16 = c2212t.f31415i) == -1 || i16 >= eVar.f31173h)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.f5104g = z12;
            this.f5105h = u0.l(i12, false);
            C2212t c2212t3 = this.f5101d;
            float f12 = c2212t3.f31428v;
            this.f5106i = f12 != -1.0f && f12 >= 10.0f;
            this.f5107j = c2212t3.f31415i;
            this.f5108k = c2212t3.d();
            this.f5110m = n.M(this.f5101d.f31412f, eVar.f31178m);
            int i21 = this.f5101d.f31412f;
            this.f5111n = i21 == 0 || (i21 & 1) != 0;
            int i22 = 0;
            while (true) {
                if (i22 >= eVar.f31177l.size()) {
                    i22 = ViewDefaults.NUMBER_OF_LINES;
                    break;
                }
                String str = this.f5101d.f31420n;
                if (str != null && str.equals(eVar.f31177l.get(i22))) {
                    break;
                } else {
                    i22++;
                }
            }
            this.f5109l = i22;
            this.f5114q = u0.k(i12) == 128;
            this.f5115r = u0.E(i12) == 64;
            this.f5116s = n.N(this.f5101d.f31420n);
            this.f5113p = k(i12, i20);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int f(j jVar, j jVar2) {
            AbstractC1761p abstractC1761pG = AbstractC1761p.j().g(jVar.f5105h, jVar2.f5105h).d(jVar.f5110m, jVar2.f5110m).g(jVar.f5111n, jVar2.f5111n).g(jVar.f5106i, jVar2.f5106i).g(jVar.f5102e, jVar2.f5102e).g(jVar.f5104g, jVar2.f5104g).f(Integer.valueOf(jVar.f5109l), Integer.valueOf(jVar2.f5109l), O.d().g()).g(jVar.f5114q, jVar2.f5114q).g(jVar.f5115r, jVar2.f5115r);
            if (jVar.f5114q && jVar.f5115r) {
                abstractC1761pG = abstractC1761pG.d(jVar.f5116s, jVar2.f5116s);
            }
            return abstractC1761pG.i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int g(j jVar, j jVar2) {
            O oG = (jVar.f5102e && jVar.f5105h) ? n.f4997k : n.f4997k.g();
            AbstractC1761p abstractC1761pJ = AbstractC1761p.j();
            if (jVar.f5103f.f31190y) {
                abstractC1761pJ = abstractC1761pJ.f(Integer.valueOf(jVar.f5107j), Integer.valueOf(jVar2.f5107j), n.f4997k.g());
            }
            return abstractC1761pJ.f(Integer.valueOf(jVar.f5108k), Integer.valueOf(jVar2.f5108k), oG).f(Integer.valueOf(jVar.f5107j), Integer.valueOf(jVar2.f5107j), oG).i();
        }

        public static int h(List list, List list2) {
            return AbstractC1761p.j().f((j) Collections.max(list, new Comparator() { // from class: N0.v
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.f((n.j) obj, (n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: N0.v
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.f((n.j) obj, (n.j) obj2);
                }
            }), new Comparator() { // from class: N0.v
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.f((n.j) obj, (n.j) obj2);
                }
            }).d(list.size(), list2.size()).f((j) Collections.max(list, new Comparator() { // from class: N0.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.g((n.j) obj, (n.j) obj2);
                }
            }), (j) Collections.max(list2, new Comparator() { // from class: N0.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.g((n.j) obj, (n.j) obj2);
                }
            }), new Comparator() { // from class: N0.w
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return n.j.g((n.j) obj, (n.j) obj2);
                }
            }).i();
        }

        public static AbstractC1768x i(int i10, L l10, e eVar, int[] iArr, int i11) {
            int iJ = n.J(l10, eVar.f31174i, eVar.f31175j, eVar.f31176k);
            AbstractC1768x.a aVarN = AbstractC1768x.n();
            for (int i12 = 0; i12 < l10.f31122a; i12++) {
                int iD = l10.a(i12).d();
                aVarN.a(new j(i10, l10, i12, eVar, iArr[i12], i11, iJ == Integer.MAX_VALUE || (iD != -1 && iD <= iJ)));
            }
            return aVarN.k();
        }

        private int k(int i10, int i11) {
            if ((this.f5101d.f31412f & 16384) != 0 || !u0.l(i10, this.f5103f.f5060u0)) {
                return 0;
            }
            if (!this.f5102e && !this.f5103f.f5049j0) {
                return 0;
            }
            if (!u0.l(i10, false) || !this.f5104g || !this.f5102e || this.f5101d.f31415i == -1) {
                return 1;
            }
            e eVar = this.f5103f;
            return (eVar.f31191z || eVar.f31190y || (i10 & i11) == 0) ? 1 : 2;
        }

        @Override // N0.n.i
        public int a() {
            return this.f5113p;
        }

        @Override // N0.n.i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public boolean b(j jVar) {
            if (!this.f5112o && !N.c(this.f5101d.f31420n, jVar.f5101d.f31420n)) {
                return false;
            }
            if (this.f5103f.f5052m0) {
                return true;
            }
            return this.f5114q == jVar.f5114q && this.f5115r == jVar.f5115r;
        }
    }

    public n(Context context) {
        this(context, new C0819a.b());
    }

    private static void E(z.a aVar, e eVar, x.a[] aVarArr) {
        int iD = aVar.d();
        for (int i10 = 0; i10 < iD; i10++) {
            l0 l0VarF = aVar.f(i10);
            if (eVar.k(i10, l0VarF)) {
                eVar.j(i10, l0VarF);
                aVarArr[i10] = null;
            }
        }
    }

    private static void F(z.a aVar, p152l0.N n10, x.a[] aVarArr) {
        int iD = aVar.d();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < iD; i10++) {
            H(aVar.f(i10), n10, map);
        }
        H(aVar.h(), n10, map);
        for (int i11 = 0; i11 < iD; i11++) {
            M m10 = (M) map.get(Integer.valueOf(aVar.e(i11)));
            if (m10 != null) {
                aVarArr[i11] = (m10.f31130b.isEmpty() || aVar.f(i11).d(m10.f31129a) == -1) ? null : new x.a(m10.f31129a, com.google.common.primitives.f.m(m10.f31130b));
            }
        }
    }

    private static void H(l0 l0Var, p152l0.N n10, Map map) {
        M m10;
        for (int i10 = 0; i10 < l0Var.f4046a; i10++) {
            M m11 = (M) n10.f31164A.get(l0Var.b(i10));
            if (m11 != null && ((m10 = (M) map.get(Integer.valueOf(m11.a()))) == null || (m10.f31130b.isEmpty() && !m11.f31130b.isEmpty()))) {
                map.put(Integer.valueOf(m11.a()), m11);
            }
        }
    }

    protected static int I(C2212t c2212t, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(c2212t.f31410d)) {
            return 4;
        }
        String strU = U(str);
        String strU2 = U(c2212t.f31410d);
        if (strU2 == null || strU == null) {
            return (z10 && strU2 == null) ? 1 : 0;
        }
        if (strU2.startsWith(strU) || strU.startsWith(strU2)) {
            return 3;
        }
        return N.s1(strU2, "-")[0].equals(N.s1(strU, "-")[0]) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int J(L l10, int i10, int i11, boolean z10) {
        int i12;
        int i13 = ViewDefaults.NUMBER_OF_LINES;
        if (i10 != Integer.MAX_VALUE && i11 != Integer.MAX_VALUE) {
            for (int i14 = 0; i14 < l10.f31122a; i14++) {
                C2212t c2212tA = l10.a(i14);
                int i15 = c2212tA.f31426t;
                if (i15 > 0 && (i12 = c2212tA.f31427u) > 0) {
                    Point pointK = K(z10, i10, i11, i15, i12);
                    int i16 = c2212tA.f31426t;
                    int i17 = c2212tA.f31427u;
                    int i18 = i16 * i17;
                    if (i16 >= ((int) (pointK.x * 0.98f)) && i17 >= ((int) (pointK.y * 0.98f)) && i18 < i13) {
                        i13 = i18;
                    }
                }
            }
        }
        return i13;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    private static Point K(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            if ((i12 > i13) == (i10 > i11)) {
                i11 = i10;
                i10 = i11;
            }
        } else {
            i11 = i10;
            i10 = i11;
        }
        int i14 = i12 * i10;
        int i15 = i13 * i11;
        return i14 >= i15 ? new Point(i11, N.k(i15, i12)) : new Point(N.k(i14, i13), i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int M(int i10, int i11) {
        return (i10 == 0 || i10 != i11) ? Integer.bitCount(i10 & i11) : ViewDefaults.NUMBER_OF_LINES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int N(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "video/dolby-vision":
                return 5;
            case "video/av01":
                return 4;
            case "video/hevc":
                return 3;
            case "video/avc":
                return 1;
            case "video/x-vnd.on2.vp9":
                return 2;
            default:
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O(C2212t c2212t) {
        boolean z10;
        g gVar;
        g gVar2;
        synchronized (this.f4998d) {
            try {
                if (this.f5002h.f5059t0 && !this.f5001g && c2212t.f31396B > 2 && (!P(c2212t) || (N.f33109a >= 32 && (gVar2 = this.f5003i) != null && gVar2.e()))) {
                    z10 = N.f33109a >= 32 && (gVar = this.f5003i) != null && gVar.e() && this.f5003i.c() && this.f5003i.d() && this.f5003i.a(this.f5004j, c2212t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    private static boolean P(C2212t c2212t) {
        String str = c2212t.f31420n;
        if (str == null) {
            return false;
        }
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/ac4":
            case "audio/eac3":
                return true;
            default:
                return false;
        }
    }

    private static void Q(e eVar, z.a aVar, int[][][] iArr, p282v0.D[] dArr, x[] xVarArr) {
        int i10 = -1;
        boolean z10 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < aVar.d(); i12++) {
            int iE = aVar.e(i12);
            x xVar = xVarArr[i12];
            if (iE != 1 && xVar != null) {
                return;
            }
            if (iE == 1 && xVar != null && xVar.length() == 1) {
                if (V(eVar, iArr[i12][aVar.f(i12).d(xVar.m())][xVar.g(0)], xVar.q())) {
                    i11++;
                    i10 = i12;
                }
            }
        }
        if (i11 == 1) {
            int i13 = eVar.f31184s.f31197b ? 1 : 2;
            p282v0.D d10 = dArr[i10];
            if (d10 != null && d10.f36296b) {
                z10 = true;
            }
            dArr[i10] = new p282v0.D(i13, z10);
        }
    }

    private static void R(z.a aVar, int[][][] iArr, p282v0.D[] dArr, x[] xVarArr) {
        boolean z10;
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            if (i12 >= aVar.d()) {
                z10 = true;
                break;
            }
            int iE = aVar.e(i12);
            x xVar = xVarArr[i12];
            if ((iE == 1 || iE == 2) && xVar != null && W(iArr[i12], aVar.f(i12), xVar)) {
                if (iE == 1) {
                    if (i11 != -1) {
                        z10 = false;
                        break;
                    }
                    i11 = i12;
                } else {
                    if (i10 != -1) {
                        z10 = false;
                        break;
                    }
                    i10 = i12;
                }
            }
            i12++;
        }
        if (z10 && ((i11 == -1 || i10 == -1) ? false : true)) {
            p282v0.D d10 = new p282v0.D(0, true);
            dArr[i11] = d10;
            dArr[i10] = d10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        boolean z10;
        g gVar;
        synchronized (this.f4998d) {
            try {
                z10 = this.f5002h.f5059t0 && !this.f5001g && N.f33109a >= 32 && (gVar = this.f5003i) != null && gVar.e();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            f();
        }
    }

    private void T(t0 t0Var) {
        boolean z10;
        synchronized (this.f4998d) {
            z10 = this.f5002h.f5063x0;
        }
        if (z10) {
            g(t0Var);
        }
    }

    protected static String U(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean V(e eVar, int i10, C2212t c2212t) {
        if (u0.x(i10) == 0) {
            return false;
        }
        if (eVar.f31184s.f31198c && (u0.x(i10) & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) == 0) {
            return false;
        }
        if (eVar.f31184s.f31197b) {
            boolean z10 = (c2212t.f31399E == 0 && c2212t.f31400F == 0) ? false : true;
            boolean z11 = (u0.x(i10) & 1024) != 0;
            if (z10 && !z11) {
                return false;
            }
        }
        return true;
    }

    private static boolean W(int[][] iArr, l0 l0Var, x xVar) {
        if (xVar == null) {
            return false;
        }
        int iD = l0Var.d(xVar.m());
        for (int i10 = 0; i10 < xVar.length(); i10++) {
            if (u0.p(iArr[iD][xVar.g(i10)]) != 32) {
                return false;
            }
        }
        return true;
    }

    private Pair c0(int i10, z.a aVar, int[][][] iArr, i.a aVar2, Comparator comparator) {
        int i11;
        RandomAccess randomAccessX;
        z.a aVar3 = aVar;
        ArrayList arrayList = new ArrayList();
        int iD = aVar3.d();
        int i12 = 0;
        while (i12 < iD) {
            if (i10 == aVar3.e(i12)) {
                l0 l0VarF = aVar3.f(i12);
                for (int i13 = 0; i13 < l0VarF.f4046a; i13++) {
                    L lB = l0VarF.b(i13);
                    List listA = aVar2.a(i12, lB, iArr[i12][i13]);
                    boolean[] zArr = new boolean[lB.f31122a];
                    int i14 = 0;
                    while (i14 < lB.f31122a) {
                        i iVar = (i) listA.get(i14);
                        int iA = iVar.a();
                        if (zArr[i14] || iA == 0) {
                            i11 = iD;
                        } else {
                            if (iA == 1) {
                                randomAccessX = AbstractC1768x.x(iVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(iVar);
                                int i15 = i14 + 1;
                                while (i15 < lB.f31122a) {
                                    i iVar2 = (i) listA.get(i15);
                                    int i16 = iD;
                                    if (iVar2.a() == 2 && iVar.b(iVar2)) {
                                        arrayList2.add(iVar2);
                                        zArr[i15] = true;
                                    }
                                    i15++;
                                    iD = i16;
                                }
                                randomAccessX = arrayList2;
                            }
                            i11 = iD;
                            arrayList.add(randomAccessX);
                        }
                        i14++;
                        iD = i11;
                    }
                }
            }
            i12++;
            aVar3 = aVar;
            iD = iD;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i17 = 0; i17 < list.size(); i17++) {
            iArr2[i17] = ((i) list.get(i17)).f5100c;
        }
        i iVar3 = (i) list.get(0);
        return Pair.create(new x.a(iVar3.f5099b, iArr2), Integer.valueOf(iVar3.f5098a));
    }

    private void f0(e eVar) {
        boolean zEquals;
        AbstractC2240a.e(eVar);
        synchronized (this.f4998d) {
            zEquals = this.f5002h.equals(eVar);
            this.f5002h = eVar;
        }
        if (zEquals) {
            return;
        }
        if (eVar.f5059t0 && this.f4999e == null) {
            p191o0.q.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        f();
    }

    public static /* synthetic */ List u(final n nVar, e eVar, boolean z10, int[] iArr, int i10, L l10, int[] iArr2) {
        nVar.getClass();
        return b.f(i10, l10, eVar, iArr2, z10, new K6.n() { // from class: N0.m
            @Override // K6.n
            public final boolean apply(Object obj) {
                return this.f4996a.O((C2212t) obj);
            }
        }, iArr[i10]);
    }

    public static /* synthetic */ int w(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    public e.a G() {
        return c().a();
    }

    @Override // N0.D
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public e c() {
        e eVar;
        synchronized (this.f4998d) {
            eVar = this.f5002h;
        }
        return eVar;
    }

    protected x.a[] X(z.a aVar, int[][][] iArr, int[] iArr2, e eVar) {
        int iD = aVar.d();
        x.a[] aVarArr = new x.a[iD];
        Pair pairD0 = d0(aVar, iArr, iArr2, eVar);
        String str = null;
        Pair pairZ = (eVar.f31189x || pairD0 == null) ? Z(aVar, iArr, eVar) : null;
        if (pairZ != null) {
            aVarArr[((Integer) pairZ.second).intValue()] = (x.a) pairZ.first;
        } else if (pairD0 != null) {
            aVarArr[((Integer) pairD0.second).intValue()] = (x.a) pairD0.first;
        }
        Pair pairY = Y(aVar, iArr, iArr2, eVar);
        if (pairY != null) {
            aVarArr[((Integer) pairY.second).intValue()] = (x.a) pairY.first;
        }
        if (pairY != null) {
            Object obj = pairY.first;
            str = ((x.a) obj).f5117a.a(((x.a) obj).f5118b[0]).f31410d;
        }
        Pair pairB0 = b0(aVar, iArr, eVar, str);
        if (pairB0 != null) {
            aVarArr[((Integer) pairB0.second).intValue()] = (x.a) pairB0.first;
        }
        for (int i10 = 0; i10 < iD; i10++) {
            int iE = aVar.e(i10);
            if (iE != 2 && iE != 1 && iE != 3 && iE != 4) {
                aVarArr[i10] = a0(iE, aVar.f(i10), iArr[i10], eVar);
            }
        }
        return aVarArr;
    }

    protected Pair Y(z.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) {
        final boolean z10 = false;
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            if (2 == aVar.e(i10) && aVar.f(i10).f4046a > 0) {
                z10 = true;
                break;
            }
        }
        return c0(1, aVar, iArr, new i.a() { // from class: N0.g
            @Override // N0.n.i.a
            public final List a(int i11, L l10, int[] iArr3) {
                return n.u(this.f4988a, eVar, z10, iArr2, i11, l10, iArr3);
            }
        }, new Comparator() { // from class: N0.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.b.c((List) obj, (List) obj2);
            }
        });
    }

    protected Pair Z(z.a aVar, int[][][] iArr, final e eVar) {
        if (eVar.f31184s.f31196a == 2) {
            return null;
        }
        return c0(4, aVar, iArr, new i.a() { // from class: N0.e
            @Override // N0.n.i.a
            public final List a(int i10, L l10, int[] iArr2) {
                return n.c.f(i10, l10, eVar, iArr2);
            }
        }, new Comparator() { // from class: N0.f
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.c.c((List) obj, (List) obj2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.u0.a
    public void a(t0 t0Var) {
        T(t0Var);
    }

    protected x.a a0(int i10, l0 l0Var, int[][] iArr, e eVar) {
        if (eVar.f31184s.f31196a == 2) {
            return null;
        }
        int i11 = 0;
        L l10 = null;
        d dVar = null;
        for (int i12 = 0; i12 < l0Var.f4046a; i12++) {
            L lB = l0Var.b(i12);
            int[] iArr2 = iArr[i12];
            for (int i13 = 0; i13 < lB.f31122a; i13++) {
                if (u0.l(iArr2[i13], eVar.f5060u0)) {
                    d dVar2 = new d(lB.a(i13), iArr2[i13]);
                    if (dVar == null || dVar2.compareTo(dVar) > 0) {
                        l10 = lB;
                        i11 = i13;
                        dVar = dVar2;
                    }
                }
            }
        }
        if (l10 == null) {
            return null;
        }
        return new x.a(l10, i11);
    }

    protected Pair b0(z.a aVar, int[][][] iArr, final e eVar, final String str) {
        if (eVar.f31184s.f31196a == 2) {
            return null;
        }
        return c0(3, aVar, iArr, new i.a() { // from class: N0.k
            @Override // N0.n.i.a
            public final List a(int i10, L l10, int[] iArr2) {
                return n.h.f(i10, l10, eVar, iArr2, str);
            }
        }, new Comparator() { // from class: N0.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.h.c((List) obj, (List) obj2);
            }
        });
    }

    protected Pair d0(z.a aVar, int[][][] iArr, final int[] iArr2, final e eVar) {
        if (eVar.f31184s.f31196a == 2) {
            return null;
        }
        return c0(2, aVar, iArr, new i.a() { // from class: N0.i
            @Override // N0.n.i.a
            public final List a(int i10, L l10, int[] iArr3) {
                return n.j.i(i10, l10, eVar, iArr3, iArr2[i10]);
            }
        }, new Comparator() { // from class: N0.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return n.j.h((List) obj, (List) obj2);
            }
        });
    }

    public void e0(e.a aVar) {
        f0(aVar.D());
    }

    @Override // N0.D
    public boolean h() {
        return true;
    }

    @Override // N0.D
    public void j() {
        g gVar;
        synchronized (this.f4998d) {
            try {
                if (N.f33109a >= 32 && (gVar = this.f5003i) != null) {
                    gVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        super.j();
    }

    @Override // N0.D
    public void l(C2197d c2197d) {
        boolean zEquals;
        synchronized (this.f4998d) {
            zEquals = this.f5004j.equals(c2197d);
            this.f5004j = c2197d;
        }
        if (zEquals) {
            return;
        }
        S();
    }

    @Override // N0.D
    public void m(p152l0.N n10) {
        if (n10 instanceof e) {
            f0((e) n10);
        }
        f0(new e.a().m0(n10).D());
    }

    @Override // N0.z
    protected final Pair r(z.a aVar, int[][][] iArr, int[] iArr2, J0.D.b bVar, K k10) {
        e eVar;
        g gVar;
        synchronized (this.f4998d) {
            try {
                eVar = this.f5002h;
                if (eVar.f5059t0 && N.f33109a >= 32 && (gVar = this.f5003i) != null) {
                    gVar.b(this, (Looper) AbstractC2240a.i(Looper.myLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int iD = aVar.d();
        x.a[] aVarArrX = X(aVar, iArr, iArr2, eVar);
        F(aVar, eVar, aVarArrX);
        E(aVar, eVar, aVarArrX);
        for (int i10 = 0; i10 < iD; i10++) {
            int iE = aVar.e(i10);
            if (eVar.i(i10) || eVar.f31165B.contains(Integer.valueOf(iE))) {
                aVarArrX[i10] = null;
            }
        }
        x[] xVarArrA = this.f5000f.a(aVarArrX, b(), bVar, k10);
        p282v0.D[] dArr = new p282v0.D[iD];
        for (int i11 = 0; i11 < iD; i11++) {
            dArr[i11] = (eVar.i(i11) || eVar.f31165B.contains(Integer.valueOf(aVar.e(i11))) || (aVar.e(i11) != -2 && xVarArrA[i11] == null)) ? null : p282v0.D.f36294c;
        }
        if (eVar.f5061v0) {
            R(aVar, iArr, dArr, xVarArrA);
        }
        if (eVar.f31184s.f31196a != 0) {
            Q(eVar, aVar, iArr, dArr, xVarArrA);
        }
        return Pair.create(dArr, xVarArrA);
    }

    public n(Context context, x.b bVar) {
        this(context, e.h(context), bVar);
    }

    public n(Context context, p152l0.N n10, x.b bVar) {
        this(n10, bVar, context);
    }

    private n(p152l0.N n10, x.b bVar, Context context) {
        this.f4998d = new Object();
        this.f4999e = context != null ? context.getApplicationContext() : null;
        this.f5000f = bVar;
        if (n10 instanceof e) {
            this.f5002h = (e) n10;
        } else {
            this.f5002h = (context == null ? e.f5028A0 : e.h(context)).a().m0(n10).D();
        }
        this.f5004j = C2197d.f31288g;
        boolean z10 = context != null && N.Q0(context);
        this.f5001g = z10;
        if (!z10 && context != null && N.f33109a >= 32) {
            this.f5003i = g.g(context);
        }
        if (this.f5002h.f5059t0 && context == null) {
            p191o0.q.h("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    @Override // N0.D
    public u0.a d() {
        return this;
    }
}
