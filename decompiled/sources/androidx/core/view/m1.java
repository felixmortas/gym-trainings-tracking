package androidx.core.view;

import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;

/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f13008a;

    private static class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Window f13009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final O f13010b;

        a(Window window, O o10) {
            this.f13009a = window;
            this.f13010b = o10;
        }

        private void h(int i10) {
            if (i10 == 1) {
                i(4);
            } else if (i10 == 2) {
                i(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f13010b.a();
            }
        }

        private void k(int i10) {
            if (i10 == 1) {
                l(4);
                m(1024);
            } else if (i10 == 2) {
                l(2);
            } else {
                if (i10 != 8) {
                    return;
                }
                this.f13010b.b();
            }
        }

        @Override // androidx.core.view.m1.g
        void a(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, D0 d10) {
        }

        @Override // androidx.core.view.m1.g
        int b() {
            Object tag = this.f13009a.getDecorView().getTag(356039078);
            if (tag != null) {
                return ((Integer) tag).intValue();
            }
            return 1;
        }

        @Override // androidx.core.view.m1.g
        void c(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    h(i11);
                }
            }
        }

        @Override // androidx.core.view.m1.g
        void f(int i10) {
            this.f13009a.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                l(6144);
                return;
            }
            if (i10 == 1) {
                l(4096);
                i(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
            } else {
                if (i10 != 2) {
                    return;
                }
                l(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
                i(4096);
            }
        }

        @Override // androidx.core.view.m1.g
        void g(int i10) {
            for (int i11 = 1; i11 <= 512; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    k(i11);
                }
            }
        }

        protected void i(int i10) {
            View decorView = this.f13009a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void j(int i10) {
            this.f13009a.addFlags(i10);
        }

        protected void l(int i10) {
            View decorView = this.f13009a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        protected void m(int i10) {
            this.f13009a.clearFlags(i10);
        }
    }

    private static class b extends a {
        b(Window window, O o10) {
            super(window, o10);
        }

        @Override // androidx.core.view.m1.g
        public void e(boolean z10) {
            if (!z10) {
                l(8192);
                return;
            }
            m(67108864);
            j(androidx.customview.widget.a.INVALID_ID);
            i(8192);
        }
    }

    private static class c extends b {
        c(Window window, O o10) {
            super(window, o10);
        }

        @Override // androidx.core.view.m1.g
        public void d(boolean z10) {
            if (!z10) {
                l(16);
                return;
            }
            m(134217728);
            j(androidx.customview.widget.a.INVALID_ID);
            i(16);
        }
    }

    private static class e extends d {
        e(Window window, m1 m1Var, O o10) {
            super(window, m1Var, o10);
        }

        @Override // androidx.core.view.m1.d, androidx.core.view.m1.g
        int b() {
            return this.f13012b.getSystemBarsBehavior();
        }

        @Override // androidx.core.view.m1.d, androidx.core.view.m1.g
        void f(int i10) {
            this.f13012b.setSystemBarsBehavior(i10);
        }

        e(WindowInsetsController windowInsetsController, m1 m1Var, O o10) {
            super(windowInsetsController, m1Var, o10);
        }
    }

    private static class f extends e {
        f(Window window, m1 m1Var, O o10) {
            super(window, m1Var, o10);
        }

        f(WindowInsetsController windowInsetsController, m1 m1Var, O o10) {
            super(windowInsetsController, m1Var, o10);
        }
    }

    private static class g {
        g() {
        }

        abstract void a(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, D0 d10);

        abstract int b();

        abstract void c(int i10);

        public void d(boolean z10) {
        }

        public abstract void e(boolean z10);

        abstract void f(int i10);

        abstract void g(int i10);
    }

    private m1(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f13008a = new f(windowInsetsController, this, new O(windowInsetsController));
        } else {
            this.f13008a = new d(windowInsetsController, this, new O(windowInsetsController));
        }
    }

    public static m1 h(WindowInsetsController windowInsetsController) {
        return new m1(windowInsetsController);
    }

    public void a(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, D0 d10) {
        this.f13008a.a(i10, j10, interpolator, cancellationSignal, d10);
    }

    public int b() {
        return this.f13008a.b();
    }

    public void c(int i10) {
        this.f13008a.c(i10);
    }

    public void d(boolean z10) {
        this.f13008a.d(z10);
    }

    public void e(boolean z10) {
        this.f13008a.e(z10);
    }

    public void f(int i10) {
        this.f13008a.f(i10);
    }

    public void g(int i10) {
        this.f13008a.g(i10);
    }

    private static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final m1 f13011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final WindowInsetsController f13012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final O f13013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final p242s.k f13014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected Window f13015e;

        class a implements WindowInsetsAnimationControlListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private K0 f13016a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ D0 f13017b;

            a(D0 d10) {
                this.f13017b = d10;
            }

            public void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.f13017b.a(windowInsetsAnimationController == null ? null : this.f13016a);
            }

            public void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
                this.f13017b.c(this.f13016a);
            }

            public void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i10) {
                K0 k10 = new K0(windowInsetsAnimationController);
                this.f13016a = k10;
                this.f13017b.b(k10, i10);
            }
        }

        d(Window window, m1 m1Var, O o10) {
            this(window.getInsetsController(), m1Var, o10);
            this.f13015e = window;
        }

        @Override // androidx.core.view.m1.g
        void a(int i10, long j10, Interpolator interpolator, CancellationSignal cancellationSignal, D0 d10) {
            this.f13012b.controlWindowInsetsAnimation(i10, j10, interpolator, cancellationSignal, new a(d10));
        }

        @Override // androidx.core.view.m1.g
        int b() {
            Window window = this.f13015e;
            if (window == null) {
                return this.f13012b.getSystemBarsBehavior();
            }
            Object tag = window.getDecorView().getTag(356039078);
            if (tag != null) {
                return ((Integer) tag).intValue();
            }
            return 1;
        }

        @Override // androidx.core.view.m1.g
        void c(int i10) {
            if ((i10 & 8) != 0) {
                this.f13013c.a();
            }
            this.f13012b.hide(i10 & (-9));
        }

        @Override // androidx.core.view.m1.g
        public void d(boolean z10) {
            if (z10) {
                if (this.f13015e != null) {
                    h(16);
                }
                this.f13012b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f13015e != null) {
                    i(16);
                }
                this.f13012b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.m1.g
        public void e(boolean z10) {
            if (z10) {
                if (this.f13015e != null) {
                    h(8192);
                }
                this.f13012b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f13015e != null) {
                    i(8192);
                }
                this.f13012b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.m1.g
        void f(int i10) {
            Window window = this.f13015e;
            if (window == null) {
                this.f13012b.setSystemBarsBehavior(i10);
                return;
            }
            window.getDecorView().setTag(356039078, Integer.valueOf(i10));
            if (i10 == 0) {
                i(6144);
                return;
            }
            if (i10 == 1) {
                i(4096);
                h(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
            } else {
                if (i10 != 2) {
                    return;
                }
                i(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
                h(4096);
            }
        }

        @Override // androidx.core.view.m1.g
        void g(int i10) {
            if ((i10 & 8) != 0) {
                this.f13013c.b();
            }
            this.f13012b.show(i10 & (-9));
        }

        protected void h(int i10) {
            View decorView = this.f13015e.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        protected void i(int i10) {
            View decorView = this.f13015e.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, m1 m1Var, O o10) {
            this.f13014d = new p242s.k();
            this.f13012b = windowInsetsController;
            this.f13011a = m1Var;
            this.f13013c = o10;
        }
    }

    public m1(Window window, View view) {
        O o10 = new O(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.f13008a = new f(window, this, o10);
            return;
        }
        if (i10 >= 30) {
            this.f13008a = new d(window, this, o10);
        } else if (i10 >= 26) {
            this.f13008a = new c(window, o10);
        } else {
            this.f13008a = new b(window, o10);
        }
    }
}
