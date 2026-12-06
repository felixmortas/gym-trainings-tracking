package Ob;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.I;

/* JADX INFO: loaded from: classes3.dex */
public class e implements Iterable, Kb.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5593d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5596c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(int i10, int i11, int i12) {
            return new e(i10, i11, i12);
        }

        private a() {
        }
    }

    public e(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f5594a = i10;
        this.f5595b = Db.c.c(i10, i11, i12);
        this.f5596c = i12;
    }

    public final int e() {
        return this.f5594a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (isEmpty() && ((e) obj).isEmpty()) {
            return true;
        }
        e eVar = (e) obj;
        return this.f5594a == eVar.f5594a && this.f5595b == eVar.f5595b && this.f5596c == eVar.f5596c;
    }

    public final int f() {
        return this.f5595b;
    }

    public final int g() {
        return this.f5596c;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public I iterator() {
        return new f(this.f5594a, this.f5595b, this.f5596c);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f5594a * 31) + this.f5595b) * 31) + this.f5596c;
    }

    public boolean isEmpty() {
        if (this.f5596c > 0) {
            return this.f5594a > this.f5595b;
        }
        return this.f5594a < this.f5595b;
    }

    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f5596c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f5594a);
            sb2.append("..");
            sb2.append(this.f5595b);
            sb2.append(" step ");
            i10 = this.f5596c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f5594a);
            sb2.append(" downTo ");
            sb2.append(this.f5595b);
            sb2.append(" step ");
            i10 = -this.f5596c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
