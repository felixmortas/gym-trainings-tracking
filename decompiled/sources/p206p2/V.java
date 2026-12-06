package p206p2;

import Jb.n;
import Jb.o;
import Jb.s;
import Rb.m;
import app.notifee.core.event.LogEvent;
import com.brentvatne.exoplayer.X;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import io.sentry.protocol.Device;
import io.sentry.protocol.ViewHierarchyNode;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import p193o2.k;
import p193o2.l;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Function1 f33664A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f33665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s f33666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f33667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f33668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f33669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function2 f33670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function2 f33671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f33672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f33673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f33674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Function0 f33675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function0 f33676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Function0 f33677m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Function1 f33678n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Function1 f33679o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Function0 f33680p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Function1 f33681q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Function0 f33682r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Function1 f33683s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Function1 f33684t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Function1 f33685u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Function1 f33686v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Function1 f33687w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Function1 f33688x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Function1 f33689y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Function2 f33690z;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f33692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final EventDispatcher f33693c;

        public a(int i10, int i11, EventDispatcher dispatcher) {
            q.g(dispatcher, "dispatcher");
            this.f33691a = i10;
            this.f33692b = i11;
            this.f33693c = dispatcher;
        }

        public static /* synthetic */ void b(a aVar, EnumC2264a enumC2264a, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = null;
            }
            aVar.a(enumC2264a, function1);
        }

        public final void a(EnumC2264a event, Function1 function1) {
            q.g(event, "event");
            this.f33693c.dispatchEvent(new b(this.f33691a, this.f33692b, event, function1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b extends Event {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EnumC2264a f33694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Function1 f33695b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, int i11, EnumC2264a event, Function1 function1) {
            super(i10, i11);
            q.g(event, "event");
            this.f33694a = event;
            this.f33695b = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final H b(WritableMap writableMap) {
            q.g(writableMap, "<this>");
            return H.f36859a;
        }

        @Override // com.facebook.react.uimanager.events.Event
        protected WritableMap getEventData() {
            WritableMap writableMapCreateMap = Arguments.createMap();
            Function1 function1 = this.f33695b;
            if (function1 == null) {
                function1 = new Function1() { // from class: p2.W
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return V.b.b((WritableMap) obj);
                    }
                };
            }
            function1.invoke(writableMapCreateMap);
            return writableMapCreateMap;
        }

        @Override // com.facebook.react.uimanager.events.Event
        public String getEventName() {
            return "top" + m.q0(this.f33694a.b(), ViewProps.ON);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H A0(V v10, ArrayList arrayList, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putArray("textTracks", v10.q1(arrayList));
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H B0(a aVar, final V v10, final ArrayList arrayList) {
        aVar.a(EnumC2264a.EVENT_VIDEO_TRACKS, new Function1() { // from class: p2.L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.C0(this.f33646a, arrayList, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H C0(V v10, ArrayList arrayList, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putArray("videoTracks", v10.r1(arrayList));
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H D0(a aVar, final String textTrackData) {
        q.g(textTrackData, "textTrackData");
        aVar.a(EnumC2264a.EVENT_TEXT_TRACK_DATA_CHANGED, new Function1() { // from class: p2.J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.E0(textTrackData, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H E0(String str, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putString("subtitleTracks", str);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H F0(a aVar, final String adEvent, final Map map) {
        q.g(adEvent, "adEvent");
        aVar.a(EnumC2264a.EVENT_ON_RECEIVE_AD_EVENT, new Function1() { // from class: p2.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.G0(adEvent, map, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H G0(String str, Map map, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putString("event", str);
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                q.d(str2);
                writableMapCreateMap.putString(str2, str3);
            }
        }
        H h10 = H.f36859a;
        dispatch.putMap("data", writableMapCreateMap);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H H0(a aVar, final boolean z10) {
        aVar.a(EnumC2264a.EVENT_PICTURE_IN_PICTURE_STATUS_CHANGED, new Function1() { // from class: p2.A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.I0(z10, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H I0(boolean z10, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("isActive", z10);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H J0(a aVar, final String errorString, final Exception exception, final String errorCode) {
        q.g(errorString, "errorString");
        q.g(exception, "exception");
        q.g(errorCode, "errorCode");
        aVar.a(EnumC2264a.EVENT_ERROR, new Function1() { // from class: p2.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.K0(exception, errorString, errorCode, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H K0(Exception exc, String str, String str2, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        WritableMap writableMapCreateMap = Arguments.createMap();
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        q.f(string, "toString(...)");
        writableMapCreateMap.putString("errorString", str);
        writableMapCreateMap.putString("errorException", exc.toString());
        writableMapCreateMap.putString("errorCode", str2);
        writableMapCreateMap.putString("errorStackTrace", string);
        H h10 = H.f36859a;
        dispatch.putMap(LogEvent.LEVEL_ERROR, writableMapCreateMap);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H L0(a aVar, final long j10, final long j11, final long j12, final double d10) {
        aVar.a(EnumC2264a.EVENT_PROGRESS, new Function1() { // from class: p2.v
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.M0(j10, j11, j12, d10, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H M0(long j10, long j11, long j12, double d10, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putDouble("currentTime", j10 / 1000.0d);
        dispatch.putDouble("playableDuration", j11 / 1000.0d);
        dispatch.putDouble("seekableDuration", j12 / 1000.0d);
        dispatch.putDouble("currentPlaybackTime", d10);
        return H.f36859a;
    }

    private final WritableMap N0(int i10, int i11) {
        String str;
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (i10 > 0) {
            writableMapCreateMap.putInt("width", i10);
        }
        if (i11 > 0) {
            writableMapCreateMap.putInt("height", i11);
        }
        if (i10 > i11) {
            str = "landscape";
        } else {
            str = i10 < i11 ? "portrait" : "square";
        }
        writableMapCreateMap.putString(Device.JsonKeys.ORIENTATION, str);
        q.f(writableMapCreateMap, "apply(...)");
        return writableMapCreateMap;
    }

    private final WritableArray O0(ArrayList arrayList) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (arrayList != null) {
            int i10 = 0;
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC2399p.t();
                }
                l lVar = (l) obj;
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("index", i10);
                writableMapCreateMap.putString("title", lVar.d());
                String strC = lVar.c();
                if (strC != null) {
                    writableMapCreateMap.putString("type", strC);
                }
                String strB = lVar.b();
                if (strB != null) {
                    writableMapCreateMap.putString("language", strB);
                }
                if (lVar.a() > 0) {
                    writableMapCreateMap.putInt("bitrate", lVar.a());
                }
                writableMapCreateMap.putBoolean("selected", lVar.e());
                writableArrayCreateArray.pushMap(writableMapCreateMap);
                i10 = i11;
            }
        }
        q.f(writableArrayCreateArray, "apply(...)");
        return writableArrayCreateArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H U(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_LOAD_START, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H V(a aVar, final long j10, final int i10, final int i11, final String str) {
        aVar.a(EnumC2264a.EVENT_BANDWIDTH, new Function1() { // from class: p2.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.W(j10, i11, i10, str, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H W(long j10, int i10, int i11, String str, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putDouble("bitrate", j10);
        if (i10 > 0) {
            dispatch.putInt("width", i10);
        }
        if (i11 > 0) {
            dispatch.putInt("height", i11);
        }
        if (str != null) {
            dispatch.putString("trackId", str);
        }
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H X(a aVar, final boolean z10, final boolean z11) {
        aVar.a(EnumC2264a.EVENT_PLAYBACK_STATE_CHANGED, new Function1() { // from class: p2.E
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.Y(z10, z11, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H Y(boolean z10, boolean z11, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("isPlaying", z10);
        dispatch.putBoolean("isSeeking", z11);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H Z(a aVar, final long j10, final long j11) {
        aVar.a(EnumC2264a.EVENT_SEEK, new Function1() { // from class: p2.G
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.a0(j10, j11, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H a0(long j10, long j11, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putDouble("currentTime", j10 / 1000.0d);
        dispatch.putDouble("seekTime", j11 / 1000.0d);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H b0(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_END, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H c0(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_FULLSCREEN_WILL_PRESENT, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H d0(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_FULLSCREEN_DID_PRESENT, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H e0(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_FULLSCREEN_WILL_DISMISS, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H f0(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_FULLSCREEN_DID_DISMISS, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H g0(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_READY, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H h0(a aVar, final boolean z10) {
        aVar.a(EnumC2264a.EVENT_BUFFER, new Function1() { // from class: p2.K
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.i0(z10, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H i0(boolean z10, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("isBuffering", z10);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H j0(a aVar, final boolean z10) {
        aVar.a(EnumC2264a.EVENT_CONTROLS_VISIBILITY_CHANGE, new Function1() { // from class: p2.H
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.k0(z10, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H k0(boolean z10, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("isVisible", z10);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H l0(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_IDLE, null, 2, null);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H m0(a aVar, final V v10, final long j10, final long j11, final int i10, final int i11, final ArrayList audioTracks, final ArrayList textTracks, final ArrayList videoTracks, final String str) {
        q.g(audioTracks, "audioTracks");
        q.g(textTracks, "textTracks");
        q.g(videoTracks, "videoTracks");
        aVar.a(EnumC2264a.EVENT_LOAD, new Function1() { // from class: p2.N
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.n0(j10, j11, v10, i10, i11, str, videoTracks, audioTracks, textTracks, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H n0(long j10, long j11, V v10, int i10, int i11, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putDouble("duration", j10 / 1000.0d);
        dispatch.putDouble("currentTime", j11 / 1000.0d);
        dispatch.putMap("naturalSize", v10.N0(i10, i11));
        if (str != null) {
            dispatch.putString("trackId", str);
        }
        dispatch.putArray("videoTracks", v10.r1(arrayList));
        dispatch.putArray("audioTracks", v10.O0(arrayList2));
        dispatch.putArray("textTracks", v10.q1(arrayList3));
        dispatch.putBoolean("canPlayFastForward", true);
        dispatch.putBoolean("canPlaySlowForward", true);
        dispatch.putBoolean("canPlaySlowReverse", true);
        dispatch.putBoolean("canPlayReverse", true);
        dispatch.putBoolean("canPlayFastForward", true);
        dispatch.putBoolean("canStepBackward", true);
        dispatch.putBoolean("canStepForward", true);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H o0(a aVar, final ArrayList metadataArrayList) {
        q.g(metadataArrayList, "metadataArrayList");
        if (metadataArrayList.size() == 0) {
            return H.f36859a;
        }
        aVar.a(EnumC2264a.EVENT_TIMED_METADATA, new Function1() { // from class: p2.F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.p0(metadataArrayList, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H p0(ArrayList arrayList, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        int i10 = 0;
        for (Object obj : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC2399p.t();
            }
            k kVar = (k) obj;
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString(ViewHierarchyNode.JsonKeys.IDENTIFIER, kVar.a());
            writableMapCreateMap.putString("value", kVar.b());
            writableArrayCreateArray.pushMap(writableMapCreateMap);
            i10 = i11;
        }
        H h10 = H.f36859a;
        dispatch.putArray("metadata", writableArrayCreateArray);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H q0(a aVar) {
        a.b(aVar, EnumC2264a.EVENT_AUDIO_BECOMING_NOISY, null, 2, null);
        return H.f36859a;
    }

    private final WritableArray q1(ArrayList arrayList) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (arrayList != null) {
            int i10 = 0;
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC2399p.t();
                }
                l lVar = (l) obj;
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("index", i10);
                writableMapCreateMap.putString("title", lVar.d());
                writableMapCreateMap.putString("type", lVar.c());
                writableMapCreateMap.putString("language", lVar.b());
                writableMapCreateMap.putBoolean("selected", lVar.e());
                writableArrayCreateArray.pushMap(writableMapCreateMap);
                i10 = i11;
            }
        }
        q.f(writableArrayCreateArray, "apply(...)");
        return writableArrayCreateArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H r0(a aVar, final boolean z10) {
        aVar.a(EnumC2264a.EVENT_AUDIO_FOCUS_CHANGE, new Function1() { // from class: p2.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.s0(z10, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    private final WritableArray r1(ArrayList arrayList) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (arrayList != null) {
            int i10 = 0;
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    AbstractC2399p.t();
                }
                p193o2.m mVar = (p193o2.m) obj;
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("width", mVar.g());
                writableMapCreateMap.putInt("height", mVar.c());
                writableMapCreateMap.putInt("bitrate", mVar.a());
                writableMapCreateMap.putString("codecs", mVar.b());
                writableMapCreateMap.putString("trackId", mVar.f());
                writableMapCreateMap.putInt("index", mVar.d());
                writableMapCreateMap.putBoolean("selected", mVar.h());
                writableMapCreateMap.putInt(ViewProps.ROTATION, mVar.e());
                writableArrayCreateArray.pushMap(writableMapCreateMap);
                i10 = i11;
            }
        }
        q.f(writableArrayCreateArray, "apply(...)");
        return writableArrayCreateArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H s0(boolean z10, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putBoolean("hasAudioFocus", z10);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H t0(a aVar, final float f10) {
        aVar.a(EnumC2264a.EVENT_PLAYBACK_RATE_CHANGE, new Function1() { // from class: p2.C
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.u0(f10, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H u0(float f10, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putDouble("playbackRate", f10);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H v0(a aVar, final float f10) {
        aVar.a(EnumC2264a.EVENT_VOLUME_CHANGE, new Function1() { // from class: p2.M
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.w0(f10, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H w0(float f10, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putDouble("volume", f10);
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H x0(a aVar, final V v10, final ArrayList arrayList) {
        aVar.a(EnumC2264a.EVENT_AUDIO_TRACKS, new Function1() { // from class: p2.B
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.y0(this.f33632a, arrayList, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H y0(V v10, ArrayList arrayList, WritableMap dispatch) {
        q.g(dispatch, "$this$dispatch");
        dispatch.putArray("audioTracks", v10.O0(arrayList));
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H z0(a aVar, final V v10, final ArrayList arrayList) {
        aVar.a(EnumC2264a.EVENT_TEXT_TRACKS, new Function1() { // from class: p2.D
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return V.A0(this.f33635a, arrayList, (WritableMap) obj);
            }
        });
        return H.f36859a;
    }

    public final void P0(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33683s = function1;
    }

    public final void Q0(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33686v = function1;
    }

    public final void R0(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33679o = function1;
    }

    public final void S0(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33664A = function1;
    }

    public final void T(ThemedReactContext reactContext, X view) {
        q.g(reactContext, "reactContext");
        q.g(view, "view");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(reactContext, view.getId());
        int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
        if (eventDispatcherForReactTag != null) {
            final a aVar = new a(surfaceId, view.getId(), eventDispatcherForReactTag);
            k1(new Function0() { // from class: p2.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.U(aVar);
                }
            });
            j1(new s() { // from class: p2.d
                @Override // Jb.s
                public final Object e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
                    return V.m0(aVar, this, ((Long) obj).longValue(), ((Long) obj2).longValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), (ArrayList) obj5, (ArrayList) obj6, (ArrayList) obj7, (String) obj8);
                }
            });
            d1(new n() { // from class: p2.l
                @Override // Jb.n
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return V.J0(aVar, (String) obj, (Exception) obj2, (String) obj3);
                }
            });
            m1(new o() { // from class: p2.n
                @Override // Jb.o
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return V.L0(aVar, ((Long) obj).longValue(), ((Long) obj2).longValue(), ((Long) obj3).longValue(), ((Double) obj4).doubleValue());
                }
            });
            a1(new o() { // from class: p2.o
                @Override // Jb.o
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return V.V(aVar, ((Long) obj).longValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), (String) obj4);
                }
            });
            l1(new Function2() { // from class: p2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return V.X(aVar, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
                }
            });
            n1(new Function2() { // from class: p2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return V.Z(aVar, ((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            });
            c1(new Function0() { // from class: p2.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.b0(aVar);
                }
            });
            h1(new Function0() { // from class: p2.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.c0(aVar);
                }
            });
            f1(new Function0() { // from class: p2.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.d0(aVar);
                }
            });
            g1(new Function0() { // from class: p2.m
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.e0(aVar);
                }
            });
            e1(new Function0() { // from class: p2.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.f0(aVar);
                }
            });
            U0(new Function0() { // from class: p2.I
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.g0(aVar);
                }
            });
            b1(new Function1() { // from class: p2.O
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.h0(aVar, ((Boolean) obj).booleanValue());
                }
            });
            R0(new Function1() { // from class: p2.P
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.j0(aVar, ((Boolean) obj).booleanValue());
                }
            });
            i1(new Function0() { // from class: p2.Q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.l0(aVar);
                }
            });
            Y0(new Function1() { // from class: p2.S
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.o0(aVar, (ArrayList) obj);
                }
            });
            Z0(new Function0() { // from class: p2.T
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return V.q0(aVar);
                }
            });
            P0(new Function1() { // from class: p2.U
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.r0(aVar, ((Boolean) obj).booleanValue());
                }
            });
            T0(new Function1() { // from class: p2.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.t0(aVar, ((Float) obj).floatValue());
                }
            });
            p1(new Function1() { // from class: p2.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.v0(aVar, ((Float) obj).floatValue());
                }
            });
            Q0(new Function1() { // from class: p2.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.x0(aVar, this, (ArrayList) obj);
                }
            });
            X0(new Function1() { // from class: p2.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.z0(aVar, this, (ArrayList) obj);
                }
            });
            o1(new Function1() { // from class: p2.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.B0(aVar, this, (ArrayList) obj);
                }
            });
            W0(new Function1() { // from class: p2.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.D0(aVar, (String) obj);
                }
            });
            V0(new Function2() { // from class: p2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return V.F0(aVar, (String) obj, (Map) obj2);
                }
            });
            S0(new Function1() { // from class: p2.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V.H0(aVar, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public final void T0(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33684t = function1;
    }

    public final void U0(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33677m = function0;
    }

    public final void V0(Function2 function2) {
        q.g(function2, "<set-?>");
        this.f33690z = function2;
    }

    public final void W0(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33689y = function1;
    }

    public final void X0(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33687w = function1;
    }

    public final void Y0(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33681q = function1;
    }

    public final void Z0(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33682r = function0;
    }

    public final void a1(o oVar) {
        q.g(oVar, "<set-?>");
        this.f33669e = oVar;
    }

    public final void b1(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33678n = function1;
    }

    public final void c1(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33672h = function0;
    }

    public final void d1(n nVar) {
        q.g(nVar, "<set-?>");
        this.f33667c = nVar;
    }

    public final void e1(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33676l = function0;
    }

    public final void f1(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33674j = function0;
    }

    public final void g1(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33675k = function0;
    }

    public final void h1(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33673i = function0;
    }

    public final void i1(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33680p = function0;
    }

    public final void j1(s sVar) {
        q.g(sVar, "<set-?>");
        this.f33666b = sVar;
    }

    public final void k1(Function0 function0) {
        q.g(function0, "<set-?>");
        this.f33665a = function0;
    }

    public final void l1(Function2 function2) {
        q.g(function2, "<set-?>");
        this.f33670f = function2;
    }

    public final void m1(o oVar) {
        q.g(oVar, "<set-?>");
        this.f33668d = oVar;
    }

    public final void n1(Function2 function2) {
        q.g(function2, "<set-?>");
        this.f33671g = function2;
    }

    public final void o1(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33688x = function1;
    }

    public final void p1(Function1 function1) {
        q.g(function1, "<set-?>");
        this.f33685u = function1;
    }
}
