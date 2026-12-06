package com.th3rdwave.safeareacontext;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f27135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f27136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f27137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f27138d;

    public m(l top, l right, l bottom, l left) {
        kotlin.jvm.internal.q.g(top, "top");
        kotlin.jvm.internal.q.g(right, "right");
        kotlin.jvm.internal.q.g(bottom, "bottom");
        kotlin.jvm.internal.q.g(left, "left");
        this.f27135a = top;
        this.f27136b = right;
        this.f27137c = bottom;
        this.f27138d = left;
    }

    public final l a() {
        return this.f27137c;
    }

    public final l b() {
        return this.f27138d;
    }

    public final l c() {
        return this.f27136b;
    }

    public final l d() {
        return this.f27135a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f27135a == mVar.f27135a && this.f27136b == mVar.f27136b && this.f27137c == mVar.f27137c && this.f27138d == mVar.f27138d;
    }

    public int hashCode() {
        return (((((this.f27135a.hashCode() * 31) + this.f27136b.hashCode()) * 31) + this.f27137c.hashCode()) * 31) + this.f27138d.hashCode();
    }

    public String toString() {
        return "SafeAreaViewEdges(top=" + this.f27135a + ", right=" + this.f27136b + ", bottom=" + this.f27137c + ", left=" + this.f27138d + ")";
    }
}
