package com.onesignal.notifications.internal.display.impl;

import D8.e;
import L7.f;
import Rb.m;
import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.core.app.l;
import com.facebook.react.uimanager.UIManagerModuleConstants;
import com.onesignal.common.AndroidUtils;
import com.onesignal.notifications.receivers.NotificationDismissReceiver;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.util.Arrays;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements F8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B8.a f25194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f25195c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l.e f25196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f25197b;

        public final l.e a() {
            return this.f25196a;
        }

        public final boolean b() {
            return this.f25197b;
        }

        public final void c(l.e eVar) {
            this.f25196a = eVar;
        }

        public final void d(boolean z10) {
            this.f25197b = z10;
        }
    }

    public b(f _applicationService, B8.a _notificationChannelManager) {
        q.g(_applicationService, "_applicationService");
        q.g(_notificationChannelManager, "_notificationChannelManager");
        this.f25193a = _applicationService;
        this.f25194b = _notificationChannelManager;
        this.f25195c = NotificationDismissReceiver.class;
    }

    private final int k(int i10) {
        return D8.f.f1615a.c(i10);
    }

    private final BigInteger l(JSONObject jSONObject) {
        try {
            if (jSONObject.has("bgac")) {
                return new BigInteger(jSONObject.optString("bgac", null), 16);
            }
        } catch (Throwable unused) {
        }
        try {
            String strI = AndroidUtils.f23642a.i(this.f25193a.g(), "onesignal_notification_accent_color", null);
            if (strI != null) {
                return new BigInteger(strI, 16);
            }
        } catch (Throwable unused2) {
        }
        try {
            String strE = AndroidUtils.f23642a.e(this.f25193a.g(), "com.onesignal.NotificationAccentColor.DEFAULT");
            if (strE != null) {
                return new BigInteger(strE, 16);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    private final Bitmap m(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = q.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String string = str.subSequence(i10, length + 1).toString();
        return (m.I(string, "http://", false, 2, null) || m.I(string, "https://", false, 2, null)) ? o(string) : n(str);
    }

    private final Bitmap n(String str) {
        Bitmap bitmapDecodeStream;
        try {
            Context contextQ = q();
            q.d(contextQ);
            bitmapDecodeStream = BitmapFactory.decodeStream(contextQ.getAssets().open(str));
        } catch (Throwable unused) {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", ".jpg", ".gif", ".bmp")) {
                try {
                    Context contextQ2 = q();
                    q.d(contextQ2);
                    bitmapDecodeStream = BitmapFactory.decodeStream(contextQ2.getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmapDecodeStream != null) {
                    return bitmapDecodeStream;
                }
            }
            int iU = u(str);
            if (iU != 0) {
                return BitmapFactory.decodeResource(p(), iU);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    private final Bitmap o(String str) {
        try {
            return BitmapFactory.decodeStream(new URL(str).openConnection().getInputStream());
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("Could not download image!", th);
            return null;
        }
    }

    private final Resources p() {
        return this.f25193a.g().getResources();
    }

    private final Context q() {
        return this.f25193a.g();
    }

    private final int r(String str) {
        Resources resourcesP = p();
        q.d(resourcesP);
        return resourcesP.getIdentifier(str, "drawable", t());
    }

    private final Bitmap s(JSONObject jSONObject) {
        Bitmap bitmapM = m(jSONObject.optString("licon"));
        if (bitmapM == null) {
            bitmapM = n("ic_onesignal_large_icon_default");
        }
        if (bitmapM == null) {
            return null;
        }
        return x(bitmapM);
    }

    private final String t() {
        return this.f25193a.g().getPackageName();
    }

    private final int u(String str) {
        if (str == null) {
            return 0;
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = q.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        String string = str.subSequence(i10, length + 1).toString();
        if (!AndroidUtils.f23642a.t(string)) {
            return 0;
        }
        int iR = r(string);
        if (iR != 0) {
            return iR;
        }
        try {
            return R.drawable.class.getField(str).getInt(null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    private final int v(JSONObject jSONObject) {
        int iU = u(jSONObject.optString("sicon", null));
        return iU != 0 ? iU : b();
    }

    private final boolean w(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("sound", null);
        return (q.b("null", strOptString) || q.b("nil", strOptString)) ? false : true;
    }

    private final Bitmap x(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            Resources resourcesP = p();
            q.d(resourcesP);
            int dimension = (int) resourcesP.getDimension(R.dimen.notification_large_icon_height);
            Resources resourcesP2 = p();
            q.d(resourcesP2);
            int dimension2 = (int) resourcesP2.getDimension(R.dimen.notification_large_icon_width);
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            if (width <= dimension2 && height <= dimension) {
                return bitmap;
            }
            if (height > width) {
                dimension2 = (int) (dimension * (width / height));
            } else if (width > height) {
                dimension = (int) (dimension2 * (height / width));
            }
            return Bitmap.createScaledBitmap(bitmap, dimension2, dimension, true);
        } catch (Throwable unused) {
            return bitmap;
        }
    }

    private final void y(JSONObject jSONObject, l.e eVar) {
        int iK = k(jSONObject.optInt("pri", 6));
        eVar.G(iK);
        if (iK < 0) {
            return;
        }
        int i10 = 4;
        if (jSONObject.has("ledc") && jSONObject.optInt("led", 1) == 1) {
            try {
                eVar.B(new BigInteger(jSONObject.optString("ledc"), 16).intValue(), 2000, 5000);
                i10 = 0;
            } catch (Throwable unused) {
            }
        }
        if (jSONObject.optInt("vib", 1) == 1) {
            if (jSONObject.has("vib_pt")) {
                long[] jArrN = e.f1614a.n(jSONObject);
                if (jArrN != null) {
                    eVar.U(jArrN);
                }
            } else {
                i10 |= 2;
            }
        }
        if (w(jSONObject)) {
            e eVar2 = e.f1614a;
            Context contextQ = q();
            q.d(contextQ);
            Uri uriL = eVar2.l(contextQ, jSONObject.optString("sound", null));
            if (uriL != null) {
                eVar.O(uriL);
            } else {
                i10 |= 1;
            }
        }
        eVar.s(i10);
    }

    @Override // F8.a
    public CharSequence a(JSONObject fcmJson) {
        q.g(fcmJson, "fcmJson");
        String strOptString = fcmJson.optString("title", null);
        if (strOptString != null) {
            return strOptString;
        }
        Context contextQ = q();
        q.d(contextQ);
        PackageManager packageManager = contextQ.getPackageManager();
        Context contextQ2 = q();
        q.d(contextQ2);
        CharSequence applicationLabel = packageManager.getApplicationLabel(contextQ2.getApplicationInfo());
        q.f(applicationLabel, "getApplicationLabel(...)");
        return applicationLabel;
    }

    @Override // F8.a
    public int b() {
        int iR = r("ic_stat_onesignal_default");
        if (iR != 0) {
            return iR;
        }
        int iR2 = r("corona_statusbar_icon_default");
        if (iR2 != 0) {
            return iR2;
        }
        int iR3 = r("ic_os_notification_fallback_white_24dp");
        return iR3 != 0 ? iR3 : R.drawable.ic_popup_reminder;
    }

    @Override // F8.a
    public PendingIntent c(int i10, Intent intent) {
        q.g(intent, "intent");
        PendingIntent broadcast = PendingIntent.getBroadcast(q(), i10, intent, 201326592);
        q.f(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    @Override // F8.a
    public Bitmap d() {
        return x(n("ic_onesignal_large_icon_default"));
    }

    @Override // F8.a
    public int e() {
        return 2;
    }

    @Override // F8.a
    public a f(D8.d notificationJob) {
        int i10;
        q.g(notificationJob, "notificationJob");
        JSONObject jSONObjectD = notificationJob.d();
        q.d(jSONObjectD);
        a aVar = new a();
        l.e eVar = new l.e(q(), this.f25194b.a(notificationJob));
        String strOptString = jSONObjectD.optString("alert", null);
        eVar.h(true).L(v(jSONObjectD)).P(new l.c().h(strOptString)).q(strOptString).R(strOptString);
        if (!q.b(jSONObjectD.optString("title"), "")) {
            eVar.r(a(jSONObjectD));
        }
        try {
            BigInteger bigIntegerL = l(jSONObjectD);
            if (bigIntegerL != null) {
                eVar.m(bigIntegerL.intValue());
            }
        } catch (Throwable unused) {
        }
        try {
            if (jSONObjectD.has("vis")) {
                String strOptString2 = jSONObjectD.optString("vis");
                q.f(strOptString2, "optString(...)");
                i10 = Integer.parseInt(strOptString2);
            } else {
                i10 = 1;
            }
            eVar.V(i10);
        } catch (Throwable unused2) {
        }
        Bitmap bitmapS = s(jSONObjectD);
        if (bitmapS != null) {
            aVar.d(true);
            eVar.A(bitmapS);
        }
        Bitmap bitmapM = m(jSONObjectD.optString("bicon", null));
        if (bitmapM != null) {
            eVar.P(new l.b().i(bitmapM).k(strOptString));
        }
        if (notificationJob.h() != null) {
            try {
                Long lH = notificationJob.h();
                q.d(lH);
                eVar.W(lH.longValue() * 1000);
            } catch (Throwable unused3) {
            }
        }
        y(jSONObjectD, eVar);
        aVar.c(eVar);
        return aVar;
    }

    @Override // F8.a
    public void g(a aVar, Notification notification) {
        q.g(notification, "notification");
        q.d(aVar);
        if (aVar.b()) {
            try {
                Object objNewInstance = Class.forName("android.app.MiuiNotification").newInstance();
                Field declaredField = objNewInstance.getClass().getDeclaredField("customizedIcon");
                declaredField.setAccessible(true);
                declaredField.set(objNewInstance, Boolean.TRUE);
                Field field = notification.getClass().getField("extraNotification");
                field.setAccessible(true);
                field.set(notification, objNewInstance);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // F8.a
    public void h(l.e eVar) {
        q.d(eVar);
        eVar.F(true).s(0).O(null).U(null).R(null);
    }

    @Override // F8.a
    public Intent i(int i10) {
        Intent intentPutExtra = new Intent(q(), (Class<?>) this.f25195c).putExtra("androidNotificationId", i10).putExtra(UIManagerModuleConstants.ACTION_DISMISSED, true);
        q.f(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    @Override // F8.a
    public void j(JSONObject fcmJson, com.onesignal.notifications.internal.display.impl.a intentGenerator, l.e eVar, int i10, String str) {
        q.g(fcmJson, "fcmJson");
        q.g(intentGenerator, "intentGenerator");
        try {
            JSONObject jSONObject = new JSONObject(fcmJson.optString("custom"));
            if (jSONObject.has("a")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("a");
                if (jSONObject2.has("actionButtons")) {
                    JSONArray jSONArray = jSONObject2.getJSONArray("actionButtons");
                    int length = jSONArray.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                        JSONObject jSONObject3 = new JSONObject(fcmJson.toString());
                        Intent intentB = intentGenerator.b(i10);
                        intentB.setAction("" + i11);
                        intentB.putExtra("action_button", true);
                        jSONObject3.put("actionId", jSONObjectOptJSONObject.optString("id"));
                        intentB.putExtra("onesignalData", jSONObject3.toString());
                        if (str != null) {
                            intentB.putExtra("summary", str);
                        } else if (fcmJson.has("grp")) {
                            intentB.putExtra("grp", fcmJson.optString("grp"));
                        }
                        PendingIntent pendingIntentA = intentGenerator.a(i10, intentB);
                        int iU = jSONObjectOptJSONObject.has("icon") ? u(jSONObjectOptJSONObject.optString("icon")) : 0;
                        q.d(eVar);
                        eVar.a(iU, jSONObjectOptJSONObject.optString("text"), pendingIntentA);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
