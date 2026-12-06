package G9;

import F9.q;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3198e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(q handler) {
        super(handler);
        kotlin.jvm.internal.q.g(handler, "handler");
        this.f3198e = handler.c0();
    }

    @Override // G9.b
    public void a(WritableMap eventData) {
        kotlin.jvm.internal.q.g(eventData, "eventData");
        super.a(eventData);
        eventData.putBoolean("pointerInside", this.f3198e);
    }
}
