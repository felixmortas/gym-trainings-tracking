package p075f4;

import D3.b;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f28059e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f28062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f28063d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g(int i10, int i11, float f10, float f11) {
        this.f28060a = i10;
        this.f28061b = i11;
        this.f28062c = f10;
        this.f28063d = f11;
        if (i10 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        if (i11 <= 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f28060a == gVar.f28060a && this.f28061b == gVar.f28061b;
    }

    public int hashCode() {
        return b.a(this.f28060a, this.f28061b);
    }

    public String toString() {
        N n10 = N.f30998a;
        String str = String.format(null, "%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f28060a), Integer.valueOf(this.f28061b)}, 2));
        q.f(str, "format(...)");
        return str;
    }

    public /* synthetic */ g(int i10, int i11, float f10, float f11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i12 & 4) != 0 ? 2048.0f : f10, (i12 & 8) != 0 ? 0.6666667f : f11);
    }
}
