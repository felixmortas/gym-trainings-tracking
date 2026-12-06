package p343z9;

import com.amazon.device.iap.internal.c.b;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Event {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0668a f39235c = new C0668a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f39237b;

    /* JADX INFO: renamed from: z9.a$a, reason: collision with other inner class name */
    public static final class C0668a {
        public /* synthetic */ C0668a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0668a() {
        }
    }

    public a(int i10, int i11, float f10) {
        super(i10);
        this.f39236a = i11;
        this.f39237b = (Float.isInfinite(f10) || Float.isNaN(f10)) ? 0.0f : f10;
    }

    private final WritableMap a() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(ViewProps.POSITION, this.f39236a);
        writableMapCreateMap.putDouble(b.as, this.f39237b);
        q.d(writableMapCreateMap);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public void dispatch(RCTEventEmitter rctEventEmitter) {
        q.g(rctEventEmitter, "rctEventEmitter");
        rctEventEmitter.receiveEvent(getViewTag(), getEventName(), a());
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topPageScroll";
    }
}
