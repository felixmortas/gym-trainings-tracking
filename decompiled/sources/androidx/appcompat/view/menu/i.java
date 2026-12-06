package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC1098b;

/* JADX INFO: loaded from: classes.dex */
public final class i implements F.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private View f11159A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private AbstractC1098b f11160B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private MenuItem.OnActionExpandListener f11161C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f11163E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CharSequence f11168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f11169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Intent f11170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private char f11171h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private char f11173j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f11175l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    g f11177n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r f11178o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Runnable f11179p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f11180q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f11181r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CharSequence f11182s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f11189z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11172i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11174k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11176m = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f11183t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f11184u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11185v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11186w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f11187x = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f11188y = 16;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f11162D = false;

    class a implements AbstractC1098b.InterfaceC0238b {
        a() {
        }

        @Override // androidx.core.view.AbstractC1098b.InterfaceC0238b
        public void onActionProviderVisibilityChanged(boolean z10) {
            i iVar = i.this;
            iVar.f11177n.J(iVar);
        }
    }

    i(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f11177n = gVar;
        this.f11164a = i11;
        this.f11165b = i10;
        this.f11166c = i12;
        this.f11167d = i13;
        this.f11168e = charSequence;
        this.f11189z = i14;
    }

    private static void d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f11187x && (this.f11185v || this.f11186w)) {
            drawable = D.a.r(drawable).mutate();
            if (this.f11185v) {
                D.a.o(drawable, this.f11183t);
            }
            if (this.f11186w) {
                D.a.p(drawable, this.f11184u);
            }
            this.f11187x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f11177n.H() && g() != 0;
    }

    public boolean B() {
        return (this.f11189z & 4) == 4;
    }

    @Override // F.b
    public AbstractC1098b a() {
        return this.f11160B;
    }

    @Override // F.b
    public F.b b(AbstractC1098b abstractC1098b) {
        AbstractC1098b abstractC1098b2 = this.f11160B;
        if (abstractC1098b2 != null) {
            abstractC1098b2.g();
        }
        this.f11159A = null;
        this.f11160B = abstractC1098b;
        this.f11177n.K(true);
        AbstractC1098b abstractC1098b3 = this.f11160B;
        if (abstractC1098b3 != null) {
            abstractC1098b3.i(new a());
        }
        return this;
    }

    public void c() {
        this.f11177n.I(this);
    }

    @Override // F.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f11189z & 8) == 0) {
            return false;
        }
        if (this.f11159A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f11161C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f11177n.f(this);
        }
        return false;
    }

    @Override // F.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f11161C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f11177n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f11167d;
    }

    char g() {
        return this.f11177n.G() ? this.f11173j : this.f11171h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // F.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f11159A;
        if (view != null) {
            return view;
        }
        AbstractC1098b abstractC1098b = this.f11160B;
        if (abstractC1098b == null) {
            return null;
        }
        View viewC = abstractC1098b.c(this);
        this.f11159A = viewC;
        return viewC;
    }

    @Override // F.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f11174k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f11173j;
    }

    @Override // F.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f11181r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f11165b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f11175l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f11176m == 0) {
            return null;
        }
        Drawable drawableB = p112i.a.b(this.f11177n.u(), this.f11176m);
        this.f11176m = 0;
        this.f11175l = drawableB;
        return e(drawableB);
    }

    @Override // F.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f11183t;
    }

    @Override // F.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f11184u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f11170g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f11164a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f11163E;
    }

    @Override // F.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f11172i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f11171h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f11166c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f11178o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f11168e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f11169f;
        return charSequence != null ? charSequence : this.f11168e;
    }

    @Override // F.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f11182s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return "";
        }
        Resources resources = this.f11177n.u().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f11177n.u()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(p098h.h.f29020m));
        }
        int i10 = this.f11177n.G() ? this.f11174k : this.f11172i;
        d(sb2, i10, 65536, resources.getString(p098h.h.f29016i));
        d(sb2, i10, 4096, resources.getString(p098h.h.f29012e));
        d(sb2, i10, 2, resources.getString(p098h.h.f29011d));
        d(sb2, i10, 1, resources.getString(p098h.h.f29017j));
        d(sb2, i10, 4, resources.getString(p098h.h.f29019l));
        d(sb2, i10, 8, resources.getString(p098h.h.f29015h));
        if (cG == '\b') {
            sb2.append(resources.getString(p098h.h.f29013f));
        } else if (cG == '\n') {
            sb2.append(resources.getString(p098h.h.f29014g));
        } else if (cG != ' ') {
            sb2.append(cG);
        } else {
            sb2.append(resources.getString(p098h.h.f29018k));
        }
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f11178o != null;
    }

    CharSequence i(n.a aVar) {
        return (aVar == null || !aVar.e()) ? getTitle() : getTitleCondensed();
    }

    @Override // F.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f11162D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f11188y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f11188y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f11188y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC1098b abstractC1098b = this.f11160B;
        if (abstractC1098b == null || !abstractC1098b.f()) {
            return (this.f11188y & 8) == 0;
        }
        return (this.f11188y & 8) == 0 && this.f11160B.b();
    }

    public boolean j() {
        AbstractC1098b abstractC1098b;
        if ((this.f11189z & 8) != 0) {
            if (this.f11159A == null && (abstractC1098b = this.f11160B) != null) {
                this.f11159A = abstractC1098b.c(this);
            }
            if (this.f11159A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f11180q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        g gVar = this.f11177n;
        if (gVar.h(gVar, this)) {
            return true;
        }
        Runnable runnable = this.f11179p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f11170g != null) {
            try {
                this.f11177n.u().startActivity(this.f11170g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        AbstractC1098b abstractC1098b = this.f11160B;
        return abstractC1098b != null && abstractC1098b.d();
    }

    public boolean l() {
        return (this.f11188y & 32) == 32;
    }

    public boolean m() {
        return (this.f11188y & 4) != 0;
    }

    public boolean n() {
        return (this.f11189z & 1) == 1;
    }

    public boolean o() {
        return (this.f11189z & 2) == 2;
    }

    @Override // F.b, android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public F.b setActionView(int i10) {
        Context contextU = this.f11177n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i10, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // F.b, android.view.MenuItem
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public F.b setActionView(View view) {
        int i10;
        this.f11159A = view;
        this.f11160B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f11164a) > 0) {
            view.setId(i10);
        }
        this.f11177n.I(this);
        return this;
    }

    public void r(boolean z10) {
        this.f11162D = z10;
        this.f11177n.K(false);
    }

    void s(boolean z10) {
        int i10 = this.f11188y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f11188y = i11;
        if (i10 != i11) {
            this.f11177n.K(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f11173j == c10) {
            return this;
        }
        this.f11173j = Character.toLowerCase(c10);
        this.f11177n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f11188y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f11188y = i11;
        if (i10 != i11) {
            this.f11177n.K(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f11188y & 4) != 0) {
            this.f11177n.T(this);
            return this;
        }
        s(z10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f11188y |= 16;
        } else {
            this.f11188y &= -17;
        }
        this.f11177n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f11176m = 0;
        this.f11175l = drawable;
        this.f11187x = true;
        this.f11177n.K(false);
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f11183t = colorStateList;
        this.f11185v = true;
        this.f11187x = true;
        this.f11177n.K(false);
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f11184u = mode;
        this.f11186w = true;
        this.f11187x = true;
        this.f11177n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f11170g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f11171h == c10) {
            return this;
        }
        this.f11171h = c10;
        this.f11177n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f11161C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f11180q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f11171h = c10;
        this.f11173j = Character.toLowerCase(c11);
        this.f11177n.K(false);
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f11189z = i10;
        this.f11177n.I(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f11168e = charSequence;
        this.f11177n.K(false);
        r rVar = this.f11178o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f11169f = charSequence;
        this.f11177n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f11177n.J(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f11188y = (z10 ? 4 : 0) | (this.f11188y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f11168e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        if (z10) {
            this.f11188y |= 32;
        } else {
            this.f11188y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f11163E = contextMenuInfo;
    }

    @Override // F.b, android.view.MenuItem
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public F.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(r rVar) {
        this.f11178o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z10) {
        int i10 = this.f11188y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f11188y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f11177n.A();
    }

    @Override // android.view.MenuItem
    public F.b setContentDescription(CharSequence charSequence) {
        this.f11181r = charSequence;
        this.f11177n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public F.b setTooltipText(CharSequence charSequence) {
        this.f11182s = charSequence;
        this.f11177n.K(false);
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f11173j == c10 && this.f11174k == i10) {
            return this;
        }
        this.f11173j = Character.toLowerCase(c10);
        this.f11174k = KeyEvent.normalizeMetaState(i10);
        this.f11177n.K(false);
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f11171h == c10 && this.f11172i == i10) {
            return this;
        }
        this.f11171h = c10;
        this.f11172i = KeyEvent.normalizeMetaState(i10);
        this.f11177n.K(false);
        return this;
    }

    @Override // F.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f11171h = c10;
        this.f11172i = KeyEvent.normalizeMetaState(i10);
        this.f11173j = Character.toLowerCase(c11);
        this.f11174k = KeyEvent.normalizeMetaState(i11);
        this.f11177n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f11175l = null;
        this.f11176m = i10;
        this.f11187x = true;
        this.f11177n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f11177n.u().getString(i10));
    }
}
