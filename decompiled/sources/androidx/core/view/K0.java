package androidx.core.view;

import android.view.WindowInsetsAnimationController;

/* JADX INFO: loaded from: classes.dex */
public final class K0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f12898a;

    private static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WindowInsetsAnimationController f12899a;

        a(WindowInsetsAnimationController windowInsetsAnimationController) {
            this.f12899a = windowInsetsAnimationController;
        }

        @Override // androidx.core.view.K0.b
        void a(boolean z10) {
            this.f12899a.finish(z10);
        }

        @Override // androidx.core.view.K0.b
        public float b() {
            return this.f12899a.getCurrentFraction();
        }

        @Override // androidx.core.view.K0.b
        public C.d c() {
            return C.d.e(this.f12899a.getCurrentInsets());
        }

        @Override // androidx.core.view.K0.b
        public C.d d() {
            return C.d.e(this.f12899a.getHiddenStateInsets());
        }

        @Override // androidx.core.view.K0.b
        public C.d e() {
            return C.d.e(this.f12899a.getShownStateInsets());
        }

        @Override // androidx.core.view.K0.b
        public void f(C.d dVar, float f10, float f11) {
            this.f12899a.setInsetsAndAlpha(dVar == null ? null : dVar.f(), f10, f11);
        }
    }

    private static class b {
        b() {
        }

        abstract void a(boolean z10);

        public abstract float b();

        public abstract C.d c();

        public abstract C.d d();

        public abstract C.d e();

        public abstract void f(C.d dVar, float f10, float f11);
    }

    K0(WindowInsetsAnimationController windowInsetsAnimationController) {
        this.f12898a = new a(windowInsetsAnimationController);
    }

    public void a(boolean z10) {
        this.f12898a.a(z10);
    }

    public float b() {
        return this.f12898a.b();
    }

    public C.d c() {
        return this.f12898a.c();
    }

    public C.d d() {
        return this.f12898a.d();
    }

    public C.d e() {
        return this.f12898a.e();
    }

    public void f(C.d dVar, float f10, float f11) {
        this.f12898a.f(dVar, f10, f11);
    }
}
