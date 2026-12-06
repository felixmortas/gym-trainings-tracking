package com.swmansion.gesturehandler.react;

import F9.AbstractC0771d;
import F9.q;
import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.AbstractC1111h0;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerDelegate;
import com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = RNGestureHandlerButtonViewManager.REACT_CLASS)
public final class RNGestureHandlerButtonViewManager extends ViewGroupManager<a> implements RNGestureHandlerButtonManagerInterface<a> {
    public static final b Companion = new b(null);
    public static final String REACT_CLASS = "RNGestureHandlerButton";
    private final ViewManagerDelegate<a> mDelegate = new RNGestureHandlerButtonManagerDelegate(this);

    public static final class a extends ViewGroup implements q.d {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static a f26652v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static a f26653w;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f26655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f26656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f26657c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f26658d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f26659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f26660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f26661g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f26662h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f26663i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private float f26664j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f26665k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f26666l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f26667m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f26668n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f26669o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f26670p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f26671q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f26672r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f26673s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final C0511a f26650t = new C0511a(null);

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static TypedValue f26651u = new TypedValue();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static View.OnClickListener f26654x = new View.OnClickListener() { // from class: com.swmansion.gesturehandler.react.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RNGestureHandlerButtonViewManager.a.n(view);
            }
        };

        /* JADX INFO: renamed from: com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager$a$a, reason: collision with other inner class name */
        public static final class C0511a {
            public /* synthetic */ C0511a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0511a() {
            }
        }

        public a(Context context) {
            super(context);
            this.f26666l = "solid";
            this.f26667m = true;
            this.f26670p = -1L;
            this.f26671q = -1;
            setOnClickListener(f26654x);
            setClickable(true);
            setFocusable(true);
            this.f26669o = true;
            setClipChildren(false);
        }

        private final boolean getHasBorderRadii() {
            return (this.f26659e == 0.0f && this.f26660f == 0.0f && this.f26661g == 0.0f && this.f26662h == 0.0f && this.f26663i == 0.0f) ? false : true;
        }

        private final float[] j() {
            float f10 = this.f26660f;
            float f11 = this.f26661g;
            float f12 = this.f26663i;
            float f13 = this.f26662h;
            float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
            ArrayList arrayList = new ArrayList(8);
            for (int i10 = 0; i10 < 8; i10++) {
                float f14 = fArr[i10];
                if (f14 == 0.0f) {
                    f14 = this.f26659e;
                }
                arrayList.add(Float.valueOf(f14));
            }
            return AbstractC2399p.C0(arrayList);
        }

        private final PathEffect k() {
            String str = this.f26666l;
            if (kotlin.jvm.internal.q.b(str, "dotted")) {
                float f10 = this.f26664j;
                return new DashPathEffect(new float[]{f10, f10, f10, f10}, 0.0f);
            }
            if (!kotlin.jvm.internal.q.b(str, "dashed")) {
                return null;
            }
            float f11 = this.f26664j;
            float f12 = 3;
            return new DashPathEffect(new float[]{f11 * f12, f11 * f12, f11 * f12, f11 * f12}, 0.0f);
        }

        private final Drawable l() {
            PaintDrawable paintDrawable = new PaintDrawable(0);
            if (getHasBorderRadii()) {
                paintDrawable.setCornerRadii(j());
            }
            if (this.f26664j > 0.0f) {
                Paint paint = paintDrawable.getPaint();
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(this.f26664j);
                Integer num = this.f26665k;
                paint.setColor(num != null ? num.intValue() : -16777216);
                paint.setPathEffect(k());
            }
            return paintDrawable;
        }

