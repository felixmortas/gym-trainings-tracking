package G9;

import F9.m;
import F9.z;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f3188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f3189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f3190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f3191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final z f3192i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m handler) {
        super(handler);
        q.g(handler, "handler");
        this.f3188e = handler.J();
        this.f3189f = handler.K();
        this.f3190g = handler.H();
        this.f3191h = handler.I();
        this.f3192i = handler.V0();
    }

    @Override // G9.b
    public void a(WritableMap eventData) {
        q.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f3188e));
        eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f3189f));
        eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f3190g));
        eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f3191h));
        if (this.f3192i.a() == -1.0d) {
            return;
        }
        eventData.putMap("stylusData", this.f3192i.b());
    }
}
