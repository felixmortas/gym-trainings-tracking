package p148k9;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.TouchesHelper;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends Event {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f30846f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a.EnumC0574a f30847g = a.EnumC0574a.Move;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final a.EnumC0574a f30848h = a.EnumC0574a.Start;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a.EnumC0574a f30849i = a.EnumC0574a.End;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a.EnumC0574a f30850j = a.EnumC0574a.Interactive;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.EnumC0574a f30851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f30852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f30853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f30854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f30855e;

    public static final class a {

        /* JADX INFO: renamed from: k9.f$a$a, reason: collision with other inner class name */
        public enum EnumC0574a {
            Move("topKeyboardMove"),
            Start("topKeyboardMoveStart"),
            End("topKeyboardMoveEnd"),
            Interactive("topKeyboardMoveInteractive");


            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private static final /* synthetic */ EnumEntries f30861g = Cb.a.a(a());

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f30862a;

            EnumC0574a(String str) {
                this.f30862a = str;
            }

            public final String b() {
                return this.f30862a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC0574a a() {
            return f.f30849i;
        }

        public final EnumC0574a b() {
            return f.f30850j;
        }

        public final EnumC0574a c() {
            return f.f30847g;
        }

        public final EnumC0574a d() {
            return f.f30848h;
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i10, int i11, a.EnumC0574a event, double d10, double d11, int i12, int i13) {
        super(i10, i11);
        q.g(event, "event");
        this.f30851a = event;
        this.f30852b = d10;
        this.f30853c = d11;
        this.f30854d = i12;
        this.f30855e = i13;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, this.f30853c);
        writableMapCreateMap.putDouble("height", this.f30852b);
        writableMapCreateMap.putInt("duration", this.f30854d);
        writableMapCreateMap.putInt(TouchesHelper.TARGET_KEY, this.f30855e);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return this.f30851a.b();
    }
}
