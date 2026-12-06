package androidx.media3.ui;

import C1.C0709e;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.AbstractC1768x;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import p152l0.C2212t;
import p152l0.K;
import p152l0.L;
import p152l0.M;
import p152l0.O;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: renamed from: androidx.media3.ui.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1242d extends FrameLayout {

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    private static final float[] f15274H0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final View f15275A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    private int f15276A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final View f15277B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    private long[] f15278B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final TextView f15279C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    private boolean[] f15280C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final TextView f15281D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    private long[] f15282D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final G f15283E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    private boolean[] f15284E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final StringBuilder f15285F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    private long f15286F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Formatter f15287G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    private boolean f15288G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final K.b f15289H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final K.c f15290I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final Runnable f15291Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private final Drawable f15292R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private final Drawable f15293S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private final Drawable f15294T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private final Drawable f15295U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Drawable f15296V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final String f15297W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f15298a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final String f15299a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f15300b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final String f15301b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f15302c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final Drawable f15303c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArrayList f15304d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final Drawable f15305d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RecyclerView f15306e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final float f15307e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f15308f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final float f15309f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f15310g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final String f15311g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j f15312h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final String f15313h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f15314i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Drawable f15315i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C1.E f15316j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Drawable f15317j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PopupWindow f15318k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final String f15319k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f15320l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final String f15321l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ImageView f15322m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Drawable f15323m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ImageView f15324n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final Drawable f15325n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ImageView f15326o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final String f15327o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final View f15328p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final String f15329p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final View f15330q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private p152l0.F f15331q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final TextView f15332r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private InterfaceC0271d f15333r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final TextView f15334s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private boolean f15335s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ImageView f15336t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f15337t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ImageView f15338u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f15339u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ImageView f15340v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f15341v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ImageView f15342w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private boolean f15343w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ImageView f15344x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private boolean f15345x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ImageView f15346y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f15347y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final View f15348z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f15349z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$b */
    final class b extends l {
        private b() {
            super();
        }

        public static /* synthetic */ void F(b bVar, View view) {
            if (C1242d.this.f15331q0 == null || !C1242d.this.f15331q0.y(29)) {
                return;
            }
            ((p152l0.F) N.i(C1242d.this.f15331q0)).T(C1242d.this.f15331q0.E().a().E(1).N(1, false).D());
            C1242d.this.f15308f.C(1, C1242d.this.getResources().getString(C1.B.f1117w));
            C1242d.this.f15318k.dismiss();
        }

        private boolean G(p152l0.N n10) {
            for (int i10 = 0; i10 < this.f15370d.size(); i10++) {
                if (n10.f31164A.containsKey(((k) this.f15370d.get(i10)).f15367a.a())) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.media3.ui.C1242d.l
        public void C(i iVar) {
            iVar.f15364u.setText(C1.B.f1117w);
            iVar.f15365v.setVisibility(G(((p152l0.F) AbstractC2240a.e(C1242d.this.f15331q0)).E()) ? 4 : 0);
            iVar.f15688a.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1242d.b.F(this.f15372a, view);
                }
            });
        }

        @Override // androidx.media3.ui.C1242d.l
        public void E(String str) {
            C1242d.this.f15308f.C(1, str);
        }

        public void H(List list) {
            this.f15370d = list;
            p152l0.N nE = ((p152l0.F) AbstractC2240a.e(C1242d.this.f15331q0)).E();
            if (list.isEmpty()) {
                C1242d.this.f15308f.C(1, C1242d.this.getResources().getString(C1.B.f1118x));
                return;
            }
            if (!G(nE)) {
                C1242d.this.f15308f.C(1, C1242d.this.getResources().getString(C1.B.f1117w));
                return;
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                k kVar = (k) list.get(i10);
                if (kVar.a()) {
                    C1242d.this.f15308f.C(1, kVar.f15369c);
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$c */
    private final class c implements l0.F.d, G.a, View.OnClickListener, PopupWindow.OnDismissListener {
        private c() {
        }

        @Override // androidx.media3.ui.G.a
        public void D(G g10, long j10) {
            if (C1242d.this.f15281D != null) {
                C1242d.this.f15281D.setText(N.s0(C1242d.this.f15285F, C1242d.this.f15287G, j10));
            }
        }

        @Override // androidx.media3.ui.G.a
        public void G(G g10, long j10, boolean z10) {
            C1242d.this.f15345x0 = false;
            if (!z10 && C1242d.this.f15331q0 != null) {
                C1242d c1242d = C1242d.this;
                c1242d.l0(c1242d.f15331q0, j10);
            }
            C1242d.this.f15298a.S();
        }

        @Override // l0.F.d
        public void M(p152l0.F f10, l0.F.c cVar) {
            if (cVar.b(4, 5, 13)) {
                C1242d.this.u0();
            }
            if (cVar.b(4, 5, 7, 13)) {
                C1242d.this.w0();
            }
            if (cVar.b(8, 13)) {
                C1242d.this.x0();
            }
            if (cVar.b(9, 13)) {
                C1242d.this.B0();
            }
            if (cVar.b(8, 9, 11, 0, 16, 17, 13)) {
                C1242d.this.t0();
            }
            if (cVar.b(11, 0, 13)) {
                C1242d.this.C0();
            }
            if (cVar.b(12, 13)) {
                C1242d.this.v0();
            }
            if (cVar.b(2, 13)) {
                C1242d.this.D0();
            }
        }

        @Override // androidx.media3.ui.G.a
        public void k(G g10, long j10) {
            C1242d.this.f15345x0 = true;
            if (C1242d.this.f15281D != null) {
                C1242d.this.f15281D.setText(N.s0(C1242d.this.f15285F, C1242d.this.f15287G, j10));
            }
            C1242d.this.f15298a.R();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p152l0.F f10 = C1242d.this.f15331q0;
            if (f10 == null) {
                return;
            }
            C1242d.this.f15298a.S();
            if (C1242d.this.f15324n == view) {
                if (f10.y(9)) {
                    f10.F();
                    return;
                }
                return;
            }
            if (C1242d.this.f15322m == view) {
                if (f10.y(7)) {
                    f10.q();
                    return;
                }
                return;
            }
            if (C1242d.this.f15328p == view) {
                if (f10.c0() == 4 || !f10.y(12)) {
                    return;
                }
                f10.m0();
                return;
            }
            if (C1242d.this.f15330q == view) {
                if (f10.y(11)) {
                    f10.n0();
                    return;
                }
                return;
            }
            if (C1242d.this.f15326o == view) {
                N.C0(f10, C1242d.this.f15341v0);
                return;
            }
            if (C1242d.this.f15336t == view) {
                if (f10.y(15)) {
                    f10.f0(p191o0.C.a(f10.h0(), C1242d.this.f15276A0));
                    return;
                }
                return;
            }
            if (C1242d.this.f15338u == view) {
                if (f10.y(14)) {
                    f10.M(!f10.j0());
                    return;
                }
                return;
            }
            if (C1242d.this.f15348z == view) {
                C1242d.this.f15298a.R();
                C1242d c1242d = C1242d.this;
                c1242d.V(c1242d.f15308f, C1242d.this.f15348z);
                return;
            }
            if (C1242d.this.f15275A == view) {
                C1242d.this.f15298a.R();
                C1242d c1242d2 = C1242d.this;
                c1242d2.V(c1242d2.f15310g, C1242d.this.f15275A);
            } else if (C1242d.this.f15277B == view) {
                C1242d.this.f15298a.R();
                C1242d c1242d3 = C1242d.this;
                c1242d3.V(c1242d3.f15314i, C1242d.this.f15277B);
            } else if (C1242d.this.f15342w == view) {
                C1242d.this.f15298a.R();
                C1242d c1242d4 = C1242d.this;
                c1242d4.V(c1242d4.f15312h, C1242d.this.f15342w);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C1242d.this.f15288G0) {
                C1242d.this.f15298a.S();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$d, reason: collision with other inner class name */
    public interface InterfaceC0271d {
        void D(boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$e */
    final class e extends RecyclerView.h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String[] f15352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float[] f15353e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f15354f;

        public e(String[] strArr, float[] fArr) {
            this.f15352d = strArr;
            this.f15353e = fArr;
        }

        public static /* synthetic */ void z(e eVar, int i10, View view) {
            if (i10 != eVar.f15354f) {
                C1242d.this.setPlaybackSpeed(eVar.f15353e[i10]);
            }
            C1242d.this.f15318k.dismiss();
        }

        public String A() {
            return this.f15352d[this.f15354f];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public void o(i iVar, final int i10) {
            String[] strArr = this.f15352d;
            if (i10 < strArr.length) {
                iVar.f15364u.setText(strArr[i10]);
            }
            if (i10 == this.f15354f) {
                iVar.f15688a.setSelected(true);
                iVar.f15365v.setVisibility(0);
            } else {
                iVar.f15688a.setSelected(false);
                iVar.f15365v.setVisibility(4);
            }
            iVar.f15688a.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1242d.e.z(this.f15373a, i10, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public i q(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(C1242d.this.getContext()).inflate(C1.z.f1290f, viewGroup, false));
        }

        public void D(float f10) {
            int i10 = 0;
            float f11 = Float.MAX_VALUE;
            int i11 = 0;
            while (true) {
                float[] fArr = this.f15353e;
                if (i10 >= fArr.length) {
                    this.f15354f = i11;
                    return;
                }
                float fAbs = Math.abs(f10 - fArr[i10]);
                if (fAbs < f11) {
                    i11 = i10;
                    f11 = fAbs;
                }
                i10++;
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int e() {
            return this.f15352d.length;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$f */
    public interface f {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$g */
    final class g extends RecyclerView.F {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final TextView f15356u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final TextView f15357v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final ImageView f15358w;

        public g(View view) {
            super(view);
            if (N.f33109a < 26) {
                view.setFocusable(true);
            }
            this.f15356u = (TextView) view.findViewById(C1.x.f1278v);
            this.f15357v = (TextView) view.findViewById(C1.x.f1251O);
            this.f15358w = (ImageView) view.findViewById(C1.x.f1276t);
            view.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C1242d.g gVar = this.f15375a;
                    C1242d.this.i0(gVar.k());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$h */
    class h extends RecyclerView.h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String[] f15360d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String[] f15361e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Drawable[] f15362f;

        public h(String[] strArr, Drawable[] drawableArr) {
            this.f15360d = strArr;
            this.f15361e = new String[strArr.length];
            this.f15362f = drawableArr;
        }

        private boolean D(int i10) {
            if (C1242d.this.f15331q0 == null) {
                return false;
            }
            if (i10 == 0) {
                return C1242d.this.f15331q0.y(13);
            }
            if (i10 != 1) {
                return true;
            }
            return C1242d.this.f15331q0.y(30) && C1242d.this.f15331q0.y(29);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public void o(g gVar, int i10) {
            if (D(i10)) {
                gVar.f15688a.setLayoutParams(new RecyclerView.q(-1, -2));
            } else {
                gVar.f15688a.setLayoutParams(new RecyclerView.q(0, 0));
            }
            gVar.f15356u.setText(this.f15360d[i10]);
            if (this.f15361e[i10] == null) {
                gVar.f15357v.setVisibility(8);
            } else {
                gVar.f15357v.setText(this.f15361e[i10]);
            }
            if (this.f15362f[i10] == null) {
                gVar.f15358w.setVisibility(8);
            } else {
                gVar.f15358w.setImageDrawable(this.f15362f[i10]);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public g q(ViewGroup viewGroup, int i10) {
            return C1242d.this.new g(LayoutInflater.from(C1242d.this.getContext()).inflate(C1.z.f1289e, viewGroup, false));
        }

        public void C(int i10, String str) {
            this.f15361e[i10] = str;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int e() {
            return this.f15360d.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public long f(int i10) {
            return i10;
        }

        public boolean z() {
            return D(1) || D(0);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$i */
    private static class i extends RecyclerView.F {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final TextView f15364u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final View f15365v;

        public i(View view) {
            super(view);
            if (N.f33109a < 26) {
                view.setFocusable(true);
            }
            this.f15364u = (TextView) view.findViewById(C1.x.f1254R);
            this.f15365v = view.findViewById(C1.x.f1264h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$j */
    final class j extends l {
        private j() {
            super();
        }

        public static /* synthetic */ void F(j jVar, View view) {
            if (C1242d.this.f15331q0 == null || !C1242d.this.f15331q0.y(29)) {
                return;
            }
            C1242d.this.f15331q0.T(C1242d.this.f15331q0.E().a().E(3).J(-3).D());
            C1242d.this.f15318k.dismiss();
        }

        @Override // androidx.media3.ui.C1242d.l, androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public void o(i iVar, int i10) {
            super.o(iVar, i10);
            if (i10 > 0) {
                iVar.f15365v.setVisibility(((k) this.f15370d.get(i10 + (-1))).a() ? 0 : 4);
            }
        }

        @Override // androidx.media3.ui.C1242d.l
        public void C(i iVar) {
            boolean z10;
            iVar.f15364u.setText(C1.B.f1118x);
            int i10 = 0;
            while (true) {
                if (i10 >= this.f15370d.size()) {
                    z10 = true;
                    break;
                } else {
                    if (((k) this.f15370d.get(i10)).a()) {
                        z10 = false;
                        break;
                    }
                    i10++;
                }
            }
            iVar.f15365v.setVisibility(z10 ? 0 : 4);
            iVar.f15688a.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1242d.j.F(this.f15376a, view);
                }
            });
        }

        @Override // androidx.media3.ui.C1242d.l
        public void E(String str) {
        }

        public void G(List list) {
            boolean z10 = false;
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (((k) list.get(i10)).a()) {
                    z10 = true;
                    break;
                }
            }
            if (C1242d.this.f15342w != null) {
                ImageView imageView = C1242d.this.f15342w;
                C1242d c1242d = C1242d.this;
                imageView.setImageDrawable(z10 ? c1242d.f15315i0 : c1242d.f15317j0);
                C1242d.this.f15342w.setContentDescription(z10 ? C1242d.this.f15319k0 : C1242d.this.f15321l0);
            }
            this.f15370d = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$k */
    static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O.a f15367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f15368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f15369c;

        public k(O o10, int i10, int i11, String str) {
            this.f15367a = (O.a) o10.a().get(i10);
            this.f15368b = i11;
            this.f15369c = str;
        }

        public boolean a() {
            return this.f15367a.h(this.f15368b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: androidx.media3.ui.d$l */
    abstract class l extends RecyclerView.h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected List f15370d = new ArrayList();

        protected l() {
        }

        public static /* synthetic */ void z(l lVar, p152l0.F f10, L l10, k kVar, View view) {
            lVar.getClass();
            if (f10.y(29)) {
                f10.T(f10.E().a().L(new M(l10, AbstractC1768x.x(Integer.valueOf(kVar.f15368b)))).N(kVar.f15367a.d(), false).D());
                lVar.E(kVar.f15369c);
                C1242d.this.f15318k.dismiss();
            }
        }

        protected void A() {
            this.f15370d = Collections.EMPTY_LIST;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: B */
        public void o(i iVar, int i10) {
            final p152l0.F f10 = C1242d.this.f15331q0;
            if (f10 == null) {
                return;
            }
            if (i10 == 0) {
                C(iVar);
                return;
            }
            final k kVar = (k) this.f15370d.get(i10 - 1);
            final L lA = kVar.f15367a.a();
            boolean z10 = f10.E().f31164A.get(lA) != null && kVar.a();
            iVar.f15364u.setText(kVar.f15369c);
            iVar.f15365v.setVisibility(z10 ? 0 : 4);
            iVar.f15688a.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C1242d.l.z(this.f15377a, f10, lA, kVar, view);
                }
            });
        }

        protected abstract void C(i iVar);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public i q(ViewGroup viewGroup, int i10) {
            return new i(LayoutInflater.from(C1242d.this.getContext()).inflate(C1.z.f1290f, viewGroup, false));
        }

        protected abstract void E(String str);

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int e() {
            if (this.f15370d.isEmpty()) {
                return 0;
            }
            return this.f15370d.size() + 1;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.d$m */
    public interface m {
        void k(int i10);
    }

    static {
        p152l0.y.a("media3.ui");
        f15274H0 = new float[]{0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    }

    public C1242d(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) throws Throwable {
        int i11;
        final C1242d c1242d;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z16;
        int i26;
        int i27;
        boolean z17;
        Context context2;
        ImageView imageView;
        int i28;
        TextView textView;
        final C1242d c1242d2;
        boolean z18;
        super(context, attributeSet, i10);
        int i29 = C1.z.f1286b;
        int i30 = C1.v.f1223i;
        int i31 = C1.v.f1222h;
        int i32 = C1.v.f1221g;
        int i33 = C1.v.f1230p;
        int i34 = C1.v.f1224j;
        int i35 = C1.v.f1231q;
        int i36 = C1.v.f1220f;
        int i37 = C1.v.f1219e;
        int i38 = C1.v.f1226l;
        int i39 = C1.v.f1227m;
        int i40 = C1.v.f1225k;
        int i41 = C1.v.f1229o;
        int i42 = C1.v.f1228n;
        int i43 = C1.v.f1234t;
        int i44 = C1.v.f1233s;
        int i45 = C1.v.f1235u;
        this.f15341v0 = true;
        this.f15347y0 = 5000;
        this.f15276A0 = 0;
        this.f15349z0 = 200;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C1.D.f1190y, i10, 0);
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1122A, i29);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1128G, i30);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1127F, i31);
                int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1126E, i32);
                int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1123B, i33);
                int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1129H, i34);
                int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1134M, i35);
                int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1125D, i36);
                int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1124C, i37);
                int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1131J, i38);
                int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1132K, i39);
                int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1130I, i40);
                int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1144W, i41);
                int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1143V, i42);
                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1146Y, i43);
                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1145X, i44);
                int resourceId17 = typedArrayObtainStyledAttributes.getResourceId(C1.D.f1149a0, i45);
                c1242d = this;
                try {
                    c1242d.f15347y0 = typedArrayObtainStyledAttributes.getInt(C1.D.f1141T, c1242d.f15347y0);
                    c1242d.f15276A0 = X(typedArrayObtainStyledAttributes, c1242d.f15276A0);
                    boolean z19 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1138Q, true);
                    boolean z20 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1135N, true);
                    boolean z21 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1137P, true);
                    boolean z22 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1136O, true);
                    boolean z23 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1139R, false);
                    boolean z24 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1140S, false);
                    boolean z25 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1142U, false);
                    c1242d.setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(C1.D.f1147Z, c1242d.f15349z0));
                    boolean z26 = typedArrayObtainStyledAttributes.getBoolean(C1.D.f1191z, true);
                    typedArrayObtainStyledAttributes.recycle();
                    z15 = z26;
                    i16 = resourceId11;
                    i17 = resourceId12;
                    i18 = resourceId13;
                    i20 = resourceId14;
                    i14 = resourceId15;
                    i21 = resourceId16;
                    i19 = resourceId4;
                    i12 = resourceId17;
                    z10 = z19;
                    z12 = z23;
                    z13 = z24;
                    z14 = z25;
                    i11 = resourceId2;
                    i13 = resourceId;
                    i22 = resourceId5;
                    i23 = resourceId6;
                    i15 = resourceId7;
                    i24 = resourceId9;
                    i25 = resourceId10;
                    z11 = z20;
                    z16 = z22;
                    i26 = resourceId3;
                    i27 = resourceId8;
                    z17 = z21;
                } catch (Throwable th) {
                    th = th;
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            i11 = i30;
            c1242d = this;
            i12 = i45;
            i13 = i29;
            i14 = i43;
            i15 = i35;
            i16 = i39;
            i17 = i40;
            i18 = i41;
            i19 = i32;
            i20 = i42;
            i21 = i44;
            z10 = true;
            z11 = true;
            z12 = false;
            z13 = false;
            z14 = false;
            z15 = true;
            i22 = i33;
            i23 = i34;
            i24 = i37;
            i25 = i38;
            z16 = true;
            i26 = i31;
            i27 = i36;
            z17 = true;
        }
        LayoutInflater.from(context).inflate(i13, c1242d);
        c1242d.setDescendantFocusability(262144);
        c cVar = new c();
        c1242d.f15302c = cVar;
        c1242d.f15304d = new CopyOnWriteArrayList();
        c1242d.f15289H = new K.b();
        c1242d.f15290I = new K.c();
        StringBuilder sb2 = new StringBuilder();
        c1242d.f15285F = sb2;
        int i46 = i27;
        int i47 = i24;
        c1242d.f15287G = new Formatter(sb2, Locale.getDefault());
        c1242d.f15278B0 = new long[0];
        c1242d.f15280C0 = new boolean[0];
        c1242d.f15282D0 = new long[0];
        c1242d.f15284E0 = new boolean[0];
        c1242d.f15291Q = new Runnable() { // from class: C1.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f1202a.w0();
            }
        };
        c1242d.f15279C = (TextView) c1242d.findViewById(C1.x.f1269m);
        c1242d.f15281D = (TextView) c1242d.findViewById(C1.x.f1241E);
        ImageView imageView2 = (ImageView) c1242d.findViewById(C1.x.f1252P);
        c1242d.f15342w = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(cVar);
        }
        ImageView imageView3 = (ImageView) c1242d.findViewById(C1.x.f1275s);
        c1242d.f15344x = imageView3;
        b0(imageView3, new View.OnClickListener() { // from class: C1.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f1203a.g0(view);
            }
        });
        ImageView imageView4 = (ImageView) c1242d.findViewById(C1.x.f1280x);
        c1242d.f15346y = imageView4;
        b0(imageView4, new View.OnClickListener() { // from class: C1.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f1203a.g0(view);
            }
        });
        View viewFindViewById = c1242d.findViewById(C1.x.f1248L);
        c1242d.f15348z = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(cVar);
        }
        View viewFindViewById2 = c1242d.findViewById(C1.x.f1240D);
        c1242d.f15275A = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(cVar);
        }
        View viewFindViewById3 = c1242d.findViewById(C1.x.f1259c);
        c1242d.f15277B = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(cVar);
        }
        G g10 = (G) c1242d.findViewById(C1.x.f1243G);
        View viewFindViewById4 = c1242d.findViewById(C1.x.f1244H);
        if (g10 != null) {
            c1242d.f15283E = g10;
            context2 = context;
            imageView = imageView2;
            i28 = i25;
            textView = null;
            c1242d2 = c1242d;
        } else if (viewFindViewById4 != null) {
            imageView = imageView2;
            i28 = i25;
            c1242d2 = this;
            context2 = context;
            textView = null;
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context2, null, 0, attributeSet2, C1.C.f1121a);
            defaultTimeBar.setId(C1.x.f1243G);
            defaultTimeBar.setLayoutParams(viewFindViewById4.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById4.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById4);
            viewGroup.removeView(viewFindViewById4);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            c1242d2.f15283E = defaultTimeBar;
        } else {
            context2 = context;
            imageView = imageView2;
            i28 = i25;
            textView = null;
            c1242d2 = c1242d;
            c1242d2.f15283E = null;
        }
        G g11 = c1242d2.f15283E;
        if (g11 != null) {
            g11.a(cVar);
        }
        Resources resources = context2.getResources();
        c1242d2.f15300b = resources;
        ImageView imageView5 = (ImageView) c1242d2.findViewById(C1.x.f1239C);
        c1242d2.f15326o = imageView5;
        if (imageView5 != null) {
            imageView5.setOnClickListener(cVar);
        }
        ImageView imageView6 = (ImageView) c1242d2.findViewById(C1.x.f1242F);
        c1242d2.f15322m = imageView6;
        if (imageView6 != null) {
            imageView6.setImageDrawable(N.b0(context2, resources, i23));
            imageView6.setOnClickListener(cVar);
        }
        ImageView imageView7 = (ImageView) c1242d2.findViewById(C1.x.f1281y);
        c1242d2.f15324n = imageView7;
        if (imageView7 != null) {
            imageView7.setImageDrawable(N.b0(context2, resources, i19));
            imageView7.setOnClickListener(cVar);
        }
        Typeface typefaceH = B.h.h(context2, C1.w.f1236a);
        ImageView imageView8 = (ImageView) c1242d2.findViewById(C1.x.f1246J);
        TextView textView2 = (TextView) c1242d2.findViewById(C1.x.f1247K);
        if (imageView8 != null) {
            imageView8.setImageDrawable(N.b0(context2, resources, i15));
            c1242d2.f15330q = imageView8;
            c1242d2.f15334s = textView;
        } else if (textView2 != null) {
            textView2.setTypeface(typefaceH);
            c1242d2.f15334s = textView2;
            c1242d2.f15330q = textView2;
        } else {
            c1242d2.f15334s = textView;
            c1242d2.f15330q = textView;
        }
        View view = c1242d2.f15330q;
        if (view != null) {
            view.setOnClickListener(cVar);
        }
        ImageView imageView9 = (ImageView) c1242d2.findViewById(C1.x.f1273q);
        TextView textView3 = (TextView) c1242d2.findViewById(C1.x.f1274r);
        if (imageView9 != null) {
            imageView9.setImageDrawable(N.b0(context2, resources, i22));
            c1242d2.f15328p = imageView9;
            c1242d2.f15332r = textView;
        } else if (textView3 != null) {
            textView3.setTypeface(typefaceH);
            c1242d2.f15332r = textView3;
            c1242d2.f15328p = textView3;
        } else {
            c1242d2.f15332r = textView;
            c1242d2.f15328p = textView;
        }
        View view2 = c1242d2.f15328p;
        if (view2 != null) {
            view2.setOnClickListener(cVar);
        }
        ImageView imageView10 = (ImageView) c1242d2.findViewById(C1.x.f1245I);
        c1242d2.f15336t = imageView10;
        if (imageView10 != null) {
            imageView10.setOnClickListener(cVar);
        }
        ImageView imageView11 = (ImageView) c1242d2.findViewById(C1.x.f1249M);
        c1242d2.f15338u = imageView11;
        if (imageView11 != null) {
            imageView11.setOnClickListener(cVar);
        }
        c1242d2.f15307e0 = resources.getInteger(C1.y.f1284b) / 100.0f;
        c1242d2.f15309f0 = resources.getInteger(C1.y.f1283a) / 100.0f;
        ImageView imageView12 = (ImageView) c1242d2.findViewById(C1.x.f1256T);
        c1242d2.f15340v = imageView12;
        if (imageView12 != null) {
            imageView12.setImageDrawable(N.b0(context2, resources, i12));
            c1242d2.p0(false, imageView12);
        }
        w wVar = new w(c1242d2);
        c1242d2.f15298a = wVar;
        wVar.T(z15);
        h hVar = c1242d2.new h(new String[]{resources.getString(C1.B.f1102h), resources.getString(C1.B.f1119y)}, new Drawable[]{N.b0(context2, resources, C1.v.f1232r), N.b0(context2, resources, C1.v.f1218d)});
        c1242d2.f15308f = hVar;
        c1242d2.f15320l = resources.getDimensionPixelSize(C1.u.f1211a);
        RecyclerView recyclerView = (RecyclerView) LayoutInflater.from(context2).inflate(C1.z.f1288d, (ViewGroup) null);
        c1242d2.f15306e = recyclerView;
        recyclerView.setAdapter(hVar);
        recyclerView.setLayoutManager(new LinearLayoutManager(c1242d2.getContext()));
        PopupWindow popupWindow = new PopupWindow((View) recyclerView, -2, -2, true);
        c1242d2.f15318k = popupWindow;
        if (N.f33109a < 23) {
            z18 = false;
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        } else {
            z18 = false;
        }
        popupWindow.setOnDismissListener(cVar);
        c1242d2.f15288G0 = true;
        c1242d2.f15316j = new C0709e(c1242d2.getResources());
        c1242d2.f15315i0 = N.b0(context2, resources, i14);
        c1242d2.f15317j0 = N.b0(context2, resources, i21);
        c1242d2.f15319k0 = resources.getString(C1.B.f1096b);
        c1242d2.f15321l0 = resources.getString(C1.B.f1095a);
        c1242d2.f15312h = new j();
        c1242d2.f15314i = new b();
        c1242d2.f15310g = c1242d2.new e(resources.getStringArray(C1.s.f1209a), f15274H0);
        c1242d2.f15292R = N.b0(context2, resources, i11);
        c1242d2.f15293S = N.b0(context2, resources, i26);
        c1242d2.f15323m0 = N.b0(context2, resources, i46);
        c1242d2.f15325n0 = N.b0(context2, resources, i47);
        c1242d2.f15294T = N.b0(context2, resources, i28);
        c1242d2.f15295U = N.b0(context2, resources, i16);
        c1242d2.f15296V = N.b0(context2, resources, i17);
        c1242d2.f15303c0 = N.b0(context2, resources, i18);
        c1242d2.f15305d0 = N.b0(context2, resources, i20);
        c1242d2.f15327o0 = resources.getString(C1.B.f1098d);
        c1242d2.f15329p0 = resources.getString(C1.B.f1097c);
        c1242d2.f15297W = resources.getString(C1.B.f1104j);
        c1242d2.f15299a0 = resources.getString(C1.B.f1105k);
        c1242d2.f15301b0 = resources.getString(C1.B.f1103i);
        c1242d2.f15311g0 = resources.getString(C1.B.f1108n);
        c1242d2.f15313h0 = resources.getString(C1.B.f1107m);
        wVar.U((ViewGroup) c1242d2.findViewById(C1.x.f1261e), true);
        wVar.U(c1242d2.f15328p, z11);
        wVar.U(c1242d2.f15330q, z10);
        wVar.U(imageView6, z17);
        wVar.U(imageView7, z16);
        wVar.U(imageView11, z12);
        wVar.U(imageView, z13);
        wVar.U(imageView12, z14);
        wVar.U(imageView10, c1242d2.f15276A0 != 0 ? true : z18);
        c1242d2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: C1.h
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i48, int i49, int i50, int i51, int i52, int i53, int i54, int i55) {
                this.f1204a.h0(view3, i48, i49, i50, i51, i52, i53, i54, i55);
            }
        });
    }

    private void A0() {
        this.f15306e.measure(0, 0);
        this.f15318k.setWidth(Math.min(this.f15306e.getMeasuredWidth(), getWidth() - (this.f15320l * 2)));
        this.f15318k.setHeight(Math.min(getHeight() - (this.f15320l * 2), this.f15306e.getMeasuredHeight()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B0() {
        ImageView imageView;
        if (e0() && this.f15337t0 && (imageView = this.f15338u) != null) {
            p152l0.F f10 = this.f15331q0;
            if (!this.f15298a.A(imageView)) {
                p0(false, this.f15338u);
                return;
            }
            if (f10 == null || !f10.y(14)) {
                p0(false, this.f15338u);
                this.f15338u.setImageDrawable(this.f15305d0);
                this.f15338u.setContentDescription(this.f15313h0);
            } else {
                p0(true, this.f15338u);
                this.f15338u.setImageDrawable(f10.j0() ? this.f15303c0 : this.f15305d0);
                this.f15338u.setContentDescription(f10.j0() ? this.f15311g0 : this.f15313h0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:62:0x0116  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public void C0() {
        int i10;
        long jU0;
        K.c cVar;
        long j10;
        p152l0.F f10 = this.f15331q0;
        if (f10 == null) {
            return;
        }
        boolean z10 = true;
        this.f15343w0 = this.f15339u0 && T(f10, this.f15290I);
        long j11 = 0;
        this.f15286F0 = 0L;
        K kC = f10.y(17) ? f10.C() : K.f31072a;
        long j12 = -9223372036854775807L;
        if (!kC.q()) {
            int iE0 = f10.e0();
            boolean z11 = this.f15343w0;
            int i11 = z11 ? 0 : iE0;
            int iP = z11 ? kC.p() - 1 : iE0;
            i10 = 0;
            long j13 = 0;
            while (i11 <= iP) {
                if (i11 == iE0) {
                    this.f15286F0 = N.A1(j13);
                }
                kC.n(i11, this.f15290I);
                K.c cVar2 = this.f15290I;
                boolean z12 = z10;
                long j14 = j11;
                if (cVar2.f31116m == j12) {
                    AbstractC2240a.g(this.f15343w0 ^ z12);
                    break;
                }
                int i12 = cVar2.f31117n;
                while (true) {
                    cVar = this.f15290I;
                    if (i12 <= cVar.f31118o) {
                        kC.f(i12, this.f15289H);
                        int iP2 = this.f15289H.p();
                        int iC = this.f15289H.c();
                        while (iP2 < iC) {
                            long jF = this.f15289H.f(iP2);
                            if (jF == Long.MIN_VALUE) {
                                j10 = j12;
                                long j15 = this.f15289H.f31084d;
                                if (j15 != j10) {
                                    jF = j15;
                                }
                                iP2++;
                                j12 = j10;
                            } else {
                                j10 = j12;
                            }
                            long jO = jF + this.f15289H.o();
                            if (jO >= j14) {
                                long[] jArr = this.f15278B0;
                                if (i10 == jArr.length) {
                                    ?? length = jArr.length == 0 ? z12 : jArr.length * 2;
                                    this.f15278B0 = Arrays.copyOf(jArr, (int) length);
                                    this.f15280C0 = Arrays.copyOf(this.f15280C0, (int) length);
                                }
                                this.f15278B0[i10] = N.A1(j13 + jO);
                                this.f15280C0[i10] = this.f15289H.q(iP2);
                                i10++;
                            }
                            iP2++;
                            j12 = j10;
                        }
                        i12++;
                    }
                }
                j13 += cVar.f31116m;
                i11++;
                z10 = z12;
                j11 = j14;
            }
            jU0 = j13;
        } else if (f10.y(16)) {
            long jP = f10.P();
            if (jP != -9223372036854775807L) {
                jU0 = N.U0(jP);
                i10 = 0;
            } else {
                i10 = 0;
                jU0 = 0;
            }
        } else {
            i10 = 0;
            jU0 = 0;
        }
        long jA1 = N.A1(jU0);
        TextView textView = this.f15279C;
        if (textView != null) {
            textView.setText(N.s0(this.f15285F, this.f15287G, jA1));
        }
        G g10 = this.f15283E;
        if (g10 != null) {
            g10.setDuration(jA1);
            int length2 = this.f15282D0.length;
            int i13 = i10 + length2;
            long[] jArr2 = this.f15278B0;
            if (i13 > jArr2.length) {
                this.f15278B0 = Arrays.copyOf(jArr2, i13);
                this.f15280C0 = Arrays.copyOf(this.f15280C0, i13);
            }
            System.arraycopy(this.f15282D0, 0, this.f15278B0, i10, length2);
            System.arraycopy(this.f15284E0, 0, this.f15280C0, i10, length2);
            this.f15283E.b(this.f15278B0, this.f15280C0, i13);
        }
        w0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0() {
        a0();
        p0(this.f15312h.e() > 0, this.f15342w);
        z0();
    }

    private static boolean T(p152l0.F f10, K.c cVar) {
        K kC;
        int iP;
        if (!f10.y(17) || (iP = (kC = f10.C()).p()) <= 1 || iP > 100) {
            return false;
        }
        for (int i10 = 0; i10 < iP; i10++) {
            if (kC.n(i10, cVar).f31116m == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V(RecyclerView.h hVar, View view) {
        this.f15306e.setAdapter(hVar);
        A0();
        this.f15288G0 = false;
        this.f15318k.dismiss();
        this.f15288G0 = true;
        this.f15318k.showAsDropDown(view, (getWidth() - this.f15318k.getWidth()) - this.f15320l, (-this.f15318k.getHeight()) - this.f15320l);
    }

    private AbstractC1768x W(O o10, int i10) {
        AbstractC1768x.a aVar = new AbstractC1768x.a();
        AbstractC1768x abstractC1768xA = o10.a();
        for (int i11 = 0; i11 < abstractC1768xA.size(); i11++) {
            O.a aVar2 = (O.a) abstractC1768xA.get(i11);
            if (aVar2.d() == i10) {
                for (int i12 = 0; i12 < aVar2.f31237a; i12++) {
                    if (aVar2.i(i12)) {
                        C2212t c2212tB = aVar2.b(i12);
                        if ((c2212tB.f31411e & 2) == 0) {
                            aVar.a(new k(o10, i11, i12, this.f15316j.a(c2212tB)));
                        }
                    }
                }
            }
        }
        return aVar.k();
    }

    private static int X(TypedArray typedArray, int i10) {
        return typedArray.getInt(C1.D.f1133L, i10);
    }

    private void a0() {
        this.f15312h.A();
        this.f15314i.A();
        p152l0.F f10 = this.f15331q0;
        if (f10 != null && f10.y(30) && this.f15331q0.y(29)) {
            O oU = this.f15331q0.u();
            this.f15314i.H(W(oU, 1));
            if (this.f15298a.A(this.f15342w)) {
                this.f15312h.G(W(oU, 3));
            } else {
                this.f15312h.G(AbstractC1768x.w());
            }
        }
    }

    private static void b0(View view, View.OnClickListener onClickListener) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
        view.setOnClickListener(onClickListener);
    }

    private static boolean d0(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(View view) {
        if (this.f15333r0 == null) {
            return;
        }
        boolean z10 = !this.f15335s0;
        this.f15335s0 = z10;
        r0(this.f15344x, z10);
        r0(this.f15346y, this.f15335s0);
        InterfaceC0271d interfaceC0271d = this.f15333r0;
        if (interfaceC0271d != null) {
            interfaceC0271d.D(this.f15335s0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i13 - i11;
        int i19 = i17 - i15;
        if (!(i12 - i10 == i16 - i14 && i18 == i19) && this.f15318k.isShowing()) {
            A0();
            this.f15318k.update(view, (getWidth() - this.f15318k.getWidth()) - this.f15320l, (-this.f15318k.getHeight()) - this.f15320l, -1, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(int i10) {
        if (i10 == 0) {
            V(this.f15310g, (View) AbstractC2240a.e(this.f15348z));
        } else if (i10 == 1) {
            V(this.f15314i, (View) AbstractC2240a.e(this.f15348z));
        } else {
            this.f15318k.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(p152l0.F f10, long j10) {
        if (this.f15343w0) {
            if (f10.y(17) && f10.y(10)) {
                K kC = f10.C();
                int iP = kC.p();
                int i10 = 0;
                while (true) {
                    long jD = kC.n(i10, this.f15290I).d();
                    if (j10 < jD) {
                        break;
                    }
                    if (i10 == iP - 1) {
                        j10 = jD;
                        break;
                    } else {
                        j10 -= jD;
                        i10++;
                    }
                }
                f10.I(i10, j10);
            }
        } else if (f10.y(5)) {
            f10.W(j10);
        }
        w0();
    }

    private boolean m0() {
        p152l0.F f10 = this.f15331q0;
        if (f10 == null || !f10.y(1)) {
            return false;
        }
        return (this.f15331q0.y(17) && this.f15331q0.C().q()) ? false : true;
    }

    private void p0(boolean z10, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z10);
        view.setAlpha(z10 ? this.f15307e0 : this.f15309f0);
    }

    private void q0() {
        p152l0.F f10 = this.f15331q0;
        int iY = (int) ((f10 != null ? f10.Y() : 15000L) / 1000);
        TextView textView = this.f15332r;
        if (textView != null) {
            textView.setText(String.valueOf(iY));
        }
        View view = this.f15328p;
        if (view != null) {
            view.setContentDescription(this.f15300b.getQuantityString(C1.A.f1088a, iY, Integer.valueOf(iY)));
        }
    }

    private void r0(ImageView imageView, boolean z10) {
        if (imageView == null) {
            return;
        }
        if (z10) {
            imageView.setImageDrawable(this.f15323m0);
            imageView.setContentDescription(this.f15327o0);
        } else {
            imageView.setImageDrawable(this.f15325n0);
            imageView.setContentDescription(this.f15329p0);
        }
    }

    private static void s0(View view, boolean z10) {
        if (view == null) {
            return;
        }
        if (z10) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaybackSpeed(float f10) {
        p152l0.F f11 = this.f15331q0;
        if (f11 == null || !f11.y(13)) {
            return;
        }
        p152l0.F f12 = this.f15331q0;
        f12.d(f12.e().b(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0() {
        boolean zY;
        boolean zY2;
        boolean zY3;
        boolean zY4;
        boolean zY5;
        if (e0() && this.f15337t0) {
            p152l0.F f10 = this.f15331q0;
            if (f10 != null) {
                zY = (this.f15339u0 && T(f10, this.f15290I)) ? f10.y(10) : f10.y(5);
                zY3 = f10.y(7);
                zY4 = f10.y(11);
                zY5 = f10.y(12);
                zY2 = f10.y(9);
            } else {
                zY = false;
                zY2 = false;
                zY3 = false;
                zY4 = false;
                zY5 = false;
            }
            if (zY4) {
                y0();
            }
            if (zY5) {
                q0();
            }
            p0(zY3, this.f15322m);
            p0(zY4, this.f15330q);
            p0(zY5, this.f15328p);
            p0(zY2, this.f15324n);
            G g10 = this.f15283E;
            if (g10 != null) {
                g10.setEnabled(zY);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        if (e0() && this.f15337t0 && this.f15326o != null) {
            boolean zO1 = N.o1(this.f15331q0, this.f15341v0);
            Drawable drawable = zO1 ? this.f15292R : this.f15293S;
            int i10 = zO1 ? C1.B.f1101g : C1.B.f1100f;
            this.f15326o.setImageDrawable(drawable);
            this.f15326o.setContentDescription(this.f15300b.getString(i10));
            p0(m0(), this.f15326o);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        p152l0.F f10 = this.f15331q0;
        if (f10 == null) {
            return;
        }
        this.f15310g.D(f10.e().f31040a);
        this.f15308f.C(0, this.f15310g.A());
        z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0() {
        long jZ;
        long jK0;
        if (e0() && this.f15337t0) {
            p152l0.F f10 = this.f15331q0;
            if (f10 == null || !f10.y(16)) {
                jZ = 0;
                jK0 = 0;
            } else {
                jZ = this.f15286F0 + f10.Z();
                jK0 = this.f15286F0 + f10.k0();
            }
            TextView textView = this.f15281D;
            if (textView != null && !this.f15345x0) {
                textView.setText(N.s0(this.f15285F, this.f15287G, jZ));
            }
            G g10 = this.f15283E;
            if (g10 != null) {
                g10.setPosition(jZ);
                this.f15283E.setBufferedPosition(jK0);
            }
            removeCallbacks(this.f15291Q);
            int iC0 = f10 == null ? 1 : f10.c0();
            if (f10 == null || !f10.d0()) {
                if (iC0 == 4 || iC0 == 1) {
                    return;
                }
                postDelayed(this.f15291Q, 1000L);
                return;
            }
            G g11 = this.f15283E;
            long jMin = Math.min(g11 != null ? g11.getPreferredUpdateDelay() : 1000L, 1000 - (jZ % 1000));
            float f11 = f10.e().f31040a;
            postDelayed(this.f15291Q, N.q(f11 > 0.0f ? (long) (jMin / f11) : 1000L, this.f15349z0, 1000L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        ImageView imageView;
        if (e0() && this.f15337t0 && (imageView = this.f15336t) != null) {
            if (this.f15276A0 == 0) {
                p0(false, imageView);
                return;
            }
            p152l0.F f10 = this.f15331q0;
            if (f10 == null || !f10.y(15)) {
                p0(false, this.f15336t);
                this.f15336t.setImageDrawable(this.f15294T);
                this.f15336t.setContentDescription(this.f15297W);
                return;
            }
            p0(true, this.f15336t);
            int iH0 = f10.h0();
            if (iH0 == 0) {
                this.f15336t.setImageDrawable(this.f15294T);
                this.f15336t.setContentDescription(this.f15297W);
            } else if (iH0 == 1) {
                this.f15336t.setImageDrawable(this.f15295U);
                this.f15336t.setContentDescription(this.f15299a0);
            } else {
                if (iH0 != 2) {
                    return;
                }
                this.f15336t.setImageDrawable(this.f15296V);
                this.f15336t.setContentDescription(this.f15301b0);
            }
        }
    }

    private void y0() {
        p152l0.F f10 = this.f15331q0;
        int iQ0 = (int) ((f10 != null ? f10.q0() : HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS) / 1000);
        TextView textView = this.f15334s;
        if (textView != null) {
            textView.setText(String.valueOf(iQ0));
        }
        View view = this.f15330q;
        if (view != null) {
            view.setContentDescription(this.f15300b.getQuantityString(C1.A.f1089b, iQ0, Integer.valueOf(iQ0)));
        }
    }

    private void z0() {
        p0(this.f15308f.z(), this.f15348z);
    }

    public void S(m mVar) {
        AbstractC2240a.e(mVar);
        this.f15304d.add(mVar);
    }

    public boolean U(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        p152l0.F f10 = this.f15331q0;
        if (f10 == null || !d0(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (f10.c0() == 4 || !f10.y(12)) {
                return true;
            }
            f10.m0();
            return true;
        }
        if (keyCode == 89 && f10.y(11)) {
            f10.n0();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            N.C0(f10, this.f15341v0);
            return true;
        }
        if (keyCode == 87) {
            if (!f10.y(9)) {
                return true;
            }
            f10.F();
            return true;
        }
        if (keyCode == 88) {
            if (!f10.y(7)) {
                return true;
            }
            f10.q();
            return true;
        }
        if (keyCode == 126) {
            N.B0(f10);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        N.A0(f10);
        return true;
    }

    public void Y() {
        this.f15298a.C();
    }

    public void Z() {
        this.f15298a.F();
    }

    public boolean c0() {
        return this.f15298a.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return U(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    public boolean e0() {
        return getVisibility() == 0;
    }

    void f0() {
        Iterator it = this.f15304d.iterator();
        while (it.hasNext()) {
            ((m) it.next()).k(getVisibility());
        }
    }

    public p152l0.F getPlayer() {
        return this.f15331q0;
    }

    public int getRepeatToggleModes() {
        return this.f15276A0;
    }

    public boolean getShowShuffleButton() {
        return this.f15298a.A(this.f15338u);
    }

    public boolean getShowSubtitleButton() {
        return this.f15298a.A(this.f15342w);
    }

    public int getShowTimeoutMs() {
        return this.f15347y0;
    }

    public boolean getShowVrButton() {
        return this.f15298a.A(this.f15340v);
    }

    public void j0(m mVar) {
        this.f15304d.remove(mVar);
    }

    void k0() {
        ImageView imageView = this.f15326o;
        if (imageView != null) {
            imageView.requestFocus();
        }
    }

    public void n0() {
        this.f15298a.X();
    }

    void o0() {
        u0();
        t0();
        x0();
        B0();
        D0();
        v0();
        C0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15298a.K();
        this.f15337t0 = true;
        if (c0()) {
            this.f15298a.S();
        }
        o0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f15298a.L();
        this.f15337t0 = false;
        removeCallbacks(this.f15291Q);
        this.f15298a.R();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.f15298a.M(z10, i10, i11, i12, i13);
    }

    public void setAnimationEnabled(boolean z10) {
        this.f15298a.T(z10);
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(InterfaceC0271d interfaceC0271d) {
        this.f15333r0 = interfaceC0271d;
        s0(this.f15344x, interfaceC0271d != null);
        s0(this.f15346y, interfaceC0271d != null);
    }

    public void setPlayer(p152l0.F f10) {
        AbstractC2240a.g(Looper.myLooper() == Looper.getMainLooper());
        AbstractC2240a.a(f10 == null || f10.D() == Looper.getMainLooper());
        p152l0.F f11 = this.f15331q0;
        if (f11 == f10) {
            return;
        }
        if (f11 != null) {
            f11.t(this.f15302c);
        }
        this.f15331q0 = f10;
        if (f10 != null) {
            f10.l(this.f15302c);
        }
        o0();
    }

    public void setProgressUpdateListener(f fVar) {
    }

    public void setRepeatToggleModes(int i10) {
        this.f15276A0 = i10;
        p152l0.F f10 = this.f15331q0;
        if (f10 != null && f10.y(15)) {
            int iH0 = this.f15331q0.h0();
            if (i10 == 0 && iH0 != 0) {
                this.f15331q0.f0(0);
            } else if (i10 == 1 && iH0 == 2) {
                this.f15331q0.f0(1);
            } else if (i10 == 2 && iH0 == 1) {
                this.f15331q0.f0(2);
            }
        }
        this.f15298a.U(this.f15336t, i10 != 0);
        x0();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.f15298a.U(this.f15328p, z10);
        t0();
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z10) {
        this.f15339u0 = z10;
        C0();
    }

    public void setShowNextButton(boolean z10) {
        this.f15298a.U(this.f15324n, z10);
        t0();
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z10) {
        this.f15341v0 = z10;
        u0();
    }

    public void setShowPreviousButton(boolean z10) {
        this.f15298a.U(this.f15322m, z10);
        t0();
    }

    public void setShowRewindButton(boolean z10) {
        this.f15298a.U(this.f15330q, z10);
        t0();
    }

    public void setShowShuffleButton(boolean z10) {
        this.f15298a.U(this.f15338u, z10);
        B0();
    }

    public void setShowSubtitleButton(boolean z10) {
        this.f15298a.U(this.f15342w, z10);
    }

    public void setShowTimeoutMs(int i10) {
        this.f15347y0 = i10;
        if (c0()) {
            this.f15298a.S();
        }
    }

    public void setShowVrButton(boolean z10) {
        this.f15298a.U(this.f15340v, z10);
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.f15349z0 = N.p(i10, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.f15340v;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
            p0(onClickListener != null, this.f15340v);
        }
    }
}
