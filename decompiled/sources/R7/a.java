package R7;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Throwable f6498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f6499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f6500e;

    public a(int i10, String str, Throwable th, Integer num, Integer num2) {
        this.f6496a = i10;
        this.f6497b = str;
        this.f6498c = th;
        this.f6499d = num;
        this.f6500e = num2;
    }

    public final String a() {
        return this.f6497b;
    }

    public final Integer b() {
        return this.f6499d;
    }

    public final Integer c() {
        return this.f6500e;
    }

    public final int d() {
        return this.f6496a;
    }

    public final boolean e() {
        int i10 = this.f6496a;
        return 400 <= i10 && i10 < 500;
    }

    public final boolean f() {
        int i10 = this.f6496a;
        return i10 == 200 || i10 == 202 || i10 == 304 || i10 == 201;
    }

    public /* synthetic */ a(int i10, String str, Throwable th, Integer num, Integer num2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, (i11 & 4) != 0 ? null : th, (i11 & 8) != 0 ? null : num, (i11 & 16) != 0 ? null : num2);
    }
}
