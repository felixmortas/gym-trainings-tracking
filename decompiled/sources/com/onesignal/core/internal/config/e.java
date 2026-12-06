package com.onesignal.core.internal.config;

import com.onesignal.common.modeling.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends g {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23934a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g parentModel, String parentProperty) {
        super(parentModel, parentProperty);
        q.g(parentModel, "parentModel");
        q.g(parentProperty, "parentProperty");
    }

    public final void X0(boolean z10) {
        g.u0(this, "isEnabled", z10, null, false, 12, null);
    }

    public final void Y0(Z7.b bVar) {
        C0("logLevel", bVar != null ? bVar.toString() : null, "NORMAL", false);
    }

    public final Z7.b getLogLevel() {
        Enum enumValueOf = null;
        Object objT = g.T(this, "logLevel", null, 2, null);
        if (objT != null) {
            if (objT instanceof Z7.b) {
                enumValueOf = (Enum) objT;
            } else {
                enumValueOf = objT instanceof String ? Z7.b.valueOf((String) objT) : (Z7.b) objT;
            }
        }
        return (Z7.b) enumValueOf;
    }

    public final boolean isEnabled() {
        return v("isEnabled", a.f23934a);
    }
}
