package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f11071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p242s.k f11072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p242s.k f11073c;

    c(Context context) {
        this.f11071a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof F.b)) {
            return menuItem;
        }
        F.b bVar = (F.b) menuItem;
        if (this.f11072b == null) {
            this.f11072b = new p242s.k();
        }
        MenuItem menuItem2 = (MenuItem) this.f11072b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        j jVar = new j(this.f11071a, bVar);
        this.f11072b.put(bVar, jVar);
        return jVar;
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }

    final void e() {
        p242s.k kVar = this.f11072b;
        if (kVar != null) {
            kVar.clear();
        }
        p242s.k kVar2 = this.f11073c;
        if (kVar2 != null) {
            kVar2.clear();
        }
    }

    final void f(int i10) {
        if (this.f11072b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f11072b.size()) {
            if (((F.b) this.f11072b.f(i11)).getGroupId() == i10) {
                this.f11072b.h(i11);
                i11--;
            }
            i11++;
        }
    }

    final void g(int i10) {
        if (this.f11072b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f11072b.size(); i11++) {
            if (((F.b) this.f11072b.f(i11)).getItemId() == i10) {
                this.f11072b.h(i11);
                return;
            }
        }
    }
}
