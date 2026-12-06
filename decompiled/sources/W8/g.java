package W8;

import java.math.BigDecimal;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BigDecimal f9060c;

    public g(String sku, String iso, BigDecimal amount) {
        q.g(sku, "sku");
        q.g(iso, "iso");
        q.g(amount, "amount");
        this.f9058a = sku;
        this.f9059b = iso;
        this.f9060c = amount;
    }

    public final BigDecimal a() {
        return this.f9060c;
    }

    public final String b() {
        return this.f9059b;
    }

    public final String c() {
        return this.f9058a;
    }
}
