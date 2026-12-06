package P7;

import L7.f;
import com.onesignal.session.internal.outcomes.impl.m;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements O7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f5824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f5826c;

    public b(f _application) {
        q.g(_application, "_application");
        this.f5824a = _application;
        this.f5825b = new Object();
    }

    @Override // O7.c
    public O7.b a() {
        if (this.f5826c == null) {
            synchronized (this.f5825b) {
                try {
                    if (this.f5826c == null) {
                        this.f5826c = new c(new m(), this.f5824a.g(), 0, 4, null);
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c cVar = this.f5826c;
        q.d(cVar);
        return cVar;
    }
}
