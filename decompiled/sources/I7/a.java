package I7;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f3602c;

    public /* synthetic */ a(int i10, String str, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : num);
    }

    public final String a() {
        return this.f3601b;
    }

    public final Integer b() {
        return this.f3602c;
    }

    public final int c() {
        return this.f3600a;
    }

    public a(int i10, String str, Integer num) {
        this.f3600a = i10;
        this.f3601b = str;
        this.f3602c = num;
    }
}
