package N0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A[] f4945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4946c;

    public B(A... aArr) {
        this.f4945b = aArr;
        this.f4944a = aArr.length;
    }

    public A a(int i10) {
        return this.f4945b[i10];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || B.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f4945b, ((B) obj).f4945b);
    }

    public int hashCode() {
        if (this.f4946c == 0) {
            this.f4946c = 527 + Arrays.hashCode(this.f4945b);
        }
        return this.f4946c;
    }
}
