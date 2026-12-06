package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AbstractC1068a;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1131s;
import androidx.core.view.AbstractC1137v;
import androidx.core.view.C1145z;
import androidx.core.view.InterfaceC1139w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC1139w {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private ColorStateList f11547A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private boolean f11548B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f11549C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final ArrayList f11550D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final ArrayList f11551E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final int[] f11552F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final C1145z f11553G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private ArrayList f11554H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    h f11555I;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private final ActionMenuView.e f11556Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private k0 f11557R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private C1073c f11558S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private f f11559T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private androidx.appcompat.view.menu.m.a f11560U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    androidx.appcompat.view.menu.g.a f11561V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private boolean f11562W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ActionMenuView f11563a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private OnBackInvokedCallback f11564a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f11565b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private OnBackInvokedDispatcher f11566b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f11567c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f11568c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageButton f11569d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final Runnable f11570d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f11571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f11572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f11573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ImageButton f11574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View f11575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Context f11576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f11577k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11578l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11579m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f11580n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11581o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11582p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11583q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11584r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11585s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Y f11586t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f11587u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f11588v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f11589w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f11590x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f11591y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f11592z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f11553G.h(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.f11555I;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.Q();
        }
    }

    class c implements androidx.appcompat.view.menu.g.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            androidx.appcompat.view.menu.g.a aVar = Toolbar.this.f11561V;
            return aVar != null && aVar.a(gVar, menuItem);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (!Toolbar.this.f11563a.J()) {
                Toolbar.this.f11553G.i(gVar);
            }
            androidx.appcompat.view.menu.g.a aVar = Toolbar.this.f11561V;
            if (aVar != null) {
                aVar.b(gVar);
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    static class e {
        static OnBackInvokedDispatcher a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.j0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        static void c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        static void d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class f implements androidx.appcompat.view.menu.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.appcompat.view.menu.g f11597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.i f11598b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.m
        public void a(androidx.appcompat.view.menu.g gVar, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean b(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f11574h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f11574h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f11574h);
            }
            Toolbar.this.f11575i = iVar.getActionView();
            this.f11598b = iVar;
            ViewParent parent2 = Toolbar.this.f11575i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f11575i);
                }
                g gVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                gVarGenerateDefaultLayoutParams.f10773a = (toolbar4.f11580n & 112) | 8388611;
                gVarGenerateDefaultLayoutParams.f11600b = 2;
                toolbar4.f11575i.setLayoutParams(gVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f11575i);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            iVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f11575i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).b();
            }
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean d(androidx.appcompat.view.menu.r rVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public void e(boolean z10) {
            if (this.f11598b != null) {
                androidx.appcompat.view.menu.g gVar = this.f11597a;
                if (gVar != null) {
                    int size = gVar.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f11597a.getItem(i10) == this.f11598b) {
                            return;
                        }
                    }
                }
                g(this.f11597a, this.f11598b);
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean f() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean g(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            KeyEvent.Callback callback = Toolbar.this.f11575i;
            if (callback instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) callback).f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f11575i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f11574h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f11575i = null;
            toolbar3.a();
            this.f11598b = null;
            Toolbar.this.requestLayout();
            iVar.r(false);
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public void h(Context context, androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.i iVar;
            androidx.appcompat.view.menu.g gVar2 = this.f11597a;
            if (gVar2 != null && (iVar = this.f11598b) != null) {
                gVar2.f(iVar);
            }
            this.f11597a = gVar;
        }
    }

    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    private int C(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int iMax = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int iQ = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iQ = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void F(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f11553G.f(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f11554H = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.f11570d0);
        post(this.f11570d0);
    }

    private boolean O() {
        if (!this.f11562W) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List list, int i10) {
        boolean z10 = AbstractC1099b0.z(this) == 1;
        int childCount = getChildCount();
        int iB = AbstractC1131s.b(i10, AbstractC1099b0.z(this));
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f11600b == 0 && P(childAt) && p(gVar.f10773a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f11600b == 0 && P(childAt2) && p(gVar2.f10773a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z10) {
        g gVarGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVarGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            gVarGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        }
        gVarGenerateLayoutParams.f11600b = 1;
        if (!z10 || this.f11575i == null) {
            addView(view, gVarGenerateLayoutParams);
        } else {
            view.setLayoutParams(gVarGenerateLayoutParams);
            this.f11551E.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f11586t == null) {
            this.f11586t = new Y();
        }
    }

    private void i() {
        if (this.f11571e == null) {
            this.f11571e = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f11563a.N() == null) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f11563a.getMenu();
            if (this.f11559T == null) {
                this.f11559T = new f();
            }
            this.f11563a.setExpandedActionViewsExclusive(true);
            gVar.c(this.f11559T, this.f11576j);
            R();
        }
    }

    private void k() {
        if (this.f11563a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f11563a = actionMenuView;
            actionMenuView.setPopupTheme(this.f11577k);
            this.f11563a.setOnMenuItemClickListener(this.f11556Q);
            this.f11563a.O(this.f11560U, new c());
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f10773a = (this.f11580n & 112) | 8388613;
            this.f11563a.setLayoutParams(gVarGenerateDefaultLayoutParams);
            c(this.f11563a, false);
        }
    }

    private void l() {
        if (this.f11569d == null) {
            this.f11569d = new C1086p(getContext(), null, p098h.a.f28850K);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f10773a = (this.f11580n & 112) | 8388611;
            this.f11569d.setLayoutParams(gVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i10) {
        int iZ = AbstractC1099b0.z(this);
        int iB = AbstractC1131s.b(i10, iZ) & 7;
        if (iB == 1 || iB == 3 || iB == 5) {
            return iB;
        }
        return iZ == 1 ? 5 : 3;
    }

    private int q(View view, int i10) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iR = r(gVar.f10773a);
        if (iR == 48) {
            return getPaddingTop() - i11;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f11589w & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return AbstractC1137v.b(marginLayoutParams) + AbstractC1137v.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = (View) list.get(i12);
            g gVar = (g) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.f11551E.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f11563a;
        return actionMenuView != null && actionMenuView.I();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f11563a;
        return actionMenuView != null && actionMenuView.J();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f11600b != 2 && childAt != this.f11563a) {
                removeViewAt(childCount);
                this.f11551E.add(childAt);
            }
        }
    }

    public void J(int i10, int i11) {
        h();
        this.f11586t.g(i10, i11);
    }

    public void K(androidx.appcompat.view.menu.g gVar, C1073c c1073c) {
        if (gVar == null && this.f11563a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.g gVarN = this.f11563a.N();
        if (gVarN == gVar) {
            return;
        }
        if (gVarN != null) {
            gVarN.O(this.f11558S);
            gVarN.O(this.f11559T);
        }
        if (this.f11559T == null) {
            this.f11559T = new f();
        }
        c1073c.G(true);
        if (gVar != null) {
            gVar.c(c1073c, this.f11576j);
            gVar.c(this.f11559T, this.f11576j);
        } else {
            c1073c.h(this.f11576j, null);
            this.f11559T.h(this.f11576j, null);
            c1073c.e(true);
            this.f11559T.e(true);
        }
        this.f11563a.setPopupTheme(this.f11577k);
        this.f11563a.setPresenter(c1073c);
        this.f11558S = c1073c;
        R();
    }

    public void L(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f11560U = aVar;
        this.f11561V = aVar2;
        ActionMenuView actionMenuView = this.f11563a;
        if (actionMenuView != null) {
            actionMenuView.O(aVar, aVar2);
        }
    }

    public void M(Context context, int i10) {
        this.f11579m = i10;
        TextView textView = this.f11567c;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void N(Context context, int i10) {
        this.f11578l = i10;
        TextView textView = this.f11565b;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f11563a;
        return actionMenuView != null && actionMenuView.P();
    }

    void R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = e.a(this);
            boolean z10 = v() && onBackInvokedDispatcherA != null && AbstractC1099b0.R(this) && this.f11568c0;
            if (z10 && this.f11566b0 == null) {
                if (this.f11564a0 == null) {
                    this.f11564a0 = e.b(new Runnable() { // from class: androidx.appcompat.widget.h0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f11736a.e();
                        }
                    });
                }
                e.c(onBackInvokedDispatcherA, this.f11564a0);
                this.f11566b0 = onBackInvokedDispatcherA;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f11566b0) == null) {
                return;
            }
            e.d(onBackInvokedDispatcher, this.f11564a0);
            this.f11566b0 = null;
        }
    }

    void a() {
        for (int size = this.f11551E.size() - 1; size >= 0; size--) {
            addView((View) this.f11551E.get(size));
        }
        this.f11551E.clear();
    }

    @Override // androidx.core.view.InterfaceC1139w
    public void addMenuProvider(androidx.core.view.B b10) {
        this.f11553G.c(b10);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f11563a) != null && actionMenuView.K();
    }

    public void e() {
        f fVar = this.f11559T;
        androidx.appcompat.view.menu.i iVar = fVar == null ? null : fVar.f11598b;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f11563a;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    void g() {
        if (this.f11574h == null) {
            C1086p c1086p = new C1086p(getContext(), null, p098h.a.f28850K);
            this.f11574h = c1086p;
            c1086p.setImageDrawable(this.f11572f);
            this.f11574h.setContentDescription(this.f11573g);
            g gVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            gVarGenerateDefaultLayoutParams.f10773a = (this.f11580n & 112) | 8388611;
            gVarGenerateDefaultLayoutParams.f11600b = 2;
            this.f11574h.setLayoutParams(gVarGenerateDefaultLayoutParams);
            this.f11574h.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f11574h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f11574h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        Y y10 = this.f11586t;
        if (y10 != null) {
            return y10.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f11588v;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        Y y10 = this.f11586t;
        if (y10 != null) {
            return y10.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        Y y10 = this.f11586t;
        if (y10 != null) {
            return y10.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        Y y10 = this.f11586t;
        if (y10 != null) {
            return y10.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f11587u;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.g gVarN;
        ActionMenuView actionMenuView = this.f11563a;
        return (actionMenuView == null || (gVarN = actionMenuView.N()) == null || !gVarN.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f11588v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return AbstractC1099b0.z(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return AbstractC1099b0.z(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f11587u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f11571e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f11571e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f11563a.getMenu();
    }

    View getNavButtonView() {
        return this.f11569d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f11569d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f11569d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C1073c getOuterActionMenuPresenter() {
        return this.f11558S;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f11563a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f11576j;
    }

    public int getPopupTheme() {
        return this.f11577k;
    }

    public CharSequence getSubtitle() {
        return this.f11591y;
    }

    final TextView getSubtitleTextView() {
        return this.f11567c;
    }

    public CharSequence getTitle() {
        return this.f11590x;
    }

    public int getTitleMarginBottom() {
        return this.f11585s;
    }

    public int getTitleMarginEnd() {
        return this.f11583q;
    }

    public int getTitleMarginStart() {
        return this.f11582p;
    }

    public int getTitleMarginTop() {
        return this.f11584r;
    }

    final TextView getTitleTextView() {
        return this.f11565b;
    }

    public I getWrapper() {
        if (this.f11557R == null) {
            this.f11557R = new k0(this, true);
        }
        return this.f11557R;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof AbstractC1068a.C0218a) {
            return new g((AbstractC1068a.C0218a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f11570d0);
        R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f11549C = false;
        }
        if (!this.f11549C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f11549C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f11549C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0281  */
    /* JADX WARN: Code duplicated, block: B:102:0x0284  */
    /* JADX WARN: Code duplicated, block: B:105:0x0298 A[LOOP:0: B:104:0x0296->B:105:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b6 A[LOOP:1: B:107:0x02b4->B:108:0x02b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ed A[LOOP:2: B:116:0x02eb->B:117:0x02ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0225  */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    /* JADX WARN: Code duplicated, block: B:97:0x025c  */
    /* JADX WARN: Code duplicated, block: B:99:0x025f  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iC;
        int iD;
        int iMax;
        int iMin;
        boolean zP;
        boolean zP2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        g gVar;
        g gVar2;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int iMax2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int size;
        int iC2;
        int i29;
        int size2;
        int i30;
        int i31;
        int i32;
        int size3;
        boolean z12 = AbstractC1099b0.z(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i33 = width - paddingRight;
        int[] iArr = this.f11552F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iA = AbstractC1099b0.A(this);
        int iMin2 = iA >= 0 ? Math.min(iA, i13 - i11) : 0;
        if (P(this.f11569d)) {
            if (z12) {
                iD = D(this.f11569d, i33, iArr, iMin2);
                iC = paddingLeft;
            } else {
                iC = C(this.f11569d, paddingLeft, iArr, iMin2);
            }
            if (P(this.f11574h)) {
                if (z12) {
                    iD = D(this.f11574h, iD, iArr, iMin2);
                } else {
                    iC = C(this.f11574h, iC, iArr, iMin2);
                }
            }
            if (P(this.f11563a)) {
                if (z12) {
                    iC = C(this.f11563a, iC, iArr, iMin2);
                } else {
                    iD = D(this.f11563a, iD, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iC);
            iArr[1] = Math.max(0, currentContentInsetRight - (i33 - iD));
            iMax = Math.max(iC, currentContentInsetLeft);
            iMin = Math.min(iD, i33 - currentContentInsetRight);
            if (P(this.f11575i)) {
                if (z12) {
                    iMin = D(this.f11575i, iMin, iArr, iMin2);
                } else {
                    iMax = C(this.f11575i, iMax, iArr, iMin2);
                }
            }
            if (P(this.f11571e)) {
                if (z12) {
                    iMin = D(this.f11571e, iMin, iArr, iMin2);
                } else {
                    iMax = C(this.f11571e, iMax, iArr, iMin2);
                }
            }
            zP = P(this.f11565b);
            zP2 = P(this.f11567c);
            if (zP) {
                g gVar3 = (g) this.f11565b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) gVar3).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar3).topMargin + this.f11565b.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zP2) {
                g gVar4 = (g) this.f11567c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) gVar4).topMargin + this.f11567c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar4).bottomMargin;
            }
            if (!zP || zP2) {
                if (zP) {
                    textView = this.f11565b;
                } else {
                    textView = this.f11567c;
                }
                if (zP2) {
                    textView2 = this.f11567c;
                } else {
                    textView2 = this.f11565b;
                }
                gVar = (g) textView.getLayoutParams();
                gVar2 = (g) textView2.getLayoutParams();
                i14 = measuredHeight;
                z11 = (!zP && this.f11565b.getMeasuredWidth() > 0) || (zP2 && this.f11567c.getMeasuredWidth() > 0);
                i15 = this.f11589w & 112;
                i16 = iMax;
                if (i15 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11584r;
                } else if (i15 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                    i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                    i25 = this.f11584r;
                    if (iMax2 < i24 + i25) {
                        iMax2 = i24 + i25;
                    } else {
                        i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                        i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                        i28 = this.f11585s;
                        if (i26 < i27 + i28) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f11585s) - i14;
                }
                if (z12) {
                    if (z11) {
                        i21 = this.f11582p;
                    } else {
                        i21 = 0;
                    }
                    int i34 = i21 - iArr[1];
                    iMin -= Math.max(0, i34);
                    iArr[1] = Math.max(0, -i34);
                    if (zP) {
                        g gVar5 = (g) this.f11565b.getLayoutParams();
                        int measuredWidth = iMin - this.f11565b.getMeasuredWidth();
                        int measuredHeight2 = this.f11565b.getMeasuredHeight() + paddingTop;
                        this.f11565b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i22 = measuredWidth - this.f11583q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) gVar5).bottomMargin;
                    } else {
                        i22 = iMin;
                    }
                    if (zP2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11567c.getLayoutParams())).topMargin;
                        this.f11567c.layout(iMin - this.f11567c.getMeasuredWidth(), i35, iMin, this.f11567c.getMeasuredHeight() + i35);
                        i23 = iMin - this.f11583q;
                    } else {
                        i23 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i22, i23);
                    }
                    iMax = i16;
                    i18 = 0;
                } else {
                    if (z11) {
                        i17 = this.f11582p;
                    } else {
                        i17 = 0;
                    }
                    i18 = 0;
                    int i36 = i17 - iArr[0];
                    iMax = i16 + Math.max(0, i36);
                    iArr[0] = Math.max(0, -i36);
                    if (zP) {
                        g gVar6 = (g) this.f11565b.getLayoutParams();
                        int measuredWidth2 = this.f11565b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f11565b.getMeasuredHeight() + paddingTop;
                        this.f11565b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i19 = measuredWidth2 + this.f11583q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) gVar6).bottomMargin;
                    } else {
                        i19 = iMax;
                    }
                    if (zP2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11567c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f11567c.getMeasuredWidth() + iMax;
                        this.f11567c.layout(iMax, i37, measuredWidth3, this.f11567c.getMeasuredHeight() + i37);
                        i20 = measuredWidth3 + this.f11583q;
                    } else {
                        i20 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i19, i20);
                    }
                }
            } else {
                i18 = 0;
            }
            b(this.f11550D, 3);
            size = this.f11550D.size();
            iC2 = iMax;
            for (i29 = i18; i29 < size; i29++) {
                iC2 = C((View) this.f11550D.get(i29), iC2, iArr, iMin2);
            }
            b(this.f11550D, 5);
            size2 = this.f11550D.size();
            for (i30 = i18; i30 < size2; i30++) {
                iMin = D((View) this.f11550D.get(i30), iMin, iArr, iMin2);
            }
            b(this.f11550D, 1);
            int iU = u(this.f11550D, iArr);
            i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iU / 2);
            i32 = iU + i31;
            if (i31 >= iC2) {
                if (i32 > iMin) {
                    iC2 = i31 - (i32 - iMin);
                } else {
                    iC2 = i31;
                }
            }
            size3 = this.f11550D.size();
            while (i18 < size3) {
                iC2 = C((View) this.f11550D.get(i18), iC2, iArr, iMin2);
                i18++;
            }
            this.f11550D.clear();
        }
        iC = paddingLeft;
        iD = i33;
        if (P(this.f11574h)) {
            if (z12) {
                iD = D(this.f11574h, iD, iArr, iMin2);
            } else {
                iC = C(this.f11574h, iC, iArr, iMin2);
            }
        }
        if (P(this.f11563a)) {
            if (z12) {
                iC = C(this.f11563a, iC, iArr, iMin2);
            } else {
                iD = D(this.f11563a, iD, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iC);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i33 - iD));
        iMax = Math.max(iC, currentContentInsetLeft2);
        iMin = Math.min(iD, i33 - currentContentInsetRight2);
        if (P(this.f11575i)) {
            if (z12) {
                iMin = D(this.f11575i, iMin, iArr, iMin2);
            } else {
                iMax = C(this.f11575i, iMax, iArr, iMin2);
            }
        }
        if (P(this.f11571e)) {
            if (z12) {
                iMin = D(this.f11571e, iMin, iArr, iMin2);
            } else {
                iMax = C(this.f11571e, iMax, iArr, iMin2);
            }
        }
        zP = P(this.f11565b);
        zP2 = P(this.f11567c);
        if (zP) {
            g gVar7 = (g) this.f11565b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) gVar7).bottomMargin + ((ViewGroup.MarginLayoutParams) gVar7).topMargin + this.f11565b.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zP2) {
            g gVar8 = (g) this.f11567c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) gVar8).topMargin + this.f11567c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) gVar8).bottomMargin;
        }
        if (zP) {
            if (zP) {
                textView = this.f11565b;
            } else {
                textView = this.f11567c;
            }
            if (zP2) {
                textView2 = this.f11567c;
            } else {
                textView2 = this.f11565b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zP) {
            }
            i15 = this.f11589w & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11584r;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i25 = this.f11584r;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i28 = this.f11585s;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f11585s) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f11582p;
                } else {
                    i21 = 0;
                }
                int i38 = i21 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zP) {
                    g gVar9 = (g) this.f11565b.getLayoutParams();
                    int measuredWidth4 = iMin - this.f11565b.getMeasuredWidth();
                    int measuredHeight4 = this.f11565b.getMeasuredHeight() + paddingTop;
                    this.f11565b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i22 = measuredWidth4 - this.f11583q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) gVar9).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zP2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11567c.getLayoutParams())).topMargin;
                    this.f11567c.layout(iMin - this.f11567c.getMeasuredWidth(), i39, iMin, this.f11567c.getMeasuredHeight() + i39);
                    i23 = iMin - this.f11583q;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f11582p;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i310 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i310);
                iArr[0] = Math.max(0, -i310);
                if (zP) {
                    g gVar10 = (g) this.f11565b.getLayoutParams();
                    int measuredWidth5 = this.f11565b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f11565b.getMeasuredHeight() + paddingTop;
                    this.f11565b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i19 = measuredWidth5 + this.f11583q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) gVar10).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zP2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11567c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f11567c.getMeasuredWidth() + iMax;
                    this.f11567c.layout(iMax, i311, measuredWidth6, this.f11567c.getMeasuredHeight() + i311);
                    i20 = measuredWidth6 + this.f11583q;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        } else {
            if (zP) {
                textView = this.f11565b;
            } else {
                textView = this.f11567c;
            }
            if (zP2) {
                textView2 = this.f11567c;
            } else {
                textView2 = this.f11565b;
            }
            gVar = (g) textView.getLayoutParams();
            gVar2 = (g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zP) {
            }
            i15 = this.f11589w & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) gVar).topMargin + this.f11584r;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                i25 = this.f11584r;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    i28 = this.f11585s;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) gVar2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) gVar2).bottomMargin) - this.f11585s) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f11582p;
                } else {
                    i21 = 0;
                }
                int i312 = i21 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zP) {
                    g gVar11 = (g) this.f11565b.getLayoutParams();
                    int measuredWidth7 = iMin - this.f11565b.getMeasuredWidth();
                    int measuredHeight6 = this.f11565b.getMeasuredHeight() + paddingTop;
                    this.f11565b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i22 = measuredWidth7 - this.f11583q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) gVar11).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zP2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11567c.getLayoutParams())).topMargin;
                    this.f11567c.layout(iMin - this.f11567c.getMeasuredWidth(), i313, iMin, this.f11567c.getMeasuredHeight() + i313);
                    i23 = iMin - this.f11583q;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f11582p;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i314 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i314);
                iArr[0] = Math.max(0, -i314);
                if (zP) {
                    g gVar12 = (g) this.f11565b.getLayoutParams();
                    int measuredWidth8 = this.f11565b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f11565b.getMeasuredHeight() + paddingTop;
                    this.f11565b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i19 = measuredWidth8 + this.f11583q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) gVar12).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zP2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((g) this.f11567c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f11567c.getMeasuredWidth() + iMax;
                    this.f11567c.layout(iMax, i315, measuredWidth9, this.f11567c.getMeasuredHeight() + i315);
                    i20 = measuredWidth9 + this.f11583q;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        }
        b(this.f11550D, 3);
        size = this.f11550D.size();
        iC2 = iMax;
        while (i29 < size) {
            iC2 = C((View) this.f11550D.get(i29), iC2, iArr, iMin2);
        }
        b(this.f11550D, 5);
        size2 = this.f11550D.size();
        while (i30 < size2) {
            iMin = D((View) this.f11550D.get(i30), iMin, iArr, iMin2);
        }
        b(this.f11550D, 1);
        int iU2 = u(this.f11550D, iArr);
        i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iU2 / 2);
        i32 = iU2 + i31;
        if (i31 >= iC2) {
            if (i32 > iMin) {
                iC2 = i31 - (i32 - iMin);
            } else {
                iC2 = i31;
            }
        }
        size3 = this.f11550D.size();
        while (i18 < size3) {
            iC2 = C((View) this.f11550D.get(i18), iC2, iArr, iMin2);
            i18++;
        }
        this.f11550D.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f11552F;
        boolean zB = r0.b(this);
        int i12 = !zB ? 1 : 0;
        if (P(this.f11569d)) {
            F(this.f11569d, i10, 0, i11, 0, this.f11581o);
            measuredWidth = this.f11569d.getMeasuredWidth() + s(this.f11569d);
            iMax = Math.max(0, this.f11569d.getMeasuredHeight() + t(this.f11569d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f11569d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (P(this.f11574h)) {
            F(this.f11574h, i10, 0, i11, 0, this.f11581o);
            measuredWidth = this.f11574h.getMeasuredWidth() + s(this.f11574h);
            iMax = Math.max(iMax, this.f11574h.getMeasuredHeight() + t(this.f11574h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f11574h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (P(this.f11563a)) {
            F(this.f11563a, i10, iMax3, i11, 0, this.f11581o);
            measuredWidth2 = this.f11563a.getMeasuredWidth() + s(this.f11563a);
            iMax = Math.max(iMax, this.f11563a.getMeasuredHeight() + t(this.f11563a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f11563a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i12] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (P(this.f11575i)) {
            iArr = iArr2;
            iMax4 += E(this.f11575i, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f11575i.getMeasuredHeight() + t(this.f11575i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f11575i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (P(this.f11571e)) {
            iMax4 += E(this.f11571e, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f11571e.getMeasuredHeight() + t(this.f11571e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f11571e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((g) childAt.getLayoutParams()).f11600b == 0 && P(childAt)) {
                iMax4 += E(childAt, i10, iMax4, i11, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i14 = iMax4;
        int i15 = this.f11584r + this.f11585s;
        int i16 = this.f11582p + this.f11583q;
        if (P(this.f11565b)) {
            E(this.f11565b, i10, i14 + i16, i11, i15, iArr);
            int measuredWidth3 = this.f11565b.getMeasuredWidth() + s(this.f11565b);
            int measuredHeight2 = this.f11565b.getMeasuredHeight() + t(this.f11565b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f11565b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (P(this.f11567c)) {
            iMax2 = Math.max(iMax2, E(this.f11567c, i10, i14 + i16, i11, i15 + measuredHeight, iArr));
            measuredHeight += this.f11567c.getMeasuredHeight() + t(this.f11567c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f11567c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i14 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), O() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.d());
        ActionMenuView actionMenuView = this.f11563a;
        androidx.appcompat.view.menu.g gVarN = actionMenuView != null ? actionMenuView.N() : null;
        int i10 = iVar.f11601c;
        if (i10 != 0 && this.f11559T != null && gVarN != null && (menuItemFindItem = gVarN.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (iVar.f11602d) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        h();
        this.f11586t.f(i10 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.i iVar;
        i iVar2 = new i(super.onSaveInstanceState());
        f fVar = this.f11559T;
        if (fVar != null && (iVar = fVar.f11598b) != null) {
            iVar2.f11601c = iVar.getItemId();
        }
        iVar2.f11602d = B();
        return iVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f11548B = false;
        }
        if (!this.f11548B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f11548B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f11548B = false;
        }
        return true;
    }

    @Override // androidx.core.view.InterfaceC1139w
    public void removeMenuProvider(androidx.core.view.B b10) {
        this.f11553G.j(b10);
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f11568c0 != z10) {
            this.f11568c0 = z10;
            R();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(p112i.a.b(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f11562W = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = androidx.customview.widget.a.INVALID_ID;
        }
        if (i10 != this.f11588v) {
            this.f11588v = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = androidx.customview.widget.a.INVALID_ID;
        }
        if (i10 != this.f11587u) {
            this.f11587u = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(p112i.a.b(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(p112i.a.b(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f11569d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.f11555I = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f11563a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f11577k != i10) {
            this.f11577k = i10;
            if (i10 == 0) {
                this.f11576j = getContext();
            } else {
                this.f11576j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f11585s = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f11583q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f11582p = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f11584r = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public boolean v() {
        f fVar = this.f11559T;
        return (fVar == null || fVar.f11598b == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f11563a;
        return actionMenuView != null && actionMenuView.H();
    }

    public void x(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public void y() {
        Iterator it = this.f11554H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        G();
    }

    public static class g extends AbstractC1068a.C0218a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11600b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f11600b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i10, int i11) {
            super(i10, i11);
            this.f11600b = 0;
            this.f10773a = 8388627;
        }

        public g(g gVar) {
            super((AbstractC1068a.C0218a) gVar);
            this.f11600b = 0;
            this.f11600b = gVar.f11600b;
        }

        public g(AbstractC1068a.C0218a c0218a) {
            super(c0218a);
            this.f11600b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f11600b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f11600b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28851L);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f11574h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f11574h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f11574h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f11572f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f11571e)) {
                c(this.f11571e, true);
            }
        } else {
            ImageView imageView = this.f11571e;
            if (imageView != null && z(imageView)) {
                removeView(this.f11571e);
                this.f11551E.remove(this.f11571e);
            }
        }
        ImageView imageView2 = this.f11571e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f11571e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f11569d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            l0.a(this.f11569d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f11569d)) {
                c(this.f11569d, true);
            }
        } else {
            ImageButton imageButton = this.f11569d;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f11569d);
                this.f11551E.remove(this.f11569d);
            }
        }
        ImageButton imageButton2 = this.f11569d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f11567c;
            if (textView != null && z(textView)) {
                removeView(this.f11567c);
                this.f11551E.remove(this.f11567c);
            }
        } else {
            if (this.f11567c == null) {
                Context context = getContext();
                C c10 = new C(context);
                this.f11567c = c10;
                c10.setSingleLine();
                this.f11567c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f11579m;
                if (i10 != 0) {
                    this.f11567c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f11547A;
                if (colorStateList != null) {
                    this.f11567c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f11567c)) {
                c(this.f11567c, true);
            }
        }
        TextView textView2 = this.f11567c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f11591y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f11547A = colorStateList;
        TextView textView = this.f11567c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f11565b;
            if (textView != null && z(textView)) {
                removeView(this.f11565b);
                this.f11551E.remove(this.f11565b);
            }
        } else {
            if (this.f11565b == null) {
                Context context = getContext();
                C c10 = new C(context);
                this.f11565b = c10;
                c10.setSingleLine();
                this.f11565b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f11578l;
                if (i10 != 0) {
                    this.f11565b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f11592z;
                if (colorStateList != null) {
                    this.f11565b.setTextColor(colorStateList);
                }
            }
            if (!z(this.f11565b)) {
                c(this.f11565b, true);
            }
        }
        TextView textView2 = this.f11565b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f11590x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f11592z = colorStateList;
        TextView textView = this.f11565b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class i extends R.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11602d;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f11601c = parcel.readInt();
            this.f11602d = parcel.readInt() != 0;
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f11601c);
            parcel.writeInt(this.f11602d ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11589w = 8388627;
        this.f11550D = new ArrayList();
        this.f11551E = new ArrayList();
        this.f11552F = new int[2];
        this.f11553G = new C1145z(new Runnable() { // from class: androidx.appcompat.widget.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f11743a.y();
            }
        });
        this.f11554H = new ArrayList();
        this.f11556Q = new a();
        this.f11570d0 = new b();
        g0 g0VarV = g0.v(getContext(), attributeSet, p098h.j.f29167d3, i10, 0);
        AbstractC1099b0.l0(this, context, p098h.j.f29167d3, attributeSet, g0VarV.r(), i10, 0);
        this.f11578l = g0VarV.n(p098h.j.f29055F3, 0);
        this.f11579m = g0VarV.n(p098h.j.f29262w3, 0);
        this.f11589w = g0VarV.l(p098h.j.f29172e3, this.f11589w);
        this.f11580n = g0VarV.l(p098h.j.f29177f3, 48);
        int iE = g0VarV.e(p098h.j.f29277z3, 0);
        iE = g0VarV.s(p098h.j.f29050E3) ? g0VarV.e(p098h.j.f29050E3, iE) : iE;
        this.f11585s = iE;
        this.f11584r = iE;
        this.f11583q = iE;
        this.f11582p = iE;
        int iE2 = g0VarV.e(p098h.j.f29040C3, -1);
        if (iE2 >= 0) {
            this.f11582p = iE2;
        }
        int iE3 = g0VarV.e(p098h.j.f29035B3, -1);
        if (iE3 >= 0) {
            this.f11583q = iE3;
        }
        int iE4 = g0VarV.e(p098h.j.f29045D3, -1);
        if (iE4 >= 0) {
            this.f11584r = iE4;
        }
        int iE5 = g0VarV.e(p098h.j.f29030A3, -1);
        if (iE5 >= 0) {
            this.f11585s = iE5;
        }
        this.f11581o = g0VarV.f(p098h.j.f29232q3, -1);
        int iE6 = g0VarV.e(p098h.j.f29212m3, androidx.customview.widget.a.INVALID_ID);
        int iE7 = g0VarV.e(p098h.j.f29192i3, androidx.customview.widget.a.INVALID_ID);
        int iF = g0VarV.f(p098h.j.f29202k3, 0);
        int iF2 = g0VarV.f(p098h.j.f29207l3, 0);
        h();
        this.f11586t.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f11586t.g(iE6, iE7);
        }
        this.f11587u = g0VarV.e(p098h.j.f29217n3, androidx.customview.widget.a.INVALID_ID);
        this.f11588v = g0VarV.e(p098h.j.f29197j3, androidx.customview.widget.a.INVALID_ID);
        this.f11572f = g0VarV.g(p098h.j.f29187h3);
        this.f11573g = g0VarV.p(p098h.j.f29182g3);
        CharSequence charSequenceP = g0VarV.p(p098h.j.f29272y3);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = g0VarV.p(p098h.j.f29257v3);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f11576j = getContext();
        setPopupTheme(g0VarV.n(p098h.j.f29252u3, 0));
        Drawable drawableG = g0VarV.g(p098h.j.f29247t3);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = g0VarV.p(p098h.j.f29242s3);
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = g0VarV.g(p098h.j.f29222o3);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = g0VarV.p(p098h.j.f29227p3);
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        if (g0VarV.s(p098h.j.f29060G3)) {
            setTitleTextColor(g0VarV.c(p098h.j.f29060G3));
        }
        if (g0VarV.s(p098h.j.f29267x3)) {
            setSubtitleTextColor(g0VarV.c(p098h.j.f29267x3));
        }
        if (g0VarV.s(p098h.j.f29237r3)) {
            x(g0VarV.n(p098h.j.f29237r3, 0));
        }
        g0VarV.w();
    }
}
