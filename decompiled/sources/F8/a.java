package F8;

import D8.d;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import androidx.core.app.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface a {
    CharSequence a(JSONObject jSONObject);

    int b();

    PendingIntent c(int i10, Intent intent);

    Bitmap d();

    int e();

    com.onesignal.notifications.internal.display.impl.b.a f(d dVar);

    void g(com.onesignal.notifications.internal.display.impl.b.a aVar, Notification notification);

    void h(l.e eVar);

    Intent i(int i10);

    void j(JSONObject jSONObject, com.onesignal.notifications.internal.display.impl.a aVar, l.e eVar, int i10, String str);
}
