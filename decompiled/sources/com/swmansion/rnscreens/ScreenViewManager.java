package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.viewmanagers.RNSScreenManagerDelegate;
import com.facebook.react.viewmanagers.RNSScreenManagerInterface;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = ScreenViewManager.REACT_CLASS)
public class ScreenViewManager extends ViewGroupManager<r> implements RNSScreenManagerInterface<r> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNSScreen";
    private final ViewManagerDelegate<r> delegate = new RNSScreenManagerDelegate(this);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<r> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return p306wb.L.m(p293vb.w.a("topDismissed", MapBuilder.of("registrationName", "onDismissed")), p293vb.w.a("topWillAppear", MapBuilder.of("registrationName", "onWillAppear")), p293vb.w.a("topAppear", MapBuilder.of("registrationName", "onAppear")), p293vb.w.a("topWillDisappear", MapBuilder.of("registrationName", "onWillDisappear")), p293vb.w.a("topDisappear", MapBuilder.of("registrationName", "onDisappear")), p293vb.w.a("topHeaderHeightChange", MapBuilder.of("registrationName", "onHeaderHeightChange")), p293vb.w.a("topHeaderBackButtonClicked", MapBuilder.of("registrationName", "onHeaderBackButtonClicked")), p293vb.w.a("topTransitionProgress", MapBuilder.of("registrationName", "onTransitionProgress")), p293vb.w.a("topSheetDetentChanged", MapBuilder.of("registrationName", "onSheetDetentChanged")));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setCustomAnimationOnSwipe(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setFullScreenSwipeEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setFullScreenSwipeShadowEnabled(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setGestureResponseDistance(r rVar, ReadableMap readableMap) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setHideKeyboardOnSwipe(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setHomeIndicatorHidden(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setPreventNativeDismiss(r rVar, boolean z10) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setSwipeDirection(r rVar, String str) {
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setTransitionDuration(r rVar, int i10) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public r createViewInstance(ThemedReactContext reactContext) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        return new r(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(r view) {
        kotlin.jvm.internal.q.g(view, "view");
        super.onAfterUpdateTransaction(view);
        view.q();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(r parent, View view) {
        kotlin.jvm.internal.q.g(parent, "parent");
        kotlin.jvm.internal.q.g(view, "view");
        super.removeView(parent, view);
        if (view instanceof C1975w) {
            parent.setFooter(null);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    public void setActivityState(r view, float f10) {
        kotlin.jvm.internal.q.g(view, "view");
        setActivityState(view, (int) f10);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(defaultBoolean = true, name = "gestureEnabled")
    public void setGestureEnabled(r view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setGestureEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "nativeBackButtonDismissalEnabled")
    public void setNativeBackButtonDismissalEnabled(r view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setNativeBackButtonDismissalEnabled(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(customType = "Color", name = "navigationBarColor")
    public void setNavigationBarColor(r view, Integer num) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setNavigationBarColor(num);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "navigationBarHidden")
    public void setNavigationBarHidden(r view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setNavigationBarHidden(Boolean.valueOf(z10));
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(r view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setNavigationBarTranslucent(Boolean.valueOf(z10));
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "replaceAnimation")
    public void setReplaceAnimation(r view, String str) {
        r.c cVar;
        kotlin.jvm.internal.q.g(view, "view");
        if (str == null || kotlin.jvm.internal.q.b(str, "pop")) {
            cVar = r.c.POP;
        } else {
            if (!kotlin.jvm.internal.q.b(str, "push")) {
                throw new JSApplicationIllegalArgumentException("Unknown replace animation type " + str);
            }
            cVar = r.c.PUSH;
        }
        view.setReplaceAnimation(cVar);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "screenOrientation")
    public void setScreenOrientation(r view, String str) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setScreenOrientation(str);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "sheetAllowedDetents")
    public void setSheetAllowedDetents(r view, final ReadableArray readableArray) {
        kotlin.jvm.internal.q.g(view, "view");
        view.getSheetDetents().clear();
        if (readableArray == null || readableArray.size() == 0) {
            view.getSheetDetents().add(Double.valueOf(1.0d));
        } else {
            Qb.j.u(Qb.j.r(AbstractC2399p.T(Ob.e.f5593d.a(0, readableArray.size() - 1, 1)), new Function1() { // from class: com.swmansion.rnscreens.P
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Double.valueOf(readableArray.getDouble(((Integer) obj).intValue()));
                }
            }), view.getSheetDetents());
        }
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "sheetCornerRadius")
    public void setSheetCornerRadius(r view, float f10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setSheetCornerRadius(f10);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "sheetElevation")
    public void setSheetElevation(r rVar, int i10) {
        if (rVar != null) {
            rVar.setSheetElevation(i10);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "sheetExpandsWhenScrolledToEdge")
    public void setSheetExpandsWhenScrolledToEdge(r view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setSheetExpandsWhenScrolledToEdge(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "sheetGrabberVisible")
    public void setSheetGrabberVisible(r view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setSheetGrabberVisible(z10);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "sheetInitialDetent")
    public void setSheetInitialDetent(r view, int i10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setSheetInitialDetentIndex(i10);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "sheetLargestUndimmedDetent")
    public void setSheetLargestUndimmedDetent(r view, int i10) {
        kotlin.jvm.internal.q.g(view, "view");
        if (-1 > i10 || i10 >= 3) {
            throw new IllegalStateException("[RNScreens] sheetLargestUndimmedDetent on Android supports values between -1 and 2");
        }
        view.setSheetLargestUndimmedDetentIndex(i10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r4.equals(com.facebook.hermes.intl.Constants.COLLATION_DEFAULT) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        if (r4.equals("flip") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        if (r4.equals("simple_push") != false) goto L42;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @com.facebook.react.uimanager.annotations.ReactProp(name = "stackAnimation")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStackAnimation(com.swmansion.rnscreens.r r3, java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackAnimation(com.swmansion.rnscreens.r, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r4.equals("fullScreenModal") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r4.equals("containedTransparentModal") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r4.equals("containedModal") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (r4.equals("modal") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        r4 = com.swmansion.rnscreens.r.e.MODAL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0051, code lost:
    
        if (r4.equals("transparentModal") != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        r4 = com.swmansion.rnscreens.r.e.TRANSPARENT_MODAL;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @com.facebook.react.uimanager.annotations.ReactProp(name = "stackPresentation")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStackPresentation(com.swmansion.rnscreens.r r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.q.g(r3, r0)
            if (r4 == 0) goto L59
            int r0 = r4.hashCode()
            switch(r0) {
                case -76271493: goto L4b;
                case 3452698: goto L40;
                case 104069805: goto L35;
                case 438078970: goto L2c;
                case 955284238: goto L23;
                case 1171936146: goto L1a;
                case 1798290171: goto Lf;
                default: goto Le;
            }
        Le:
            goto L59
        Lf:
            java.lang.String r0 = "formSheet"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L59
            com.swmansion.rnscreens.r$e r4 = com.swmansion.rnscreens.r.e.FORM_SHEET
            goto L55
        L1a:
            java.lang.String r0 = "fullScreenModal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L59
            goto L3d
        L23:
            java.lang.String r0 = "containedTransparentModal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L59
            goto L53
        L2c:
            java.lang.String r0 = "containedModal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L59
            goto L3d
        L35:
            java.lang.String r0 = "modal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L59
        L3d:
            com.swmansion.rnscreens.r$e r4 = com.swmansion.rnscreens.r.e.MODAL
            goto L55
        L40:
            java.lang.String r0 = "push"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L59
            com.swmansion.rnscreens.r$e r4 = com.swmansion.rnscreens.r.e.PUSH
            goto L55
        L4b:
            java.lang.String r0 = "transparentModal"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L59
        L53:
            com.swmansion.rnscreens.r$e r4 = com.swmansion.rnscreens.r.e.TRANSPARENT_MODAL
        L55:
            r3.setStackPresentation(r4)
            return
        L59:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r3 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown presentation type "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackPresentation(com.swmansion.rnscreens.r, java.lang.String):void");
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "statusBarAnimation")
    public void setStatusBarAnimation(r view, String str) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setStatusBarAnimated(Boolean.valueOf((str == null || kotlin.jvm.internal.q.b("none", str)) ? false : true));
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(customType = "Color", name = "statusBarColor")
    public void setStatusBarColor(r view, Integer num) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setStatusBarColor(num);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "statusBarHidden")
    public void setStatusBarHidden(r view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setStatusBarHidden(Boolean.valueOf(z10));
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "statusBarStyle")
    public void setStatusBarStyle(r view, String str) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setStatusBarStyle(str);
    }

    @Override // com.facebook.react.viewmanagers.RNSScreenManagerInterface
    @ReactProp(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(r view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setStatusBarTranslucent(Boolean.valueOf(z10));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(r view, ReactStylesDiffMap reactStylesDiffMap, StateWrapper stateWrapper) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setStateWrapper(stateWrapper);
        return super.updateState(view, reactStylesDiffMap, stateWrapper);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(r parent, View child, int i10) {
        kotlin.jvm.internal.q.g(parent, "parent");
        kotlin.jvm.internal.q.g(child, "child");
        if (child instanceof C1973u) {
            parent.s((C1973u) child);
        } else if (child instanceof C1975w) {
            parent.setFooter((C1975w) child);
        }
        super.addView(parent, child, i10);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(r parent, int i10) {
        kotlin.jvm.internal.q.g(parent, "parent");
        if (parent.getChildAt(i10) instanceof C1975w) {
            parent.setFooter(null);
        }
        super.removeViewAt(parent, i10);
    }

    @ReactProp(name = "activityState")
    public final void setActivityState(r view, int i10) {
        kotlin.jvm.internal.q.g(view, "view");
        if (i10 == -1) {
            return;
        }
        if (i10 == 0) {
            view.setActivityState(r.a.INACTIVE);
        } else if (i10 == 1) {
            view.setActivityState(r.a.TRANSITIONING_OR_BELOW_TOP);
        } else {
            if (i10 != 2) {
                return;
            }
            view.setActivityState(r.a.ON_TOP);
        }
    }
}
