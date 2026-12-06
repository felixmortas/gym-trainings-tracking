package M7;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f4755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f4756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f4757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f4758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Boolean f4759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Boolean f4760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Boolean f4761g;

    public d() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public final Integer a() {
        return this.f4758d;
    }

    public final Integer b() {
        return this.f4757c;
    }

    public final Integer c() {
        return this.f4755a;
    }

    public final Integer d() {
        return this.f4756b;
    }

    public final Boolean e() {
        return this.f4759e;
    }

    public final Boolean f() {
        return this.f4760f;
    }

    public final Boolean g() {
        return this.f4761g;
    }

    public d(Integer num, Integer num2, Integer num3, Integer num4, Boolean bool, Boolean bool2, Boolean bool3) {
        this.f4755a = num;
        this.f4756b = num2;
        this.f4757c = num3;
        this.f4758d = num4;
        this.f4759e = bool;
        this.f4760f = bool2;
        this.f4761g = bool3;
    }

    public /* synthetic */ d(Integer num, Integer num2, Integer num3, Integer num4, Boolean bool, Boolean bool2, Boolean bool3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : num4, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : bool2, (i10 & 64) != 0 ? null : bool3);
    }
}
