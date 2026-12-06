package com.onesignal.core.internal.operations.impl;

import U7.f;
import com.onesignal.common.modeling.i;
import java.util.Set;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.d;
import p010a9.e;
import p010a9.h;
import p010a9.j;
import p010a9.k;
import p010a9.l;
import p010a9.m;
import p010a9.n;
import p010a9.o;
import p010a9.p;
import p306wb.U;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(W7.a prefs) {
        super("operations", prefs);
        q.g(prefs, "prefs");
    }

    private final boolean Q(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("name")) {
            com.onesignal.debug.internal.logging.a.f("jsonObject must have 'name' attribute", null, 2, null);
            return false;
        }
        String string = jSONObject.getString("name");
        Set setI = U.i("login-user", "login-user-from-subscription");
        if (jSONObject.has("onesignalId") || setI.contains(string)) {
            return true;
        }
        com.onesignal.debug.internal.logging.a.f(string + " jsonObject must have 'onesignalId' attribute", null, 2, null);
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.onesignal.common.modeling.b
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public f C(JSONObject jSONObject) throws Exception {
        f bVar;
        if (jSONObject == null) {
            com.onesignal.debug.internal.logging.a.f("null jsonObject sent to OperationModelStore.create", null, 2, null);
            return null;
        }
        if (!Q(jSONObject)) {
            return null;
        }
        String string = jSONObject.getString("name");
        if (string != null) {
            switch (string.hashCode()) {
                case -1865677906:
                    if (string.equals("delete-alias")) {
                        bVar = new p010a9.b();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case -1793763409:
                    if (string.equals("login-user")) {
                        bVar = new p010a9.f();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case -1606689981:
                    if (string.equals("track-purchase")) {
                        bVar = new m();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case -1188793632:
                    if (string.equals("set-property")) {
                        bVar = new j();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case -1080179201:
                    if (string.equals("delete-subscription")) {
                        bVar = new p010a9.c();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case -828599391:
                    if (string.equals("update-subscription")) {
                        bVar = new p010a9.q();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case -713885378:
                    if (string.equals("custom-event")) {
                        bVar = new l();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case -516221659:
                    if (string.equals("set-alias")) {
                        bVar = new p010a9.i();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case -92337283:
                    if (string.equals("refresh-user")) {
                        bVar = new h();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case 532599746:
                    if (string.equals("login-user-from-subscription")) {
                        bVar = new e();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case 846157390:
                    if (string.equals("create-subscription")) {
                        bVar = new p010a9.a();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case 1707031487:
                    if (string.equals("transfer-subscription")) {
                        bVar = new p();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case 1763437688:
                    if (string.equals("delete-tag")) {
                        bVar = new d();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case 1852485538:
                    if (string.equals("track-session-end")) {
                        bVar = new n();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case 1983836079:
                    if (string.equals("set-tag")) {
                        bVar = new k();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
                case 2135250281:
                    if (string.equals("track-session-start")) {
                        bVar = new o();
                        bVar.m0(jSONObject);
                        return bVar;
                    }
                    break;
            }
        }
        throw new Exception("Unrecognized operation: " + string);
    }

    public final void R() {
        s();
    }
}
