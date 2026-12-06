package jc;

import kc.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f30614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p097gc.e f30615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f30616c;

    public /* synthetic */ p(Object obj, boolean z10, p097gc.e eVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z10, (i10 & 4) != 0 ? null : eVar);
    }

    @Override // jc.y
    public String b() {
        return this.f30616c;
    }

    @Override // jc.y
    public boolean c() {
        return this.f30614a;
    }

    public final p097gc.e e() {
        return this.f30615b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return c() == pVar.c() && kotlin.jvm.internal.q.b(b(), pVar.b());
    }

    public int hashCode() {
        return (Boolean.hashCode(c()) * 31) + b().hashCode();
    }

    @Override // jc.y
    public String toString() {
        if (!c()) {
            return b();
        }
        StringBuilder sb2 = new StringBuilder();
        a0.c(sb2, b());
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Object body, boolean z10, p097gc.e eVar) {
        super(null);
        kotlin.jvm.internal.q.g(body, "body");
        this.f30614a = z10;
        this.f30615b = eVar;
        this.f30616c = body.toString();
        if (eVar != null && !eVar.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
