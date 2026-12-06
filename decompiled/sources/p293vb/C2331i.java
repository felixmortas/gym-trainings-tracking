package p293vb;

import com.amazon.a.a.o.c.a.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: vb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2331i implements Comparable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f36869e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2331i f36870f = C2332j.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36874d;

    /* JADX INFO: renamed from: vb.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2331i(int i10, int i11, int i12) {
        this.f36871a = i10;
        this.f36872b = i11;
        this.f36873c = i12;
        this.f36874d = b(i10, i11, i12);
    }

    private final int b(int i10, int i11, int i12) {
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            return (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + b.f17916a + i11 + b.f17916a + i12).toString());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2331i other) {
        q.g(other, "other");
        return this.f36874d - other.f36874d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C2331i c2331i = obj instanceof C2331i ? (C2331i) obj : null;
        return c2331i != null && this.f36874d == c2331i.f36874d;
    }

    public int hashCode() {
        return this.f36874d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f36871a);
        sb2.append(b.f17916a);
        sb2.append(this.f36872b);
        sb2.append(b.f17916a);
        sb2.append(this.f36873c);
        return sb2.toString();
    }
}
