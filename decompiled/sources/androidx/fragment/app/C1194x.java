package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1194x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1196z f13999a;

    private C1194x(AbstractC1196z abstractC1196z) {
        this.f13999a = abstractC1196z;
    }

    public static C1194x b(AbstractC1196z abstractC1196z) {
        return new C1194x((AbstractC1196z) L.g.h(abstractC1196z, "callbacks == null"));
    }

    public void a(Fragment fragment) {
        I iG = this.f13999a.g();
        AbstractC1196z abstractC1196z = this.f13999a;
        iG.p(abstractC1196z, abstractC1196z, fragment);
    }

    public void c() {
        this.f13999a.g().B();
    }

    public boolean d(MenuItem menuItem) {
        return this.f13999a.g().E(menuItem);
    }

    public void e() {
        this.f13999a.g().F();
    }

    public void f() {
        this.f13999a.g().H();
    }

    public void g() {
        this.f13999a.g().Q();
    }

    public void h() {
        this.f13999a.g().U();
    }

    public void i() {
        this.f13999a.g().V();
    }

    public void j() {
        this.f13999a.g().X();
    }

    public boolean k() {
        return this.f13999a.g().e0(true);
    }

    public I l() {
        return this.f13999a.g();
    }

    public void m() {
        this.f13999a.g().Z0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f13999a.g().B0().onCreateView(view, str, context, attributeSet);
    }
}
