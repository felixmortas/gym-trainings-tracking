package I9;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends Event {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f3630e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f3631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f3634d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(int i10, int i11, float f10, boolean z10, boolean z11, short s10) {
        super(i10, i11);
        this.f3631a = f10;
        this.f3632b = z10;
        this.f3633c = z11;
        this.f3634d = s10;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return this.f3634d;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, this.f3631a);
        writableMapCreateMap.putInt("closing", this.f3632b ? 1 : 0);
        writableMapCreateMap.putInt("goingForward", this.f3633c ? 1 : 0);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topTransitionProgress";
    }
}
