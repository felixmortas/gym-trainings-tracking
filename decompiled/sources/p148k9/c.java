package p148k9;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.TouchesHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Event {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f30835b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f30836a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i10, int i11, d event) {
        super(i10, i11);
        q.g(event, "event");
        this.f30836a = event;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(TouchesHelper.TARGET_KEY, this.f30836a.g());
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        WritableMap writableMapCreateMap3 = Arguments.createMap();
        writableMapCreateMap3.putDouble("x", this.f30836a.e());
        writableMapCreateMap3.putDouble("y", this.f30836a.f());
        writableMapCreateMap3.putInt(ViewProps.POSITION, this.f30836a.d());
        H h10 = H.f36859a;
        writableMapCreateMap2.putMap(ViewProps.START, writableMapCreateMap3);
        WritableMap writableMapCreateMap4 = Arguments.createMap();
        writableMapCreateMap4.putDouble("x", this.f30836a.b());
        writableMapCreateMap4.putDouble("y", this.f30836a.c());
        writableMapCreateMap4.putInt(ViewProps.POSITION, this.f30836a.a());
        writableMapCreateMap2.putMap(ViewProps.END, writableMapCreateMap4);
        writableMapCreateMap.putMap("selection", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topFocusedInputSelectionChanged";
    }
}