        private final Drawable m() {
            ColorStateList colorStateList;
            Integer num = this.f26655a;
            if (num != null && num.intValue() == 0) {
                return null;
            }
            int[][] iArr = {new int[]{R.attr.state_enabled}};
            Integer num2 = this.f26656b;
            Integer num3 = this.f26655a;
            if (num3 != null) {
                kotlin.jvm.internal.q.d(num3);
                colorStateList = new ColorStateList(iArr, new int[]{num3.intValue()});
            } else {
                getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, f26651u, true);
                colorStateList = new ColorStateList(iArr, new int[]{f26651u.data});
            }
            RippleDrawable rippleDrawable = new RippleDrawable(colorStateList, null, this.f26658d ? null : new ShapeDrawable(new RectShape()));
            if (num2 != null) {
                rippleDrawable.setRadius((int) PixelUtil.toPixelFromDIP(num2.intValue()));
            }
            return rippleDrawable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void n(View view) {
        }

        private final j o() {
            j jVar = null;
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof j) {
                    jVar = (j) parent;
                }
            }
            return jVar;
        }

        private final boolean p(Qb.g gVar) {
            Iterator it = gVar.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (aVar.f26673s || aVar.isPressed()) {
                        return true;
                    }
                }
                if ((view instanceof ViewGroup) && p(AbstractC1111h0.a((ViewGroup) view))) {
                    return true;
                }
            }
            return false;
        }

        static /* synthetic */ boolean q(a aVar, Qb.g gVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                gVar = AbstractC1111h0.a(aVar);
            }
            return aVar.p(gVar);
        }

        private final void r() {
            if (f26652v == this) {
                f26652v = null;
                f26653w = this;
            }
        }

        private final boolean s() {
            if (q(this, null, 1, null)) {
                return false;
            }
            a aVar = f26652v;
            if (aVar == null) {
                f26652v = this;
                return true;
            }
            if (this.f26667m) {
                return aVar == this;
            }
            return !(aVar != null ? aVar.f26667m : false);
        }

        private final void u(int i10, Drawable drawable, Drawable drawable2) {
            PaintDrawable paintDrawable = new PaintDrawable(i10);
            if (getHasBorderRadii()) {
                paintDrawable.setCornerRadii(j());
            }
            setBackground(new LayerDrawable(drawable2 != null ? new Drawable[]{paintDrawable, drawable2, drawable} : new Drawable[]{paintDrawable, drawable}));
        }

        @Override // F9.q.d
        public boolean a() {
            return q.d.a.f(this);
        }

        @Override // F9.q.d
        public boolean b(MotionEvent event) {
            kotlin.jvm.internal.q.g(event, "event");
            if (event.getAction() == 3 || event.getAction() == 1 || event.getActionMasked() == 6) {
                return false;
            }
            boolean zS = s();
            if (zS) {
                this.f26673s = true;
            }
            return zS;
        }

        @Override // F9.q.d
        public boolean c() {
            return q.d.a.h(this);
        }

        @Override // F9.q.d
        public boolean d(View view) {
            return q.d.a.b(this, view);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDrawableHotspotChanged(float f10, float f11) {
        }

        @Override // android.view.View
        public void drawableHotspotChanged(float f10, float f11) {
            a aVar = f26652v;
            if (aVar == null || aVar == this) {
                super.drawableHotspotChanged(f10, f11);
            }
        }

        @Override // F9.q.d
        public Boolean e(View view, MotionEvent motionEvent) {
            return q.d.a.e(this, view, motionEvent);
        }

        @Override // F9.q.d
        public Boolean f(AbstractC0771d abstractC0771d) {
            return q.d.a.g(this, abstractC0771d);
        }

        @Override // F9.q.d
        public void g(MotionEvent motionEvent) {
            q.d.a.d(this, motionEvent);
        }

        public final float getBorderBottomLeftRadius() {
            return this.f26662h;
        }

        public final float getBorderBottomRightRadius() {
            return this.f26663i;
        }

        public final Integer getBorderColor() {
            return this.f26665k;
        }

        public final float getBorderRadius() {
            return this.f26659e;
        }

        public final String getBorderStyle() {
            return this.f26666l;
        }

        public final float getBorderTopLeftRadius() {
            return this.f26660f;
        }

        public final float getBorderTopRightRadius() {
            return this.f26661g;
        }

        public final float getBorderWidth() {
            return this.f26664j;
        }

        public final boolean getExclusive() {
            return this.f26667m;
        }

        public final Integer getRippleColor() {
            return this.f26655a;
        }

        public final Integer getRippleRadius() {
            return this.f26656b;
        }

        public final boolean getUseBorderlessDrawable() {
            return this.f26658d;
        }

        public final boolean getUseDrawableOnForeground() {
            return this.f26657c;
        }

        @Override // F9.q.d
        public void h(MotionEvent event) {
            kotlin.jvm.internal.q.g(event, "event");
            r();
            this.f26673s = false;
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
            kotlin.jvm.internal.q.g(info, "info");
            super.onInitializeAccessibilityNodeInfo(info);
            Object tag = super.getTag(com.facebook.react.R.id.react_test_id);
            if (tag instanceof String) {
                info.setViewIdResourceName((String) tag);
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent ev) {
            kotlin.jvm.internal.q.g(ev, "ev");
            if (super.onInterceptTouchEvent(ev)) {
                return true;
            }
            onTouchEvent(ev);
            return isPressed();
        }

        @Override // android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyUp(int i10, KeyEvent keyEvent) {
            this.f26672r = true;
            return super.onKeyUp(i10, keyEvent);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent event) {
            kotlin.jvm.internal.q.g(event, "event");
            long eventTime = event.getEventTime();
            int action = event.getAction();
            a aVar = f26652v;
            if (aVar != null && aVar != this) {
                kotlin.jvm.internal.q.d(aVar);
                if (aVar.f26667m) {
                    if (isPressed()) {
                        setPressed(false);
                    }
                    this.f26670p = eventTime;
                    this.f26671q = action;
                    return false;
                }
            }
            if (event.getAction() == 3) {
                r();
            }
            if (this.f26670p == eventTime && this.f26671q == action && action != 3) {
                return false;
            }
            this.f26670p = eventTime;
            this.f26671q = action;
            return super.onTouchEvent(event);
        }

        @Override // android.view.View
        public boolean performClick() {
            if (!q(this, null, 1, null)) {
                Context context = getContext();
                kotlin.jvm.internal.q.f(context, "getContext(...)");
                if (com.swmansion.gesturehandler.react.a.c(context)) {
                    j jVarO = o();
                    if (jVarO != null) {
                        jVarO.b(this);
                    }
                } else if (this.f26672r) {
                    j jVarO2 = o();
                    if (jVarO2 != null) {
                        jVarO2.b(this);
                    }
                    this.f26672r = false;
                }
                if (f26653w == this) {
                    r();
                    f26653w = null;
                    return super.performClick();
                }
            }
            return false;
        }

        @Override // android.view.View
        public void setBackgroundColor(int i10) {
            this.f26668n = i10;
            this.f26669o = true;
        }

        public final void setBorderBottomLeftRadius(float f10) {
            this.f26662h = f10 * getResources().getDisplayMetrics().density;
            this.f26669o = true;
        }

        public final void setBorderBottomRightRadius(float f10) {
            this.f26663i = f10 * getResources().getDisplayMetrics().density;
            this.f26669o = true;
        }

        public final void setBorderColor(Integer num) {
            this.f26665k = num;
            this.f26669o = true;
        }

        public final void setBorderRadius(float f10) {
            this.f26659e = f10 * getResources().getDisplayMetrics().density;
            this.f26669o = true;
        }

        public final void setBorderStyle(String str) {
            this.f26666l = str;
            this.f26669o = true;
        }

        public final void setBorderTopLeftRadius(float f10) {
            this.f26660f = f10 * getResources().getDisplayMetrics().density;
            this.f26669o = true;
        }

        public final void setBorderTopRightRadius(float f10) {
            this.f26661g = f10 * getResources().getDisplayMetrics().density;
            this.f26669o = true;
        }

        public final void setBorderWidth(float f10) {
            this.f26664j = f10 * getResources().getDisplayMetrics().density;
            this.f26669o = true;
        }

        public final void setExclusive(boolean z10) {
            this.f26667m = z10;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0021  */
        @Override // android.view.View
        public void setPressed(boolean z10) {
            boolean z11;
            if (z10 && s()) {
                f26653w = this;
            }
            if (!this.f26667m) {
                a aVar = f26652v;
                z11 = (aVar == null || !aVar.f26667m) && !q(this, null, 1, null);
            }
            if (!z10 || f26652v == this || z11) {
                this.f26673s = z10;
                super.setPressed(z10);
            }
            if (z10 || f26652v != this) {
                return;
            }
            this.f26673s = false;
        }

        public final void setRippleColor(Integer num) {
            this.f26655a = num;
            this.f26669o = true;
        }

        public final void setRippleRadius(Integer num) {
            this.f26656b = num;
            this.f26669o = true;
        }

        public final void setTouched(boolean z10) {
            this.f26673s = z10;
        }

        public final void setUseBorderlessDrawable(boolean z10) {
            this.f26658d = z10;
        }

        public final void setUseDrawableOnForeground(boolean z10) {
            this.f26657c = z10;
            this.f26669o = true;
        }

        public final void t() {
            if (this.f26669o) {
                this.f26669o = false;
                if (this.f26668n == 0) {
                    setBackground(null);
                }
                setForeground(null);
                Drawable drawableM = m();
                Drawable drawableL = l();
                if (getHasBorderRadii() && (drawableM instanceof RippleDrawable)) {
                    PaintDrawable paintDrawable = new PaintDrawable(-1);
                    paintDrawable.setCornerRadii(j());
                    ((RippleDrawable) drawableM).setDrawableByLayerId(R.id.mask, paintDrawable);
                }
                if (this.f26657c) {
                    setForeground(drawableM);
                    int i10 = this.f26668n;
                    if (i10 != 0) {
                        u(i10, drawableL, null);
                        return;
                    }
                    return;
                }
                int i11 = this.f26668n;
                if (i11 == 0 && this.f26655a == null) {
                    setBackground(new LayerDrawable(new Drawable[]{drawableM, drawableL}));
                } else {
                    u(i11, drawableL, drawableM);
                }
            }
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<a> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(ThemedReactContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        return new a(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(a view) {
        kotlin.jvm.internal.q.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.t();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @ReactProp(name = ViewProps.BACKGROUND_COLOR)
    public void setBackgroundColor(a view, int i10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBackgroundColor(i10);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @ReactProp(name = "borderBottomLeftRadius")
    public void setBorderBottomLeftRadius(a view, float f10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBorderBottomLeftRadius(f10);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @ReactProp(name = "borderBottomRightRadius")
    public void setBorderBottomRightRadius(a view, float f10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBorderBottomRightRadius(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_COLOR)
    public void setBorderColor(a view, Integer num) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBorderColor(num);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @ReactProp(name = "borderRadius")
    public void setBorderRadius(a view, float f10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBorderRadius(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "borderStyle")
    public void setBorderStyle(a view, String str) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBorderStyle(str);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @ReactProp(name = "borderTopLeftRadius")
    public void setBorderTopLeftRadius(a view, float f10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBorderTopLeftRadius(f10);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @ReactProp(name = "borderTopRightRadius")
    public void setBorderTopRightRadius(a view, float f10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBorderTopRightRadius(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.BORDER_WIDTH)
    public void setBorderWidth(a view, float f10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setBorderWidth(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "borderless")
    public void setBorderless(a view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setUseBorderlessDrawable(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = ViewProps.ENABLED)
    public void setEnabled(a view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "exclusive")
    public void setExclusive(a view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setExclusive(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "foreground")
    @TargetApi(23)
    public void setForeground(a view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setUseDrawableOnForeground(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "rippleColor")
    public void setRippleColor(a view, Integer num) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setRippleColor(num);
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "rippleRadius")
    public void setRippleRadius(a view, int i10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setRippleRadius(Integer.valueOf(i10));
    }

    @Override // com.facebook.react.viewmanagers.RNGestureHandlerButtonManagerInterface
    @ReactProp(name = "touchSoundDisabled")
    public void setTouchSoundDisabled(a view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setSoundEffectsEnabled(!z10);
    }
}
