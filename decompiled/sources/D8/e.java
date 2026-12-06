package D8;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.core.app.l;
import androidx.core.app.p;
import com.onesignal.common.AndroidUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f1614a = new e();

    private e() {
    }

    public static /* synthetic */ boolean b(e eVar, Context context, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return eVar.a(context, str);
    }

    public final boolean a(Context context, String str) {
        q.g(context, "context");
        try {
            if (!p.i(context).a()) {
                return false;
            }
            if (str != null && Build.VERSION.SDK_INT >= 26) {
                NotificationManager notificationManagerK = k(context);
                NotificationChannel notificationChannel = notificationManagerK != null ? notificationManagerK.getNotificationChannel(str) : null;
                if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                    return false;
                }
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    public final void c(Context context, ArrayList grouplessNotifs) {
        q.g(grouplessNotifs, "grouplessNotifs");
        Iterator it = grouplessNotifs.iterator();
        while (it.hasNext()) {
            StatusBarNotification statusBarNotification = (StatusBarNotification) it.next();
            Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
            q.f(builderRecoverBuilder, "recoverBuilder(...)");
            Notification notificationBuild = builderRecoverBuilder.setGroup("os_group_undefined").setOnlyAlertOnce(true).build();
            q.f(notificationBuild, "build(...)");
            q.d(context);
            p.i(context).o(statusBarNotification.getId(), notificationBuild);
        }
    }

    public final com.onesignal.notifications.internal.d d(JSONArray jsonArray, X7.a time) {
        q.g(jsonArray, "jsonArray");
        q.g(time, "time");
        int length = jsonArray.length();
        int iOptInt = jsonArray.optJSONObject(0).optInt("androidNotificationId");
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        JSONObject jSONObject = null;
        String strOptString = null;
        for (int i10 = 0; i10 < length; i10++) {
            try {
                jSONObject = jsonArray.getJSONObject(i10);
                if (strOptString == null && jSONObject.has("actionId")) {
                    strOptString = jSONObject.optString("actionId", null);
                }
                if (z10) {
                    z10 = false;
                } else {
                    arrayList.add(new com.onesignal.notifications.internal.c(jSONObject, time));
                }
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.a.e("Error parsing JSON item " + i10 + '/' + length + " for callback.", th);
            }
        }
        q.d(jSONObject);
        com.onesignal.notifications.internal.c cVar = new com.onesignal.notifications.internal.c(arrayList, jSONObject, iOptInt, time);
        return new com.onesignal.notifications.internal.d(cVar, new com.onesignal.notifications.internal.e(strOptString, cVar.d()));
    }

    public final ArrayList e(Context context) {
        q.g(context, "context");
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : f(context)) {
            Notification notification = statusBarNotification.getNotification();
            boolean zM = m(statusBarNotification);
            boolean z10 = notification.getGroup() == null || q.b(notification.getGroup(), "os_group_undefined");
            if (!zM && z10) {
                arrayList.add(statusBarNotification);
            }
        }
        return arrayList;
    }

    public final StatusBarNotification[] f(Context context) {
        q.g(context, "context");
        StatusBarNotification[] statusBarNotificationArr = new StatusBarNotification[0];
        try {
            StatusBarNotification[] activeNotifications = k(context).getActiveNotifications();
            q.f(activeNotifications, "getActiveNotifications(...)");
            return activeNotifications;
        } catch (Throwable unused) {
            return statusBarNotificationArr;
        }
    }

    public final String g(com.onesignal.notifications.c notification) {
        String strP;
        q.g(notification, "notification");
        String strW = notification.w();
        if ((strW == null || strW.length() != 0) && ((strP = notification.p()) == null || strP.length() != 0)) {
            return notification.w() + " - " + notification.p();
        }
        if (notification.getTitle() == null) {
            return "";
        }
        String title = notification.getTitle();
        q.d(title);
        String title2 = notification.getTitle();
        q.d(title2);
        String strSubstring = title.substring(0, Math.min(10, title2.length()));
        q.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final JSONObject h(JSONObject jsonObject) {
        q.g(jsonObject, "jsonObject");
        return new JSONObject(jsonObject.optString("custom"));
    }

    public final int i(Context context) {
        q.g(context, "context");
        int i10 = 0;
        for (StatusBarNotification statusBarNotification : f(context)) {
            if (!l.b(statusBarNotification.getNotification()) && q.b("os_group_undefined", statusBarNotification.getNotification().getGroup())) {
                i10++;
            }
        }
        return i10;
    }

    public final String j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("custom"));
            if (jSONObject2.has("i")) {
                return jSONObject2.optString("i", null);
            }
            com.onesignal.debug.internal.logging.a.d("Not a OneSignal formatted FCM message. No 'i' field in custom.", null, 2, null);
            return null;
        } catch (JSONException unused) {
            com.onesignal.debug.internal.logging.a.d("Not a OneSignal formatted FCM message. No 'custom' field in the JSONObject.", null, 2, null);
        }
    }

    public final NotificationManager k(Context context) {
        q.g(context, "context");
        Object systemService = context.getSystemService("notification");
        q.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    public final Uri l(Context context, String str) {
        int identifier;
        q.g(context, "context");
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        if (AndroidUtils.f23642a.t(str) && (identifier = resources.getIdentifier(str, "raw", packageName)) != 0) {
            return Uri.parse("android.resource://" + packageName + '/' + identifier);
        }
        int identifier2 = resources.getIdentifier("onesignal_default_sound", "raw", packageName);
        if (identifier2 == 0) {
            return null;
        }
        return Uri.parse("android.resource://" + packageName + '/' + identifier2);
    }

    public final boolean m(StatusBarNotification notif) {
        q.g(notif, "notif");
        return (notif.getNotification().flags & 512) != 0;
    }

    public final long[] n(JSONObject fcmBundle) {
        JSONArray jSONArray;
        q.g(fcmBundle, "fcmBundle");
        try {
            Object objOpt = fcmBundle.opt("vib_pt");
            if (objOpt instanceof String) {
                jSONArray = new JSONArray((String) objOpt);
            } else {
                q.e(objOpt, "null cannot be cast to non-null type org.json.JSONArray");
                jSONArray = (JSONArray) objOpt;
            }
            long[] jArr = new long[jSONArray.length()];
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                jArr[i10] = jSONArray.optLong(i10);
            }
            return jArr;
        } catch (JSONException unused) {
            return null;
        }
    }
}
