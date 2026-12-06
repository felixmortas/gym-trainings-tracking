package p195o4;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f33359b;

    public f(boolean z10, boolean z11) {
        this.f33358a = z10;
        this.f33359b = z11;
    }

    public final boolean a() {
        return this.f33358a;
    }

    public final boolean b() {
        return this.f33359b;
    }

    public /* synthetic */ f(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }
}
