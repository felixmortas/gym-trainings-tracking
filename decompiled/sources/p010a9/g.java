package p010a9;

import java.math.BigDecimal;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.onesignal.common.modeling.g {
    public g() {
        super(null, null, 3, null);
    }

    private final void X0(BigDecimal bigDecimal) {
        com.onesignal.common.modeling.g.s0(this, "amount", bigDecimal, null, false, 12, null);
    }

    private final void Y0(String str) {
        com.onesignal.common.modeling.g.T0(this, "iso", str, null, false, 12, null);
    }

    private final void Z0(String str) {
        com.onesignal.common.modeling.g.T0(this, "sku", str, null, false, 12, null);
    }

    public final BigDecimal getAmount() {
        return com.onesignal.common.modeling.g.j(this, "amount", null, 2, null);
    }

    public final String getIso() {
        return com.onesignal.common.modeling.g.k0(this, "iso", null, 2, null);
    }

    public final String getSku() {
        return com.onesignal.common.modeling.g.k0(this, "sku", null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(String sku, String iso, BigDecimal amount) {
        this();
        q.g(sku, "sku");
        q.g(iso, "iso");
        q.g(amount, "amount");
        Z0(sku);
        Y0(iso);
        X0(amount);
    }
}
