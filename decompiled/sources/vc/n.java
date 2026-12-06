package vc;

import java.io.IOException;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f37105a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b errorCode) {
        super("stream was reset: " + errorCode);
        q.g(errorCode, "errorCode");
        this.f37105a = errorCode;
    }
}
