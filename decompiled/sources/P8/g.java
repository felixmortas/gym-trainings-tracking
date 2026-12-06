package P8;

import java.time.Duration;
import kotlin.jvm.internal.q;
import p026bb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f5842a = new g();

    private g() {
    }

    public final k a(p068eb.f logRecordExporter) {
        q.g(logRecordExporter, "logRecordExporter");
        p068eb.a aVarA = p068eb.a.i(logRecordExporter).e(100).d(100).c(Duration.ofSeconds(30L)).g(Duration.ofSeconds(1L)).a();
        q.f(aVarA, "build(...)");
        return aVarA;
    }
}
