package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f12691a = (IconCompat) aVar.v(remoteActionCompat.f12691a, 1);
        remoteActionCompat.f12692b = aVar.l(remoteActionCompat.f12692b, 2);
        remoteActionCompat.f12693c = aVar.l(remoteActionCompat.f12693c, 3);
        remoteActionCompat.f12694d = (PendingIntent) aVar.r(remoteActionCompat.f12694d, 4);
        remoteActionCompat.f12695e = aVar.h(remoteActionCompat.f12695e, 5);
        remoteActionCompat.f12696f = aVar.h(remoteActionCompat.f12696f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f12691a, 1);
        aVar.D(remoteActionCompat.f12692b, 2);
        aVar.D(remoteActionCompat.f12693c, 3);
        aVar.H(remoteActionCompat.f12694d, 4);
        aVar.z(remoteActionCompat.f12695e, 5);
        aVar.z(remoteActionCompat.f12696f, 6);
    }
}
