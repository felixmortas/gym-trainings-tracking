package C8;

import D8.e;
import L7.f;
import Rb.m;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p031c2.AbstractC1293i;
import p031c2.AbstractC1303t;
import p031c2.E;
import p031c2.N;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements B8.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f1351d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f1352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final S7.a f1353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Pattern f1354c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(f _applicationService, S7.a _languageContext) {
        q.g(_applicationService, "_applicationService");
        q.g(_languageContext, "_languageContext");
        this.f1352a = _applicationService;
        this.f1353b = _languageContext;
        this.f1354c = Pattern.compile("^([A-Fa-f0-9]{8})$");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    private final String c(Context context, NotificationManager notificationManager, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        long[] jArrN;
        Object objOpt = jSONObject.opt("chnl");
        if (objOpt instanceof String) {
            jSONObject2 = new JSONObject((String) objOpt);
        } else {
            q.e(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
            jSONObject2 = (JSONObject) objOpt;
        }
        String strOptString = jSONObject2.optString("id", "fcm_fallback_notification_channel");
        String str = q.b(strOptString, "miscellaneous") ? "fcm_fallback_notification_channel" : strOptString;
        if (jSONObject2.has("langs")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("langs");
            String strC = this.f1353b.c();
            if (jSONObject3.has(strC)) {
                jSONObjectOptJSONObject = jSONObject3.optJSONObject(strC);
            } else {
                jSONObjectOptJSONObject = jSONObject2;
            }
        } else {
            jSONObjectOptJSONObject = jSONObject2;
        }
        q.d(jSONObjectOptJSONObject);
        String strOptString2 = jSONObjectOptJSONObject.optString("nm", "Miscellaneous");
        int iF = f(jSONObject.optInt("pri", 6));
        AbstractC1303t.a();
        NotificationChannel notificationChannelA = AbstractC1293i.a(str, strOptString2, iF);
        notificationChannelA.setDescription(jSONObjectOptJSONObject.optString("dscr", null));
        if (jSONObject2.has("grp_id")) {
            String strOptString3 = jSONObject2.optString("grp_id");
            String strOptString4 = jSONObjectOptJSONObject.optString("grp_nm");
            q.f(strOptString4, "optString(...)");
            notificationManager.createNotificationChannelGroup(E.a(strOptString3, strOptString4));
            notificationChannelA.setGroup(strOptString3);
        }
        if (jSONObject.has("ledc")) {
            String strOptString5 = jSONObject.optString("ledc");
            if (!this.f1354c.matcher(strOptString5).matches()) {
                com.onesignal.debug.internal.logging.a.x("OneSignal LED Color Settings: ARGB Hex value incorrect format (E.g: FF9900FF)", null, 2, null);
                strOptString5 = "FFFFFFFF";
            }
            try {
                notificationChannelA.setLightColor(new BigInteger(strOptString5, 16).intValue());
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.a.w("Couldn't convert ARGB Hex value to BigInteger:", th);
            }
        }
        notificationChannelA.enableLights(jSONObject.optInt("led", 1) == 1);
        if (jSONObject.has("vib_pt") && (jArrN = e.f1614a.n(jSONObject)) != null) {
            notificationChannelA.setVibrationPattern(jArrN);
        }
        notificationChannelA.enableVibration(jSONObject.optInt("vib", 1) == 1);
        if (jSONObject.has("sound")) {
            String strOptString6 = jSONObject.optString("sound", null);
            Uri uriL = e.f1614a.l(context, strOptString6);
            if (uriL != null) {
                notificationChannelA.setSound(uriL, null);
            } else if (q.b("null", strOptString6) || q.b("nil", strOptString6)) {
                notificationChannelA.setSound(null, null);
            }
        }
        notificationChannelA.setLockscreenVisibility(jSONObject.optInt("vis", 0));
        notificationChannelA.setShowBadge(jSONObject.optInt("bdg", 1) == 1);
        notificationChannelA.setBypassDnd(jSONObject.optInt("bdnd", 0) == 1);
        com.onesignal.debug.internal.logging.a.v("Creating notification channel with channel:\n" + notificationChannelA, null, 2, null);
        try {
            notificationManager.createNotificationChannel(notificationChannelA);
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        }
        q.d(str);
        return str;
    }

    private final String d(NotificationManager notificationManager) {
        AbstractC1303t.a();
        NotificationChannel notificationChannelA = AbstractC1293i.a("fcm_fallback_notification_channel", "Miscellaneous", 3);
        notificationChannelA.enableLights(true);
        notificationChannelA.enableVibration(true);
        notificationManager.createNotificationChannel(notificationChannelA);
        return "fcm_fallback_notification_channel";
    }

    private final String e(NotificationManager notificationManager) {
        AbstractC1303t.a();
        notificationManager.createNotificationChannel(AbstractC1293i.a("restored_OS_notifications", "Restored", 2));
        return "restored_OS_notifications";
    }

    private final int f(int i10) {
        return D8.f.f1615a.b(i10);
    }

    @Override // B8.a
    public String a(D8.d notificationJob) {
        q.g(notificationJob, "notificationJob");
        if (Build.VERSION.SDK_INT < 26) {
            return "fcm_fallback_notification_channel";
        }
        Context contextG = this.f1352a.g();
        JSONObject jSONObjectD = notificationJob.d();
        q.d(jSONObjectD);
        NotificationManager notificationManagerK = e.f1614a.k(contextG);
        if (notificationJob.l()) {
            return e(notificationManagerK);
        }
        if (jSONObjectD.has("oth_chnl")) {
            String strOptString = jSONObjectD.optString("oth_chnl");
            if (notificationManagerK.getNotificationChannel(strOptString) != null) {
                q.d(strOptString);
                return strOptString;
            }
        }
        if (!jSONObjectD.has("chnl")) {
            return d(notificationManagerK);
        }
        try {
            return c(contextG, notificationManagerK, jSONObjectD);
        } catch (JSONException e10) {
            com.onesignal.debug.internal.logging.a.e("Could not create notification channel due to JSON payload error!", e10);
            return "fcm_fallback_notification_channel";
        }
    }

    @Override // B8.a
    public void b(JSONArray jSONArray) {
        if (Build.VERSION.SDK_INT < 26 || jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        NotificationManager notificationManagerK = e.f1614a.k(this.f1352a.g());
        HashSet hashSet = new HashSet();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            try {
                Context contextG = this.f1352a.g();
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                q.f(jSONObject, "getJSONObject(...)");
                hashSet.add(c(contextG, notificationManagerK, jSONObject));
            } catch (JSONException e10) {
                com.onesignal.debug.internal.logging.a.e("Could not create notification channel due to JSON payload error!", e10);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        List arrayList = new ArrayList();
        try {
            List notificationChannels = notificationManagerK.getNotificationChannels();
            q.f(notificationChannels, "getNotificationChannels(...)");
            arrayList = notificationChannels;
        } catch (NullPointerException e11) {
            com.onesignal.debug.internal.logging.a.x("Error when trying to delete notification channel: " + e11.getMessage(), null, 2, null);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String id = N.a(it.next()).getId();
            q.d(id);
            if (m.I(id, "OS_", false, 2, null) && !hashSet.contains(id)) {
                notificationManagerK.deleteNotificationChannel(id);
            }
        }
    }
}
