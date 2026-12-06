package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class L0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final L0 f12903b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f12904a;

    private static class d extends c {
        d() {
        }

        @Override // androidx.core.view.L0.f
        void c(int i10, C.d dVar) {
            this.f12912c.setInsets(o.a(i10), dVar.f());
        }

        d(L0 l10) {
            super(l10);
        }
    }

    private static class e extends d {
        e() {
        }

        @Override // androidx.core.view.L0.d, androidx.core.view.L0.f
        void c(int i10, C.d dVar) {
            this.f12912c.setInsets(p.a(i10), dVar.f());
        }

        e(L0 l10) {
            super(l10);
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final L0 f12913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        C.d[] f12914b;

        f() {
            this(new L0((L0) null));
        }

        protected final void a() {
            C.d[] dVarArr = this.f12914b;
            if (dVarArr != null) {
                C.d dVarF = dVarArr[n.c(1)];
                C.d dVarF2 = this.f12914b[n.c(2)];
                if (dVarF2 == null) {
                    dVarF2 = this.f12913a.f(2);
                }
                if (dVarF == null) {
                    dVarF = this.f12913a.f(1);
                }
                g(C.d.a(dVarF, dVarF2));
                C.d dVar = this.f12914b[n.c(16)];
                if (dVar != null) {
                    f(dVar);
                }
                C.d dVar2 = this.f12914b[n.c(32)];
                if (dVar2 != null) {
                    d(dVar2);
                }
                C.d dVar3 = this.f12914b[n.c(64)];
                if (dVar3 != null) {
                    h(dVar3);
                }
            }
        }

        abstract L0 b();

        void c(int i10, C.d dVar) {
            if (this.f12914b == null) {
                this.f12914b = new C.d[10];
            }
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f12914b[n.c(i11)] = dVar;
                }
            }
        }

        abstract void e(C.d dVar);

        abstract void g(C.d dVar);

        f(L0 l10) {
            this.f12913a = l10;
        }

        void d(C.d dVar) {
        }

        void f(C.d dVar) {
        }

        void h(C.d dVar) {
        }
    }

    private static class i extends h {
        i(L0 l10, WindowInsets windowInsets) {
            super(l10, windowInsets);
        }

        @Override // androidx.core.view.L0.m
        L0 a() {
            return L0.x(this.f12920c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.L0.g, androidx.core.view.L0.m
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f12920c, iVar.f12920c) && Objects.equals(this.f12924g, iVar.f12924g) && g.B(this.f12925h, iVar.f12925h);
        }

        @Override // androidx.core.view.L0.m
        r f() {
            return r.e(this.f12920c.getDisplayCutout());
        }

        @Override // androidx.core.view.L0.m
        public int hashCode() {
            return this.f12920c.hashCode();
        }

        i(L0 l10, i iVar) {
            super(l10, iVar);
        }
    }

    private static class k extends j {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final L0 f12930r = L0.x(WindowInsets.CONSUMED);

        k(L0 l10, WindowInsets windowInsets) {
            super(l10, windowInsets);
        }

        @Override // androidx.core.view.L0.g, androidx.core.view.L0.m
        final void d(View view) {
        }

        @Override // androidx.core.view.L0.g, androidx.core.view.L0.m
        public C.d g(int i10) {
            return C.d.e(this.f12920c.getInsets(o.a(i10)));
        }

        @Override // androidx.core.view.L0.g, androidx.core.view.L0.m
        public boolean p(int i10) {
            return this.f12920c.isVisible(o.a(i10));
        }

        k(L0 l10, k kVar) {
            super(l10, kVar);
        }
    }

    private static class l extends k {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final L0 f12931s = L0.x(WindowInsets.CONSUMED);

        l(L0 l10, WindowInsets windowInsets) {
            super(l10, windowInsets);
        }

        @Override // androidx.core.view.L0.k, androidx.core.view.L0.g, androidx.core.view.L0.m
        public C.d g(int i10) {
            return C.d.e(this.f12920c.getInsets(p.a(i10)));
        }

        @Override // androidx.core.view.L0.k, androidx.core.view.L0.g, androidx.core.view.L0.m
        public boolean p(int i10) {
            return this.f12920c.isVisible(p.a(i10));
        }

        l(L0 l10, l lVar) {
            super(l10, lVar);
        }
    }

    public static final class n {
        public static int a() {
            return CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        }

        public static int b() {
            return 8;
        }

        static int c(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            if (i10 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int d() {
            return 32;
        }

        public static int e() {
            return 2;
        }

        public static int f() {
            return 1;
        }

        public static int g() {
            return 519;
        }
    }

    private static final class o {
        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    private static final class p {
        static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 512; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i12 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            f12903b = l.f12931s;
        } else if (i10 >= 30) {
            f12903b = k.f12930r;
        } else {
            f12903b = m.f12932b;
        }
    }

    private L0(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            this.f12904a = new l(this, windowInsets);
            return;
        }
        if (i10 >= 30) {
            this.f12904a = new k(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f12904a = new j(this, windowInsets);
        } else if (i10 >= 28) {
            this.f12904a = new i(this, windowInsets);
        } else {
            this.f12904a = new h(this, windowInsets);
        }
    }

    static C.d n(C.d dVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, dVar.f900a - i10);
        int iMax2 = Math.max(0, dVar.f901b - i11);
        int iMax3 = Math.max(0, dVar.f902c - i12);
        int iMax4 = Math.max(0, dVar.f903d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? dVar : C.d.b(iMax, iMax2, iMax3, iMax4);
    }

    public static L0 x(WindowInsets windowInsets) {
        return y(windowInsets, null);
    }

    public static L0 y(WindowInsets windowInsets, View view) {
        L0 l10 = new L0((WindowInsets) L.g.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            l10.t(AbstractC1099b0.G(view));
            l10.d(view.getRootView());
            l10.v(view.getWindowSystemUiVisibility());
        }
        return l10;
    }

    public L0 a() {
        return this.f12904a.a();
    }

    public L0 b() {
        return this.f12904a.b();
    }

    public L0 c() {
        return this.f12904a.c();
    }

    void d(View view) {
        this.f12904a.d(view);
    }

    public r e() {
        return this.f12904a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L0) {
            return L.c.a(this.f12904a, ((L0) obj).f12904a);
        }
        return false;
    }

    public C.d f(int i10) {
        return this.f12904a.g(i10);
    }

    public C.d g() {
        return this.f12904a.i();
    }

    public C.d h() {
        return this.f12904a.j();
    }

    public int hashCode() {
        m mVar = this.f12904a;
        if (mVar == null) {
            return 0;
        }
        return mVar.hashCode();
    }

    public int i() {
        return this.f12904a.k().f903d;
    }

    public int j() {
        return this.f12904a.k().f900a;
    }

    public int k() {
        return this.f12904a.k().f902c;
    }

    public int l() {
        return this.f12904a.k().f901b;
    }

    public L0 m(int i10, int i11, int i12, int i13) {
        return this.f12904a.m(i10, i11, i12, i13);
    }

    public boolean o() {
        return this.f12904a.n();
    }

    public boolean p(int i10) {
        return this.f12904a.p(i10);
    }

    public L0 q(int i10, int i11, int i12, int i13) {
        return new a(this).d(C.d.b(i10, i11, i12, i13)).a();
    }

    void r(C.d[] dVarArr) {
        this.f12904a.q(dVarArr);
    }

    void s(C.d dVar) {
        this.f12904a.r(dVar);
    }

    void t(L0 l10) {
        this.f12904a.s(l10);
    }

    void u(C.d dVar) {
        this.f12904a.t(dVar);
    }

    void v(int i10) {
        this.f12904a.u(i10);
    }

    public WindowInsets w() {
        m mVar = this.f12904a;
        if (mVar instanceof g) {
            return ((g) mVar).f12920c;
        }
        return null;
    }

    private static class b extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f12906e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f12907f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor f12908g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f12909h = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f12910c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C.d f12911d;

        b() {
            this.f12910c = i();
        }

        private static WindowInsets i() {
            if (!f12907f) {
                try {
                    f12906e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f12907f = true;
            }
            Field field = f12906e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f12909h) {
                try {
                    f12908g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f12909h = true;
            }
            Constructor constructor = f12908g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // androidx.core.view.L0.f
        L0 b() {
            a();
            L0 l0X = L0.x(this.f12910c);
            l0X.r(this.f12914b);
            l0X.u(this.f12911d);
            return l0X;
        }

        @Override // androidx.core.view.L0.f
        void e(C.d dVar) {
            this.f12911d = dVar;
        }

        @Override // androidx.core.view.L0.f
        void g(C.d dVar) {
            WindowInsets windowInsets = this.f12910c;
            if (windowInsets != null) {
                this.f12910c = windowInsets.replaceSystemWindowInsets(dVar.f900a, dVar.f901b, dVar.f902c, dVar.f903d);
            }
        }

        b(L0 l10) {
            super(l10);
            this.f12910c = l10.w();
        }
    }

    private static class c extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f12912c;

        c() {
            this.f12912c = T0.a();
        }

        @Override // androidx.core.view.L0.f
        L0 b() {
            a();
            L0 l0X = L0.x(this.f12912c.build());
            l0X.r(this.f12914b);
            return l0X;
        }

        @Override // androidx.core.view.L0.f
        void d(C.d dVar) {
            this.f12912c.setMandatorySystemGestureInsets(dVar.f());
        }

        @Override // androidx.core.view.L0.f
        void e(C.d dVar) {
            this.f12912c.setStableInsets(dVar.f());
        }

        @Override // androidx.core.view.L0.f
        void f(C.d dVar) {
            this.f12912c.setSystemGestureInsets(dVar.f());
        }

        @Override // androidx.core.view.L0.f
        void g(C.d dVar) {
            this.f12912c.setSystemWindowInsets(dVar.f());
        }

        @Override // androidx.core.view.L0.f
        void h(C.d dVar) {
            this.f12912c.setTappableElementInsets(dVar.f());
        }

        c(L0 l10) {
            WindowInsets.Builder builderA;
            super(l10);
            WindowInsets windowInsetsW = l10.w();
            if (windowInsetsW != null) {
                builderA = S0.a(windowInsetsW);
            } else {
                builderA = T0.a();
            }
            this.f12912c = builderA;
        }
    }

    private static class h extends g {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private C.d f12926n;

        h(L0 l10, WindowInsets windowInsets) {
            super(l10, windowInsets);
            this.f12926n = null;
        }

        @Override // androidx.core.view.L0.m
        L0 b() {
            return L0.x(this.f12920c.consumeStableInsets());
        }

        @Override // androidx.core.view.L0.m
        L0 c() {
            return L0.x(this.f12920c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.L0.m
        final C.d i() {
            if (this.f12926n == null) {
                this.f12926n = C.d.b(this.f12920c.getStableInsetLeft(), this.f12920c.getStableInsetTop(), this.f12920c.getStableInsetRight(), this.f12920c.getStableInsetBottom());
            }
            return this.f12926n;
        }

        @Override // androidx.core.view.L0.m
        boolean n() {
            return this.f12920c.isConsumed();
        }

        @Override // androidx.core.view.L0.m
        public void t(C.d dVar) {
            this.f12926n = dVar;
        }

        h(L0 l10, h hVar) {
            super(l10, hVar);
            this.f12926n = null;
            this.f12926n = hVar.f12926n;
        }
    }

    private static class g extends m {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static boolean f12915i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static Method f12916j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static Class f12917k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Field f12918l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static Field f12919m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f12920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private C.d[] f12921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private C.d f12922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private L0 f12923f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        C.d f12924g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f12925h;

        g(L0 l10, WindowInsets windowInsets) {
            super(l10);
            this.f12922e = null;
            this.f12920c = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        private static void A() {
            try {
                f12916j = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f12917k = cls;
                f12918l = cls.getDeclaredField("mVisibleInsets");
                f12919m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f12918l.setAccessible(true);
                f12919m.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f12915i = true;
        }

        static boolean B(int i10, int i11) {
            return (i10 & 6) == (i11 & 6);
        }

        @SuppressLint({"WrongConstant"})
        private C.d v(int i10, boolean z10) {
            C.d dVarA = C.d.f899e;
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    dVarA = C.d.a(dVarA, w(i11, z10));
                }
            }
            return dVarA;
        }

        private C.d x() {
            L0 l10 = this.f12923f;
            return l10 != null ? l10.g() : C.d.f899e;
        }

        private C.d y(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f12915i) {
                A();
            }
            Method method = f12916j;
            if (method != null && f12917k != null && f12918l != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f12918l.get(f12919m.get(objInvoke));
                    if (rect != null) {
                        return C.d.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        @Override // androidx.core.view.L0.m
        void d(View view) {
            C.d dVarY = y(view);
            if (dVarY == null) {
                dVarY = C.d.f899e;
            }
            r(dVarY);
        }

        @Override // androidx.core.view.L0.m
        void e(L0 l10) {
            l10.t(this.f12923f);
            l10.s(this.f12924g);
            l10.v(this.f12925h);
        }

        @Override // androidx.core.view.L0.m
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            g gVar = (g) obj;
            return Objects.equals(this.f12924g, gVar.f12924g) && B(this.f12925h, gVar.f12925h);
        }

        @Override // androidx.core.view.L0.m
        public C.d g(int i10) {
            return v(i10, false);
        }

        @Override // androidx.core.view.L0.m
        final C.d k() {
            if (this.f12922e == null) {
                this.f12922e = C.d.b(this.f12920c.getSystemWindowInsetLeft(), this.f12920c.getSystemWindowInsetTop(), this.f12920c.getSystemWindowInsetRight(), this.f12920c.getSystemWindowInsetBottom());
            }
            return this.f12922e;
        }

        @Override // androidx.core.view.L0.m
        L0 m(int i10, int i11, int i12, int i13) {
            a aVar = new a(L0.x(this.f12920c));
            aVar.d(L0.n(k(), i10, i11, i12, i13));
            aVar.c(L0.n(i(), i10, i11, i12, i13));
            return aVar.a();
        }

        @Override // androidx.core.view.L0.m
        boolean o() {
            return this.f12920c.isRound();
        }

        @Override // androidx.core.view.L0.m
        @SuppressLint({"WrongConstant"})
        boolean p(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0 && !z(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.L0.m
        public void q(C.d[] dVarArr) {
            this.f12921d = dVarArr;
        }

        @Override // androidx.core.view.L0.m
        void r(C.d dVar) {
            this.f12924g = dVar;
        }

        @Override // androidx.core.view.L0.m
        void s(L0 l10) {
            this.f12923f = l10;
        }

        @Override // androidx.core.view.L0.m
        void u(int i10) {
            this.f12925h = i10;
        }

        protected C.d w(int i10, boolean z10) {
            C.d dVarG;
            int i11;
            if (i10 == 1) {
                if (z10) {
                    return C.d.b(0, Math.max(x().f901b, k().f901b), 0, 0);
                }
                return (this.f12925h & 4) != 0 ? C.d.f899e : C.d.b(0, k().f901b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    C.d dVarX = x();
                    C.d dVarI = i();
                    return C.d.b(Math.max(dVarX.f900a, dVarI.f900a), 0, Math.max(dVarX.f902c, dVarI.f902c), Math.max(dVarX.f903d, dVarI.f903d));
                }
                if ((this.f12925h & 2) != 0) {
                    return C.d.f899e;
                }
                C.d dVarK = k();
                L0 l10 = this.f12923f;
                dVarG = l10 != null ? l10.g() : null;
                int iMin = dVarK.f903d;
                if (dVarG != null) {
                    iMin = Math.min(iMin, dVarG.f903d);
                }
                return C.d.b(dVarK.f900a, 0, dVarK.f902c, iMin);
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return j();
                }
                if (i10 == 32) {
                    return h();
                }
                if (i10 == 64) {
                    return l();
                }
                if (i10 != 128) {
                    return C.d.f899e;
                }
                L0 l11 = this.f12923f;
                r rVarE = l11 != null ? l11.e() : f();
                return rVarE != null ? C.d.b(rVarE.b(), rVarE.d(), rVarE.c(), rVarE.a()) : C.d.f899e;
            }
            C.d[] dVarArr = this.f12921d;
            dVarG = dVarArr != null ? dVarArr[n.c(8)] : null;
            if (dVarG != null) {
                return dVarG;
            }
            C.d dVarK2 = k();
            C.d dVarX2 = x();
            int i12 = dVarK2.f903d;
            if (i12 > dVarX2.f903d) {
                return C.d.b(0, 0, 0, i12);
            }
            C.d dVar = this.f12924g;
            return (dVar == null || dVar.equals(C.d.f899e) || (i11 = this.f12924g.f903d) <= dVarX2.f903d) ? C.d.f899e : C.d.b(0, 0, 0, i11);
        }

        protected boolean z(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !w(i10, false).equals(C.d.f899e);
        }

        g(L0 l10, g gVar) {
            this(l10, new WindowInsets(gVar.f12920c));
        }
    }

    private static class j extends i {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private C.d f12927o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private C.d f12928p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private C.d f12929q;

        j(L0 l10, WindowInsets windowInsets) {
            super(l10, windowInsets);
            this.f12927o = null;
            this.f12928p = null;
            this.f12929q = null;
        }

        @Override // androidx.core.view.L0.m
        C.d h() {
            if (this.f12928p == null) {
                this.f12928p = C.d.e(this.f12920c.getMandatorySystemGestureInsets());
            }
            return this.f12928p;
        }

        @Override // androidx.core.view.L0.m
        C.d j() {
            if (this.f12927o == null) {
                this.f12927o = C.d.e(this.f12920c.getSystemGestureInsets());
            }
            return this.f12927o;
        }

        @Override // androidx.core.view.L0.m
        C.d l() {
            if (this.f12929q == null) {
                this.f12929q = C.d.e(this.f12920c.getTappableElementInsets());
            }
            return this.f12929q;
        }

        @Override // androidx.core.view.L0.g, androidx.core.view.L0.m
        L0 m(int i10, int i11, int i12, int i13) {
            return L0.x(this.f12920c.inset(i10, i11, i12, i13));
        }

        j(L0 l10, j jVar) {
            super(l10, jVar);
            this.f12927o = null;
            this.f12928p = null;
            this.f12929q = null;
        }

        @Override // androidx.core.view.L0.h, androidx.core.view.L0.m
        public void t(C.d dVar) {
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f12905a;

        public a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f12905a = new e();
                return;
            }
            if (i10 >= 30) {
                this.f12905a = new d();
            } else if (i10 >= 29) {
                this.f12905a = new c();
            } else {
                this.f12905a = new b();
            }
        }

        public L0 a() {
            return this.f12905a.b();
        }

        public a b(int i10, C.d dVar) {
            this.f12905a.c(i10, dVar);
            return this;
        }

        public a c(C.d dVar) {
            this.f12905a.e(dVar);
            return this;
        }

        public a d(C.d dVar) {
            this.f12905a.g(dVar);
            return this;
        }

        public a(L0 l10) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f12905a = new e(l10);
                return;
            }
            if (i10 >= 30) {
                this.f12905a = new d(l10);
            } else if (i10 >= 29) {
                this.f12905a = new c(l10);
            } else {
                this.f12905a = new b(l10);
            }
        }
    }

    public L0(L0 l10) {
        if (l10 != null) {
            m mVar = l10.f12904a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34 && (mVar instanceof l)) {
                this.f12904a = new l(this, (l) mVar);
            } else if (i10 >= 30 && (mVar instanceof k)) {
                this.f12904a = new k(this, (k) mVar);
            } else if (i10 >= 29 && (mVar instanceof j)) {
                this.f12904a = new j(this, (j) mVar);
            } else if (i10 >= 28 && (mVar instanceof i)) {
                this.f12904a = new i(this, (i) mVar);
            } else if (mVar instanceof h) {
                this.f12904a = new h(this, (h) mVar);
            } else if (mVar instanceof g) {
                this.f12904a = new g(this, (g) mVar);
            } else {
                this.f12904a = new m(this);
            }
            mVar.e(this);
            return;
        }
        this.f12904a = new m(this);
    }

    private static class m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final L0 f12932b = new a().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final L0 f12933a;

        m(L0 l10) {
            this.f12933a = l10;
        }

        L0 a() {
            return this.f12933a;
        }

        L0 b() {
            return this.f12933a;
        }

        L0 c() {
            return this.f12933a;
        }

        void d(View view) {
        }

        void e(L0 l10) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return o() == mVar.o() && n() == mVar.n() && L.c.a(k(), mVar.k()) && L.c.a(i(), mVar.i()) && L.c.a(f(), mVar.f());
        }

        r f() {
            return null;
        }

        C.d g(int i10) {
            return C.d.f899e;
        }

        C.d h() {
            return k();
        }

        public int hashCode() {
            return L.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        C.d i() {
            return C.d.f899e;
        }

        C.d j() {
            return k();
        }

        C.d k() {
            return C.d.f899e;
        }

        C.d l() {
            return k();
        }

        L0 m(int i10, int i11, int i12, int i13) {
            return f12932b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        boolean p(int i10) {
            return true;
        }

        void s(L0 l10) {
        }

        void u(int i10) {
        }

        public void q(C.d[] dVarArr) {
        }

        void r(C.d dVar) {
        }

        public void t(C.d dVar) {
        }
    }
}
