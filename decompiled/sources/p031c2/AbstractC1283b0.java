package p031c2;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.TypedValue;
import androidx.core.app.o;
import app.notifee.core.Logger;
import app.notifee.core.Notifee;
import com.google.common.util.concurrent.p;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import mc.c;
import mc.d;
import mc.e;
import mc.f;
import mc.q;
import mc.s;

/* JADX INFO: renamed from: c2.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1283b0 {
    public static Bundle a(NotificationChannel notificationChannel) {
        String strReplace = null;
        if (notificationChannel == null || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", notificationChannel.getId());
        bundle.putString("name", notificationChannel.getName().toString());
        bundle.putBoolean("badge", notificationChannel.canShowBadge());
        bundle.putBoolean("bypassDnd", notificationChannel.canBypassDnd());
        if (notificationChannel.getDescription() != null) {
            bundle.putString("description", notificationChannel.getDescription());
        }
        if (notificationChannel.getGroup() != null) {
            bundle.putString("groupId", notificationChannel.getGroup());
        }
        bundle.putInt("importance", notificationChannel.getImportance());
        bundle.putBoolean("lights", notificationChannel.shouldShowLights());
        bundle.putBoolean("vibration", notificationChannel.shouldVibrate());
        bundle.putBoolean("blocked", notificationChannel.getImportance() == 0);
        if (notificationChannel.getSound() != null) {
            bundle.putString("soundURI", notificationChannel.getSound().toString());
            Uri sound = notificationChannel.getSound();
            if (sound != null && sound.toString().contains("android.resource")) {
                String lastPathSegment = sound.getLastPathSegment();
                try {
                    int iIntValue = Integer.valueOf(lastPathSegment).intValue();
                    Logger.e("ResourceUtils", "Loaded sound by resource id. New app builds will fail to play sound. Create a new channel to resolve. Issue #341");
                    if (iIntValue != 0) {
                        TypedValue typedValue = new TypedValue();
                        f.f32281a.getResources().getValue(iIntValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        if (charSequence != null || charSequence.length() > 0) {
                            strReplace = charSequence.toString().replace("res/raw/", "");
                        }
                    }
                } catch (NumberFormatException unused) {
                    strReplace = lastPathSegment;
                }
            }
            if (strReplace != null) {
                bundle.putString("sound", strReplace);
            }
        }
        if (notificationChannel.getLightColor() != 0) {
            int lightColor = notificationChannel.getLightColor();
            String str = (String) e.f32280a.get(Integer.valueOf(lightColor));
            if (str == null) {
                str = "#" + Integer.toHexString(lightColor).substring(2);
            }
            bundle.putString("lightColor", str);
        }
        long[] vibrationPattern = notificationChannel.getVibrationPattern();
        if (vibrationPattern != null && vibrationPattern.length > 0) {
            try {
                int[] iArr = new int[vibrationPattern.length];
                for (int i10 = 0; i10 < vibrationPattern.length; i10++) {
                    iArr[i10] = (int) vibrationPattern[i10];
                }
                bundle.putIntArray("vibrationPattern", iArr);
            } catch (Exception e10) {
                Logger.e("ChannelManager", "Unable to convert Vibration Pattern to Channel Bundle", e10);
            }
        }
        int lockscreenVisibility = notificationChannel.getLockscreenVisibility();
        if (lockscreenVisibility != -1000) {
            bundle.putInt(ViewHierarchyNode.JsonKeys.VISIBILITY, lockscreenVisibility);
        }
        return bundle;
    }

    public static Bundle b(NotificationChannelGroup notificationChannelGroup) {
        if (notificationChannelGroup == null || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", notificationChannelGroup.getId());
        bundle.putString("name", notificationChannelGroup.getName().toString());
        List channels = notificationChannelGroup.getChannels();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(channels.size());
        Iterator it = channels.iterator();
        while (it.hasNext()) {
            arrayList.add(a(N.a(it.next())));
        }
        bundle.putParcelableArrayList("channels", arrayList);
        if (Build.VERSION.SDK_INT < 28) {
            bundle.putBoolean("blocked", false);
            return bundle;
        }
        bundle.putBoolean("blocked", notificationChannelGroup.isBlocked());
        bundle.putString("description", notificationChannelGroup.getDescription());
        return bundle;
    }

    public static p c() {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.a0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.o();
            }
        });
    }

    public static p d(final String str) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.U
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.s(str);
            }
        });
    }

    public static p e(final List list) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.T
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.n(list);
            }
        });
    }

    public static p f(final c cVar) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.X
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.k(cVar);
            }
        });
    }

    public static p g(final d dVar) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.W
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.l(dVar);
            }
        });
    }

    public static p h() {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.V
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.r();
            }
        });
    }

    public static p i(final String str) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.Z
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.t(str);
            }
        });
    }

    public static p j(final List list) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.Q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.q(list);
            }
        });
    }

    public static Void k(c cVar) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26) {
            return null;
        }
        J.a();
        String string = cVar.f32278a.getString("id");
        Objects.requireNonNull(string);
        String string2 = cVar.f32278a.getString("name");
        Objects.requireNonNull(string2);
        NotificationChannelGroup notificationChannelGroupA = E.a(string, string2);
        if (i10 >= 28 && cVar.f32278a.getString("description") != null) {
            notificationChannelGroupA.setDescription(cVar.f32278a.getString("description"));
        }
        androidx.core.app.p.i(f.f32281a).f(notificationChannelGroupA);
        return null;
    }

    public static Void l(d dVar) {
        long[] jArr;
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        AbstractC1303t.a();
        String string = dVar.f32279a.getString("id");
        Objects.requireNonNull(string);
        String string2 = dVar.f32279a.getString("name");
        Objects.requireNonNull(string2);
        NotificationChannel notificationChannelA = AbstractC1293i.a(string, string2, (dVar.f32279a.containsKey("importance") ? Integer.valueOf(q.a(dVar.f32279a.get("importance"))) : 3).intValue());
        notificationChannelA.setShowBadge(dVar.f32279a.getBoolean("badge", true));
        notificationChannelA.setBypassDnd(dVar.f32279a.getBoolean("bypassDnd", false));
        notificationChannelA.setDescription(dVar.f32279a.getString("description"));
        notificationChannelA.setGroup(dVar.f32279a.getString("groupId"));
        notificationChannelA.enableLights(dVar.f32279a.getBoolean("lights", true));
        if (dVar.a() != null) {
            notificationChannelA.setLightColor(dVar.a().intValue());
        }
        notificationChannelA.setLockscreenVisibility(dVar.f32279a.containsKey(ViewHierarchyNode.JsonKeys.VISIBILITY) ? q.a(dVar.f32279a.get(ViewHierarchyNode.JsonKeys.VISIBILITY)) : 0);
        notificationChannelA.enableVibration(dVar.f32279a.getBoolean("vibration", true));
        if (dVar.f32279a.containsKey("vibrationPattern")) {
            ArrayList parcelableArrayList = dVar.f32279a.getParcelableArrayList("vibrationPattern");
            Objects.requireNonNull(parcelableArrayList);
            long[] jArr2 = new long[parcelableArrayList.size()];
            for (int i10 = 0; i10 < parcelableArrayList.size(); i10++) {
                jArr2[i10] = ((Integer) parcelableArrayList.get(i10)).longValue();
            }
            jArr = jArr2;
        } else {
            jArr = new long[0];
        }
        if (jArr.length > 0) {
            notificationChannelA.setVibrationPattern(jArr);
        }
        if ((!dVar.f32279a.containsKey("sound") ? null : dVar.f32279a.getString("sound")) != null) {
            Uri uriE = s.e(!dVar.f32279a.containsKey("sound") ? null : dVar.f32279a.getString("sound"));
            if (uriE != null) {
                notificationChannelA.setSound(uriE, new AudioAttributes.Builder().setUsage(5).setContentType(4).build());
            } else {
                Logger.w("ChannelManager", "Unable to retrieve sound for channel, sound was specified as: " + notificationChannelA.getSound());
            }
        } else {
            notificationChannelA.setSound(null, null);
        }
        androidx.core.app.p.i(f.f32281a).e(notificationChannelA);
        return null;
    }

    public static p m(final String str) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.Y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.u(str);
            }
        });
    }

    public static /* synthetic */ Void n(List list) throws ExecutionException, InterruptedException {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f((c) it.next()).get();
        }
        return null;
    }

    public static List o() {
        List listM = androidx.core.app.p.i(f.f32281a).m();
        if (listM.size() == 0 || Build.VERSION.SDK_INT < 26) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(listM.size());
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(b(o.a(it.next())));
        }
        return arrayList;
    }

    public static p p(final String str) {
        return Notifee.getListeningExecutorService().submit(new Callable() { // from class: c2.S
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC1283b0.v(str);
            }
        });
    }

    public static /* synthetic */ Void q(List list) throws ExecutionException, InterruptedException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g((d) it.next()).get();
        }
        return null;
    }

    public static List r() {
        List listN = androidx.core.app.p.i(f.f32281a).n();
        if (listN.size() == 0 || Build.VERSION.SDK_INT < 26) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(listN.size());
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(a(N.a(it.next())));
        }
        return arrayList;
    }

    public static Bundle s(String str) {
        return a(androidx.core.app.p.i(f.f32281a).k(str));
    }

    public static Bundle t(String str) {
        return b(androidx.core.app.p.i(f.f32281a).l(str));
    }

    public static Boolean u(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return Boolean.FALSE;
        }
        NotificationChannel notificationChannelK = androidx.core.app.p.i(f.f32281a).k(str);
        if (notificationChannelK == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(notificationChannelK.getImportance() == 0);
    }

    public static Boolean v(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(androidx.core.app.p.i(f.f32281a).k(str) != null);
    }
}
