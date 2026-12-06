package rc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f35381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f35382d;

    public a(String name, boolean z10) {
        q.g(name, "name");
        this.f35379a = name;
        this.f35380b = z10;
        this.f35382d = -1L;
    }

    public final boolean a() {
        return this.f35380b;
    }

    public final String b() {
        return this.f35379a;
    }

    public final long c() {
        return this.f35382d;
    }

    public final d d() {
        return this.f35381c;
    }

    public final void e(d queue) {
        q.g(queue, "queue");
        d dVar = this.f35381c;
        if (dVar == queue) {
            return;
        }
        if (dVar != null) {
            throw new IllegalStateException("task is in multiple queues");
        }
        this.f35381c = queue;
    }

    public abstract long f();

    public final void g(long j10) {
        this.f35382d = j10;
    }

    public String toString() {
        return this.f35379a;
    }

    public /* synthetic */ a(String str, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }
}
