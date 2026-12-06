package sc;

import java.io.IOException;
import kotlin.jvm.internal.q;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IOException f35800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f35801b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(IOException firstConnectException) {
        super(firstConnectException);
        q.g(firstConnectException, "firstConnectException");
        this.f35800a = firstConnectException;
        this.f35801b = firstConnectException;
    }

    public final void a(IOException e10) {
        q.g(e10, "e");
        AbstractC2327e.a(this.f35800a, e10);
        this.f35801b = e10;
    }

    public final IOException b() {
        return this.f35800a;
    }

    public final IOException c() {
        return this.f35801b;
    }
}
