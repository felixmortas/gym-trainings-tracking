package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class e extends b implements androidx.appcompat.view.menu.g.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f10945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActionBarContextView f10946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f10947e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f10948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10950h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f10951i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f10945c = context;
        this.f10946d = actionBarContextView;
        this.f10947e = aVar;
        androidx.appcompat.view.menu.g gVarS = new androidx.appcompat.view.menu.g(actionBarContextView.getContext()).S(1);
        this.f10951i = gVarS;
        gVarS.R(this);
        this.f10950h = z10;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        return this.f10947e.c(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        k();
        this.f10946d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f10949g) {
            return;
        }
        this.f10949g = true;
        this.f10947e.a(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference weakReference = this.f10948f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f10951i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f10946d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f10946d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f10946d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f10947e.d(this, this.f10951i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f10946d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        this.f10946d.setCustomView(view);
        this.f10948f = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f10945c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f10946d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f10945c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f10946d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z10) {
        super.s(z10);
        this.f10946d.setTitleOptional(z10);
    }
}
