package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f12719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f12720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final u[] f12721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final u[] f12722d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12723e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12724f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f12725g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f12726h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12727i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f12728j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f12729k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f12730l;

        /* JADX INFO: renamed from: androidx.core.app.l$a$a, reason: collision with other inner class name */
        public static final class C0234a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IconCompat f12731a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f12732b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final PendingIntent f12733c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f12734d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Bundle f12735e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private ArrayList f12736f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f12737g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f12738h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f12739i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f12740j;

            public C0234a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private void c() {
                if (this.f12739i && this.f12733c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C0234a a(u uVar) {
                if (this.f12736f == null) {
                    this.f12736f = new ArrayList();
                }
                if (uVar != null) {
                    this.f12736f.add(uVar);
                }
                return this;
            }

            public a b() {
                c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<u> arrayList3 = this.f12736f;
                if (arrayList3 != null) {
                    for (u uVar : arrayList3) {
                        if (uVar.k()) {
                            arrayList.add(uVar);
                        } else {
                            arrayList2.add(uVar);
                        }
                    }
                }
                return new a(this.f12731a, this.f12732b, this.f12733c, this.f12735e, arrayList2.isEmpty() ? null : (u[]) arrayList2.toArray(new u[arrayList2.size()]), arrayList.isEmpty() ? null : (u[]) arrayList.toArray(new u[arrayList.size()]), this.f12734d, this.f12737g, this.f12738h, this.f12739i, this.f12740j);
            }

            public C0234a d(boolean z10) {
                this.f12734d = z10;
                return this;
            }

            private C0234a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, u[] uVarArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.f12734d = true;
                this.f12738h = true;
                this.f12731a = iconCompat;
                this.f12732b = e.g(charSequence);
                this.f12733c = pendingIntent;
                this.f12735e = bundle;
                this.f12736f = uVarArr == null ? null : new ArrayList(Arrays.asList(uVarArr));
                this.f12734d = z10;
                this.f12737g = i10;
                this.f12738h = z11;
                this.f12739i = z12;
                this.f12740j = z13;
            }
        }

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.d(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f12729k;
        }

        public boolean b() {
            return this.f12723e;
        }

        public Bundle c() {
            return this.f12719a;
        }

        public IconCompat d() {
            int i10;
            if (this.f12720b == null && (i10 = this.f12727i) != 0) {
                this.f12720b = IconCompat.d(null, "", i10);
            }
            return this.f12720b;
        }

        public u[] e() {
            return this.f12721c;
        }

        public int f() {
            return this.f12725g;
        }

        public boolean g() {
            return this.f12724f;
        }

        public CharSequence h() {
            return this.f12728j;
        }

        public boolean i() {
            return this.f12730l;
        }

        public boolean j() {
            return this.f12726h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, u[] uVarArr, u[] uVarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f12724f = true;
            this.f12720b = iconCompat;
            if (iconCompat != null && iconCompat.h() == 2) {
                this.f12727i = iconCompat.f();
            }
            this.f12728j = e.g(charSequence);
            this.f12729k = pendingIntent;
            this.f12719a = bundle == null ? new Bundle() : bundle;
            this.f12721c = uVarArr;
            this.f12722d = uVarArr2;
            this.f12723e = z10;
            this.f12725g = i10;
            this.f12724f = z11;
            this.f12726h = z12;
            this.f12730l = z13;
        }
    }

    public static class b extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IconCompat f12741e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IconCompat f12742f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f12743g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f12744h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f12745i;

        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.l$b$b, reason: collision with other inner class name */
        private static class C0235b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        @Override // androidx.core.app.l.i
        public void b(k kVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(kVar.a()).setBigContentTitle(this.f12808b);
            IconCompat iconCompat = this.f12741e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0235b.a(bigContentTitle, this.f12741e.o(kVar instanceof m ? ((m) kVar).f() : null));
                } else if (iconCompat.h() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f12741e.e());
                }
            }
            if (this.f12743g) {
                if (this.f12742f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f12742f.o(kVar instanceof m ? ((m) kVar).f() : null));
                }
            }
            if (this.f12810d) {
                bigContentTitle.setSummaryText(this.f12809c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0235b.c(bigContentTitle, this.f12745i);
                C0235b.b(bigContentTitle, this.f12744h);
            }
        }

        @Override // androidx.core.app.l.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f12742f = bitmap == null ? null : IconCompat.c(bitmap);
            this.f12743g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f12741e = bitmap == null ? null : IconCompat.c(bitmap);
            return this;
        }

        public b j(CharSequence charSequence) {
            this.f12808b = e.g(charSequence);
            return this;
        }

        public b k(CharSequence charSequence) {
            this.f12809c = e.g(charSequence);
            this.f12810d = true;
            return this;
        }
    }

    public static class c extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f12746e;

        @Override // androidx.core.app.l.i
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.l.i
        public void b(k kVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(kVar.a()).setBigContentTitle(this.f12808b).bigText(this.f12746e);
            if (this.f12810d) {
                bigTextStyleBigText.setSummaryText(this.f12809c);
            }
        }

        @Override // androidx.core.app.l.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f12746e = e.g(charSequence);
            return this;
        }

        public c i(CharSequence charSequence) {
            this.f12808b = e.g(charSequence);
            return this;
        }

        public c j(CharSequence charSequence) {
            this.f12809c = e.g(charSequence);
            this.f12810d = true;
            return this;
        }
    }

    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    public interface f {
        e a(e eVar);
    }

    public static class g extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList f12795e = new ArrayList();

        @Override // androidx.core.app.l.i
        public void b(k kVar) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(kVar.a()).setBigContentTitle(this.f12808b);
            if (this.f12810d) {
                bigContentTitle.setSummaryText(this.f12809c);
            }
            Iterator it = this.f12795e.iterator();
            while (it.hasNext()) {
                bigContentTitle.addLine((CharSequence) it.next());
            }
        }

        @Override // androidx.core.app.l.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        public g h(CharSequence charSequence) {
            if (charSequence != null) {
                this.f12795e.add(e.g(charSequence));
            }
            return this;
        }

        public g i(CharSequence charSequence) {
            this.f12808b = e.g(charSequence);
            return this;
        }

        public g j(CharSequence charSequence) {
            this.f12809c = e.g(charSequence);
            this.f12810d = true;
            return this;
        }
    }

    public static class h extends i {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List f12796e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List f12797f = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private s f12798g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f12799h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Boolean f12800i;

        static class a {
            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            static Notification.MessagingStyle b(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            static Notification.MessagingStyle c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        static class b {
            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        static class c {
            static Notification.MessagingStyle a(Person person) {
                return new Notification.MessagingStyle(person);
            }

            static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z10) {
                return messagingStyle.setGroupConversation(z10);
            }
        }

        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CharSequence f12801a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f12802b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final s f12803c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f12804d = new Bundle();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f12805e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Uri f12806f;

            static class a {
                static Notification.MessagingStyle.Message a(CharSequence charSequence, long j10, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, charSequence2);
                }

                static Notification.MessagingStyle.Message b(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            static class b {
                static Parcelable a(Person person) {
                    return person;
                }

                static Notification.MessagingStyle.Message b(CharSequence charSequence, long j10, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, person);
                }
            }

            public d(CharSequence charSequence, long j10, s sVar) {
                this.f12801a = charSequence;
                this.f12802b = j10;
                this.f12803c = sVar;
            }

            static Bundle[] a(List list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bundleArr[i10] = ((d) list.get(i10)).h();
                }
                return bundleArr;
            }

            private Bundle h() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f12801a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong(com.amazon.a.a.h.a.f17560b, this.f12802b);
                s sVar = this.f12803c;
                if (sVar != null) {
                    bundle.putCharSequence("sender", sVar.c());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", b.a(this.f12803c.h()));
                    } else {
                        bundle.putBundle("person", this.f12803c.i());
                    }
                }
                String str = this.f12805e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f12806f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f12804d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public String b() {
                return this.f12805e;
            }

            public Uri c() {
                return this.f12806f;
            }

            public s d() {
                return this.f12803c;
            }

            public CharSequence e() {
                return this.f12801a;
            }

            public long f() {
                return this.f12802b;
            }

            Notification.MessagingStyle.Message g() {
                Notification.MessagingStyle.Message messageA;
                s sVarD = d();
                if (Build.VERSION.SDK_INT >= 28) {
                    messageA = b.b(e(), f(), sVarD != null ? sVarD.h() : null);
                } else {
                    messageA = a.a(e(), f(), sVarD != null ? sVarD.c() : null);
                }
                if (b() != null) {
                    a.b(messageA, b(), c());
                }
                return messageA;
            }
        }

        public h(s sVar) {
            if (TextUtils.isEmpty(sVar.c())) {
                throw new IllegalArgumentException("User's name must not be empty.");
            }
            this.f12798g = sVar;
        }

        @Override // androidx.core.app.l.i
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f12798g.c());
            bundle.putBundle("android.messagingStyleUser", this.f12798g.i());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f12799h);
            if (this.f12799h != null && this.f12800i.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f12799h);
            }
            if (!this.f12796e.isEmpty()) {
                bundle.putParcelableArray("android.messages", d.a(this.f12796e));
            }
            if (!this.f12797f.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", d.a(this.f12797f));
            }
            Boolean bool = this.f12800i;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.l.i
        public void b(k kVar) {
            l(j());
            Notification.MessagingStyle messagingStyleA = Build.VERSION.SDK_INT >= 28 ? c.a(this.f12798g.h()) : a.b(this.f12798g.c());
            Iterator it = this.f12796e.iterator();
            while (it.hasNext()) {
                a.a(messagingStyleA, ((d) it.next()).g());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it2 = this.f12797f.iterator();
                while (it2.hasNext()) {
                    b.a(messagingStyleA, ((d) it2.next()).g());
                }
            }
            if (this.f12800i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                a.c(messagingStyleA, this.f12799h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                c.b(messagingStyleA, this.f12800i.booleanValue());
            }
            messagingStyleA.setBuilder(kVar.a());
        }

        @Override // androidx.core.app.l.i
        protected String c() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        public h h(d dVar) {
            if (dVar != null) {
                this.f12796e.add(dVar);
                if (this.f12796e.size() > 25) {
                    this.f12796e.remove(0);
                }
            }
            return this;
        }

        public h i(CharSequence charSequence, long j10, s sVar) {
            h(new d(charSequence, j10, sVar));
            return this;
        }

        public boolean j() {
            e eVar = this.f12807a;
            if (eVar != null && eVar.f12769a.getApplicationInfo().targetSdkVersion < 28 && this.f12800i == null) {
                return this.f12799h != null;
            }
            Boolean bool = this.f12800i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public h k(CharSequence charSequence) {
            this.f12799h = charSequence;
            return this;
        }

        public h l(boolean z10) {
            this.f12800i = Boolean.valueOf(z10);
            return this;
        }
    }

    public static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected e f12807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f12808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f12809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12810d = false;

        public void a(Bundle bundle) {
            if (this.f12810d) {
                bundle.putCharSequence("android.summaryText", this.f12809c);
            }
            CharSequence charSequence = this.f12808b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strC = c();
            if (strC != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strC);
            }
        }

        public abstract void b(k kVar);

        protected abstract String c();

        public RemoteViews d(k kVar) {
            return null;
        }

        public RemoteViews e(k kVar) {
            return null;
        }

        public RemoteViews f(k kVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.f12807a != eVar) {
                this.f12807a = eVar;
                if (eVar != null) {
                    eVar.P(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static boolean b(Notification notification) {
        return (notification.flags & 512) != 0;
    }

    public static Bitmap c(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(A.b.f8b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(A.b.f7a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    public static class e {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        boolean f12747A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        boolean f12748B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        boolean f12749C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        String f12750D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        Bundle f12751E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        int f12752F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        int f12753G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        Notification f12754H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        RemoteViews f12755I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        RemoteViews f12756J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        RemoteViews f12757K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        String f12758L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        int f12759M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        String f12760N;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        long f12761O;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        int f12762P;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        int f12763Q;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        boolean f12764R;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        Notification f12765S;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        boolean f12766T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        Object f12767U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public ArrayList f12768V;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f12769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f12770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f12771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList f12772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f12773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f12774f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f12775g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f12776h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        RemoteViews f12777i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        IconCompat f12778j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f12779k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f12780l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f12781m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f12782n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f12783o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f12784p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        i f12785q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f12786r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence f12787s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        CharSequence[] f12788t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12789u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f12790v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f12791w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f12792x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f12793y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        String f12794z;

        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        public e(Context context, String str) {
            this.f12770b = new ArrayList();
            this.f12771c = new ArrayList();
            this.f12772d = new ArrayList();
            this.f12782n = true;
            this.f12747A = false;
            this.f12752F = 0;
            this.f12753G = 0;
            this.f12759M = 0;
            this.f12762P = 0;
            this.f12763Q = 0;
            Notification notification = new Notification();
            this.f12765S = notification;
            this.f12769a = context;
            this.f12758L = str;
            notification.when = System.currentTimeMillis();
            this.f12765S.audioStreamType = -1;
            this.f12781m = 0;
            this.f12768V = new ArrayList();
            this.f12764R = true;
        }

        protected static CharSequence g(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        private void v(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.f12765S;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.f12765S;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        public e A(Bitmap bitmap) {
            this.f12778j = bitmap == null ? null : IconCompat.c(l.c(this.f12769a, bitmap));
            return this;
        }

        public e B(int i10, int i11, int i12) {
            Notification notification = this.f12765S;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e C(boolean z10) {
            this.f12747A = z10;
            return this;
        }

        public e D(int i10) {
            this.f12780l = i10;
            return this;
        }

        public e E(boolean z10) {
            v(2, z10);
            return this;
        }

        public e F(boolean z10) {
            v(8, z10);
            return this;
        }

        public e G(int i10) {
            this.f12781m = i10;
            return this;
        }

        public e H(int i10, int i11, boolean z10) {
            this.f12789u = i10;
            this.f12790v = i11;
            this.f12791w = z10;
            return this;
        }

        public e I(CharSequence[] charSequenceArr) {
            this.f12788t = charSequenceArr;
            return this;
        }

        public e J(String str) {
            this.f12760N = str;
            return this;
        }

        public e K(boolean z10) {
            this.f12782n = z10;
            return this;
        }

        public e L(int i10) {
            this.f12765S.icon = i10;
            return this;
        }

        public e M(int i10, int i11) {
            Notification notification = this.f12765S;
            notification.icon = i10;
            notification.iconLevel = i11;
            return this;
        }

        public e N(String str) {
            this.f12794z = str;
            return this;
        }

        public e O(Uri uri) {
            Notification notification = this.f12765S;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderD = a.d(a.c(a.b(), 4), 5);
            this.f12765S.audioAttributes = a.a(builderD);
            return this;
        }

        public e P(i iVar) {
            if (this.f12785q != iVar) {
                this.f12785q = iVar;
                if (iVar != null) {
                    iVar.g(this);
                }
            }
            return this;
        }

        public e Q(CharSequence charSequence) {
            this.f12786r = g(charSequence);
            return this;
        }

        public e R(CharSequence charSequence) {
            this.f12765S.tickerText = g(charSequence);
            return this;
        }

        public e S(long j10) {
            this.f12761O = j10;
            return this;
        }

        public e T(boolean z10) {
            this.f12783o = z10;
            return this;
        }

        public e U(long[] jArr) {
            this.f12765S.vibrate = jArr;
            return this;
        }

        public e V(int i10) {
            this.f12753G = i10;
            return this;
        }

        public e W(long j10) {
            this.f12765S.when = j10;
            return this;
        }

        public e a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f12770b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f12770b.add(aVar);
            }
            return this;
        }

        public e c(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.f12751E;
                if (bundle2 == null) {
                    this.f12751E = new Bundle(bundle);
                    return this;
                }
                bundle2.putAll(bundle);
            }
            return this;
        }

        public Notification d() {
            return new m(this).c();
        }

        public e e(f fVar) {
            fVar.a(this);
            return this;
        }

        public Bundle f() {
            if (this.f12751E == null) {
                this.f12751E = new Bundle();
            }
            return this.f12751E;
        }

        public e h(boolean z10) {
            v(16, z10);
            return this;
        }

        public e i(int i10) {
            this.f12759M = i10;
            return this;
        }

        public e j(String str) {
            this.f12750D = str;
            return this;
        }

        public e k(String str) {
            this.f12758L = str;
            return this;
        }

        public e l(boolean z10) {
            this.f12784p = z10;
            f().putBoolean("android.chronometerCountDown", z10);
            return this;
        }

        public e m(int i10) {
            this.f12752F = i10;
            return this;
        }

        public e n(boolean z10) {
            this.f12748B = z10;
            this.f12749C = true;
            return this;
        }

        public e o(RemoteViews remoteViews) {
            this.f12765S.contentView = remoteViews;
            return this;
        }

        public e p(PendingIntent pendingIntent) {
            this.f12775g = pendingIntent;
            return this;
        }

        public e q(CharSequence charSequence) {
            this.f12774f = g(charSequence);
            return this;
        }

        public e r(CharSequence charSequence) {
            this.f12773e = g(charSequence);
            return this;
        }

        public e s(int i10) {
            Notification notification = this.f12765S;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e t(PendingIntent pendingIntent) {
            this.f12765S.deleteIntent = pendingIntent;
            return this;
        }

        public e u(Bundle bundle) {
            this.f12751E = bundle;
            return this;
        }

        public e w(PendingIntent pendingIntent, boolean z10) {
            this.f12776h = pendingIntent;
            v(CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, z10);
            return this;
        }

        public e x(String str) {
            this.f12792x = str;
            return this;
        }

        public e y(int i10) {
            this.f12762P = i10;
            return this;
        }

        public e z(boolean z10) {
            this.f12793y = z10;
            return this;
        }

        public e(Context context) {
            this(context, null);
        }
    }
}
