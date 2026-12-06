package com.onesignal.user.internal.subscriptions;

import com.onesignal.common.i;
import com.onesignal.common.modeling.j;
import com.revenuecat.purchases.common.responses.CustomerInfoResponseJsonKeys;
import io.sentry.SentryLockReason;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public class e extends j {

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f26169a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke() {
            return new d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(W7.a prefs) {
        super(a.f26169a, CustomerInfoResponseJsonKeys.SUBSCRIPTIONS, prefs);
        q.g(prefs, "prefs");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.onesignal.common.modeling.i
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public JSONObject N(d model, JSONObject json) throws JSONException {
        q.g(model, "model");
        q.g(json, "json");
        String strOptString = json.optString("type", "");
        q.d(strOptString);
        if (strOptString.length() != 0 && !q.b(strOptString, g.PUSH.toString())) {
            String strOptString2 = json.optString(SentryLockReason.JsonKeys.ADDRESS, "");
            q.d(strOptString2);
            if (strOptString2.length() > 0) {
                i iVar = i.f23685a;
                if (!iVar.b(strOptString2)) {
                    json.put(SentryLockReason.JsonKeys.ADDRESS, iVar.a(strOptString2));
                }
            }
        }
        return json;
    }

    @Override // com.onesignal.common.modeling.i, com.onesignal.common.modeling.b
    public void p(List models, String tag) {
        q.g(models, "models");
        q.g(tag, "tag");
        if (!q.b(tag, "HYDRATE")) {
            super.p(models, tag);
            return;
        }
        synchronized (models) {
            try {
                Iterator it = models.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    if (dVar.getType() == g.PUSH) {
                        d dVar2 = (d) i(dVar.getId());
                        if (dVar2 == null) {
                            break;
                        }
                        dVar.d1(dVar2.getSdk());
                        dVar.a1(dVar2.getDeviceOS());
                        dVar.Z0(dVar2.getCarrier());
                        dVar.Y0(dVar2.getAppVersion());
                        dVar.e1(dVar2.getStatus());
                        break;
                    }
                }
                super.p(models, tag);
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
