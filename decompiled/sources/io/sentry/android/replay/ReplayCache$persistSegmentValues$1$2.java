package io.sentry.android.replay;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class ReplayCache$persistSegmentValues$1$2 extends r implements Function1 {
    public static final ReplayCache$persistSegmentValues$1$2 INSTANCE = new ReplayCache$persistSegmentValues$1$2();

    ReplayCache$persistSegmentValues$1$2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final CharSequence invoke(Map.Entry<String, String> entry) {
        q.g(entry, "<name for destructuring parameter 0>");
        return entry.getKey() + '=' + entry.getValue();
    }
}
