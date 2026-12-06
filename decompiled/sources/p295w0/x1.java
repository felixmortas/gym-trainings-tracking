package p295w0;

import android.media.metrics.LogSessionId;
import java.util.Objects;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class x1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x1 f37417d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f37419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f37420c;

    private static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f37421b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LogSessionId f37422a;

        public a(LogSessionId logSessionId) {
            this.f37422a = logSessionId;
        }
    }

    static {
        f37417d = N.f33109a < 31 ? new x1("") : new x1(a.f37421b, "");
    }

    public x1(String str) {
        AbstractC2240a.g(N.f33109a < 31);
        this.f37418a = str;
        this.f37419b = null;
        this.f37420c = new Object();
    }

    public LogSessionId a() {
        return ((a) AbstractC2240a.e(this.f37419b)).f37422a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return Objects.equals(this.f37418a, x1Var.f37418a) && Objects.equals(this.f37419b, x1Var.f37419b) && Objects.equals(this.f37420c, x1Var.f37420c);
    }

    public int hashCode() {
        return Objects.hash(this.f37418a, this.f37419b, this.f37420c);
    }

    public x1(LogSessionId logSessionId, String str) {
        this(new a(logSessionId), str);
    }

    private x1(a aVar, String str) {
        this.f37419b = aVar;
        this.f37418a = str;
        this.f37420c = new Object();
    }
}
