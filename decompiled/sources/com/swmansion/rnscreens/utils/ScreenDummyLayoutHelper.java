package com.swmansion.rnscreens.utils;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.PixelUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.swmansion.rnscreens.M;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
@DoNotStrip
public final class ScreenDummyLayoutHelper implements LifecycleEventListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f27053j = new a(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static WeakReference f27054k = new WeakReference(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CoordinatorLayout f27055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppBarLayout f27056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f27057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Toolbar f27058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f27059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f27060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.swmansion.rnscreens.utils.a f27061g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference f27062h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f27063i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @DoNotStrip
        public final ScreenDummyLayoutHelper getInstance() {
            return (ScreenDummyLayoutHelper) ScreenDummyLayoutHelper.f27054k.get();
        }

        private a() {
        }
    }

    public ScreenDummyLayoutHelper(ReactApplicationContext reactContext) {
        q.g(reactContext, "reactContext");
        this.f27061g = com.swmansion.rnscreens.utils.a.f27064c.a();
        this.f27062h = new WeakReference(reactContext);
        try {
            System.loadLibrary("react_codegen_rnscreens");
        } catch (UnsatisfiedLinkError unused) {
            Log.w("ScreenDummyLayoutHelper", "[RNScreens] Failed to load react_codegen_rnscreens library.");
        }
        f27054k = new WeakReference(this);
        if (reactContext.hasCurrentActivity() && g(reactContext)) {
            return;
        }
        reactContext.addLifecycleEventListener(this);
    }

    @DoNotStrip
    private final float computeDummyLayout(int i10, boolean z10) {
        if (!this.f27063i && !g(j(new Function0() { // from class: L9.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenDummyLayoutHelper.e();
            }
        }))) {
            Log.e("ScreenDummyLayoutHelper", "[RNScreens] Failed to late-init layout while computing header height. This is most likely a race-condition-bug in react-native-screens, please file an issue at https://github.com/software-mansion/react-native-screens/issues");
            return 0.0f;
        }
        if (this.f27061g.c(new b(i10, z10))) {
            return this.f27061g.b();
        }
        View decorView = i().getWindow().getDecorView();
        q.f(decorView, "getDecorView(...)");
        int width = decorView.getWidth();
        int height = decorView.getHeight();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(width, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(height, 1073741824);
        AppBarLayout appBarLayout = null;
        if (z10) {
            Toolbar toolbar = this.f27058d;
            if (toolbar == null) {
                q.v("toolbar");
                toolbar = null;
            }
            toolbar.setTitle("");
            Toolbar toolbar2 = this.f27058d;
            if (toolbar2 == null) {
                q.v("toolbar");
                toolbar2 = null;
            }
            toolbar2.setContentInsetStartWithNavigation(0);
        } else {
            Toolbar toolbar3 = this.f27058d;
            if (toolbar3 == null) {
                q.v("toolbar");
                toolbar3 = null;
            }
            toolbar3.setTitle("FontSize123!#$");
            Toolbar toolbar4 = this.f27058d;
            if (toolbar4 == null) {
                q.v("toolbar");
                toolbar4 = null;
            }
            toolbar4.setContentInsetStartWithNavigation(this.f27060f);
        }
        M.a aVar = M.f26807C;
        Toolbar toolbar5 = this.f27058d;
        if (toolbar5 == null) {
            q.v("toolbar");
            toolbar5 = null;
        }
        TextView textViewA = aVar.a(toolbar5);
        if (textViewA != null) {
            textViewA.setTextSize(i10 != -1 ? i10 : this.f27059e);
        }
        CoordinatorLayout coordinatorLayout = this.f27055a;
        if (coordinatorLayout == null) {
            q.v("coordinatorLayout");
            coordinatorLayout = null;
        }
        coordinatorLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        CoordinatorLayout coordinatorLayout2 = this.f27055a;
        if (coordinatorLayout2 == null) {
            q.v("coordinatorLayout");
            coordinatorLayout2 = null;
        }
        coordinatorLayout2.layout(0, 0, width, height);
        AppBarLayout appBarLayout2 = this.f27056b;
        if (appBarLayout2 == null) {
            q.v("appBarLayout");
        } else {
            appBarLayout = appBarLayout2;
        }
        float dIPFromPixel = PixelUtil.toDIPFromPixel(appBarLayout.getHeight());
        this.f27061g = new com.swmansion.rnscreens.utils.a(new b(i10, z10), dIPFromPixel);
        return dIPFromPixel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e() {
        return "[RNScreens] Context was null-ed before dummy layout was initialized";
    }

    private final void f(Context context) {
        this.f27055a = new CoordinatorLayout(context);
        AppBarLayout appBarLayout = new AppBarLayout(context);
        appBarLayout.setLayoutParams(new CoordinatorLayout.f(-1, -2));
        this.f27056b = appBarLayout;
        Toolbar toolbar = new Toolbar(context);
        toolbar.setTitle("FontSize123!#$");
        AppBarLayout.d dVar = new AppBarLayout.d(-1, -2);
        dVar.g(0);
        toolbar.setLayoutParams(dVar);
        this.f27058d = toolbar;
        TextView textViewA = M.f26807C.a(toolbar);
        q.d(textViewA);
        this.f27059e = textViewA.getTextSize();
        Toolbar toolbar2 = this.f27058d;
        View view = null;
        if (toolbar2 == null) {
            q.v("toolbar");
            toolbar2 = null;
        }
        this.f27060f = toolbar2.getContentInsetStartWithNavigation();
        AppBarLayout appBarLayout2 = this.f27056b;
        if (appBarLayout2 == null) {
            q.v("appBarLayout");
            appBarLayout2 = null;
        }
        Toolbar toolbar3 = this.f27058d;
        if (toolbar3 == null) {
            q.v("toolbar");
            toolbar3 = null;
        }
        appBarLayout2.addView(toolbar3);
        View view2 = new View(context);
        view2.setLayoutParams(new CoordinatorLayout.f(-1, -1));
        this.f27057c = view2;
        CoordinatorLayout coordinatorLayout = this.f27055a;
        if (coordinatorLayout == null) {
            q.v("coordinatorLayout");
            coordinatorLayout = null;
        }
        AppBarLayout appBarLayout3 = this.f27056b;
        if (appBarLayout3 == null) {
            q.v("appBarLayout");
            appBarLayout3 = null;
        }
        coordinatorLayout.addView(appBarLayout3);
        View view3 = this.f27057c;
        if (view3 == null) {
            q.v("dummyContentView");
        } else {
            view = view3;
        }
        coordinatorLayout.addView(view);
        this.f27063i = true;
    }

    private final boolean g(ReactApplicationContext reactApplicationContext) {
        if (this.f27063i) {
            return true;
        }
        if (!reactApplicationContext.hasCurrentActivity()) {
            return false;
        }
        Activity currentActivity = reactApplicationContext.getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalArgumentException("[RNScreens] Attempt to use context detached from activity. This could happen only due to race-condition.");
        }
        synchronized (this) {
            if (this.f27063i) {
                return true;
            }
            f(currentActivity);
            H h10 = H.f36859a;
            return true;
        }
    }

    @DoNotStrip
    public static final ScreenDummyLayoutHelper getInstance() {
        return f27053j.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h() {
        return "[RNScreens] ReactContext missing in onHostResume! This should not happen.";
    }

    private final Activity i() {
        Activity currentActivity = k(this, null, 1, null).getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity;
        }
        throw new IllegalArgumentException("[RNScreens] Attempt to use context detached from activity");
    }

    private final ReactApplicationContext j(Function0 function0) {
        Object obj = this.f27062h.get();
        if (function0 == null) {
            function0 = new Function0() { // from class: L9.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ScreenDummyLayoutHelper.l();
                }
            };
        }
        if (obj != null) {
            return (ReactApplicationContext) obj;
        }
        throw new IllegalArgumentException(function0.invoke().toString());
    }

    static /* synthetic */ ReactApplicationContext k(ScreenDummyLayoutHelper screenDummyLayoutHelper, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = null;
        }
        return screenDummyLayoutHelper.j(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l() {
        return "[RNScreens] Attempt to require missing react context";
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.f27062h.get();
        if (reactApplicationContext != null) {
            reactApplicationContext.removeLifecycleEventListener(this);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        ReactApplicationContext reactApplicationContextJ = j(new Function0() { // from class: L9.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenDummyLayoutHelper.h();
            }
        });
        if (g(reactApplicationContextJ)) {
            reactApplicationContextJ.removeLifecycleEventListener(this);
        } else {
            Log.w("ScreenDummyLayoutHelper", "[RNScreens] Failed to initialise dummy layout in onHostResume.");
        }
    }
}
