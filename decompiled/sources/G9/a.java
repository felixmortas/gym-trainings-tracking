package G9;

import F9.C0769b;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f3180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f3181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f3182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f3183h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(C0769b handler) {
        super(handler);
        q.g(handler, "handler");
        this.f3180e = handler.J();
        this.f3181f = handler.K();
        this.f3182g = handler.H();
        this.f3183h = handler.I();
    }

    @Override // G9.b
    public void a(WritableMap eventData) {
        q.g(eventData, "eventData");
        super.a(eventData);
        eventData.putDouble("x", PixelUtil.toDIPFromPixel(this.f3180e));
        eventData.putDouble("y", PixelUtil.toDIPFromPixel(this.f3181f));
        eventData.putDouble("absoluteX", PixelUtil.toDIPFromPixel(this.f3182g));
        eventData.putDouble("absoluteY", PixelUtil.toDIPFromPixel(this.f3183h));
    }
}
