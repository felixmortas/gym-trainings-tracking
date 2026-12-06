package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;
import p242s.k;

/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f10952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f10953b;

    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f10954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f10955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList f10956c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final k f10957d = new k();

        public a(Context context, ActionMode.Callback callback) {
            this.f10955b = context;
            this.f10954a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f10957d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            o oVar = new o(this.f10955b, (F.a) menu);
            this.f10957d.put(menu, oVar);
            return oVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f10954a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f10954a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, MenuItem menuItem) {
            return this.f10954a.onActionItemClicked(e(bVar), new j(this.f10955b, (F.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, Menu menu) {
            return this.f10954a.onPrepareActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f10956c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = (f) this.f10956c.get(i10);
                if (fVar != null && fVar.f10953b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f10955b, bVar);
            this.f10956c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f10952a = context;
        this.f10953b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f10953b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f10953b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f10952a, (F.a) this.f10953b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f10953b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f10953b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f10953b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f10953b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f10953b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f10953b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f10953b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f10953b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f10953b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f10953b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f10953b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f10953b.s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f10953b.n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f10953b.q(i10);
    }
}
