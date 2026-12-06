package p317x9;

import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.ArrayList;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends ReactViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThemedReactContext f38253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventDispatcher f38254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WindowManager f38255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f38256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ThemedReactContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.f38253a = reactContext;
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, getId());
        this.f38254b = eventDispatcherForReactTag;
        Object systemService = reactContext.getSystemService("window");
        q.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f38255c = (WindowManager) systemService;
        f fVar = new f(reactContext);
        this.f38256d = fVar;
        fVar.setEventDispatcher$react_native_keyboard_controller_release(eventDispatcherForReactTag);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList outChildren) {
        q.g(outChildren, "outChildren");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        UiThreadUtil.assertOnUiThread();
        this.f38256d.addView(view, i10);
    }

    public final void b() {
        if (this.f38256d.b()) {
            this.f38255c.removeView(this.f38256d);
        }
    }

    public final void c() {
        this.f38255c.addView(this.f38256d, new WindowManager.LayoutParams(-1, -1, 1000, 520, -3));
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
        q.g(event, "event");
        return false;
    }

    @Override // android.view.ViewGroup
    public View getChildAt(int i10) {
        return this.f38256d.getChildAt(i10);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.f38256d.getChildCount();
    }

    public final StateWrapper getStateWrapper() {
        return this.f38256d.getStateWrapper$react_native_keyboard_controller_release();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        UiThreadUtil.assertOnUiThread();
        if (view != null) {
            this.f38256d.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i10) {
        UiThreadUtil.assertOnUiThread();
        this.f38256d.removeView(getChildAt(i10));
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.f38256d.setStateWrapper$react_native_keyboard_controller_release(stateWrapper);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
