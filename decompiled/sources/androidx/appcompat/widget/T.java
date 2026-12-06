package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.core.view.AbstractC1099b0;
import com.facebook.react.uimanager.ViewDefaults;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class T implements androidx.appcompat.view.menu.p {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private static Method f11506G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static Method f11507H;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private Runnable f11508A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final Handler f11509B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Rect f11510C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Rect f11511D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f11512E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    PopupWindow f11513F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f11514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ListAdapter f11515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    O f11516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f11523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11525l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11526m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11527n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f11528o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f11529p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11530q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DataSetObserver f11531r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f11532s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Drawable f11533t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AdapterView.OnItemClickListener f11534u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f11535v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final i f11536w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final h f11537x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final g f11538y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final e f11539z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewR = T.this.r();
            if (viewR == null || viewR.getWindowToken() == null) {
                return;
            }
            T.this.show();
        }
    }

    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            O o10;
            if (i10 == -1 || (o10 = T.this.f11516c) == null) {
                return;
            }
            o10.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    static class c {
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    static class d {
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            T.this.p();
        }
    }

    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (T.this.isShowing()) {
                T.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            T.this.dismiss();
        }
    }

    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || T.this.y() || T.this.f11513F.getContentView() == null) {
                return;
            }
            T t10 = T.this;
            t10.f11509B.removeCallbacks(t10.f11536w);
            T.this.f11536w.run();
        }
    }

    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = T.this.f11513F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < T.this.f11513F.getWidth() && y10 >= 0 && y10 < T.this.f11513F.getHeight()) {
                T t10 = T.this;
                t10.f11509B.postDelayed(t10.f11536w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            T t11 = T.this;
            t11.f11509B.removeCallbacks(t11.f11536w);
            return false;
        }
    }

    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            O o10 = T.this.f11516c;
            if (o10 == null || !AbstractC1099b0.R(o10) || T.this.f11516c.getCount() <= T.this.f11516c.getChildCount()) {
                return;
            }
            int childCount = T.this.f11516c.getChildCount();
            T t10 = T.this;
            if (childCount <= t10.f11528o) {
                t10.f11513F.setInputMethodMode(2);
                T.this.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f11506G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f11507H = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public T(Context context) {
        this(context, null, p098h.a.f28841B);
    }

    private void A() {
        View view = this.f11529p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f11529p);
            }
        }
    }

    private void M(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            d.b(this.f11513F, z10);
            return;
        }
        Method method = f11506G;
        if (method != null) {
            try {
                method.invoke(this.f11513F, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    private int o() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f11516c == null) {
            Context context = this.f11514a;
            this.f11508A = new a();
            O oQ = q(context, !this.f11512E);
            this.f11516c = oQ;
            Drawable drawable = this.f11533t;
            if (drawable != null) {
                oQ.setSelector(drawable);
            }
            this.f11516c.setAdapter(this.f11515b);
            this.f11516c.setOnItemClickListener(this.f11534u);
            this.f11516c.setFocusable(true);
            this.f11516c.setFocusableInTouchMode(true);
            this.f11516c.setOnItemSelectedListener(new b());
            this.f11516c.setOnScrollListener(this.f11538y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f11535v;
            if (onItemSelectedListener != null) {
                this.f11516c.setOnItemSelectedListener(onItemSelectedListener);
            }
            O o10 = this.f11516c;
            View view2 = this.f11529p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f11530q;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(o10, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f11530q);
                } else {
                    linearLayout.addView(o10, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f11518e;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = o10;
            }
            this.f11513F.setContentView(view);
        } else {
            View view3 = this.f11529p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f11513F.getBackground();
        if (background != null) {
            background.getPadding(this.f11510C);
            Rect rect = this.f11510C;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f11522i) {
                this.f11520g = -i14;
            }
        } else {
            this.f11510C.setEmpty();
            i10 = 0;
        }
        int iS = s(r(), this.f11520g, this.f11513F.getInputMethodMode() == 2);
        if (this.f11526m || this.f11517d == -1) {
            return iS + i10;
        }
        int i15 = this.f11518e;
        if (i15 == -2) {
            int i16 = this.f11514a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f11510C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), androidx.customview.widget.a.INVALID_ID);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f11514a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f11510C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iD = this.f11516c.d(iMakeMeasureSpec, 0, -1, iS - measuredHeight, -1);
        if (iD > 0) {
            measuredHeight += i10 + this.f11516c.getPaddingTop() + this.f11516c.getPaddingBottom();
        }
        return iD + measuredHeight;
    }

    private int s(View view, int i10, boolean z10) {
        return c.a(this.f11513F, view, i10, z10);
    }

    public void B(View view) {
        this.f11532s = view;
    }

    public void C(int i10) {
        this.f11513F.setAnimationStyle(i10);
    }

    public void D(int i10) {
        Drawable background = this.f11513F.getBackground();
        if (background == null) {
            P(i10);
            return;
        }
        background.getPadding(this.f11510C);
        Rect rect = this.f11510C;
        this.f11518e = rect.left + rect.right + i10;
    }

    public void E(int i10) {
        this.f11525l = i10;
    }

    public void F(Rect rect) {
        this.f11511D = rect != null ? new Rect(rect) : null;
    }

    public void G(int i10) {
        this.f11513F.setInputMethodMode(i10);
    }

    public void H(boolean z10) {
        this.f11512E = z10;
        this.f11513F.setFocusable(z10);
    }

    public void I(PopupWindow.OnDismissListener onDismissListener) {
        this.f11513F.setOnDismissListener(onDismissListener);
    }

    public void J(AdapterView.OnItemClickListener onItemClickListener) {
        this.f11534u = onItemClickListener;
    }

    public void K(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f11535v = onItemSelectedListener;
    }

    public void L(boolean z10) {
        this.f11524k = true;
        this.f11523j = z10;
    }

    public void N(int i10) {
        this.f11530q = i10;
    }

    public void O(int i10) {
        O o10 = this.f11516c;
        if (!isShowing() || o10 == null) {
            return;
        }
        o10.setListSelectionHidden(false);
        o10.setSelection(i10);
        if (o10.getChoiceMode() != 0) {
            o10.setItemChecked(i10, true);
        }
    }

    public void P(int i10) {
        this.f11518e = i10;
    }

    public int a() {
        return this.f11519f;
    }

    public void c(int i10) {
        this.f11519f = i10;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        this.f11513F.dismiss();
        A();
        this.f11513F.setContentView(null);
        this.f11516c = null;
        this.f11509B.removeCallbacks(this.f11536w);
    }

    public Drawable e() {
        return this.f11513F.getBackground();
    }

    public void g(int i10) {
        this.f11520g = i10;
        this.f11522i = true;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean isShowing() {
        return this.f11513F.isShowing();
    }

    public int j() {
        if (this.f11522i) {
            return this.f11520g;
        }
        return 0;
    }

    public void k(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f11531r;
        if (dataSetObserver == null) {
            this.f11531r = new f();
        } else {
            ListAdapter listAdapter2 = this.f11515b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f11515b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f11531r);
        }
        O o10 = this.f11516c;
        if (o10 != null) {
            o10.setAdapter(this.f11515b);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView m() {
        return this.f11516c;
    }

    public void n(Drawable drawable) {
        this.f11513F.setBackgroundDrawable(drawable);
    }

    public void p() {
        O o10 = this.f11516c;
        if (o10 != null) {
            o10.setListSelectionHidden(true);
            o10.requestLayout();
        }
    }

    O q(Context context, boolean z10) {
        return new O(context, z10);
    }

    public View r() {
        return this.f11532s;
    }

    @Override // androidx.appcompat.view.menu.p
    public void show() {
        int iO = o();
        boolean zY = y();
        androidx.core.widget.h.b(this.f11513F, this.f11521h);
        if (this.f11513F.isShowing()) {
            if (AbstractC1099b0.R(r())) {
                int width = this.f11518e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = r().getWidth();
                }
                int i10 = this.f11517d;
                if (i10 == -1) {
                    if (!zY) {
                        iO = -1;
                    }
                    if (zY) {
                        this.f11513F.setWidth(this.f11518e == -1 ? -1 : 0);
                        this.f11513F.setHeight(0);
                    } else {
                        this.f11513F.setWidth(this.f11518e == -1 ? -1 : 0);
                        this.f11513F.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iO = i10;
                }
                this.f11513F.setOutsideTouchable((this.f11527n || this.f11526m) ? false : true);
                this.f11513F.update(r(), this.f11519f, this.f11520g, width < 0 ? -1 : width, iO < 0 ? -1 : iO);
                return;
            }
            return;
        }
        int width2 = this.f11518e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = r().getWidth();
        }
        int i11 = this.f11517d;
        if (i11 == -1) {
            iO = -1;
        } else if (i11 != -2) {
            iO = i11;
        }
        this.f11513F.setWidth(width2);
        this.f11513F.setHeight(iO);
        M(true);
        this.f11513F.setOutsideTouchable((this.f11527n || this.f11526m) ? false : true);
        this.f11513F.setTouchInterceptor(this.f11537x);
        if (this.f11524k) {
            androidx.core.widget.h.a(this.f11513F, this.f11523j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f11507H;
            if (method != null) {
                try {
                    method.invoke(this.f11513F, this.f11511D);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.a(this.f11513F, this.f11511D);
        }
        androidx.core.widget.h.c(this.f11513F, r(), this.f11519f, this.f11520g, this.f11525l);
        this.f11516c.setSelection(-1);
        if (!this.f11512E || this.f11516c.isInTouchMode()) {
            p();
        }
        if (this.f11512E) {
            return;
        }
        this.f11509B.post(this.f11539z);
    }

    public Object t() {
        if (isShowing()) {
            return this.f11516c.getSelectedItem();
        }
        return null;
    }

    public long u() {
        if (isShowing()) {
            return this.f11516c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int v() {
        if (isShowing()) {
            return this.f11516c.getSelectedItemPosition();
        }
        return -1;
    }

    public View w() {
        if (isShowing()) {
            return this.f11516c.getSelectedView();
        }
        return null;
    }

    public int x() {
        return this.f11518e;
    }

    public boolean y() {
        return this.f11513F.getInputMethodMode() == 2;
    }

    public boolean z() {
        return this.f11512E;
    }

    public T(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public T(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f11517d = -2;
        this.f11518e = -2;
        this.f11521h = 1002;
        this.f11525l = 0;
        this.f11526m = false;
        this.f11527n = false;
        this.f11528o = ViewDefaults.NUMBER_OF_LINES;
        this.f11530q = 0;
        this.f11536w = new i();
        this.f11537x = new h();
        this.f11538y = new g();
        this.f11539z = new e();
        this.f11510C = new Rect();
        this.f11514a = context;
        this.f11509B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p098h.j.f29205l1, i10, i11);
        this.f11519f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p098h.j.f29210m1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(p098h.j.f29215n1, 0);
        this.f11520g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f11522i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C1088s c1088s = new C1088s(context, attributeSet, i10, i11);
        this.f11513F = c1088s;
        c1088s.setInputMethodMode(1);
    }
}
