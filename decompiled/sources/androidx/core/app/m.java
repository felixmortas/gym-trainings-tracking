package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class m implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f12811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f12812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l.e f12813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f12814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RemoteViews f12815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f12816f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f12817g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12818h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RemoteViews f12819i;

    static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static String e(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder g(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        static Notification.Builder i(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        static Notification.Builder d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    static class f {
        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }
    }

    static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    m(l.e eVar) {
        int i10;
        this.f12813c = eVar;
        Context context = eVar.f12769a;
        this.f12811a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f12812b = e.a(context, eVar.f12758L);
        } else {
            this.f12812b = new Notification.Builder(eVar.f12769a);
        }
        Notification notification = eVar.f12765S;
        this.f12812b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f12777i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f12773e).setContentText(eVar.f12774f).setContentInfo(eVar.f12779k).setContentIntent(eVar.f12775g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f12776h, (notification.flags & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0).setNumber(eVar.f12780l).setProgress(eVar.f12789u, eVar.f12790v, eVar.f12791w);
        Notification.Builder builder = this.f12812b;
        IconCompat iconCompat = eVar.f12778j;
        c.b(builder, iconCompat == null ? null : iconCompat.o(context));
        this.f12812b.setSubText(eVar.f12786r).setUsesChronometer(eVar.f12783o).setPriority(eVar.f12781m);
        Iterator it = eVar.f12770b.iterator();
        while (it.hasNext()) {
            b((l.a) it.next());
        }
        Bundle bundle = eVar.f12751E;
        if (bundle != null) {
            this.f12817g.putAll(bundle);
        }
        int i11 = Build.VERSION.SDK_INT;
        this.f12814d = eVar.f12755I;
        this.f12815e = eVar.f12756J;
        this.f12812b.setShowWhen(eVar.f12782n);
        a.h(this.f12812b, eVar.f12747A);
        a.f(this.f12812b, eVar.f12792x);
        a.i(this.f12812b, eVar.f12794z);
        a.g(this.f12812b, eVar.f12793y);
        this.f12818h = eVar.f12762P;
        b.b(this.f12812b, eVar.f12750D);
        b.c(this.f12812b, eVar.f12752F);
        b.f(this.f12812b, eVar.f12753G);
        b.d(this.f12812b, eVar.f12754H);
        b.e(this.f12812b, notification.sound, notification.audioAttributes);
        List listE = i11 < 28 ? e(g(eVar.f12771c), eVar.f12768V) : eVar.f12768V;
        if (listE != null && !listE.isEmpty()) {
            Iterator it2 = listE.iterator();
            while (it2.hasNext()) {
                b.a(this.f12812b, (String) it2.next());
            }
        }
        this.f12819i = eVar.f12757K;
        if (eVar.f12772d.size() > 0) {
            Bundle bundle2 = eVar.f().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i12 = 0; i12 < eVar.f12772d.size(); i12++) {
                bundle4.putBundle(Integer.toString(i12), n.a((l.a) eVar.f12772d.get(i12)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.f().putBundle("android.car.EXTENSIONS", bundle2);
            this.f12817g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i13 = Build.VERSION.SDK_INT;
        Object obj = eVar.f12767U;
        if (obj != null) {
            c.c(this.f12812b, obj);
        }
        this.f12812b.setExtras(eVar.f12751E);
        d.e(this.f12812b, eVar.f12788t);
        RemoteViews remoteViews = eVar.f12755I;
        if (remoteViews != null) {
            d.c(this.f12812b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.f12756J;
        if (remoteViews2 != null) {
            d.b(this.f12812b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.f12757K;
        if (remoteViews3 != null) {
            d.d(this.f12812b, remoteViews3);
        }
        if (i13 >= 26) {
            e.b(this.f12812b, eVar.f12759M);
            e.e(this.f12812b, eVar.f12787s);
            e.f(this.f12812b, eVar.f12760N);
            e.g(this.f12812b, eVar.f12761O);
            e.d(this.f12812b, eVar.f12762P);
            if (eVar.f12749C) {
                e.c(this.f12812b, eVar.f12748B);
            }
            if (!TextUtils.isEmpty(eVar.f12758L)) {
                this.f12812b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i13 >= 28) {
            Iterator it3 = eVar.f12771c.iterator();
            while (it3.hasNext()) {
                f.a(this.f12812b, ((s) it3.next()).h());
            }
        }
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 29) {
            g.a(this.f12812b, eVar.f12764R);
            g.b(this.f12812b, l.d.a(null));
        }
        if (i14 >= 31 && (i10 = eVar.f12763Q) != 0) {
            h.b(this.f12812b, i10);
        }
        if (eVar.f12766T) {
            if (this.f12813c.f12793y) {
                this.f12818h = 2;
            } else {
                this.f12818h = 1;
            }
            this.f12812b.setVibrate(null);
            this.f12812b.setSound(null);
            int i15 = notification.defaults & (-4);
            notification.defaults = i15;
            this.f12812b.setDefaults(i15);
            if (i14 >= 26) {
                if (TextUtils.isEmpty(this.f12813c.f12792x)) {
                    a.f(this.f12812b, "silent");
                }
                e.d(this.f12812b, this.f12818h);
            }
        }
    }

    private void b(l.a aVar) {
        IconCompat iconCompatD = aVar.d();
        Notification.Action.Builder builderA = c.a(iconCompatD != null ? iconCompatD.n() : null, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : u.b(aVar.e())) {
                a.c(builderA, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i10 = Build.VERSION.SDK_INT;
        d.a(builderA, aVar.b());
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i10 >= 28) {
            f.b(builderA, aVar.f());
        }
        if (i10 >= 29) {
            g.c(builderA, aVar.j());
        }
        if (i10 >= 31) {
            h.a(builderA, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(builderA, bundle);
        a.a(this.f12812b, a.d(builderA));
    }

    private static List e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        p242s.b bVar = new p242s.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List g(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((s) it.next()).g());
        }
        return arrayList;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.k
    public Notification.Builder a() {
        return this.f12812b;
    }

    public Notification c() {
        Bundle bundleA;
        RemoteViews remoteViewsF;
        RemoteViews remoteViewsD;
        l.i iVar = this.f12813c.f12785q;
        if (iVar != null) {
            iVar.b(this);
        }
        RemoteViews remoteViewsE = iVar != null ? iVar.e(this) : null;
        Notification notificationD = d();
        if (remoteViewsE != null) {
            notificationD.contentView = remoteViewsE;
        } else {
            RemoteViews remoteViews = this.f12813c.f12755I;
            if (remoteViews != null) {
                notificationD.contentView = remoteViews;
            }
        }
        if (iVar != null && (remoteViewsD = iVar.d(this)) != null) {
            notificationD.bigContentView = remoteViewsD;
        }
        if (iVar != null && (remoteViewsF = this.f12813c.f12785q.f(this)) != null) {
            notificationD.headsUpContentView = remoteViewsF;
        }
        if (iVar != null && (bundleA = l.a(notificationD)) != null) {
            iVar.a(bundleA);
        }
        return notificationD;
    }

    protected Notification d() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f12812b.build();
        }
        Notification notificationBuild = this.f12812b.build();
        if (this.f12818h != 0) {
            if (a.e(notificationBuild) != null && (notificationBuild.flags & 512) != 0 && this.f12818h == 2) {
                h(notificationBuild);
            }
            if (a.e(notificationBuild) != null && (notificationBuild.flags & 512) == 0 && this.f12818h == 1) {
                h(notificationBuild);
            }
        }
        return notificationBuild;
    }

    Context f() {
        return this.f12811a;
    }
}
