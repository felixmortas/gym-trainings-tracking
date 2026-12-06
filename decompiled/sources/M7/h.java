package M7;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z7.b f4784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4785b;

    /* JADX WARN: Multi-variable type inference failed */
    public h() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public final Z7.b a() {
        return this.f4784a;
    }

    public final boolean b() {
        return this.f4785b;
    }

    public h(Z7.b bVar, boolean z10) {
        this.f4784a = bVar;
        this.f4785b = z10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ h(Z7.b bVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        bVar = (i10 & 1) != 0 ? null : bVar;
        this(bVar, (i10 & 2) != 0 ? bVar != null : z10);
    }
}
