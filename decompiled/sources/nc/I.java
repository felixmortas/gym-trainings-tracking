package nc;

import Cc.C0717h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class I {
    public abstract void onClosed(H h10, int i10, String str);

    public void onClosing(H webSocket, int i10, String reason) {
        kotlin.jvm.internal.q.g(webSocket, "webSocket");
        kotlin.jvm.internal.q.g(reason, "reason");
    }

    public abstract void onFailure(H h10, Throwable th, D d10);

    public void onMessage(H webSocket, C0717h bytes) {
        kotlin.jvm.internal.q.g(webSocket, "webSocket");
        kotlin.jvm.internal.q.g(bytes, "bytes");
    }

    public abstract void onMessage(H h10, String str);

    public void onOpen(H webSocket, D response) {
        kotlin.jvm.internal.q.g(webSocket, "webSocket");
        kotlin.jvm.internal.q.g(response, "response");
    }
}
