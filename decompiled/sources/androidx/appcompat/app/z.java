package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.k0;
import androidx.core.view.AbstractC1099b0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class z extends AbstractC1068a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final I f10921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Window.Callback f10922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final h.g f10923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f10924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f10927g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f10928h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Toolbar.h f10929i;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.this.A();
        }
    }

    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return z.this.f10922b.onMenuItemSelected(0, menuItem);
        }
    }

    private final class c implements androidx.appcompat.view.menu.m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10932a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (this.f10932a) {
                return;
            }
            this.f10932a = true;
            z.this.f10921a.q();
            z.this.f10922b.onPanelClosed(108, gVar);
            this.f10932a = false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean b(androidx.appcompat.view.menu.g gVar) {
            z.this.f10922b.onMenuOpened(108, gVar);
            return true;
        }
    }

    private final class d implements androidx.appcompat.view.menu.g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (z.this.f10921a.e()) {
                z.this.f10922b.onPanelClosed(108, gVar);
            } else if (z.this.f10922b.onPreparePanel(0, null, gVar)) {
                z.this.f10922b.onMenuOpened(108, gVar);
            }
        }
    }

    private class e implements h.g {
        e() {
        }

        @Override // androidx.appcompat.app.h.g
        public boolean a(int i10) {
            if (i10 != 0) {
                return false;
            }
            z zVar = z.this;
            if (zVar.f10924d) {
                return false;
            }
            zVar.f10921a.f();
            z.this.f10924d = true;
            return false;
        }

        @Override // androidx.appcompat.app.h.g
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(z.this.f10921a.getContext());
            }
            return null;
        }
    }

    z(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f10929i = bVar;
        L.g.g(toolbar);
        k0 k0Var = new k0(toolbar, false);
        this.f10921a = k0Var;
        this.f10922b = (Window.Callback) L.g.g(callback);
        k0Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        k0Var.setWindowTitle(charSequence);
        this.f10923c = new e();
    }

    private Menu z() {
        if (!this.f10925e) {
            this.f10921a.t(new c(), new d());
            this.f10925e = true;
        }
        return this.f10921a.j();
    }

    void A() {
        Menu menuZ = z();
        androidx.appcompat.view.menu.g gVar = menuZ instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menuZ : null;
        if (gVar != null) {
            gVar.d0();
        }
        try {
            menuZ.clear();
            if (!this.f10922b.onCreatePanelMenu(0, menuZ) || !this.f10922b.onPreparePanel(0, null, menuZ)) {
                menuZ.clear();
            }
        } finally {
            if (gVar != null) {
                gVar.c0();
            }
        }
    }

    public void B(int i10, int i11) {
        this.f10921a.i((i10 & i11) | ((~i11) & this.f10921a.v()));
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public boolean g() {
        return this.f10921a.b();
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public boolean h() {
        if (!this.f10921a.h()) {
            return false;
        }
        this.f10921a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void i(boolean z10) {
        if (z10 == this.f10926f) {
            return;
        }
        this.f10926f = z10;
        if (this.f10927g.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f10927g.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public int j() {
        return this.f10921a.v();
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public Context k() {
        return this.f10921a.getContext();
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public boolean l() {
        this.f10921a.m().removeCallbacks(this.f10928h);
        AbstractC1099b0.f0(this.f10921a.m(), this.f10928h);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    void n() {
        this.f10921a.m().removeCallbacks(this.f10928h);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public boolean o(int i10, KeyEvent keyEvent) {
        Menu menuZ = z();
        if (menuZ == null) {
            return false;
        }
        menuZ.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuZ.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public boolean q() {
        return this.f10921a.c();
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void r(boolean z10) {
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void s(boolean z10) {
        B(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void t(boolean z10) {
        B(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void u(Drawable drawable) {
        this.f10921a.x(drawable);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void v(boolean z10) {
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void w(CharSequence charSequence) {
        this.f10921a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void x(CharSequence charSequence) {
        this.f10921a.setWindowTitle(charSequence);
    }
}
