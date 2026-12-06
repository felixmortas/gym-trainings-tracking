package com.th3rdwave.safeareacontext;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f27139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f27140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f27141c;

    public n(a insets, o mode, m edges) {
        kotlin.jvm.internal.q.g(insets, "insets");
        kotlin.jvm.internal.q.g(mode, "mode");
        kotlin.jvm.internal.q.g(edges, "edges");
        this.f27139a = insets;
        this.f27140b = mode;
        this.f27141c = edges;
    }

    public final m a() {
        return this.f27141c;
    }

    public final a b() {
        return this.f27139a;
    }

    public final o c() {
        return this.f27140b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return kotlin.jvm.internal.q.b(this.f27139a, nVar.f27139a) && this.f27140b == nVar.f27140b && kotlin.jvm.internal.q.b(this.f27141c, nVar.f27141c);
    }

    public int hashCode() {
        return (((this.f27139a.hashCode() * 31) + this.f27140b.hashCode()) * 31) + this.f27141c.hashCode();
    }

    public String toString() {
        return "SafeAreaViewLocalData(insets=" + this.f27139a + ", mode=" + this.f27140b + ", edges=" + this.f27141c + ")";
    }
}
