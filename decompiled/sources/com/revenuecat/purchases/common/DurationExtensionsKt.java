package com.revenuecat.purchases.common;

import Sb.c;
import Sb.d;
import java.util.Date;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class DurationExtensionsKt {
    public static final long between(Sb.a.C0152a c0152a, Date startTime, Date endTime) {
        q.g(c0152a, "<this>");
        q.g(startTime, "startTime");
        q.g(endTime, "endTime");
        return c.t(endTime.getTime() - startTime.getTime(), d.MILLISECONDS);
    }

    /* JADX INFO: renamed from: min-QTBD994, reason: not valid java name */
    public static final long m161minQTBD994(long j10, long j11) {
        return Sb.a.h(j10, j11) < 0 ? j10 : j11;
    }
}
