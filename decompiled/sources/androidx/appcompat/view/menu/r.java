package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.revenuecat.purchases.common.Constants;

/* JADX INFO: loaded from: classes.dex */
public class r extends g implements SubMenu {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private g f11240B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private i f11241C;

    public r(Context context, g gVar, i iVar) {
        super(context);
        this.f11240B = gVar;
        this.f11241C = iVar;
    }

    @Override // androidx.appcompat.view.menu.g
    public g D() {
        return this.f11240B.D();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean F() {
        return this.f11240B.F();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean G() {
        return this.f11240B.G();
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean H() {
        return this.f11240B.H();
    }

    @Override // androidx.appcompat.view.menu.g
    public void R(g.a aVar) {
        this.f11240B.R(aVar);
    }

    public Menu e0() {
        return this.f11240B;
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean f(i iVar) {
        return this.f11240B.f(iVar);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f11241C;
    }

    @Override // androidx.appcompat.view.menu.g
    boolean h(g gVar, MenuItem menuItem) {
        return super.h(gVar, menuItem) || this.f11240B.h(gVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g
    public boolean k(i iVar) {
        return this.f11240B.k(iVar);
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f11240B.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.V(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.Y(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.Z(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f11241C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.g, android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f11240B.setQwertyMode(z10);
    }

    @Override // androidx.appcompat.view.menu.g
    public String t() {
        i iVar = this.f11241C;
        int itemId = iVar != null ? iVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.t() + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        return (SubMenu) super.U(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        return (SubMenu) super.X(i10);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.f11241C.setIcon(i10);
        return this;
    }
}
