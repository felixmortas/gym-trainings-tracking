package p317x9;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.JSTouchDispatcher;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.jvm.internal.q;
import p161l9.c;
import p213p9.a;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends ReactViewGroup implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThemedReactContext f38257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSTouchDispatcher f38258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f38259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EventDispatcher f38260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private StateWrapper f38261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f38262f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ThemedReactContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.f38257a = reactContext;
        this.f38258b = new JSTouchDispatcher(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.f38259c = new c(this);
        }
    }

    private final void c(int i10, int i11) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putDouble("screenWidth", p161l9.f.a(i10));
        writableNativeMap.putDouble("screenHeight", p161l9.f.a(i11));
        StateWrapper stateWrapper = this.f38261e;
        if (stateWrapper != null) {
            stateWrapper.updateState(writableNativeMap);
        }
    }

    public final boolean b() {
        return this.f38262f;
    }

    public final EventDispatcher getEventDispatcher$react_native_keyboard_controller_release() {
        return this.f38260d;
    }

    public final StateWrapper getStateWrapper$react_native_keyboard_controller_release() {
        return this.f38261e;
    }

    @Override // com.facebook.react.uimanager.RootView
    public void handleException(Throwable t10) {
        q.g(t10, "t");
        this.f38257a.getReactApplicationContext().handleException(new RuntimeException(t10));
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Point pointB = c.b(this.f38257a);
        c(pointB.x, pointB.y);
        this.f38262f = true;
    }

    @Override // com.facebook.react.uimanager.RootView
    public void onChildEndedNativeGesture(View childView, MotionEvent ev) {
        q.g(childView, "childView");
        q.g(ev, "ev");
        EventDispatcher eventDispatcher = this.f38260d;
        if (eventDispatcher != null) {
            this.f38258b.onChildEndedNativeGesture(ev, eventDispatcher);
        }
        c cVar = this.f38259c;
        if (cVar != null) {
            cVar.e();
        }
    }

    @Override // com.facebook.react.uimanager.RootView
    public void onChildStartedNativeGesture(MotionEvent motionEvent) {
        h.a.a(this, motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c(0, 0);
        this.f38262f = false;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    public boolean onHoverEvent(MotionEvent event) {
        c cVar;
        q.g(event, "event");
        EventDispatcher eventDispatcher = this.f38260d;
        if (eventDispatcher != null && (cVar = this.f38259c) != null) {
            cVar.c(event, eventDispatcher, false);
        }
        return super.onHoverEvent(event);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent event) {
        c cVar;
        q.g(event, "event");
        EventDispatcher eventDispatcher = this.f38260d;
        if (eventDispatcher != null && (cVar = this.f38259c) != null) {
            cVar.c(event, eventDispatcher, true);
        }
        return super.onInterceptHoverEvent(event);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        q.g(event, "event");
        EventDispatcher eventDispatcher = this.f38260d;
        if (eventDispatcher != null) {
            try {
                this.f38258b.handleTouchEvent(event, eventDispatcher);
                c cVar = this.f38259c;
                if (cVar != null) {
                    cVar.c(event, eventDispatcher, true);
                    H h10 = H.f36859a;
                }
            } catch (RuntimeException e10) {
                a.f34551a.c(g.f38263a, "Can not handle touch event", e10);
                H h11 = H.f36859a;
            }
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        c(i10, i11);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        q.g(event, "event");
        EventDispatcher eventDispatcher = this.f38260d;
        if (eventDispatcher != null) {
            try {
                this.f38258b.handleTouchEvent(event, eventDispatcher);
                c cVar = this.f38259c;
                if (cVar != null) {
                    cVar.c(event, eventDispatcher, false);
                    H h10 = H.f36859a;
                }
            } catch (RuntimeException e10) {
                a.f34551a.c(g.f38263a, "Can not handle touch event", e10);
                H h11 = H.f36859a;
            }
        }
        super.onTouchEvent(event);
        return true;
    }

    public final void setAttached$react_native_keyboard_controller_release(boolean z10) {
        this.f38262f = z10;
    }

    public final void setEventDispatcher$react_native_keyboard_controller_release(EventDispatcher eventDispatcher) {
        this.f38260d = eventDispatcher;
    }

    public final void setStateWrapper$react_native_keyboard_controller_release(StateWrapper stateWrapper) {
        this.f38261e = stateWrapper;
    }

    @Override // com.facebook.react.uimanager.RootView
    public void onChildStartedNativeGesture(View view, MotionEvent ev) {
        q.g(ev, "ev");
        EventDispatcher eventDispatcher = this.f38260d;
        if (eventDispatcher != null) {
            this.f38258b.onChildStartedNativeGesture(ev, eventDispatcher);
            c cVar = this.f38259c;
            if (cVar != null) {
                cVar.f(view, ev, eventDispatcher);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
    }
}
