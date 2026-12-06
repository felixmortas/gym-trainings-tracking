package com.onesignal.notifications.internal.display.impl;

import L7.f;
import android.R;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.l;
import com.facebook.react.uimanager.ViewProps;
import com.onesignal.common.AndroidUtils;
import com.onesignal.notifications.m;
import com.onesignal.notifications.n;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.net.URL;
import java.security.SecureRandom;
import java.util.Arrays;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements F8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I8.a f25199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F8.c f25200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F8.a f25201d;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f25206e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f25207f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f25208g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f25209h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f25210i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f25211j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f25213l;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25211j = obj;
            this.f25213l |= androidx.customview.widget.a.INVALID_ID;
            return c.this.q(null, this);
        }
    }

    public c(f _applicationService, I8.a _notificationLimitManager, F8.c _summaryNotificationDisplayer, F8.a _notificationDisplayBuilder) {
        q.g(_applicationService, "_applicationService");
        q.g(_notificationLimitManager, "_notificationLimitManager");
        q.g(_summaryNotificationDisplayer, "_summaryNotificationDisplayer");
        q.g(_notificationDisplayBuilder, "_notificationDisplayBuilder");
        this.f25198a = _applicationService;
        this.f25199b = _notificationLimitManager;
        this.f25200c = _summaryNotificationDisplayer;
        this.f25201d = _notificationDisplayBuilder;
    }

    private final void c(JSONObject jSONObject, l.e eVar) throws JSONException {
        Bitmap bitmapG;
        JSONObject jSONObject2;
        String string;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            com.onesignal.debug.internal.logging.a.v("Cannot use background images in notifications for device on version: " + i10, null, 2, null);
            return;
        }
        String strOptString = jSONObject.optString("bg_img", null);
        if (strOptString != null) {
            JSONObject jSONObject3 = new JSONObject(strOptString);
            bitmapG = f(jSONObject3.optString("img", null));
            jSONObject2 = jSONObject3;
        } else {
            bitmapG = null;
            jSONObject2 = null;
        }
        if (bitmapG == null) {
            bitmapG = g("onesignal_bgimage_default_image");
        }
        if (bitmapG != null) {
            Context contextJ = j();
            q.d(contextJ);
            RemoteViews remoteViews = new RemoteViews(contextJ.getPackageName(), n.f25646a);
            remoteViews.setTextViewText(m.f25645e, this.f25201d.a(jSONObject));
            remoteViews.setTextViewText(m.f25644d, jSONObject.optString("alert"));
            p(remoteViews, jSONObject2, m.f25645e, "tc", "onesignal_bgimage_notif_title_color");
            p(remoteViews, jSONObject2, m.f25644d, "bc", "onesignal_bgimage_notif_body_color");
            if (jSONObject2 == null || !jSONObject2.has("img_align")) {
                Resources resourcesI = i();
                q.d(resourcesI);
                int identifier = resourcesI.getIdentifier("onesignal_bgimage_notif_image_align", "string", l());
                if (identifier != 0) {
                    Resources resourcesI2 = i();
                    q.d(resourcesI2);
                    string = resourcesI2.getString(identifier);
                } else {
                    string = null;
                }
            } else {
                string = jSONObject2.getString("img_align");
            }
            if (q.b(ViewProps.RIGHT, string)) {
                remoteViews.setViewPadding(m.f25642b, -5000, 0, 0, 0);
                remoteViews.setImageViewBitmap(m.f25643c, bitmapG);
                remoteViews.setViewVisibility(m.f25643c, 0);
                remoteViews.setViewVisibility(m.f25641a, 8);
            } else {
                remoteViews.setImageViewBitmap(m.f25641a, bitmapG);
            }
            q.d(eVar);
            eVar.o(remoteViews);
            eVar.P(null);
        }
    }

    private final void d(D8.d dVar, l.e eVar) {
        if (dVar.j()) {
            try {
                Field declaredField = l.e.class.getDeclaredField("S");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(eVar);
                q.e(obj, "null cannot be cast to non-null type android.app.Notification");
                Notification notification = (Notification) obj;
                dVar.o(Integer.valueOf(notification.flags));
                dVar.p(notification.sound);
                q.d(eVar);
                com.onesignal.notifications.internal.c cVarE = dVar.e();
                q.d(cVarE);
                cVarE.z();
                q.d(null);
                eVar.e(null);
                Object obj2 = declaredField.get(eVar);
                q.e(obj2, "null cannot be cast to non-null type android.app.Notification");
                Notification notification2 = (Notification) obj2;
                Field declaredField2 = l.e.class.getDeclaredField("f");
                declaredField2.setAccessible(true);
                CharSequence charSequence = (CharSequence) declaredField2.get(eVar);
                Field declaredField3 = l.e.class.getDeclaredField("e");
                declaredField3.setAccessible(true);
                CharSequence charSequence2 = (CharSequence) declaredField3.get(eVar);
                dVar.q(charSequence);
                dVar.t(charSequence2);
                if (dVar.l()) {
                    return;
                }
                dVar.r(Integer.valueOf(notification2.flags));
                dVar.s(notification2.sound);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private final Notification e(l.e eVar, com.onesignal.notifications.internal.display.impl.a aVar, JSONObject jSONObject, int i10) {
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt();
        Intent intentPutExtra = aVar.b(i10).putExtra("onesignalData", jSONObject.toString());
        q.f(intentPutExtra, "putExtra(...)");
        PendingIntent pendingIntentA = aVar.a(iNextInt, intentPutExtra);
        q.d(eVar);
        eVar.p(pendingIntentA);
        eVar.t(this.f25201d.c(secureRandom.nextInt(), this.f25201d.i(i10)));
        Notification notificationD = eVar.d();
        q.f(notificationD, "build(...)");
        return notificationD;
    }

    private final Bitmap f(String str) {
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
        return (Rb.m.I(string, "http://", false, 2, null) || Rb.m.I(string, "https://", false, 2, null)) ? h(string) : g(str);
    }

    private final Bitmap g(String str) {
        Bitmap bitmapDecodeStream;
        try {
            Context contextJ = j();
            q.d(contextJ);
            bitmapDecodeStream = BitmapFactory.decodeStream(contextJ.getAssets().open(str));
        } catch (Throwable unused) {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        try {
            for (String str2 : Arrays.asList(".png", ".webp", ".jpg", ".gif", ".bmp")) {
                try {
                    Context contextJ2 = j();
                    q.d(contextJ2);
                    bitmapDecodeStream = BitmapFactory.decodeStream(contextJ2.getAssets().open(str + str2));
                } catch (Throwable unused2) {
                }
                if (bitmapDecodeStream != null) {
                    return bitmapDecodeStream;
                }
            }
            int iM = m(str);
            if (iM != 0) {
                return BitmapFactory.decodeResource(i(), iM);
            }
        } catch (Throwable unused3) {
        }
        return null;
    }

    private final Bitmap h(String str) {
        try {
            return BitmapFactory.decodeStream(new URL(str).openConnection().getInputStream());
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("Could not download image!", th);
            return null;
        }
    }

    private final Resources i() {
        return this.f25198a.g().getResources();
    }

    private final Context j() {
        return this.f25198a.g();
    }

    private final int k(String str) {
        Resources resourcesI = i();
        q.d(resourcesI);
        return resourcesI.getIdentifier(str, "drawable", l());
    }

    private final String l() {
        return this.f25198a.g().getPackageName();
    }

    private final int m(String str) {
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
        int iK = k(string);
        if (iK != 0) {
            return iK;
        }
        try {
            return R.drawable.class.getField(str).getInt(null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    private final Integer o(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.has(str)) {
                return Integer.valueOf(new BigInteger(jSONObject.optString(str), 16).intValue());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private final void p(RemoteViews remoteViews, JSONObject jSONObject, int i10, String str, String str2) {
        Integer numO = o(jSONObject, str);
        if (numO != null) {
            remoteViews.setTextColor(i10, numO.intValue());
            return;
        }
        Resources resourcesI = i();
        q.d(resourcesI);
        int identifier = resourcesI.getIdentifier(str2, ViewProps.COLOR, l());
        if (identifier != 0) {
            remoteViews.setTextColor(i10, androidx.core.content.c.c(j(), identifier));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x016a, code lost:
    
        if (r4.a(r15, r18, r7, r8, r9) == r3) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x016d, code lost:
    
        r4 = r0;
        r5 = r2;
        r2 = r12;
        r3 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0195, code lost:
    
        if (r4.c(r15, r0, r7, r9) == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(D8.d r23, Ab.d r24) {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.display.impl.c.q(D8.d, Ab.d):java.lang.Object");
    }

    @Override // F8.b
    public Object a(D8.d dVar, Ab.d dVar2) {
        n();
        return q(dVar, dVar2);
    }

    public final H n() {
        if (AndroidUtils.f23642a.r()) {
            throw new I7.b("Process for showing a notification should never been done on Main Thread!");
        }
        return H.f36859a;
    }
}
