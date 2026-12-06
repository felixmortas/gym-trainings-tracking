package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.view.ReactViewGroup;
import com.facebook.react.views.view.ReactViewManager;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = SafeAreaViewManager.REACT_CLASS)
public final class SafeAreaViewManager extends ReactViewManager {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "RNCSafeAreaView";

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<p> getShadowNodeClass() {
        return p.class;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x006b  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    @ReactProp(name = "edges")
    public final void setEdges(k view, ReadableMap readableMap) {
        l lVarValueOf;
        l lVarValueOf2;
        l lVarValueOf3;
        l lVarValueOf4;
        kotlin.jvm.internal.q.g(view, "view");
        if (readableMap != null) {
            String string = readableMap.getString("top");
            if (string != null) {
                String upperCase = string.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.q.f(upperCase, "toUpperCase(...)");
                lVarValueOf = l.valueOf(upperCase);
                if (lVarValueOf == null) {
                    lVarValueOf = l.OFF;
                }
            } else {
                lVarValueOf = l.OFF;
            }
            String string2 = readableMap.getString(ViewProps.RIGHT);
            if (string2 != null) {
                String upperCase2 = string2.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.q.f(upperCase2, "toUpperCase(...)");
                lVarValueOf2 = l.valueOf(upperCase2);
                if (lVarValueOf2 == null) {
                    lVarValueOf2 = l.OFF;
                }
            } else {
                lVarValueOf2 = l.OFF;
            }
            String string3 = readableMap.getString(ViewProps.BOTTOM);
            if (string3 != null) {
                String upperCase3 = string3.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.q.f(upperCase3, "toUpperCase(...)");
                lVarValueOf3 = l.valueOf(upperCase3);
                if (lVarValueOf3 == null) {
                    lVarValueOf3 = l.OFF;
                }
            } else {
                lVarValueOf3 = l.OFF;
            }
            String string4 = readableMap.getString("left");
            if (string4 != null) {
                String upperCase4 = string4.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.q.f(upperCase4, "toUpperCase(...)");
                lVarValueOf4 = l.valueOf(upperCase4);
                if (lVarValueOf4 == null) {
                    lVarValueOf4 = l.OFF;
                }
            } else {
                lVarValueOf4 = l.OFF;
            }
            view.setEdges(new m(lVarValueOf, lVarValueOf2, lVarValueOf3, lVarValueOf4));
        }
    }

    @ReactProp(name = "mode")
    public final void setMode(k view, String str) {
        kotlin.jvm.internal.q.g(view, "view");
        if (kotlin.jvm.internal.q.b(str, ViewProps.PADDING)) {
            view.setMode(o.PADDING);
        } else if (kotlin.jvm.internal.q.b(str, ViewProps.MARGIN)) {
            view.setMode(o.MARGIN);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ReactViewGroup view, ReactStylesDiffMap reactStylesDiffMap, StateWrapper stateWrapper) {
        kotlin.jvm.internal.q.g(view, "view");
        ((k) view).setStateWrapper(stateWrapper);
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public p createShadowNodeInstance() {
        return new p();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public k createViewInstance(ThemedReactContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        return new k(context);
    }
}
