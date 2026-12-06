package androidx.core.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.core.view.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1099b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap f12955a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f12956b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f12957c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f12958d = {A.c.f30b, A.c.f31c, A.c.f42n, A.c.f53y, A.c.f10B, A.c.f11C, A.c.f12D, A.c.f13E, A.c.f14F, A.c.f15G, A.c.f32d, A.c.f33e, A.c.f34f, A.c.f35g, A.c.f36h, A.c.f37i, A.c.f38j, A.c.f39k, A.c.f40l, A.c.f41m, A.c.f43o, A.c.f44p, A.c.f45q, A.c.f46r, A.c.f47s, A.c.f48t, A.c.f49u, A.c.f50v, A.c.f51w, A.c.f52x, A.c.f54z, A.c.f9A};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final K f12959e = new K() { // from class: androidx.core.view.a0
        @Override // androidx.core.view.K
        public final C1102d onReceiveContent(C1102d c1102d) {
            return AbstractC1099b0.a(c1102d);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final e f12960f = new e();

    /* JADX INFO: renamed from: androidx.core.view.b0$a */
    class a extends f {
        a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            k.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$b */
    class b extends f {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return k.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            k.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$c */
    class c extends f {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return m.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            m.d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$d */
    class d extends f {
        d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            k.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.AbstractC1099b0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$e */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakHashMap f12961a = new WeakHashMap();

        e() {
        }

        private void b(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z10 = view.isShown() && view.getWindowVisibility() == 0;
            if (zBooleanValue != z10) {
                AbstractC1099b0.W(view, z10 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z10));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f12961a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.f12961a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it = this.f12961a.entrySet().iterator();
                while (it.hasNext()) {
                    b((Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$f */
    static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f12963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f12964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f12965d;

        f(int i10, Class cls, int i11) {
            this(i10, cls, 0, i11);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f12964c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract Object c(View view);

        abstract void d(View view, Object obj);

        Object e(View view) {
            if (b()) {
                return c(view);
            }
            Object tag = view.getTag(this.f12962a);
            if (this.f12963b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void f(View view, Object obj) {
            if (b()) {
                d(view, obj);
            } else if (g(e(view), obj)) {
                AbstractC1099b0.j(view);
                view.setTag(this.f12962a, obj);
                AbstractC1099b0.W(view, this.f12965d);
            }
        }

        abstract boolean g(Object obj, Object obj2);

        f(int i10, Class cls, int i11, int i12) {
            this.f12962a = i10;
            this.f12963b = cls;
            this.f12965d = i11;
            this.f12964c = i12;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$g */
    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return AbstractC1109g0.f12993b ? AbstractC1109g0.b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$h */
    private static class h {

        /* JADX INFO: renamed from: androidx.core.view.b0$h$a */
        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            L0 f12966a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f12967b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ I f12968c;

            a(View view, I i10) {
                this.f12967b = view;
                this.f12968c = i10;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                L0 l0Y = L0.y(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    h.a(windowInsets, this.f12967b);
                    if (l0Y.equals(this.f12966a)) {
                        return this.f12968c.b(view, l0Y).w();
                    }
                }
                this.f12966a = l0Y;
                L0 l0B = this.f12968c.b(view, l0Y);
                if (i10 >= 30) {
                    return l0B.w();
                }
                AbstractC1099b0.k0(view);
                return l0B.w();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(A.c.f28T);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static L0 b(View view, L0 l10, Rect rect) {
            WindowInsets windowInsetsW = l10.w();
            if (windowInsetsW != null) {
                return L0.y(view.computeSystemWindowInsets(windowInsetsW, rect), view);
            }
            rect.setEmpty();
            return l10;
        }

        static ColorStateList c(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode d(View view) {
            return view.getBackgroundTintMode();
        }

        static float e(View view) {
            return view.getElevation();
        }

        static String f(View view) {
            return view.getTransitionName();
        }

        static float g(View view) {
            return view.getTranslationZ();
        }

        static float h(View view) {
            return view.getZ();
        }

        static boolean i(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void j(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void k(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void l(View view, float f10) {
            view.setElevation(f10);
        }

        static void m(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        static void n(View view, I i10) {
            a aVar = i10 != null ? new a(view, i10) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(A.c.f21M, aVar);
            }
            if (view.getTag(A.c.f20L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(A.c.f28T));
            }
        }

        static void o(View view, String str) {
            view.setTransitionName(str);
        }

        static void p(View view, float f10) {
            view.setTranslationZ(f10);
        }

        static void q(View view, float f10) {
            view.setZ(f10);
        }

        static void r(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$i */
    private static class i {
        public static L0 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            L0 l0X = L0.x(rootWindowInsets);
            l0X.t(l0X);
            l0X.d(view.getRootView());
            return l0X;
        }

        static void b(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$j */
    static class j {
        static int a(View view) {
            return view.getImportantForAutofill();
        }

        static void b(View view, int i10) {
            view.setImportantForAutofill(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$k */
    static class k {
        static CharSequence a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean b(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean c(View view) {
            return view.isScreenReaderFocusable();
        }

        static void d(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$l */
    private static class l {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$m */
    private static class m {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        public static m1 c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return m1.h(windowInsetsController);
            }
            return null;
        }

        static void d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$n */
    private static final class n {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static C1102d b(View view, C1102d c1102d) {
            ContentInfo contentInfoF = c1102d.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoF ? c1102d : C1102d.g(contentInfoPerformReceiveContent);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.b0$o */
    static class o {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ArrayList f12969d = new ArrayList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakHashMap f12970a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray f12971b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference f12972c = null;

        o() {
        }

        static o a(View view) {
            o oVar = (o) view.getTag(A.c.f26R);
            if (oVar != null) {
                return oVar;
            }
            o oVar2 = new o();
            view.setTag(A.c.f26R, oVar2);
            return oVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f12970a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewC = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewC != null) {
                            return viewC;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray d() {
            if (this.f12971b == null) {
                this.f12971b = new SparseArray();
            }
            return this.f12971b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(A.c.f27S);
            if (arrayList == null || (size = arrayList.size() - 1) < 0) {
                return false;
            }
            android.support.v4.media.session.b.a(arrayList.get(size));
            throw null;
        }

        private void g() {
            WeakHashMap weakHashMap = this.f12970a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f12969d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f12970a == null) {
                        this.f12970a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f12969d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f12970a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f12970a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View viewC = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewC != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(viewC));
                }
            }
            return viewC != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int iIndexOfKey;
            WeakReference weakReference2 = this.f12972c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f12972c = new WeakReference(keyEvent);
            SparseArray sparseArrayD = d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayD.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArrayD.valueAt(iIndexOfKey);
                sparseArrayD.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArrayD.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static int A(View view) {
        return view.getMinimumHeight();
    }

    public static void A0(View view, boolean z10) {
        h.m(view, z10);
    }

    public static int B(View view) {
        return view.getMinimumWidth();
    }

    public static void B0(View view, I i10) {
        h.n(view, i10);
    }

    public static String[] C(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.a(view) : (String[]) view.getTag(A.c.f23O);
    }

    public static void C0(View view, int i10, int i11, int i12, int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    public static int D(View view) {
        return view.getPaddingEnd();
    }

    public static void D0(View view, boolean z10) {
        m0().f(view, Boolean.valueOf(z10));
    }

    public static int E(View view) {
        return view.getPaddingStart();
    }

    public static void E0(View view, int i10, int i11) {
        i.b(view, i10, i11);
    }

    public static ViewParent F(View view) {
        return view.getParentForAccessibility();
    }

    public static void F0(View view, CharSequence charSequence) {
        K0().f(view, charSequence);
    }

    public static L0 G(View view) {
        return i.a(view);
    }

    public static void G0(View view, String str) {
        h.o(view, str);
    }

    public static CharSequence H(View view) {
        return (CharSequence) K0().e(view);
    }

    public static void H0(View view, float f10) {
        h.p(view, f10);
    }

    public static String I(View view) {
        return h.f(view);
    }

    public static void I0(View view, C1129q0.b bVar) {
        C1129q0.d(view, bVar);
    }

    public static float J(View view) {
        return h.g(view);
    }

    public static void J0(View view, float f10) {
        h.q(view, f10);
    }

    public static m1 K(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return m.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return AbstractC1127p0.a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    private static f K0() {
        return new c(A.c.f25Q, CharSequence.class, 64, 30);
    }

    public static int L(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static void L0(View view) {
        h.r(view);
    }

    public static float M(View view) {
        return h.h(view);
    }

    public static boolean N(View view) {
        return m(view) != null;
    }

    public static boolean O(View view) {
        return view.hasOnClickListeners();
    }

    public static boolean P(View view) {
        return view.hasTransientState();
    }

    public static boolean Q(View view) {
        Boolean bool = (Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean R(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean S(View view) {
        return view.isLaidOut();
    }

    public static boolean T(View view) {
        return h.i(view);
    }

    public static boolean U(View view) {
        return view.isPaddingRelative();
    }

    public static boolean V(View view) {
        Boolean bool = (Boolean) m0().e(view);
        return bool != null && bool.booleanValue();
    }

    static void W(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = o(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(o(view));
                    x0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i10);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(o(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    public static void X(View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    public static void Y(View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    public static L0 Z(View view, L0 l10) {
        WindowInsets windowInsetsW = l10.w();
        if (windowInsetsW != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsetsW);
            if (!windowInsetsB.equals(windowInsetsW)) {
                return L0.y(windowInsetsB, view);
            }
        }
        return l10;
    }

    public static /* synthetic */ C1102d a(C1102d c1102d) {
        return c1102d;
    }

    public static void a0(View view, M.A a10) {
        view.onInitializeAccessibilityNodeInfo(a10.X0());
    }

    private static f b() {
        return new d(A.c.f18J, Boolean.class, 28);
    }

    private static f b0() {
        return new b(A.c.f19K, CharSequence.class, 8, 28);
    }

    public static int c(View view, CharSequence charSequence, M.D d10) {
        int iQ = q(view, charSequence);
        if (iQ != -1) {
            d(view, new M.A.a(iQ, charSequence, d10));
        }
        return iQ;
    }

    public static boolean c0(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    private static void d(View view, M.A.a aVar) {
        j(view);
        i0(aVar.b(), view);
        p(view).add(aVar);
        W(view, 0);
    }

    public static C1102d d0(View view, C1102d c1102d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c1102d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.b(view, c1102d);
        }
        J j10 = (J) view.getTag(A.c.f22N);
        if (j10 == null) {
            return v(view).onReceiveContent(c1102d);
        }
        C1102d c1102dA = j10.a(view, c1102d);
        if (c1102dA == null) {
            return null;
        }
        return v(view).onReceiveContent(c1102dA);
    }

    public static C1119l0 e(View view) {
        if (f12955a == null) {
            f12955a = new WeakHashMap();
        }
        C1119l0 c1119l0 = (C1119l0) f12955a.get(view);
        if (c1119l0 != null) {
            return c1119l0;
        }
        C1119l0 c1119l1 = new C1119l0(view);
        f12955a.put(view, c1119l1);
        return c1119l1;
    }

    public static void e0(View view) {
        view.postInvalidateOnAnimation();
    }

    public static L0 f(View view, L0 l10, Rect rect) {
        return h.b(view, l10, rect);
    }

    public static void f0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static L0 g(View view, L0 l10) {
        int i10 = Build.VERSION.SDK_INT;
        WindowInsets windowInsetsW = l10.w();
        if (windowInsetsW != null) {
            WindowInsets windowInsetsA = i10 >= 30 ? m.a(view, windowInsetsW) : g.a(view, windowInsetsW);
            if (!windowInsetsA.equals(windowInsetsW)) {
                return L0.y(windowInsetsA, view);
            }
        }
        return l10;
    }

    public static void g0(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    static boolean h(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.a(view).b(view, keyEvent);
    }

    public static void h0(View view, int i10) {
        i0(i10, view);
        W(view, 0);
    }

    static boolean i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.a(view).f(keyEvent);
    }

    private static void i0(int i10, View view) {
        List listP = p(view);
        for (int i11 = 0; i11 < listP.size(); i11++) {
            if (((M.A.a) listP.get(i11)).b() == i10) {
                listP.remove(i11);
                return;
            }
        }
    }

    static void j(View view) {
        C1096a c1096aL = l(view);
        if (c1096aL == null) {
            c1096aL = new C1096a();
        }
        n0(view, c1096aL);
    }

    public static void j0(View view, M.A.a aVar, CharSequence charSequence, M.D d10) {
        if (d10 == null && charSequence == null) {
            h0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, d10));
        }
    }

    public static int k() {
        return View.generateViewId();
    }

    public static void k0(View view) {
        g.c(view);
    }

    public static C1096a l(View view) {
        View.AccessibilityDelegate accessibilityDelegateM = m(view);
        if (accessibilityDelegateM == null) {
            return null;
        }
        return accessibilityDelegateM instanceof C1096a.C0237a ? ((C1096a.C0237a) accessibilityDelegateM).f12951a : new C1096a(accessibilityDelegateM);
    }

    public static void l0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            l.b(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    private static View.AccessibilityDelegate m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? l.a(view) : n(view);
    }

    private static f m0() {
        return new a(A.c.f24P, Boolean.class, 28);
    }

    private static View.AccessibilityDelegate n(View view) {
        if (f12957c) {
            return null;
        }
        if (f12956b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f12956b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f12957c = true;
                return null;
            }
        }
        try {
            Object obj = f12956b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f12957c = true;
            return null;
        }
    }

    public static void n0(View view, C1096a c1096a) {
        if (c1096a == null && (m(view) instanceof C1096a.C0237a)) {
            c1096a = new C1096a();
        }
        x0(view);
        view.setAccessibilityDelegate(c1096a == null ? null : c1096a.getBridge());
    }

    public static CharSequence o(View view) {
        return (CharSequence) b0().e(view);
    }

    public static void o0(View view, boolean z10) {
        b().f(view, Boolean.valueOf(z10));
    }

    private static List p(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(A.c.f16H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(A.c.f16H, arrayList2);
        return arrayList2;
    }

    public static void p0(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    private static int q(View view, CharSequence charSequence) {
        List listP = p(view);
        for (int i10 = 0; i10 < listP.size(); i10++) {
            if (TextUtils.equals(charSequence, ((M.A.a) listP.get(i10)).c())) {
                return ((M.A.a) listP.get(i10)).b();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = f12958d;
            if (i12 >= iArr.length || i11 != -1) {
                break;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < listP.size(); i14++) {
                z10 &= ((M.A.a) listP.get(i14)).b() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    public static void q0(View view, CharSequence charSequence) {
        b0().f(view, charSequence);
        if (charSequence != null) {
            f12960f.a(view);
        } else {
            f12960f.d(view);
        }
    }

    public static ColorStateList r(View view) {
        return h.c(view);
    }

    public static void r0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static PorterDuff.Mode s(View view) {
        return h.d(view);
    }

    public static void s0(View view, ColorStateList colorStateList) {
        h.j(view, colorStateList);
    }

    public static Display t(View view) {
        return view.getDisplay();
    }

    public static void t0(View view, PorterDuff.Mode mode) {
        h.k(view, mode);
    }

    public static float u(View view) {
        return h.e(view);
    }

    public static void u0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static K v(View view) {
        return view instanceof K ? (K) view : f12959e;
    }

    public static void v0(View view, float f10) {
        h.l(view, f10);
    }

    public static boolean w(View view) {
        return view.getFitsSystemWindows();
    }

    public static void w0(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    public static int x(View view) {
        return view.getImportantForAccessibility();
    }

    private static void x0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static int y(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return j.a(view);
        }
        return 0;
    }

    public static void y0(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 26) {
            j.b(view, i10);
        }
    }

    public static int z(View view) {
        return view.getLayoutDirection();
    }

    public static void z0(View view, int i10) {
        view.setLabelFor(i10);
    }
}
