package G9;

import F9.t;
import F9.z;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f3199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f3200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f3201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f3202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f3203i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f3204j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f3205k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f3206l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z f3207m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(t handler) {
        super(handler);
        q.g(handler, "handler");
        this.f3199e = handler.J();
        this.f3200f = handler.K();
        this.f3201g = handler.H();
        this.f3202h = handler.I();
        this.f3203i = handler.V0();
        this.f3204j = handler.W0();
        this.f3205k = handler.X0();
        this.f3206l = handler.Y0();
        this.f3207m = handler.U0();
    }

    @Override // G9.b
    public void a(WritableMap eventData) {
        q.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f3199e));
        eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f3200f));
        eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f3201g));
        eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f3202h));
        eventData.putDouble("translationX", PixelUtil.toDIPFromPixel(this.f3203i));
        eventData.putDouble("translationY", PixelUtil.toDIPFromPixel(this.f3204j));
        eventData.putDouble("velocityX", PixelUtil.toDIPFromPixel(this.f3205k));
        eventData.putDouble("velocityY", PixelUtil.toDIPFromPixel(this.f3206l));
        if (this.f3207m.a() == -1.0d) {
            return;
        }
        eventData.putMap("stylusData", this.f3207m.b());
    }
}
