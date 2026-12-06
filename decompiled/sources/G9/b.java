package G9;

import F9.AbstractC0771d;
import com.facebook.react.bridge.WritableMap;
import io.sentry.protocol.SentryThread;
import io.sentry.rrweb.RRWebInteractionEvent;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3187d;

    public b(AbstractC0771d handler) {
        q.g(handler, "handler");
        this.f3184a = handler.M();
        this.f3185b = handler.R();
        this.f3186c = handler.Q();
        this.f3187d = handler.O();
    }

    public void a(WritableMap eventData) {
        q.g(eventData, "eventData");
        eventData.putInt("numberOfPointers", this.f3184a);
        eventData.putInt("handlerTag", this.f3185b);
        eventData.putInt(SentryThread.JsonKeys.STATE, this.f3186c);
        eventData.putInt(RRWebInteractionEvent.JsonKeys.POINTER_TYPE, this.f3187d);
    }
}
