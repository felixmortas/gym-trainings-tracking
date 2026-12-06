package H9;

import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements ReactPointerEventsView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3493a;

    public f(b dimmingView) {
        q.g(dimmingView, "dimmingView");
        this.f3493a = dimmingView;
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        return !this.f3493a.getBlockGestures$react_native_screens_release() ? PointerEvents.AUTO : PointerEvents.NONE;
    }
}
