package Ob;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.J;

/* JADX INFO: loaded from: classes3.dex */
public class h implements Iterable, Kb.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5603d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f5604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f5606c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h a(long j10, long j11, long j12) {
            return new h(j10, j11, j12);
        }

        private a() {
        }
    }

    public h(long j10, long j11, long j12) {
        if (j12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j12 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f5604a = j10;
        this.f5605b = Db.c.d(j10, j11, j12);
        this.f5606c = j12;
    }

    public final long e() {
        return this.f5604a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        if (isEmpty() && ((h) obj).isEmpty()) {
            return true;
        }
        h hVar = (h) obj;
        return this.f5604a == hVar.f5604a && this.f5605b == hVar.f5605b && this.f5606c == hVar.f5606c;
    }

    public final long f() {
        return this.f5605b;
    }

    public final long g() {
        return this.f5606c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public J iterator() {
        return new i(this.f5604a, this.f5605b, this.f5606c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = 31;
        long j11 = this.f5604a;
        long j12 = this.f5605b;
        long j13 = j10 * (((j11 ^ (j11 >>> 32)) * j10) + (j12 ^ (j12 >>> 32)));
        long j14 = this.f5606c;
        return (int) (j13 + (j14 ^ (j14 >>> 32)));
    }

    public boolean isEmpty() {
        long j10 = this.f5606c;
        long j11 = this.f5604a;
        long j12 = this.f5605b;
        if (j10 > 0) {
            return j11 > j12;
        }
        return j11 < j12;
    }

    public String toString() {
        StringBuilder sb2;
        long j10;
        if (this.f5606c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f5604a);
            sb2.append("..");
            sb2.append(this.f5605b);
            sb2.append(" step ");
            j10 = this.f5606c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f5604a);
            sb2.append(" downTo ");
            sb2.append(this.f5605b);
            sb2.append(" step ");
            j10 = -this.f5606c;
        }
        sb2.append(j10);
        return sb2.toString();
    }
}
