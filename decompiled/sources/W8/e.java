package W8;

import java.math.BigDecimal;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f9048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f9049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BigDecimal f9050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f9051d;

    public e() {
        this(null, null, null, null, 15, null);
    }

    public final BigDecimal a() {
        return this.f9050c;
    }

    public final boolean b() {
        return (this.f9048a == null && this.f9049b == null && this.f9050c == null && this.f9051d == null) ? false : true;
    }

    public final List c() {
        return this.f9051d;
    }

    public final Integer d() {
        return this.f9049b;
    }

    public final Long e() {
        return this.f9048a;
    }

    public e(Long l10, Integer num, BigDecimal bigDecimal, List<g> list) {
        this.f9048a = l10;
        this.f9049b = num;
        this.f9050c = bigDecimal;
        this.f9051d = list;
    }

    public /* synthetic */ e(Long l10, Integer num, BigDecimal bigDecimal, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : bigDecimal, (i10 & 8) != 0 ? null : list);
    }
}
