package I9;

import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.rnscreens.C1977y;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.swmansion.rnscreens.r f3629a;

    public i(com.swmansion.rnscreens.r screen) {
        kotlin.jvm.internal.q.g(screen, "screen");
        this.f3629a = screen;
    }

    public final H a() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.dispatchEvent(new f(g(), this.f3629a.getId()));
        return H.f36859a;
    }

    public final H b() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.dispatchEvent(new g(g(), this.f3629a.getId()));
        return H.f36859a;
    }

    public final H c() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.dispatchEvent(new k(g(), this.f3629a.getId()));
        return H.f36859a;
    }

    public final H d() {
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF == null) {
            return null;
        }
        eventDispatcherF.dispatchEvent(new l(g(), this.f3629a.getId()));
        return H.f36859a;
    }

    public final void e(float f10, boolean z10, boolean z11) {
        float fI = Ob.k.i(f10, 0.0f, 1.0f);
        short sA = C1977y.f27084h.a(fI);
        EventDispatcher eventDispatcherF = f();
        if (eventDispatcherF != null) {
            eventDispatcherF.dispatchEvent(new j(g(), this.f3629a.getId(), fI, z10, z11, sA));
        }
    }

    public final EventDispatcher f() {
        return this.f3629a.getReactEventDispatcher();
    }

    public final int g() {
        return UIManagerHelper.getSurfaceId(this.f3629a);
    }
}
