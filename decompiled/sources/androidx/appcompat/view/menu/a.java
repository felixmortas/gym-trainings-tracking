package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.AbstractC1098b;

/* JADX INFO: loaded from: classes.dex */
public class a implements F.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CharSequence f11044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f11045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Intent f11046f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private char f11047g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private char f11049i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f11051k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Context f11052l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f11053m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private CharSequence f11054n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f11055o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11048h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11050j = 4096;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f11056p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f11057q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11058r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11059s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11060t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f11052l = context;
        this.f11041a = i11;
        this.f11042b = i10;
        this.f11043c = i13;
        this.f11044d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f11051k;
        if (drawable != null) {
            if (this.f11058r || this.f11059s) {
                Drawable drawableR = D.a.r(drawable);
                this.f11051k = drawableR;
                Drawable drawableMutate = drawableR.mutate();
                this.f11051k = drawableMutate;
                if (this.f11058r) {
                    D.a.o(drawableMutate, this.f11056p);
                }
                if (this.f11059s) {
                    D.a.p(this.f11051k, this.f11057q);
                }
            }
        }
    }

    @Override // F.b
    public AbstractC1098b a() {
        return null;
    }

    @Override // F.b
    public F.b b(AbstractC1098b abstractC1098b) {
        throw new UnsupportedOperationException();
    }

    @Override // F.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // F.b, android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public F.b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // F.b, android.view.MenuItem
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public F.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // F.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // F.b, android.view.MenuItem
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public F.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // F.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // F.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f11050j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f11049i;
    }

    @Override // F.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f11054n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f11042b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f11051k;
    }

    @Override // F.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f11056p;
    }

    @Override // F.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f11057q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f11046f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f11041a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // F.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f11048h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f11047g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f11043c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f11044d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f11045e;
        return charSequence != null ? charSequence : this.f11044d;
    }

    @Override // F.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f11055o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // F.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f11060t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f11060t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f11060t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f11060t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f11049i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f11060t = (z10 ? 1 : 0) | (this.f11060t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f11060t = (z10 ? 2 : 0) | (this.f11060t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f11060t = (z10 ? 16 : 0) | (this.f11060t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f11051k = drawable;
        c();
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f11056p = colorStateList;
        this.f11058r = true;
        c();
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f11057q = mode;
        this.f11059s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f11046f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f11047g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f11053m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f11047g = c10;
        this.f11049i = Character.toLowerCase(c11);
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f11044d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f11045e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f11060t = (this.f11060t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f11049i = Character.toLowerCase(c10);
        this.f11050j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public F.b setContentDescription(CharSequence charSequence) {
        this.f11054n = charSequence;
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f11047g = c10;
        this.f11048h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f11044d = this.f11052l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public F.b setTooltipText(CharSequence charSequence) {
        this.f11055o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f11051k = androidx.core.content.c.e(this.f11052l, i10);
        c();
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f11047g = c10;
        this.f11048h = KeyEvent.normalizeMetaState(i10);
        this.f11049i = Character.toLowerCase(c11);
        this.f11050j = KeyEvent.normalizeMetaState(i11);
        return this;
    }
}
