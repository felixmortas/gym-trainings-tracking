package com.onesignal.user.internal.identity;

import com.onesignal.common.modeling.f;
import com.onesignal.common.modeling.g;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends f {
    public a() {
        super(null, null, 3, null);
    }

    public /* bridge */ boolean b1(String str) {
        return super.containsValue(str);
    }

    public final void c1(String str) {
        g.R0(this, "external_id", str, null, false, 12, null);
    }

    @Override // com.onesignal.common.modeling.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof String) {
            return b1((String) obj);
        }
        return false;
    }

    public final void d1(String value) {
        q.g(value, "value");
        g.T0(this, "onesignal_id", value, null, false, 12, null);
    }

    public final String getExternalId() {
        return g.i0(this, "external_id", null, 2, null);
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignal_id", null, 2, null);
    }
}
