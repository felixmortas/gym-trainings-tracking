package G9;

import F9.x;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f3212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f3213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f3214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double f3215h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(x handler) {
        super(handler);
        q.g(handler, "handler");
        this.f3212e = handler.W0();
        this.f3213f = handler.U0();
        this.f3214g = handler.V0();
        this.f3215h = handler.X0();
    }

    @Override // G9.b
    public void a(WritableMap eventData) {
        q.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble(ViewProps.ROTATION, this.f3212e);
        eventData.putDouble("anchorX", PixelUtil.toDIPFromPixel(this.f3213f));
        eventData.putDouble("anchorY", PixelUtil.toDIPFromPixel(this.f3214g));
        eventData.putDouble("velocity", this.f3215h);
    }
}
