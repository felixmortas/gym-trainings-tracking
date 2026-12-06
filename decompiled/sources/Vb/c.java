package Vb;

import Tb.InterfaceC0940m;
import Yb.F;
import Yb.I;
import io.sentry.metrics.MetricsBatchProcessor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC2192n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f8828a = new j(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8829b = I.e("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f8830c = I.e("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", MetricsBatchProcessor.MAX_QUEUE_SIZE, 0, 0, 12, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F f8831d = new F("BUFFERED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final F f8832e = new F("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final F f8833f = new F("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final F f8834g = new F("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final F f8835h = new F("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final F f8836i = new F("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final F f8837j = new F("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final F f8838k = new F("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final F f8839l = new F("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final F f8840m = new F("SUSPEND");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final F f8841n = new F("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final F f8842o = new F("FAILED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final F f8843p = new F("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final F f8844q = new F("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final F f8845r = new F("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final F f8846s = new F("NO_CLOSE_CAUSE");

    /* synthetic */ class a extends AbstractC2192n implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8847a = new a();

        a() {
            super(2, c.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
        }

        public final j b(long j10, j jVar) {
            return c.x(j10, jVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b(((Number) obj).longValue(), (j) obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long A(int i10) {
        if (i10 == 0) {
            return 0L;
        }
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        return Long.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(InterfaceC0940m interfaceC0940m, Object obj, Function1 function1) {
        Object objL = interfaceC0940m.l(obj, null, function1);
        if (objL == null) {
            return false;
        }
        interfaceC0940m.p(objL);
        return true;
    }

    static /* synthetic */ boolean C(InterfaceC0940m interfaceC0940m, Object obj, Function1 function1, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        return B(interfaceC0940m, obj, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j10, boolean z10) {
        return (z10 ? 4611686018427387904L : 0L) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(long j10, int i10) {
        return (((long) i10) << 60) + j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j x(long j10, j jVar) {
        return new j(j10, jVar, jVar.u(), 0);
    }

    public static final Pb.e y() {
        return a.f8847a;
    }

    public static final F z() {
        return f8839l;
    }
}
