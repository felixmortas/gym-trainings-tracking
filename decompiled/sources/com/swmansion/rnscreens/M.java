package com.swmansion.rnscreens;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AbstractC1068a;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.text.ReactTypefaceUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class M extends AbstractC1958e {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final a f26807C = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final int f26808A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final View.OnClickListener f26809B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList f26810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C1957d f26811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f26813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f26814k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f26815l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f26816m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f26817n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f26818o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f26819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f26820q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Integer f26821r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f26822s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f26823t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f26824u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f26825v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f26826w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f26827x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f26828y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f26829z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TextView a(Toolbar toolbar) {
            kotlin.jvm.internal.q.g(toolbar, "toolbar");
            int childCount = toolbar.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = toolbar.getChildAt(i10);
                if (childAt instanceof TextView) {
                    TextView textView = (TextView) childAt;
                    if (kotlin.jvm.internal.q.b(textView.getText(), toolbar.getTitle())) {
                        return textView;
                    }
                }
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26830a;

        static {
            int[] iArr = new int[O.a.values().length];
            try {
                iArr[O.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26830a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Context context) {
        super(context);
        kotlin.jvm.internal.q.g(context, "context");
        this.f26810g = new ArrayList(3);
        this.f26826w = true;
        this.f26809B = new View.OnClickListener() { // from class: com.swmansion.rnscreens.L
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                M.e(this.f26806a, view);
            }
        };
        setVisibility(8);
        C1957d c1957d = new C1957d(context, this);
        this.f26811h = c1957d;
        this.f26829z = c1957d.getContentInsetStart();
        this.f26808A = c1957d.getContentInsetStartWithNavigation();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            c1957d.setBackgroundColor(typedValue.data);
        }
        c1957d.setClipChildren(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(M m10, View view) {
        J screenFragment = m10.getScreenFragment();
        if (screenFragment != null) {
            B screenStack = m10.getScreenStack();
            if (screenStack == null || !kotlin.jvm.internal.q.b(screenStack.getRootScreen(), screenFragment.getScreen())) {
                if (screenFragment.getScreen().getNativeBackButtonDismissalEnabled()) {
                    screenFragment.Y();
                    return;
                } else {
                    screenFragment.x();
                    return;
                }
            }
            Fragment parentFragment = screenFragment.getParentFragment();
            if (parentFragment instanceof J) {
                J j10 = (J) parentFragment;
                if (j10.getScreen().getNativeBackButtonDismissalEnabled()) {
                    j10.Y();
                } else {
                    j10.x();
                }
            }
        }
    }

    private final r getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof r) {
            return (r) parent;
        }
        return null;
    }

    private final B getScreenStack() {
        r screen = getScreen();
        C1972t container = screen != null ? screen.getContainer() : null;
        if (container instanceof B) {
            return (B) container;
        }
        return null;
    }

    private final void i() {
        r screen;
        if (getParent() == null || this.f26824u || (screen = getScreen()) == null || screen.h()) {
            return;
        }
        j();
    }

    public final void d(O child, int i10) {
        kotlin.jvm.internal.q.g(child, "child");
        this.f26810g.add(i10, child);
        i();
    }

    public final void f() {
        this.f26824u = true;
    }

    public final O g(int i10) {
        Object obj = this.f26810g.get(i10);
        kotlin.jvm.internal.q.f(obj, "get(...)");
        return (O) obj;
    }

    public final int getConfigSubviewsCount() {
        return this.f26810g.size();
    }

    public final J getScreenFragment() {
        ViewParent parent = getParent();
        if (!(parent instanceof r)) {
            return null;
        }
        Fragment fragment = ((r) parent).getFragment();
        if (fragment instanceof J) {
            return (J) fragment;
        }
        return null;
    }

    public final C1957d getToolbar() {
        return this.f26811h;
    }

    public final boolean h() {
        return this.f26812i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j() {
        Drawable navigationIcon;
        J screenFragment;
        J screenFragment2;
        ReactContext reactContextM;
        B screenStack = getScreenStack();
        boolean z10 = screenStack == null || kotlin.jvm.internal.q.b(screenStack.getTopScreen(), getParent());
        if (this.f26828y && z10 && !this.f26824u) {
            J screenFragment3 = getScreenFragment();
            androidx.appcompat.app.d dVar = (androidx.appcompat.app.d) (screenFragment3 != null ? screenFragment3.getActivity() : null);
            if (dVar == null) {
                return;
            }
            String str = this.f26818o;
            if (str != null) {
                if (kotlin.jvm.internal.q.b(str, "rtl")) {
                    this.f26811h.setLayoutDirection(1);
                } else if (kotlin.jvm.internal.q.b(this.f26818o, "ltr")) {
                    this.f26811h.setLayoutDirection(0);
                }
            }
            r screen = getScreen();
            if (screen != null) {
                if (getContext() instanceof ReactContext) {
                    Context context = getContext();
                    kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    reactContextM = (ReactContext) context;
                } else {
                    InterfaceC1978z fragmentWrapper = screen.getFragmentWrapper();
                    reactContextM = fragmentWrapper != null ? fragmentWrapper.m() : null;
                }
                U.f26851a.x(screen, dVar, reactContextM);
            }
            if (this.f26812i) {
                if (this.f26811h.getParent() == null || (screenFragment2 = getScreenFragment()) == null) {
                    return;
                }
                screenFragment2.k0();
                return;
            }
            if (this.f26811h.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                screenFragment.n0(this.f26811h);
            }
            if (this.f26826w) {
                Integer num = this.f26814k;
                this.f26811h.setPadding(0, num != null ? num.intValue() : 0, 0, 0);
            } else if (this.f26811h.getPaddingTop() > 0) {
                this.f26811h.setPadding(0, 0, 0, 0);
            }
            dVar.setSupportActionBar(this.f26811h);
            AbstractC1068a supportActionBar = dVar.getSupportActionBar();
            if (supportActionBar == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            this.f26811h.setContentInsetStartWithNavigation(this.f26808A);
            C1957d c1957d = this.f26811h;
            int i10 = this.f26829z;
            c1957d.J(i10, i10);
            J screenFragment4 = getScreenFragment();
            supportActionBar.s((screenFragment4 == null || !screenFragment4.S() || this.f26822s) ? false : true);
            this.f26811h.setNavigationOnClickListener(this.f26809B);
            J screenFragment5 = getScreenFragment();
            if (screenFragment5 != null) {
                screenFragment5.o0(this.f26823t);
            }
            J screenFragment6 = getScreenFragment();
            if (screenFragment6 != null) {
                screenFragment6.p0(this.f26813j);
            }
            supportActionBar.w(this.f26815l);
            if (TextUtils.isEmpty(this.f26815l)) {
                this.f26811h.setContentInsetStartWithNavigation(0);
            }
            TextView textViewA = f26807C.a(this.f26811h);
            int i11 = this.f26816m;
            if (i11 != 0) {
                this.f26811h.setTitleTextColor(i11);
            }
            if (textViewA != null) {
                String str2 = this.f26817n;
                if (str2 != null || this.f26820q > 0) {
                    int i12 = this.f26820q;
                    AssetManager assets = getContext().getAssets();
                    kotlin.jvm.internal.q.f(assets, "getAssets(...)");
                    textViewA.setTypeface(ReactTypefaceUtils.applyStyles(null, 0, i12, str2, assets));
                }
                float f10 = this.f26819p;
                if (f10 > 0.0f) {
                    textViewA.setTextSize(f10);
                }
            }
            Integer num2 = this.f26821r;
            if (num2 != null) {
                this.f26811h.setBackgroundColor(num2.intValue());
            }
            if (this.f26827x != 0 && (navigationIcon = this.f26811h.getNavigationIcon()) != null) {
                navigationIcon.setColorFilter(new PorterDuffColorFilter(this.f26827x, PorterDuff.Mode.SRC_ATOP));
            }
            for (int childCount = this.f26811h.getChildCount() - 1; -1 < childCount; childCount--) {
                if (this.f26811h.getChildAt(childCount) instanceof O) {
                    this.f26811h.removeViewAt(childCount);
                }
            }
            int size = this.f26810g.size();
            for (int i13 = 0; i13 < size; i13++) {
                Object obj = this.f26810g.get(i13);
                kotlin.jvm.internal.q.f(obj, "get(...)");
                O o10 = (O) obj;
                O.a type = o10.getType();
                if (type == O.a.BACK) {
                    View childAt = o10.getChildAt(0);
                    ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                    if (imageView == null) {
                        throw new JSApplicationIllegalArgumentException("Back button header config view should have Image as first child");
                    }
                    supportActionBar.u(imageView.getDrawable());
                } else {
                    Toolbar.g gVar = new Toolbar.g(-2, -1);
                    int i14 = b.f26830a[type.ordinal()];
                    if (i14 == 1) {
                        if (!this.f26825v) {
                            this.f26811h.setNavigationIcon((Drawable) null);
                        }
                        this.f26811h.setTitle((CharSequence) null);
                        gVar.f10773a = 8388611;
                    } else if (i14 == 2) {
                        gVar.f10773a = 8388613;
                    } else if (i14 == 3) {
                        ((ViewGroup.MarginLayoutParams) gVar).width = -1;
                        gVar.f10773a = 1;
                        this.f26811h.setTitle((CharSequence) null);
                    }
                    o10.setLayoutParams(gVar);
                    this.f26811h.addView(o10);
                }
            }
        }
    }

    public final void k() {
        this.f26810g.clear();
        i();
    }

    public final void l(int i10) {
        this.f26810g.remove(i10);
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f26828y = true;
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new I9.a(surfaceId, getId()));
        }
        if (this.f26814k == null) {
            this.f26814k = Build.VERSION.SDK_INT >= 30 ? Integer.valueOf(getRootWindowInsets().getInsets(WindowInsets.Type.systemBars()).top) : Integer.valueOf(getRootWindowInsets().getSystemWindowInsetTop());
        }
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f26828y = false;
        int surfaceId = UIManagerHelper.getSurfaceId(this);
        Context context = getContext();
        kotlin.jvm.internal.q.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag((ReactContext) context, getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new I9.c(surfaceId, getId()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    public final void setBackButtonInCustomView(boolean z10) {
        this.f26825v = z10;
    }

    public final void setBackgroundColor(Integer num) {
        this.f26821r = num;
    }

    public final void setDirection(String str) {
        this.f26818o = str;
    }

    public final void setHeaderHidden(boolean z10) {
        this.f26812i = z10;
    }

    public final void setHeaderTranslucent(boolean z10) {
        this.f26813j = z10;
    }

    public final void setHidden(boolean z10) {
        this.f26812i = z10;
    }

    public final void setHideBackButton(boolean z10) {
        this.f26822s = z10;
    }

    public final void setHideShadow(boolean z10) {
        this.f26823t = z10;
    }

    public final void setTintColor(int i10) {
        this.f26827x = i10;
    }

    public final void setTitle(String str) {
        this.f26815l = str;
    }

    public final void setTitleColor(int i10) {
        this.f26816m = i10;
    }

    public final void setTitleFontFamily(String str) {
        this.f26817n = str;
    }

    public final void setTitleFontSize(float f10) {
        this.f26819p = f10;
    }

    public final void setTitleFontWeight(String str) {
        this.f26820q = ReactTypefaceUtils.parseFontWeight(str);
    }

    public final void setTopInsetEnabled(boolean z10) {
        this.f26826w = z10;
    }

    public final void setTranslucent(boolean z10) {
        this.f26813j = z10;
    }
}
