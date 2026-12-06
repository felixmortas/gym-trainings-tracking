package p148k9;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.TouchesHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Event {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0573a f30825b = new C0573a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f30826a;

    /* JADX INFO: renamed from: k9.a$a, reason: collision with other inner class name */
    public static final class C0573a {
        public /* synthetic */ C0573a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0573a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i10, int i11, b event) {
        super(i10, i11);
        q.g(event, "event");
        this.f30826a = event;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(TouchesHelper.TARGET_KEY, this.f30826a.e());
        writableMapCreateMap.putInt("parentScrollViewTarget", this.f30826a.d());
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble("x", this.f30826a.g());
        writableMapCreateMap2.putDouble("y", this.f30826a.h());
        writableMapCreateMap2.putDouble("width", this.f30826a.f());
        writableMapCreateMap2.putDouble("height", this.f30826a.c());
        writableMapCreateMap2.putDouble("absoluteX", this.f30826a.a());
        writableMapCreateMap2.putDouble("absoluteY", this.f30826a.b());
        H h10 = H.f36859a;
        writableMapCreateMap.putMap("layout", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return "topFocusedInputLayoutChanged";
    }
}
