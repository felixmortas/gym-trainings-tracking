package G9;

import F9.B;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f3216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f3217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f3218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f3219h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(B handler) {
        super(handler);
        q.g(handler, "handler");
        this.f3216e = handler.J();
        this.f3217f = handler.K();
        this.f3218g = handler.H();
        this.f3219h = handler.I();
    }

    @Override // G9.b
    public void a(WritableMap eventData) {
        q.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f3216e));
        eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f3217f));
        eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f3218g));
        eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f3219h));
    }
}
