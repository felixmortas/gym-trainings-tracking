package p012ab;

import X9.e;
import p053da.g;

/* JADX INFO: loaded from: classes2.dex */
public interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f10390a = e.b("exception.type");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f10391b = e.b("exception.message");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f10392c = e.b("exception.stacktrace");

    static q a() {
        return b(Boolean.parseBoolean(g.d("otel.experimental.sdk.jvm_stacktrace", "false")));
    }

    static q b(boolean z10) {
        return new p(z10);
    }
}
