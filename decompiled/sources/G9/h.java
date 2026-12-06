package G9;

import F9.u;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f3208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f3209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f3210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double f3211h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(u handler) {
        super(handler);
        q.g(handler, "handler");
        this.f3208e = handler.Z0();
        this.f3209f = handler.X0();
        this.f3210g = handler.Y0();
        this.f3211h = handler.a1();
    }

    @Override // G9.b
    public void a(WritableMap eventData) {
        q.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("scale", this.f3208e);
        eventData.putDouble("focalX", PixelUtil.toDIPFromPixel(this.f3209f));
        eventData.putDouble("focalY", PixelUtil.toDIPFromPixel(this.f3210g));
        eventData.putDouble("velocity", this.f3211h);
    }
}
