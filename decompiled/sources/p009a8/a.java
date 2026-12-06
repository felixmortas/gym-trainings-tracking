package p009a8;

import Z7.b;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Z7.a {
    public a() {
        b(b.WARN);
        a(b.NONE);
    }

    @Override // Z7.a
    public void a(b value) {
        q.g(value, "value");
        com.onesignal.debug.internal.logging.a.s(value);
    }

    @Override // Z7.a
    public void b(b value) {
        q.g(value, "value");
        com.onesignal.debug.internal.logging.a.q(value);
    }
}
