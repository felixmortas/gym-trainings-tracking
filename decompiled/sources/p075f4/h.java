package p075f4;

import D3.b;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f28064c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h f28065d = new h(-1, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h f28066e = new h(-2, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h f28067f = new h(-1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f28069b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a() {
            return h.f28065d;
        }

        public final h b() {
            return h.f28066e;
        }

        private a() {
        }
    }

    private h(int i10, boolean z10) {
        this.f28068a = i10;
        this.f28069b = z10;
    }

    public static final h c() {
        return f28064c.a();
    }

    public static final h e() {
        return f28064c.b();
    }

    public final boolean d() {
        return this.f28069b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f28068a == hVar.f28068a && this.f28069b == hVar.f28069b;
    }

    public final int f() {
        if (h()) {
            throw new IllegalStateException("Rotation is set to use EXIF");
        }
        return this.f28068a;
    }

    public final boolean g() {
        return this.f28068a != -2;
    }

    public final boolean h() {
        return this.f28068a == -1;
    }

    public int hashCode() {
        return b.b(Integer.valueOf(this.f28068a), Boolean.valueOf(this.f28069b));
    }

    public String toString() {
        N n10 = N.f30998a;
        String str = String.format(null, "%d defer:%b", Arrays.copyOf(new Object[]{Integer.valueOf(this.f28068a), Boolean.valueOf(this.f28069b)}, 2));
        q.f(str, "format(...)");
        return str;
    }
}
