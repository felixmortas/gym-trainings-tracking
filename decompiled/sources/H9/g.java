package H9;

import com.facebook.react.uimanager.PointerEvents;
import com.facebook.react.uimanager.ReactPointerEventsView;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements ReactPointerEventsView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f f3494a;

    public g(f fVar) {
        this.f3494a = fVar;
    }

    public final void a(f fVar) {
        this.f3494a = fVar;
    }

    @Override // com.facebook.react.uimanager.ReactPointerEventsView
    public PointerEvents getPointerEvents() {
        PointerEvents pointerEvents;
        f fVar = this.f3494a;
        return (fVar == null || (pointerEvents = fVar.getPointerEvents()) == null) ? PointerEvents.NONE : pointerEvents;
    }
}
