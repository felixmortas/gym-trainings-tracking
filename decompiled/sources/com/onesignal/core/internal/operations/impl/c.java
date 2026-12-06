package com.onesignal.core.internal.operations.impl;

import U7.f;
import com.onesignal.common.threading.e;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final boolean a(b bVar, b.C0411b startingOp, List ops, com.onesignal.user.internal.jwt.c jwtTokenStore, boolean z10) {
        String externalId;
        q.g(bVar, "<this>");
        q.g(startingOp, "startingOp");
        q.g(ops, "ops");
        q.g(jwtTokenStore, "jwtTokenStore");
        if (!z10 || (externalId = startingOp.b().getExternalId()) == null) {
            return false;
        }
        jwtTokenStore.e(externalId);
        com.onesignal.debug.internal.logging.a.k("Operation execution failed with 401 Unauthorized, JWT invalidated for user: " + externalId + ". Operations re-queued.", null, 2, null);
        Iterator it = ops.iterator();
        while (it.hasNext()) {
            e eVarD = ((b.C0411b) it.next()).d();
            if (eVarD != null) {
                eVarD.b(Boolean.FALSE);
            }
        }
        synchronized (bVar.r()) {
            try {
                for (b.C0411b c0411b : AbstractC2399p.s0(ops)) {
                    bVar.r().add(0, new b.C0411b(c0411b.b(), null, c0411b.a(), c0411b.c()));
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public static final boolean b(b bVar, com.onesignal.user.internal.jwt.c jwtTokenStore, f op, boolean z10) {
        q.g(bVar, "<this>");
        q.g(jwtTokenStore, "jwtTokenStore");
        q.g(op, "op");
        if (!z10 || !op.getRequiresJwt()) {
            return true;
        }
        String externalId = op.getExternalId();
        return (externalId == null || jwtTokenStore.d(externalId) == null) ? false : true;
    }
}
