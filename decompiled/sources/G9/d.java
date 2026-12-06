package G9;

import F9.o;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f3193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f3194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f3195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f3196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f3197i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o handler) {
        super(handler);
        q.g(handler, "handler");
        this.f3193e = handler.J();
        this.f3194f = handler.K();
        this.f3195g = handler.H();
        this.f3196h = handler.I();
        this.f3197i = handler.V0();
    }

    @Override // G9.b
    public void a(WritableMap eventData) {
        q.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f3193e));
        eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f3194f));
        eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f3195g));
        eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f3196h));
        eventData.putInt("duration", this.f3197i);
    }
}
