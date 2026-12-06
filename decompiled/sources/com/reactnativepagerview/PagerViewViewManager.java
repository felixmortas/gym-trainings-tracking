package com.reactnativepagerview;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.viewmanagers.RNCViewPagerManagerDelegate;
import com.facebook.react.viewmanagers.RNCViewPagerManagerInterface;
import com.facebook.soloader.SoLoader;
import io.sentry.protocol.Device;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = "RNCViewPager")
public final class PagerViewViewManager extends ViewGroupManager<com.reactnativepagerview.b> implements RNCViewPagerManagerInterface<com.reactnativepagerview.b> {
    public static final a Companion = new a(null);
    private final ViewManagerDelegate<com.reactnativepagerview.b> mDelegate = new RNCViewPagerManagerDelegate(this);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b extends androidx.viewpager2.widget.f.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ThemedReactContext f26328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.reactnativepagerview.b f26329b;

        b(ThemedReactContext themedReactContext, com.reactnativepagerview.b bVar) {
            this.f26328a = themedReactContext;
            this.f26329b = bVar;
        }

        @Override // androidx.viewpager2.widget.f.i
        public void a(int i10) {
            String str;
            super.a(i10);
            if (i10 == 0) {
                str = "idle";
            } else if (i10 == 1) {
                str = "dragging";
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("Unsupported pageScrollState");
                }
                str = "settling";
            }
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(this.f26328a, this.f26329b.getId());
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new p343z9.b(this.f26329b.getId(), str));
            }
        }

        @Override // androidx.viewpager2.widget.f.i
        public void b(int i10, float f10, int i11) {
            super.b(i10, f10, i11);
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(this.f26328a, this.f26329b.getId());
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new p343z9.a(this.f26329b.getId(), i10, f10));
            }
        }

        @Override // androidx.viewpager2.widget.f.i
        public void c(int i10) {
            super.c(i10);
            EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(this.f26328a, this.f26329b.getId());
            if (eventDispatcherForReactTag != null) {
                eventDispatcherForReactTag.dispatchEvent(new p343z9.c(this.f26329b.getId(), i10));
            }
        }
    }

    static {
        String str = com.reactnativepagerview.a.f26330a;
        if (str != null) {
            SoLoader.t(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewInstance$lambda$0(androidx.viewpager2.widget.f fVar, ThemedReactContext themedReactContext, com.reactnativepagerview.b bVar) {
        fVar.g(new b(themedReactContext, bVar));
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(themedReactContext, bVar.getId());
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(new p343z9.c(bVar.getId(), fVar.getCurrentItem()));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<com.reactnativepagerview.b> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Map<String, String>> getExportedCustomDirectEventTypeConstants() {
        Map<String, Map<String, String>> mapOf = MapBuilder.of("topPageScroll", MapBuilder.of("registrationName", "onPageScroll"), "topPageScrollStateChanged", MapBuilder.of("registrationName", "onPageScrollStateChanged"), "topPageSelected", MapBuilder.of("registrationName", "onPageSelected"));
        q.f(mapOf, "of(...)");
        return mapOf;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCViewPager";
    }

    public final void goTo(com.reactnativepagerview.b bVar, int i10, boolean z10) throws ClassNotFoundException {
        if (bVar == null) {
            return;
        }
        i iVar = i.f26345a;
        androidx.viewpager2.widget.f fVarJ = iVar.j(bVar);
        p273u4.a.c(fVarJ);
        RecyclerView.h adapter = fVarJ.getAdapter();
        Integer numValueOf = adapter != null ? Integer.valueOf(adapter.e()) : null;
        if (numValueOf == null || numValueOf.intValue() <= 0 || i10 < 0 || i10 >= numValueOf.intValue()) {
            return;
        }
        iVar.q(fVarJ, i10, z10);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.IViewManagerWithChildren
    public boolean needsCustomLayoutForChildren() {
        return i.f26345a.k();
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(name = "keyboardDismissMode")
    public void setKeyboardDismissMode(com.reactnativepagerview.b bVar, String str) {
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(name = "overdrag")
    public void setOverdrag(com.reactnativepagerview.b bVar, boolean z10) {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public com.reactnativepagerview.b createViewInstance(final ThemedReactContext reactContext) {
        q.g(reactContext, "reactContext");
        final com.reactnativepagerview.b bVar = new com.reactnativepagerview.b(reactContext);
        bVar.setId(View.generateViewId());
        bVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        bVar.setSaveEnabled(false);
        final androidx.viewpager2.widget.f fVar = new androidx.viewpager2.widget.f(reactContext);
        fVar.setAdapter(new j());
        fVar.setSaveEnabled(false);
        fVar.post(new Runnable() { // from class: com.reactnativepagerview.d
            @Override // java.lang.Runnable
            public final void run() {
                PagerViewViewManager.createViewInstance$lambda$0(fVar, reactContext, bVar);
            }
        });
        bVar.addView(fVar);
        return bVar;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(com.reactnativepagerview.b root, String commandId, ReadableArray readableArray) {
        q.g(root, "root");
        q.g(commandId, "commandId");
        this.mDelegate.receiveCommand(root, commandId, readableArray);
    }

    @Override // com.facebook.react.uimanager.IViewGroupManager
    public void removeAllViews(com.reactnativepagerview.b parent) throws ClassNotFoundException {
        q.g(parent, "parent");
        i.f26345a.n(parent);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(com.reactnativepagerview.b parent, View view) throws ClassNotFoundException {
        q.g(parent, "parent");
        q.g(view, "view");
        i.f26345a.o(parent, view);
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(defaultInt = 0, name = "initialPage")
    public void setInitialPage(com.reactnativepagerview.b bVar, int i10) throws ClassNotFoundException {
        if (bVar != null) {
            i.f26345a.r(bVar, i10);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(name = ViewProps.LAYOUT_DIRECTION)
    public void setLayoutDirection(com.reactnativepagerview.b bVar, String str) throws ClassNotFoundException {
        if (bVar == null || str == null) {
            return;
        }
        i.f26345a.t(bVar, str);
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(defaultInt = -1, name = "offscreenPageLimit")
    public void setOffscreenPageLimit(com.reactnativepagerview.b bVar, int i10) {
        if (bVar != null) {
            i.f26345a.u(bVar, i10);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(name = Device.JsonKeys.ORIENTATION)
    public void setOrientation(com.reactnativepagerview.b bVar, String str) {
        if (bVar == null || str == null) {
            return;
        }
        i.f26345a.v(bVar, str);
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(name = "overScrollMode")
    public void setOverScrollMode(com.reactnativepagerview.b bVar, String str) {
        if (bVar == null || str == null) {
            return;
        }
        i.f26345a.w(bVar, str);
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    public void setPage(com.reactnativepagerview.b bVar, int i10) throws ClassNotFoundException {
        goTo(bVar, i10, true);
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(defaultInt = 0, name = "pageMargin")
    public void setPageMargin(com.reactnativepagerview.b bVar, int i10) throws ClassNotFoundException {
        if (bVar != null) {
            i.f26345a.x(bVar, i10);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    public void setPageWithoutAnimation(com.reactnativepagerview.b bVar, int i10) throws ClassNotFoundException {
        goTo(bVar, i10, false);
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    @ReactProp(defaultBoolean = true, name = "scrollEnabled")
    public void setScrollEnabled(com.reactnativepagerview.b bVar, boolean z10) {
        if (bVar != null) {
            i.f26345a.z(bVar, z10);
        }
    }

    @Override // com.facebook.react.viewmanagers.RNCViewPagerManagerInterface
    public void setScrollEnabledImperatively(com.reactnativepagerview.b bVar, boolean z10) {
        if (bVar != null) {
            i.f26345a.z(bVar, z10);
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(com.reactnativepagerview.b host, View child, int i10) throws ClassNotFoundException {
        q.g(host, "host");
        q.g(child, "child");
        i.f26345a.e(host, child, i10);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(com.reactnativepagerview.b parent, int i10) {
        q.g(parent, "parent");
        return i.f26345a.h(parent, i10);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(com.reactnativepagerview.b parent) {
        q.g(parent, "parent");
        return i.f26345a.i(parent);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(com.reactnativepagerview.b parent, int i10) throws ClassNotFoundException {
        q.g(parent, "parent");
        i.f26345a.p(parent, i10);
    }
}
