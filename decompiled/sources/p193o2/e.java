package p193o2;

import com.facebook.react.bridge.ReadableMap;
import io.sentry.metrics.MetricsBatchProcessor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p219q2.b;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f33239o = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f33240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f33241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f33244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33245f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f33246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f33247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33248i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f33251l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f33249j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f33250k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f33252m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f33253n = MetricsBatchProcessor.MAX_QUEUE_SIZE;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(ReadableMap readableMap) {
            e eVar = new e();
            if (readableMap != null) {
                eVar.n(b.b(readableMap, "hideSeekBar", false));
                eVar.d(b.b(readableMap, "hideDuration", false));
                eVar.k(b.b(readableMap, "hidePosition", false));
                eVar.j(b.b(readableMap, "hidePlayPause", false));
                eVar.e(b.b(readableMap, "hideForward", false));
                eVar.m(b.b(readableMap, "hideRewind", false));
                eVar.h(b.b(readableMap, "hideNext", false));
                eVar.l(b.b(readableMap, "hidePrevious", false));
                eVar.f(b.b(readableMap, "hideFullscreen", false));
                eVar.q(b.e(readableMap, "seekIncrementMS", MetricsBatchProcessor.MAX_QUEUE_SIZE));
                eVar.g(b.b(readableMap, "hideNavigationBarOnFullScreenMode", true));
                eVar.i(b.b(readableMap, "hideNotificationBarOnFullScreenMode", true));
                eVar.p(b.h(readableMap, "liveLabel", null));
                eVar.o(b.b(readableMap, "hideSettingButton", true));
            }
            return eVar;
        }

        private a() {
        }
    }

    public final boolean a() {
        return this.f33248i;
    }

    public final boolean b() {
        return this.f33249j;
    }

    public final boolean c() {
        return this.f33250k;
    }

    public final void d(boolean z10) {
        this.f33241b = z10;
    }

    public final void e(boolean z10) {
        this.f33244e = z10;
    }

    public final void f(boolean z10) {
        this.f33248i = z10;
    }

    public final void g(boolean z10) {
        this.f33249j = z10;
    }

    public final void h(boolean z10) {
        this.f33246g = z10;
    }

    public final void i(boolean z10) {
        this.f33250k = z10;
    }

    public final void j(boolean z10) {
        this.f33243d = z10;
    }

    public final void k(boolean z10) {
        this.f33242c = z10;
    }

    public final void l(boolean z10) {
        this.f33247h = z10;
    }

    public final void m(boolean z10) {
        this.f33245f = z10;
    }

    public final void n(boolean z10) {
        this.f33240a = z10;
    }

    public final void o(boolean z10) {
        this.f33252m = z10;
    }

    public final void p(String str) {
        this.f33251l = str;
    }

    public final void q(int i10) {
        this.f33253n = i10;
    }
}
