package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1131s;
import androidx.core.view.F;
import androidx.core.view.G;
import androidx.core.view.H;
import androidx.core.view.I;
import androidx.core.view.L0;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements F, G {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f12631t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final Class[] f12632u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final ThreadLocal f12633v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final Comparator f12634w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final L.e f12635x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f12636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.coordinatorlayout.widget.a f12637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f12638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f12639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f12640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f12641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12643h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f12644i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f12645j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f12646k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g f12647l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f12648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private L0 f12649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f12650o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Drawable f12651p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ViewGroup.OnHierarchyChangeListener f12652q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private I f12653r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final H f12654s;

    class a implements I {
        a() {
        }

        @Override // androidx.core.view.I
        public L0 b(View view, L0 l10) {
            return CoordinatorLayout.this.T(l10);
        }
    }

    public interface b {
        c getBehavior();
    }

    public static abstract class c {
        public c() {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            if (i11 == 0) {
                return z(coordinatorLayout, view, view2, view3, i10);
            }
            return false;
        }

        public void B(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
            if (i10 == 0) {
                B(coordinatorLayout, view, view2);
            }
        }

        public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, View view) {
            return d(coordinatorLayout, view) > 0.0f;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        public float d(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public L0 f(CoordinatorLayout coordinatorLayout, View view, L0 l10) {
            return l10;
        }

        public void g(f fVar) {
        }

        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        public void j() {
        }

        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11, boolean z10) {
            return false;
        }

        public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
            return false;
        }

        public void p(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr) {
        }

        public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            if (i12 == 0) {
                p(coordinatorLayout, view, view2, i10, i11, iArr);
            }
        }

        public void r(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13) {
        }

        public void s(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14) {
            if (i14 == 0) {
                r(coordinatorLayout, view, view2, i10, i11, i12, i13);
            }
        }

        public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            s(coordinatorLayout, view, view2, i10, i11, i12, i13, i14);
        }

        public void u(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10) {
        }

        public void v(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            if (i11 == 0) {
                u(coordinatorLayout, view, view2, view3, i10);
            }
        }

        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            return false;
        }

        public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean z(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10) {
            return false;
        }

        public c(Context context, AttributeSet attributeSet) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    public @interface d {
        Class value();
    }

    private class e implements ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f12652q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.D(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f12652q;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    class g implements ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.D(0);
            return true;
        }
    }

    static class i implements Comparator {
        i() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM = AbstractC1099b0.M(view);
            float fM2 = AbstractC1099b0.M(view2);
            if (fM > fM2) {
                return -1;
            }
            return fM < fM2 ? 1 : 0;
        }
    }

    static {
        Package r10 = CoordinatorLayout.class.getPackage();
        f12631t = r10 != null ? r10.getName() : null;
        f12634w = new i();
        f12632u = new Class[]{Context.class, AttributeSet.class};
        f12633v = new ThreadLocal();
        f12635x = new L.f(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    private MotionEvent A(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        return motionEventObtain;
    }

    private void B(View view, Rect rect, int i10) {
        boolean z10;
        boolean z11;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        if (AbstractC1099b0.S(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c cVarE = fVar.e();
            Rect rectA = a();
            Rect rectA2 = a();
            rectA2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (cVarE == null || !cVarE.b(this, view, rectA)) {
                rectA.set(rectA2);
            } else if (!rectA2.contains(rectA)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectA.toShortString() + " | Bounds:" + rectA2.toShortString());
            }
            L(rectA2);
            if (rectA.isEmpty()) {
                L(rectA);
                return;
            }
            int iB = AbstractC1131s.b(fVar.f12664h, i10);
            boolean z12 = true;
            if ((iB & 48) != 48 || (i15 = (rectA.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f12666j) >= (i16 = rect.top)) {
                z10 = false;
            } else {
                S(view, i16 - i15);
                z10 = true;
            }
            if ((iB & 80) == 80 && (height = ((getHeight() - rectA.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f12666j) < (i14 = rect.bottom)) {
                S(view, height - i14);
                z10 = true;
            }
            if (!z10) {
                S(view, 0);
            }
            if ((iB & 3) != 3 || (i12 = (rectA.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f12665i) >= (i13 = rect.left)) {
                z11 = false;
            } else {
                R(view, i13 - i12);
                z11 = true;
            }
            if ((iB & 5) != 5 || (width = ((getWidth() - rectA.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f12665i) >= (i11 = rect.right)) {
                z12 = z11;
            } else {
                R(view, width - i11);
            }
            if (!z12) {
                R(view, 0);
            }
            L(rectA);
        }
    }

    static c G(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f12631t;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + com.amazon.a.a.o.c.a.b.f17916a + str;
            }
        }
        try {
            ThreadLocal threadLocal = f12633v;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f12632u);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (c) constructor.newInstance(context, attributeSet);
        } catch (Exception e10) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e10);
        }
    }

    private boolean H(c cVar, View view, MotionEvent motionEvent, int i10) {
        if (i10 == 0) {
            return cVar.k(this, view, motionEvent);
        }
        if (i10 == 1) {
            return cVar.D(this, view, motionEvent);
        }
        throw new IllegalArgumentException();
    }

    private boolean I(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f12638c;
        u(list);
        int size = list.size();
        MotionEvent motionEventA = null;
        boolean zH = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) list.get(i11);
            f fVar = (f) view.getLayoutParams();
            c cVarE = fVar.e();
            if (!(zH || z10) || actionMasked == 0) {
                if (!z10 && !zH && cVarE != null && (zH = H(cVarE, view, motionEvent, i10))) {
                    this.f12645j = view;
                    if (actionMasked != 3 && actionMasked != 1) {
                        for (int i12 = 0; i12 < i11; i12++) {
                            View view2 = (View) list.get(i12);
                            c cVarE2 = ((f) view2.getLayoutParams()).e();
                            if (cVarE2 != null) {
                                if (motionEventA == null) {
                                    motionEventA = A(motionEvent);
                                }
                                H(cVarE2, view2, motionEventA, i10);
                            }
                        }
                    }
                }
                boolean zC = fVar.c();
                boolean zH2 = fVar.h(this, view);
                z10 = zH2 && !zC;
                if (zH2 && !z10) {
                    break;
                }
            } else if (cVarE != null) {
                if (motionEventA == null) {
                    motionEventA = A(motionEvent);
                }
                H(cVarE, view, motionEventA, i10);
            }
        }
        list.clear();
        if (motionEventA != null) {
            motionEventA.recycle();
        }
        return zH;
    }

    private void J() {
        this.f12636a.clear();
        this.f12637b.c();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVarT = t(childAt);
            fVarT.d(this, childAt);
            this.f12637b.b(childAt);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i10) {
                    View childAt2 = getChildAt(i11);
                    if (fVarT.b(this, childAt, childAt2)) {
                        if (!this.f12637b.d(childAt2)) {
                            this.f12637b.b(childAt2);
                        }
                        this.f12637b.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f12636a.addAll(this.f12637b.j());
        Collections.reverse(this.f12636a);
    }

    private static void L(Rect rect) {
        rect.setEmpty();
        f12635x.release(rect);
    }

    private void N() {
        View view = this.f12645j;
        if (view != null) {
            c cVarE = ((f) view.getLayoutParams()).e();
            if (cVarE != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                cVarE.D(this, this.f12645j, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.f12645j = null;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ((f) getChildAt(i10).getLayoutParams()).l();
        }
        this.f12642g = false;
    }

    private static int O(int i10) {
        if (i10 == 0) {
            return 17;
        }
        return i10;
    }

    private static int P(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= 8388611;
        }
        return (i10 & 112) == 0 ? i10 | 48 : i10;
    }

    private static int Q(int i10) {
        if (i10 == 0) {
            return 8388661;
        }
        return i10;
    }

    private void R(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f12665i;
        if (i11 != i10) {
            AbstractC1099b0.X(view, i10 - i11);
            fVar.f12665i = i10;
        }
    }

    private void S(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f12666j;
        if (i11 != i10) {
            AbstractC1099b0.Y(view, i10 - i11);
            fVar.f12666j = i10;
        }
    }

    private void U() {
        if (!AbstractC1099b0.w(this)) {
            AbstractC1099b0.B0(this, null);
            return;
        }
        if (this.f12653r == null) {
            this.f12653r = new a();
        }
        AbstractC1099b0.B0(this, this.f12653r);
        setSystemUiVisibility(1280);
    }

    private static Rect a() {
        Rect rect = (Rect) f12635x.acquire();
        return rect == null ? new Rect() : rect;
    }

    private void c() {
        int childCount = getChildCount();
        MotionEvent motionEventObtain = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            c cVarE = ((f) childAt.getLayoutParams()).e();
            if (cVarE != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                cVarE.k(this, childAt, motionEventObtain);
            }
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
    }

    private static int d(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    private void e(f fVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    private L0 f(L0 l10) {
        c cVarE;
        if (l10.o()) {
            return l10;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (AbstractC1099b0.w(childAt) && (cVarE = ((f) childAt.getLayoutParams()).e()) != null) {
                l10 = cVarE.f(this, childAt, l10);
                if (l10.o()) {
                    return l10;
                }
            }
        }
        return l10;
    }

    private void q(int i10, Rect rect, Rect rect2, f fVar, int i11, int i12) {
        int iWidth;
        int iHeight;
        int iB = AbstractC1131s.b(O(fVar.f12659c), i10);
        int iB2 = AbstractC1131s.b(P(fVar.f12660d), i10);
        int i13 = iB & 7;
        int i14 = iB & 112;
        int i15 = iB2 & 7;
        int i16 = iB2 & 112;
        if (i15 != 1) {
            iWidth = i15 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i16 != 16) {
            iHeight = i16 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i13 == 1) {
            iWidth -= i11 / 2;
        } else if (i13 != 5) {
            iWidth -= i11;
        }
        if (i14 == 16) {
            iHeight -= i12 / 2;
        } else if (i14 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    private int r(int i10) {
        int[] iArr = this.f12644i;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i10);
            return 0;
        }
        if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i10 + " out of range for " + this);
        return 0;
    }

    private void u(List list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        Comparator comparator = f12634w;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    private boolean v(View view) {
        return this.f12637b.k(view);
    }

    private void x(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        Rect rectA = a();
        rectA.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f12649n != null && AbstractC1099b0.w(this) && !AbstractC1099b0.w(view)) {
            rectA.left += this.f12649n.j();
            rectA.top += this.f12649n.l();
            rectA.right -= this.f12649n.k();
            rectA.bottom -= this.f12649n.i();
        }
        Rect rectA2 = a();
        AbstractC1131s.a(P(fVar.f12659c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectA, rectA2, i10);
        view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        L(rectA);
        L(rectA2);
    }

    private void y(View view, View view2, int i10) {
        Rect rectA = a();
        Rect rectA2 = a();
        try {
            o(view2, rectA);
            p(view, i10, rectA, rectA2);
            view.layout(rectA2.left, rectA2.top, rectA2.right, rectA2.bottom);
        } finally {
            L(rectA);
            L(rectA2);
        }
    }

    private void z(View view, int i10, int i11) {
        int i12;
        f fVar = (f) view.getLayoutParams();
        int iB = AbstractC1131s.b(Q(fVar.f12659c), i11);
        int i13 = iB & 7;
        int i14 = iB & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i11 == 1) {
            i10 = width - i10;
        }
        int iR = r(i10) - measuredWidth;
        if (i13 == 1) {
            iR += measuredWidth / 2;
        } else if (i13 == 5) {
            iR += measuredWidth;
        }
        if (i14 != 16) {
            i12 = i14 != 80 ? 0 : measuredHeight;
        } else {
            i12 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(iR, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    void C(View view, int i10) {
        c cVarE;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f12667k != null) {
            Rect rectA = a();
            Rect rectA2 = a();
            Rect rectA3 = a();
            o(fVar.f12667k, rectA);
            l(view, false, rectA2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            q(i10, rectA, rectA3, fVar, measuredWidth, measuredHeight);
            boolean z10 = (rectA3.left == rectA2.left && rectA3.top == rectA2.top) ? false : true;
            e(fVar, rectA3, measuredWidth, measuredHeight);
            int i11 = rectA3.left - rectA2.left;
            int i12 = rectA3.top - rectA2.top;
            if (i11 != 0) {
                AbstractC1099b0.X(view, i11);
            }
            if (i12 != 0) {
                AbstractC1099b0.Y(view, i12);
            }
            if (z10 && (cVarE = fVar.e()) != null) {
                cVarE.h(this, view, fVar.f12667k);
            }
            L(rectA);
            L(rectA2);
            L(rectA3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    final void D(int i10) {
        int i11;
        c cVarE;
        boolean zH;
        int iZ = AbstractC1099b0.z(this);
        int size = this.f12636a.size();
        Rect rectA = a();
        Rect rectA2 = a();
        Rect rectA3 = a();
        for (int i12 = 0; i12 < size; i12++) {
            View view = (View) this.f12636a.get(i12);
            f fVar = (f) view.getLayoutParams();
            if (i10 != 0 || view.getVisibility() != 8) {
                for (int i13 = 0; i13 < i12; i13++) {
                    if (fVar.f12668l == ((View) this.f12636a.get(i13))) {
                        C(view, iZ);
                    }
                }
                l(view, true, rectA2);
                if (fVar.f12663g != 0 && !rectA2.isEmpty()) {
                    int iB = AbstractC1131s.b(fVar.f12663g, iZ);
                    int i14 = iB & 112;
                    if (i14 == 48) {
                        rectA.top = Math.max(rectA.top, rectA2.bottom);
                    } else if (i14 == 80) {
                        rectA.bottom = Math.max(rectA.bottom, getHeight() - rectA2.top);
                    }
                    int i15 = iB & 7;
                    if (i15 == 3) {
                        rectA.left = Math.max(rectA.left, rectA2.right);
                    } else if (i15 == 5) {
                        rectA.right = Math.max(rectA.right, getWidth() - rectA2.left);
                    }
                }
                if (fVar.f12664h != 0 && view.getVisibility() == 0) {
                    B(view, rectA, iZ);
                }
                if (i10 != 2) {
                    s(view, rectA3);
                    if (!rectA3.equals(rectA2)) {
                        K(view, rectA2);
                        for (i11 = i12 + 1; i11 < size; i11++) {
                            View view2 = (View) this.f12636a.get(i11);
                            f fVar2 = (f) view2.getLayoutParams();
                            cVarE = fVar2.e();
                            if (cVarE == null && cVarE.e(this, view2, view)) {
                                if (i10 == 0 && fVar2.f()) {
                                    fVar2.j();
                                } else {
                                    if (i10 != 2) {
                                        zH = cVarE.h(this, view2, view);
                                    } else {
                                        cVarE.i(this, view2, view);
                                        zH = true;
                                    }
                                    if (i10 == 1) {
                                        fVar2.o(zH);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i11 < size) {
                        View view3 = (View) this.f12636a.get(i11);
                        f fVar3 = (f) view3.getLayoutParams();
                        cVarE = fVar3.e();
                        if (cVarE == null) {
                        }
                    }
                }
            }
        }
        L(rectA);
        L(rectA2);
        L(rectA3);
    }

    public void E(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        if (fVar.a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = fVar.f12667k;
        if (view2 != null) {
            y(view, view2, i10);
            return;
        }
        int i11 = fVar.f12661e;
        if (i11 >= 0) {
            z(view, i11, i10);
        } else {
            x(view, i10);
        }
    }

    public void F(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    void K(View view, Rect rect) {
        ((f) view.getLayoutParams()).p(rect);
    }

    void M() {
        if (this.f12643h && this.f12647l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f12647l);
        }
        this.f12648m = false;
    }

    final L0 T(L0 l10) {
        if (L.c.a(this.f12649n, l10)) {
            return l10;
        }
        this.f12649n = l10;
        boolean z10 = false;
        boolean z11 = l10 != null && l10.l() > 0;
        this.f12650o = z11;
        if (!z11 && getBackground() == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        L0 l0F = f(l10);
        requestLayout();
        return l0F;
    }

    void b() {
        if (this.f12643h) {
            if (this.f12647l == null) {
                this.f12647l = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f12647l);
        }
        this.f12648m = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f12657a;
        if (cVar != null) {
            float fD = cVar.d(this, view);
            if (fD > 0.0f) {
                if (this.f12639d == null) {
                    this.f12639d = new Paint();
                }
                this.f12639d.setColor(fVar.f12657a.c(this, view));
                this.f12639d.setAlpha(d(Math.round(fD * 255.0f), 0, SetSpanOperation.SPAN_MAX_PRIORITY));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f12639d);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f12651p;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public void g(View view) {
        ArrayList arrayListH = this.f12637b.h(view);
        if (arrayListH == null || arrayListH.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < arrayListH.size(); i10++) {
            View view2 = (View) arrayListH.get(i10);
            c cVarE = ((f) view2.getLayoutParams()).e();
            if (cVarE != null) {
                cVarE.h(this, view2, view);
            }
        }
    }

    final List<View> getDependencySortedChildren() {
        J();
        return Collections.unmodifiableList(this.f12636a);
    }

    public final L0 getLastWindowInsets() {
        return this.f12649n;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f12654s.a();
    }

    public Drawable getStatusBarBackground() {
        return this.f12651p;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    void h() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (v(getChildAt(i10))) {
                z10 = true;
                break;
            }
        }
        if (z10 != this.f12648m) {
            if (z10) {
                b();
            } else {
                M();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    void l(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            o(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List m(View view) {
        List listI = this.f12637b.i(view);
        return listI == null ? Collections.EMPTY_LIST : listI;
    }

    public List n(View view) {
        List listG = this.f12637b.g(view);
        return listG == null ? Collections.EMPTY_LIST : listG;
    }

    void o(View view, Rect rect) {
        androidx.coordinatorlayout.widget.b.a(this, view, rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        N();
        if (this.f12648m) {
            if (this.f12647l == null) {
                this.f12647l = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f12647l);
        }
        if (this.f12649n == null && AbstractC1099b0.w(this)) {
            AbstractC1099b0.k0(this);
        }
        this.f12643h = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        N();
        if (this.f12648m && this.f12647l != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f12647l);
        }
        View view = this.f12646k;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f12643h = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f12650o || this.f12651p == null) {
            return;
        }
        L0 l10 = this.f12649n;
        int iL = l10 != null ? l10.l() : 0;
        if (iL > 0) {
            this.f12651p.setBounds(0, 0, getWidth(), iL);
            this.f12651p.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            N();
        }
        boolean zI = I(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zI;
        }
        this.f12645j = null;
        N();
        return zI;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        c cVarE;
        int iZ = AbstractC1099b0.z(this);
        int size = this.f12636a.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) this.f12636a.get(i14);
            if (view.getVisibility() != 8 && ((cVarE = ((f) view.getLayoutParams()).e()) == null || !cVarE.l(this, view, iZ))) {
                E(view, iZ);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        c cVarE;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        int i22;
        int i23;
        boolean zM;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.J();
        coordinatorLayout.h();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iZ = AbstractC1099b0.z(coordinatorLayout);
        boolean z10 = iZ == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i24 = paddingLeft + paddingRight;
        int i25 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z11 = coordinatorLayout.f12649n != null && AbstractC1099b0.w(coordinatorLayout);
        int size3 = coordinatorLayout.f12636a.size();
        int i26 = 0;
        int iCombineMeasuredStates = 0;
        while (i26 < size3) {
            View view2 = (View) coordinatorLayout.f12636a.get(i26);
            int i27 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i17 = size3;
                i13 = i26;
                i22 = paddingRight;
                i18 = iZ;
                suggestedMinimumWidth = i27;
                i15 = paddingLeft;
            } else {
                f fVar = (f) view2.getLayoutParams();
                int i28 = fVar.f12661e;
                if (i28 < 0 || mode == 0) {
                    i12 = suggestedMinimumHeight;
                } else {
                    int iR = coordinatorLayout.r(i28);
                    int iB = AbstractC1131s.b(Q(fVar.f12659c), iZ) & 7;
                    i12 = suggestedMinimumHeight;
                    if ((iB != 3 || z10) && !(iB == 5 && z10)) {
                        if ((iB == 5 && !z10) || (iB == 3 && z10)) {
                            iMax = Math.max(0, iR - paddingLeft);
                        }
                        if (z11 || AbstractC1099b0.w(view2)) {
                            iMakeMeasureSpec = i10;
                            iMakeMeasureSpec2 = i11;
                        } else {
                            int iJ = coordinatorLayout.f12649n.j() + coordinatorLayout.f12649n.k();
                            int iL = coordinatorLayout.f12649n.l() + coordinatorLayout.f12649n.i();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iJ, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iL, mode2);
                        }
                        cVarE = fVar.e();
                        if (cVarE != null) {
                            i17 = size3;
                            int i29 = iMakeMeasureSpec;
                            view = view2;
                            i15 = paddingLeft;
                            i16 = i27;
                            i18 = iZ;
                            i19 = i12;
                            i22 = paddingRight;
                            i23 = iCombineMeasuredStates;
                            int i30 = iMakeMeasureSpec2;
                            zM = cVarE.m(this, view, i29, i14, i30, 0);
                            i21 = i29;
                            i20 = i30;
                            if (zM) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i16, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                            int iMax2 = Math.max(i19, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            i15 = paddingLeft;
                            i16 = i27;
                            i17 = size3;
                            i18 = iZ;
                            i19 = i12;
                            i20 = iMakeMeasureSpec2;
                            i21 = iMakeMeasureSpec;
                            view = view2;
                            i22 = paddingRight;
                            i23 = iCombineMeasuredStates;
                        }
                        View view3 = view;
                        coordinatorLayout = this;
                        coordinatorLayout.F(view3, i21, i14, i20, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i16, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax3 = Math.max(i19, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iR);
                    }
                    int i31 = i26;
                    i14 = iMax;
                    i13 = i31;
                    if (z11) {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    }
                    cVarE = fVar.e();
                    if (cVarE != null) {
                        i17 = size3;
                        int i210 = iMakeMeasureSpec;
                        view = view2;
                        i15 = paddingLeft;
                        i16 = i27;
                        i18 = iZ;
                        i19 = i12;
                        i22 = paddingRight;
                        i23 = iCombineMeasuredStates;
                        int i32 = iMakeMeasureSpec2;
                        zM = cVarE.m(this, view, i210, i14, i32, 0);
                        i21 = i210;
                        i20 = i32;
                        if (zM) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i16, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                        int iMax4 = Math.max(i19, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        i15 = paddingLeft;
                        i16 = i27;
                        i17 = size3;
                        i18 = iZ;
                        i19 = i12;
                        i20 = iMakeMeasureSpec2;
                        i21 = iMakeMeasureSpec;
                        view = view2;
                        i22 = paddingRight;
                        i23 = iCombineMeasuredStates;
                    }
                    View view4 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.F(view4, i21, i14, i20, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i16, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax5 = Math.max(i19, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i13 = i26;
                i14 = 0;
                if (z11) {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                } else {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                }
                cVarE = fVar.e();
                if (cVarE != null) {
                    i17 = size3;
                    int i211 = iMakeMeasureSpec;
                    view = view2;
                    i15 = paddingLeft;
                    i16 = i27;
                    i18 = iZ;
                    i19 = i12;
                    i22 = paddingRight;
                    i23 = iCombineMeasuredStates;
                    int i33 = iMakeMeasureSpec2;
                    zM = cVarE.m(this, view, i211, i14, i33, 0);
                    i21 = i211;
                    i20 = i33;
                    if (zM) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i16, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int iMax6 = Math.max(i19, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    i15 = paddingLeft;
                    i16 = i27;
                    i17 = size3;
                    i18 = iZ;
                    i19 = i12;
                    i20 = iMakeMeasureSpec2;
                    i21 = iMakeMeasureSpec;
                    view = view2;
                    i22 = paddingRight;
                    i23 = iCombineMeasuredStates;
                }
                View view5 = view;
                coordinatorLayout = this;
                coordinatorLayout.F(view5, i21, i14, i20, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i16, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int iMax7 = Math.max(i19, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i26 = i13 + 1;
            paddingLeft = i15;
            paddingRight = i22;
            size3 = i17;
            iZ = i18;
        }
        int i34 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i10, (-16777216) & i34), View.resolveSizeAndState(suggestedMinimumHeight, i11, i34 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        c cVarE;
        View view2;
        float f12;
        float f13;
        boolean z11;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zN = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
                z11 = z10;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.i(0) && (cVarE = fVar.e()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                    zN |= cVarE.n(this, childAt, view2, f12, f13, z11);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
            z10 = z11;
        }
        if (zN) {
            D(1);
        }
        return zN;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        c cVarE;
        View view2;
        float f12;
        float f13;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zO = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.i(0) && (cVarE = fVar.e()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    zO |= cVarE.o(this, childAt, view2, f12, f13);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
        }
        return zO;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        onNestedPreScroll(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        onNestedScroll(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        onNestedScrollAccepted(view, view2, i10, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.d());
        SparseArray sparseArray = hVar.f12676c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            c cVarE = t(childAt).e();
            if (id != -1 && cVarE != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                cVarE.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableY;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id = childAt.getId();
            c cVarE = ((f) childAt.getLayoutParams()).e();
            if (id != -1 && cVarE != null && (parcelableY = cVarE.y(this, childAt)) != null) {
                sparseArray.append(id, parcelableY);
            }
        }
        hVar.f12676c = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return onStartNestedScroll(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zI;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f12645j;
        boolean z10 = false;
        if (view != null) {
            c cVarE = ((f) view.getLayoutParams()).e();
            zI = cVarE != null ? cVarE.D(this, this.f12645j, motionEvent) : false;
        } else {
            zI = I(motionEvent, 1);
            if (actionMasked != 0 && zI) {
                z10 = true;
            }
        }
        if (this.f12645j == null || actionMasked == 3) {
            zI |= super.onTouchEvent(motionEvent);
        } else if (z10) {
            MotionEvent motionEventA = A(motionEvent);
            super.onTouchEvent(motionEventA);
            motionEventA.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zI;
        }
        this.f12645j = null;
        N();
        return zI;
    }

    void p(View view, int i10, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        q(i10, rect, rect2, fVar, measuredWidth, measuredHeight);
        e(fVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        c cVarE = ((f) view.getLayoutParams()).e();
        if (cVarE == null || !cVarE.w(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f12642g) {
            return;
        }
        if (this.f12645j == null) {
            c();
        }
        N();
        this.f12642g = true;
    }

    void s(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).g());
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        U();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f12652q = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f12651p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f12651p = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f12651p.setState(getDrawableState());
                }
                D.a.m(this.f12651p, AbstractC1099b0.z(this));
                this.f12651p.setVisible(getVisibility() == 0, false);
                this.f12651p.setCallback(this);
            }
            AbstractC1099b0.e0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? androidx.core.content.c.e(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f12651p;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f12651p.setVisible(z10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    f t(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f12658b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.n(behavior);
                fVar.f12658b = true;
                return fVar;
            }
            d dVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                dVar = (d) superclass.getAnnotation(d.class);
                if (dVar != null) {
                    break;
                }
            }
            if (dVar != null) {
                try {
                    fVar.n((c) dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception e10) {
                    Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                }
            }
            fVar.f12658b = true;
        }
        return fVar;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f12651p;
    }

    public boolean w(View view, int i10, int i11) {
        Rect rectA = a();
        o(view, rectA);
        try {
            return rectA.contains(i10, i11);
        } finally {
            L(rectA);
        }
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p333z.a.f38946a);
    }

    @Override // androidx.core.view.F
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        c cVarE;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.i(i12) && (cVarE = fVar.e()) != null) {
                    int[] iArr2 = this.f12640e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarE.q(this, childAt, view, i10, i11, iArr2, i12);
                    iMax = i10 > 0 ? Math.max(iMax, this.f12640e[0]) : Math.min(iMax, this.f12640e[0]);
                    iMax2 = i11 > 0 ? Math.max(iMax2, this.f12640e[1]) : Math.min(iMax2, this.f12640e[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            D(1);
        }
    }

    @Override // androidx.core.view.F
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        onNestedScroll(view, i10, i11, i12, i13, 0, this.f12641f);
    }

    @Override // androidx.core.view.F
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        c cVarE;
        View view3;
        View view4;
        int i12;
        int i13;
        this.f12654s.c(view, view2, i10, i11);
        this.f12646k = view2;
        int childCount = getChildCount();
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.i(i11) && (cVarE = fVar.e()) != null) {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
                cVarE.v(this, childAt, view3, view4, i12, i13);
            } else {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
            }
            i14++;
            view = view3;
            view2 = view4;
            i10 = i12;
            i11 = i13;
        }
    }

    @Override // androidx.core.view.F
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVarE = fVar.e();
                if (cVarE != null) {
                    boolean zA = cVarE.A(this, childAt, view, view2, i10, i11);
                    z10 |= zA;
                    fVar.q(i11, zA);
                } else {
                    fVar.q(i11, false);
                }
            }
        }
        return z10;
    }

    @Override // androidx.core.view.F
    public void onStopNestedScroll(View view, int i10) {
        this.f12654s.e(view, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.i(i10)) {
                c cVarE = fVar.e();
                if (cVarE != null) {
                    cVarE.C(this, childAt, view, i10);
                }
                fVar.k(i10);
                fVar.j();
            }
        }
        this.f12646k = null;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes;
        Context context2;
        CoordinatorLayout coordinatorLayout;
        super(context, attributeSet, i10);
        this.f12636a = new ArrayList();
        this.f12637b = new androidx.coordinatorlayout.widget.a();
        this.f12638c = new ArrayList();
        this.f12640e = new int[2];
        this.f12641f = new int[2];
        this.f12654s = new H(this);
        if (i10 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p333z.c.f38948a, 0, p333z.b.f38947a);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p333z.c.f38948a, i10, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (i10 == 0) {
            coordinatorLayout = this;
            context2 = context;
            AbstractC1099b0.l0(coordinatorLayout, context2, p333z.c.f38948a, attributeSet, typedArray, 0, p333z.b.f38947a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            AbstractC1099b0.l0(coordinatorLayout, context2, p333z.c.f38948a, attributeSet, typedArray, i10, 0);
        }
        int resourceId = typedArray.getResourceId(p333z.c.f38949b, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f12644i = resources.getIntArray(resourceId);
            float f10 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f12644i.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr = coordinatorLayout.f12644i;
                iArr[i11] = (int) (iArr[i11] * f10);
            }
        }
        coordinatorLayout.f12651p = typedArray.getDrawable(p333z.c.f38950c);
        typedArray.recycle();
        U();
        super.setOnHierarchyChangeListener(new e());
        if (AbstractC1099b0.x(this) == 0) {
            AbstractC1099b0.w0(this, 1);
        }
    }

    @Override // androidx.core.view.G
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        c cVarE;
        int iMin;
        int iMin2;
        int childCount = getChildCount();
        boolean z10 = false;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.i(i14) && (cVarE = fVar.e()) != null) {
                    int[] iArr2 = this.f12640e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVarE.t(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    if (i12 > 0) {
                        iMin = Math.max(i15, this.f12640e[0]);
                    } else {
                        iMin = Math.min(i15, this.f12640e[0]);
                    }
                    i15 = iMin;
                    if (i13 > 0) {
                        iMin2 = Math.max(i16, this.f12640e[1]);
                    } else {
                        iMin2 = Math.min(i16, this.f12640e[1]);
                    }
                    i16 = iMin2;
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i15;
        iArr[1] = iArr[1] + i16;
        if (z10) {
            D(1);
        }
    }

    protected static class h extends R.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SparseArray f12676c;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f12676c = new SparseArray(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f12676c.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray sparseArray = this.f12676c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f12676c.keyAt(i11);
                parcelableArr[i11] = (Parcelable) this.f12676c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c f12657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f12658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12660d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12661e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f12662f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12663g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12664h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f12665i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f12666j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        View f12667k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        View f12668l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f12669m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f12670n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f12671o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f12672p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Rect f12673q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f12674r;

        public f(int i10, int i11) {
            super(i10, i11);
            this.f12658b = false;
            this.f12659c = 0;
            this.f12660d = 0;
            this.f12661e = -1;
            this.f12662f = -1;
            this.f12663g = 0;
            this.f12664h = 0;
            this.f12673q = new Rect();
        }

        private void m(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f12662f);
            this.f12667k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f12668l = null;
                    this.f12667k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f12662f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f12668l = null;
                this.f12667k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f12668l = null;
                    this.f12667k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f12668l = viewFindViewById;
        }

        private boolean r(View view, int i10) {
            int iB = AbstractC1131s.b(((f) view.getLayoutParams()).f12663g, i10);
            return iB != 0 && (AbstractC1131s.b(this.f12664h, i10) & iB) == iB;
        }

        private boolean s(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f12667k.getId() != this.f12662f) {
                return false;
            }
            View view2 = this.f12667k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f12668l = null;
                    this.f12667k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f12668l = view2;
            return true;
        }

        boolean a() {
            return this.f12667k == null && this.f12662f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f12668l || r(view2, AbstractC1099b0.z(coordinatorLayout))) {
                return true;
            }
            c cVar = this.f12657a;
            return cVar != null && cVar.e(coordinatorLayout, view, view2);
        }

        boolean c() {
            if (this.f12657a == null) {
                this.f12669m = false;
            }
            return this.f12669m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f12662f == -1) {
                this.f12668l = null;
                this.f12667k = null;
                return null;
            }
            if (this.f12667k == null || !s(view, coordinatorLayout)) {
                m(view, coordinatorLayout);
            }
            return this.f12667k;
        }

        public c e() {
            return this.f12657a;
        }

        boolean f() {
            return this.f12672p;
        }

        Rect g() {
            return this.f12673q;
        }

        boolean h(CoordinatorLayout coordinatorLayout, View view) {
            boolean z10 = this.f12669m;
            if (z10) {
                return true;
            }
            c cVar = this.f12657a;
            boolean zA = (cVar != null ? cVar.a(coordinatorLayout, view) : false) | z10;
            this.f12669m = zA;
            return zA;
        }

        boolean i(int i10) {
            if (i10 == 0) {
                return this.f12670n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f12671o;
        }

        void j() {
            this.f12672p = false;
        }

        void k(int i10) {
            q(i10, false);
        }

        void l() {
            this.f12669m = false;
        }

        public void n(c cVar) {
            c cVar2 = this.f12657a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.j();
                }
                this.f12657a = cVar;
                this.f12674r = null;
                this.f12658b = true;
                if (cVar != null) {
                    cVar.g(this);
                }
            }
        }

        void o(boolean z10) {
            this.f12672p = z10;
        }

        void p(Rect rect) {
            this.f12673q.set(rect);
        }

        void q(int i10, boolean z10) {
            if (i10 == 0) {
                this.f12670n = z10;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f12671o = z10;
            }
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f12658b = false;
            this.f12659c = 0;
            this.f12660d = 0;
            this.f12661e = -1;
            this.f12662f = -1;
            this.f12663g = 0;
            this.f12664h = 0;
            this.f12673q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p333z.c.f38951d);
            this.f12659c = typedArrayObtainStyledAttributes.getInteger(p333z.c.f38952e, 0);
            this.f12662f = typedArrayObtainStyledAttributes.getResourceId(p333z.c.f38953f, -1);
            this.f12660d = typedArrayObtainStyledAttributes.getInteger(p333z.c.f38954g, 0);
            this.f12661e = typedArrayObtainStyledAttributes.getInteger(p333z.c.f38958k, -1);
            this.f12663g = typedArrayObtainStyledAttributes.getInt(p333z.c.f38957j, 0);
            this.f12664h = typedArrayObtainStyledAttributes.getInt(p333z.c.f38956i, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(p333z.c.f38955h);
            this.f12658b = zHasValue;
            if (zHasValue) {
                this.f12657a = CoordinatorLayout.G(context, attributeSet, typedArrayObtainStyledAttributes.getString(p333z.c.f38955h));
            }
            typedArrayObtainStyledAttributes.recycle();
            c cVar = this.f12657a;
            if (cVar != null) {
                cVar.g(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f12658b = false;
            this.f12659c = 0;
            this.f12660d = 0;
            this.f12661e = -1;
            this.f12662f = -1;
            this.f12663g = 0;
            this.f12664h = 0;
            this.f12673q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f12658b = false;
            this.f12659c = 0;
            this.f12660d = 0;
            this.f12661e = -1;
            this.f12662f = -1;
            this.f12663g = 0;
            this.f12664h = 0;
            this.f12673q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f12658b = false;
            this.f12659c = 0;
            this.f12660d = 0;
            this.f12661e = -1;
            this.f12662f = -1;
            this.f12663g = 0;
            this.f12664h = 0;
            this.f12673q = new Rect();
        }
    }
}
