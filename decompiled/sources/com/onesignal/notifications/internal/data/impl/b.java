package com.onesignal.notifications.internal.data.impl;

import Tb.AbstractC0928g;
import Tb.J;
import Tb.Y;
import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.facebook.react.uimanager.UIManagerModuleConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.G;
import org.json.JSONException;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements E8.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f25078f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String[] f25079g = {"title", "message", "notification_id", "android_notification_id", "full_data", "created_time"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f25080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E8.a f25081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O7.c f25082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final X7.a f25083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p303w8.a f25084e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String[] a() {
            return b.f25079g;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.data.impl.b$b, reason: collision with other inner class name */
    static final class C0450b extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f25086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f25087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f25088d;

        /* JADX INFO: renamed from: com.onesignal.notifications.internal.data.impl.b$b$a */
        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f25089a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f25090b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f25091c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i10, int i11, b bVar) {
                super(1);
                this.f25089a = i10;
                this.f25090b = i11;
                this.f25091c = bVar;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                int count = (it.getCount() - this.f25089a) + this.f25090b;
                if (count < 1) {
                    return;
                }
                while (it.moveToNext()) {
                    this.f25091c.v(it.getInt("android_notification_id"));
                    count--;
                    if (count <= 0) {
                        return;
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0450b(int i10, b bVar, int i11, Ab.d dVar) {
            super(2, dVar);
            this.f25086b = i10;
            this.f25087c = bVar;
            this.f25088d = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new C0450b(this.f25086b, this.f25087c, this.f25088d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((C0450b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25085a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            String strValueOf = String.valueOf(this.f25086b);
            try {
                O7.b.a.a(this.f25087c.f25082c.a(), "notification", new String[]{"android_notification_id"}, this.f25087c.f25081b.a().toString(), null, null, null, "_id", strValueOf + this.f25088d, new a(this.f25086b, this.f25088d, this.f25087c), 56, null);
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.a.w("Error clearing oldest notifications over limit! ", th);
            }
            return H.f36859a;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f25094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f25095d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f25096e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f25097f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f25098g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f25099h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f25100i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f25101j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ long f25102k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f25103l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, boolean z10, int i10, b bVar, String str2, String str3, boolean z11, String str4, String str5, long j10, String str6, Ab.d dVar) {
            super(2, dVar);
            this.f25093b = str;
            this.f25094c = z10;
            this.f25095d = i10;
            this.f25096e = bVar;
            this.f25097f = str2;
            this.f25098g = str3;
            this.f25099h = z11;
            this.f25100i = str4;
            this.f25101j = str5;
            this.f25102k = j10;
            this.f25103l = str6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new c(this.f25093b, this.f25094c, this.f25095d, this.f25096e, this.f25097f, this.f25098g, this.f25099h, this.f25100i, this.f25101j, this.f25102k, this.f25103l, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((c) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25092a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            com.onesignal.debug.internal.logging.a.d("Saving Notification id=" + this.f25093b, null, 2, null);
            try {
                if (this.f25094c) {
                    String str = "android_notification_id = " + this.f25095d;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(UIManagerModuleConstants.ACTION_DISMISSED, kotlin.coroutines.jvm.internal.b.c(1));
                    this.f25096e.f25082c.a().b("notification", contentValues, str, null);
                    this.f25096e.f25084e.update();
                }
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("notification_id", this.f25093b);
                String str2 = this.f25097f;
                if (str2 != null) {
                    contentValues2.put("group_id", str2);
                }
                String str3 = this.f25098g;
                if (str3 != null) {
                    contentValues2.put("collapse_id", str3);
                }
                contentValues2.put("opened", kotlin.coroutines.jvm.internal.b.c(this.f25099h ? 1 : 0));
                if (!this.f25099h) {
                    contentValues2.put("android_notification_id", kotlin.coroutines.jvm.internal.b.c(this.f25095d));
                }
                String str4 = this.f25100i;
                if (str4 != null) {
                    contentValues2.put("title", str4);
                }
                String str5 = this.f25101j;
                if (str5 != null) {
                    contentValues2.put("message", str5);
                }
                contentValues2.put("expire_time", kotlin.coroutines.jvm.internal.b.d(this.f25102k));
                contentValues2.put("full_data", this.f25103l);
                this.f25096e.f25082c.a().d("notification", null, contentValues2);
                com.onesignal.debug.internal.logging.a.d("Notification saved values: " + contentValues2, null, 2, null);
                if (!this.f25099h) {
                    this.f25096e.f25084e.update();
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            return H.f36859a;
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f25105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25106c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f25107d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i10, String str, b bVar, Ab.d dVar) {
            super(2, dVar);
            this.f25105b = i10;
            this.f25106c = str;
            this.f25107d = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new d(this.f25105b, this.f25106c, this.f25107d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((d) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25104a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            ContentValues contentValues = new ContentValues();
            contentValues.put("android_notification_id", kotlin.coroutines.jvm.internal.b.c(this.f25105b));
            contentValues.put("group_id", this.f25106c);
            contentValues.put("is_summary", kotlin.coroutines.jvm.internal.b.c(1));
            this.f25107d.f25082c.a().d("notification", null, contentValues);
            return H.f36859a;
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25108a;

        e(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new e(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((e) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25108a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            String strValueOf = String.valueOf((b.this.f25083d.getCurrentTimeMillis() / 1000) - 604800);
            kotlin.jvm.internal.q.f(strValueOf, "valueOf(...)");
            b.this.f25082c.a().i("notification", "created_time < ?", new String[]{strValueOf});
            return H.f36859a;
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25111b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25113d;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25111b = obj;
            this.f25113d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.j(null, this);
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f25116c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ G f25117d;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f25118a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ G f25119b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, G g10) {
                super(1);
                this.f25118a = str;
                this.f25119b = g10;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                if (it.moveToFirst()) {
                    com.onesignal.debug.internal.logging.a.d("Notification notValidOrDuplicated with id duplicated, duplicate FCM message received, skip processing of " + this.f25118a, null, 2, null);
                    this.f25119b.f30991a = true;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, b bVar, G g10, Ab.d dVar) {
            super(2, dVar);
            this.f25115b = str;
            this.f25116c = bVar;
            this.f25117d = g10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new g(this.f25115b, this.f25116c, this.f25117d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((g) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25114a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            String str = this.f25115b;
            kotlin.jvm.internal.q.d(str);
            O7.b bVarA = this.f25116c.f25082c.a();
            O7.b.a.a(bVarA, "notification", new String[]{"notification_id"}, "notification_id = ?", new String[]{str}, null, null, null, null, new a(this.f25115b, this.f25117d), 240, null);
            return H.f36859a;
        }
    }

    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25121b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25123d;

        h(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25121b = obj;
            this.f25123d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.i(null, false, this);
        }
    }

    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25124a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f25126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String[] f25127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f25128e;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.J f25129a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(kotlin.jvm.internal.J j10) {
                super(1);
                this.f25129a = j10;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                boolean zMoveToFirst = it.moveToFirst();
                this.f25129a.f30994a = !zMoveToFirst ? null : Integer.valueOf(it.getInt("android_notification_id"));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(kotlin.jvm.internal.J j10, String[] strArr, kotlin.jvm.internal.J j11, Ab.d dVar) {
            super(2, dVar);
            this.f25126c = j10;
            this.f25127d = strArr;
            this.f25128e = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new i(this.f25126c, this.f25127d, this.f25128e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((i) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25124a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            O7.b.a.a(b.this.f25082c.a(), "notification", new String[]{"android_notification_id"}, (String) this.f25126c.f30994a, this.f25127d, null, null, "created_time DESC", "1", new a(this.f25128e), 48, null);
            return H.f36859a;
        }
    }

    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25131b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25133d;

        j(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25131b = obj;
            this.f25133d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.c(null, this);
        }
    }

    static final class k extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25134a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25136c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f25137d;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.J f25138a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(kotlin.jvm.internal.J j10) {
                super(1);
                this.f25138a = j10;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                if (it.moveToFirst()) {
                    this.f25138a.f30994a = Integer.valueOf(it.getInt("android_notification_id"));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, kotlin.jvm.internal.J j10, Ab.d dVar) {
            super(2, dVar);
            this.f25136c = str;
            this.f25137d = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new k(this.f25136c, this.f25137d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((k) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25134a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            O7.b.a.a(b.this.f25082c.a(), "notification", new String[]{"android_notification_id"}, "collapse_id = ? AND dismissed = 0 AND opened = 0 ", new String[]{this.f25136c}, null, null, null, null, new a(this.f25137d), 240, null);
            return H.f36859a;
        }
    }

    static final class l extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25140b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25142d;

        l(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25140b = obj;
            this.f25142d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.f(0, this);
        }
    }

    static final class m extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25143a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f25145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f25146d;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.J f25147a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(kotlin.jvm.internal.J j10) {
                super(1);
                this.f25147a = j10;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                if (it.moveToFirst()) {
                    this.f25147a.f30994a = it.a("group_id");
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(int i10, kotlin.jvm.internal.J j10, Ab.d dVar) {
            super(2, dVar);
            this.f25145c = i10;
            this.f25146d = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new m(this.f25145c, this.f25146d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((m) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25143a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            O7.b.a.a(b.this.f25082c.a(), "notification", new String[]{"group_id"}, "android_notification_id = " + this.f25145c, null, null, null, null, null, new a(this.f25146d), 248, null);
            return H.f36859a;
        }
    }

    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25149b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25151d;

        n(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25149b = obj;
            this.f25151d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.g(null, this);
        }
    }

    static final class o extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f25154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f25155d;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f25156a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f25157b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(List<E8.b.C0043b> list, String str) {
                super(1);
                this.f25156a = list;
                this.f25157b = str;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                if (it.moveToFirst()) {
                    do {
                        try {
                            String strA = it.a("title");
                            String strA2 = it.a("message");
                            this.f25156a.add(new E8.b.C0043b(it.getInt("android_notification_id"), it.getString("notification_id"), it.getString("full_data"), it.getLong("created_time"), strA, strA2));
                        } catch (JSONException unused) {
                            com.onesignal.debug.internal.logging.a.f("Could not parse JSON of sub notification in group: " + this.f25157b, null, 2, null);
                        }
                    } while (it.moveToNext());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(String str, b bVar, List<E8.b.C0043b> list, Ab.d dVar) {
            super(2, dVar);
            this.f25153b = str;
            this.f25154c = bVar;
            this.f25155d = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new o(this.f25153b, this.f25154c, this.f25155d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((o) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25152a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            O7.b.a.a(this.f25154c.f25082c.a(), "notification", b.f25078f.a(), "group_id = ? AND dismissed = 0 AND opened = 0 AND is_summary = 0", new String[]{this.f25153b}, null, null, "_id DESC", null, new a(this.f25155d, this.f25153b), 176, null);
            return H.f36859a;
        }
    }

    static final class p extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25159b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25161d;

        p(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25159b = obj;
            this.f25161d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.d(null, this);
        }
    }

    static final class q extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25162a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f25164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f25165d;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List f25166a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(List<E8.b.C0043b> list) {
                super(1);
                this.f25166a = list;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                while (it.moveToNext()) {
                    String strA = it.a("title");
                    String strA2 = it.a("message");
                    String string = it.getString("notification_id");
                    this.f25166a.add(new E8.b.C0043b(it.getInt("android_notification_id"), string, it.getString("full_data"), it.getLong("created_time"), strA, strA2));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(List<Integer> list, List<E8.b.C0043b> list2, Ab.d dVar) {
            super(2, dVar);
            this.f25164c = list;
            this.f25165d = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new q(this.f25164c, this.f25165d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((q) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25162a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            StringBuilder sbA = b.this.f25081b.a();
            if (this.f25164c != null) {
                sbA.append(" AND android_notification_id NOT IN (");
                sbA.append(TextUtils.join(com.amazon.a.a.o.b.f.f17904a, this.f25164c));
                sbA.append(")");
            }
            O7.b.a.a(b.this.f25082c.a(), "notification", b.f25078f.a(), sbA.toString(), null, null, null, "_id DESC", String.valueOf(I8.a.C0079a.f3603a.a()), new a(this.f25165d), 56, null);
            return H.f36859a;
        }
    }

    static final class r extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f25168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f25170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f25171e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f25172f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b f25173g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f25174h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, boolean z10, boolean z11, b bVar, int i10, Ab.d dVar) {
            super(2, dVar);
            this.f25170d = str;
            this.f25171e = z10;
            this.f25172f = z11;
            this.f25173g = bVar;
            this.f25174h = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new r(this.f25170d, this.f25171e, this.f25172f, this.f25173g, this.f25174h, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((r) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x009e  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            String[] strArr;
            String str;
            String str2;
            boolean z10;
            ContentValues contentValues;
            Object objE = Bb.b.e();
            int i10 = this.f25169c;
            if (i10 == 0) {
                p293vb.s.b(obj);
                String str3 = this.f25170d;
                String[] strArr2 = null;
                if (str3 != null) {
                    boolean zB = kotlin.jvm.internal.q.b(str3, "os_group_undefined");
                    if (zB) {
                        str2 = "group_id IS NULL";
                    } else {
                        strArr2 = new String[]{this.f25170d};
                        str2 = "group_id = ?";
                    }
                    String str4 = str2;
                    String[] strArr3 = strArr2;
                    str = str4;
                    if (this.f25171e || this.f25172f) {
                        strArr = strArr3;
                    } else {
                        b bVar = this.f25173g;
                        String str5 = this.f25170d;
                        this.f25167a = str;
                        this.f25168b = zB;
                        this.f25169c = 1;
                        Object objI = bVar.i(str5, false, this);
                        if (objI == objE) {
                            return objE;
                        }
                        z10 = zB;
                        obj = objI;
                    }
                } else {
                    strArr = null;
                    str = "android_notification_id = " + this.f25174h;
                }
                contentValues = new ContentValues();
                if (this.f25171e) {
                    contentValues.put(UIManagerModuleConstants.ACTION_DISMISSED, kotlin.coroutines.jvm.internal.b.c(1));
                } else {
                    contentValues.put("opened", kotlin.coroutines.jvm.internal.b.c(1));
                }
                this.f25173g.f25082c.a().b("notification", contentValues, str, strArr);
                this.f25173g.f25084e.update();
                return H.f36859a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = this.f25168b;
            str = (String) this.f25167a;
            p293vb.s.b(obj);
            String strValueOf = String.valueOf(obj);
            str = str + " AND android_notification_id = ?";
            strArr = z10 ? new String[]{strValueOf} : new String[]{this.f25170d, strValueOf};
            contentValues = new ContentValues();
            if (this.f25171e) {
                contentValues.put(UIManagerModuleConstants.ACTION_DISMISSED, kotlin.coroutines.jvm.internal.b.c(1));
            } else {
                contentValues.put("opened", kotlin.coroutines.jvm.internal.b.c(1));
            }
            this.f25173g.f25082c.a().b("notification", contentValues, str, strArr);
            this.f25173g.f25084e.update();
            return H.f36859a;
        }
    }

    static final class s extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25176b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25178d;

        s(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25176b = obj;
            this.f25178d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.k(0, this);
        }
    }

    static final class t extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ G f25180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f25181c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f25182d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(G g10, b bVar, int i10, Ab.d dVar) {
            super(2, dVar);
            this.f25180b = g10;
            this.f25181c = bVar;
            this.f25182d = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new t(this.f25180b, this.f25181c, this.f25182d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((t) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25179a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            this.f25180b.f30991a = this.f25181c.v(this.f25182d);
            return H.f36859a;
        }
    }

    static final class u extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25183a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25185c;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ NotificationManager f25186a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(NotificationManager notificationManager) {
                super(1);
                this.f25186a = notificationManager;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                while (it.moveToNext()) {
                    int i10 = it.getInt("android_notification_id");
                    if (i10 != -1) {
                        this.f25186a.cancel(i10);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(String str, Ab.d dVar) {
            super(2, dVar);
            this.f25185c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new u(this.f25185c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((u) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25183a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            NotificationManager notificationManagerK = D8.e.f1614a.k(b.this.f25080a.g());
            String[] strArr = {this.f25185c};
            O7.b.a.a(b.this.f25082c.a(), "notification", new String[]{"android_notification_id"}, "group_id = ? AND dismissed = 0 AND opened = 0", strArr, null, null, null, null, new a(notificationManagerK), 240, null);
            ContentValues contentValues = new ContentValues();
            contentValues.put(UIManagerModuleConstants.ACTION_DISMISSED, kotlin.coroutines.jvm.internal.b.c(1));
            b.this.f25082c.a().b("notification", contentValues, "group_id = ? AND opened = 0 AND dismissed = 0", strArr);
            b.this.f25084e.update();
            return H.f36859a;
        }
    }

    static final class v extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25187a;

        static final class a extends kotlin.jvm.internal.r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ NotificationManager f25189a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(NotificationManager notificationManager) {
                super(1);
                this.f25189a = notificationManager;
            }

            public final void a(O7.a it) {
                kotlin.jvm.internal.q.g(it, "it");
                if (it.moveToFirst()) {
                    do {
                        this.f25189a.cancel(it.getInt("android_notification_id"));
                    } while (it.moveToNext());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        v(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new v(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((v) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25187a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            NotificationManager notificationManagerK = D8.e.f1614a.k(b.this.f25080a.g());
            O7.b.a.a(b.this.f25082c.a(), "notification", new String[]{"android_notification_id"}, "dismissed = 0 AND opened = 0", null, null, null, null, null, new a(notificationManagerK), 248, null);
            ContentValues contentValues = new ContentValues();
            contentValues.put(UIManagerModuleConstants.ACTION_DISMISSED, kotlin.coroutines.jvm.internal.b.c(1));
            b.this.f25082c.a().b("notification", contentValues, "opened = 0", null);
            b.this.f25084e.a(0);
            return H.f36859a;
        }
    }

    public b(L7.f _applicationService, E8.a _queryHelper, O7.c _databaseProvider, X7.a _time, p303w8.a _badgeCountUpdater) {
        kotlin.jvm.internal.q.g(_applicationService, "_applicationService");
        kotlin.jvm.internal.q.g(_queryHelper, "_queryHelper");
        kotlin.jvm.internal.q.g(_databaseProvider, "_databaseProvider");
        kotlin.jvm.internal.q.g(_time, "_time");
        kotlin.jvm.internal.q.g(_badgeCountUpdater, "_badgeCountUpdater");
        this.f25080a = _applicationService;
        this.f25081b = _queryHelper;
        this.f25082c = _databaseProvider;
        this.f25083d = _time;
        this.f25084e = _badgeCountUpdater;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean v(int i10) {
        Context contextG = this.f25080a.g();
        String str = "android_notification_id = " + i10 + " AND opened = 0 AND dismissed = 0";
        ContentValues contentValues = new ContentValues();
        contentValues.put(UIManagerModuleConstants.ACTION_DISMISSED, (Integer) 1);
        boolean z10 = this.f25082c.a().b("notification", contentValues, str, null) > 0;
        this.f25084e.update();
        D8.e.f1614a.k(contextG).cancel(i10);
        return z10;
    }

    @Override // E8.b
    public Object a(int i10, String str, Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new d(i10, str, this, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    @Override // E8.b
    public Object b(Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new v(null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E8.b
    public Object c(String str, Ab.d dVar) {
        j jVar;
        kotlin.jvm.internal.J j10;
        if (dVar instanceof j) {
            jVar = (j) dVar;
            int i10 = jVar.f25133d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                jVar.f25133d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                jVar = new j(dVar);
            }
        } else {
            jVar = new j(dVar);
        }
        Object obj = jVar.f25131b;
        Object objE = Bb.b.e();
        int i11 = jVar.f25133d;
        if (i11 == 0) {
            p293vb.s.b(obj);
            kotlin.jvm.internal.J j11 = new kotlin.jvm.internal.J();
            Tb.G gB = Y.b();
            k kVar = new k(str, j11, null);
            jVar.f25130a = j11;
            jVar.f25133d = 1;
            if (AbstractC0928g.g(gB, kVar, jVar) == objE) {
                return objE;
            }
            j10 = j11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = (kotlin.jvm.internal.J) jVar.f25130a;
            p293vb.s.b(obj);
        }
        return j10.f30994a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E8.b
    public Object d(List list, Ab.d dVar) {
        p pVar;
        if (dVar instanceof p) {
            pVar = (p) dVar;
            int i10 = pVar.f25161d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                pVar.f25161d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                pVar = new p(dVar);
            }
        } else {
            pVar = new p(dVar);
        }
        Object obj = pVar.f25159b;
        Object objE = Bb.b.e();
        int i11 = pVar.f25161d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) pVar.f25158a;
            p293vb.s.b(obj);
            return list2;
        }
        p293vb.s.b(obj);
        ArrayList arrayList = new ArrayList();
        Tb.G gB = Y.b();
        q qVar = new q(list, arrayList, null);
        pVar.f25158a = arrayList;
        pVar.f25161d = 1;
        return AbstractC0928g.g(gB, qVar, pVar) == objE ? objE : arrayList;
    }

    @Override // E8.b
    public Object e(int i10, int i11, Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new C0450b(i11, this, i10, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E8.b
    public Object f(int i10, Ab.d dVar) {
        l lVar;
        kotlin.jvm.internal.J j10;
        if (dVar instanceof l) {
            lVar = (l) dVar;
            int i11 = lVar.f25142d;
            if ((i11 & androidx.customview.widget.a.INVALID_ID) != 0) {
                lVar.f25142d = i11 - androidx.customview.widget.a.INVALID_ID;
            } else {
                lVar = new l(dVar);
            }
        } else {
            lVar = new l(dVar);
        }
        Object obj = lVar.f25140b;
        Object objE = Bb.b.e();
        int i12 = lVar.f25142d;
        if (i12 == 0) {
            p293vb.s.b(obj);
            kotlin.jvm.internal.J j11 = new kotlin.jvm.internal.J();
            Tb.G gB = Y.b();
            m mVar = new m(i10, j11, null);
            lVar.f25139a = j11;
            lVar.f25142d = 1;
            if (AbstractC0928g.g(gB, mVar, lVar) == objE) {
                return objE;
            }
            j10 = j11;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = (kotlin.jvm.internal.J) lVar.f25139a;
            p293vb.s.b(obj);
        }
        return j10.f30994a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E8.b
    public Object g(String str, Ab.d dVar) {
        n nVar;
        if (dVar instanceof n) {
            nVar = (n) dVar;
            int i10 = nVar.f25151d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                nVar.f25151d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                nVar = new n(dVar);
            }
        } else {
            nVar = new n(dVar);
        }
        Object obj = nVar.f25149b;
        Object objE = Bb.b.e();
        int i11 = nVar.f25151d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) nVar.f25148a;
            p293vb.s.b(obj);
            return list;
        }
        p293vb.s.b(obj);
        ArrayList arrayList = new ArrayList();
        Tb.G gB = Y.b();
        o oVar = new o(str, this, arrayList, null);
        nVar.f25148a = arrayList;
        nVar.f25151d = 1;
        return AbstractC0928g.g(gB, oVar, nVar) == objE ? objE : arrayList;
    }

    @Override // E8.b
    public Object h(int i10, boolean z10, String str, boolean z11, Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new r(str, z10, z11, this, i10, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E8.b
    public Object i(String str, boolean z10, Ab.d dVar) {
        h hVar;
        kotlin.jvm.internal.J j10;
        if (dVar instanceof h) {
            hVar = (h) dVar;
            int i10 = hVar.f25123d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f25123d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(dVar);
            }
        } else {
            hVar = new h(dVar);
        }
        Object obj = hVar.f25121b;
        Object objE = Bb.b.e();
        int i11 = hVar.f25123d;
        if (i11 == 0) {
            p293vb.s.b(obj);
            kotlin.jvm.internal.J j11 = new kotlin.jvm.internal.J();
            boolean zB = kotlin.jvm.internal.q.b(str, "os_group_undefined");
            kotlin.jvm.internal.J j12 = new kotlin.jvm.internal.J();
            j12.f30994a = zB ? "group_id IS NULL" : "group_id = ?";
            j12.f30994a = ((String) j12.f30994a) + " AND dismissed = 0 AND opened = 0 AND ";
            StringBuilder sb2 = new StringBuilder();
            sb2.append((String) j12.f30994a);
            sb2.append(z10 ? "is_summary = 1" : "is_summary = 0");
            j12.f30994a = sb2.toString();
            String[] strArr = zB ? null : new String[]{str};
            Tb.G gB = Y.b();
            i iVar = new i(j12, strArr, j11, null);
            hVar.f25120a = j11;
            hVar.f25123d = 1;
            if (AbstractC0928g.g(gB, iVar, hVar) == objE) {
                return objE;
            }
            j10 = j11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = (kotlin.jvm.internal.J) hVar.f25120a;
            p293vb.s.b(obj);
        }
        return j10.f30994a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E8.b
    public Object j(String str, Ab.d dVar) {
        f fVar;
        G g10;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i10 = fVar.f25113d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                fVar.f25113d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                fVar = new f(dVar);
            }
        } else {
            fVar = new f(dVar);
        }
        Object obj = fVar.f25111b;
        Object objE = Bb.b.e();
        int i11 = fVar.f25113d;
        if (i11 == 0) {
            p293vb.s.b(obj);
            if (str == null || kotlin.jvm.internal.q.b("", str)) {
                return kotlin.coroutines.jvm.internal.b.a(false);
            }
            G g11 = new G();
            Tb.G gB = Y.b();
            g gVar = new g(str, this, g11, null);
            fVar.f25110a = g11;
            fVar.f25113d = 1;
            if (AbstractC0928g.g(gB, gVar, fVar) == objE) {
                return objE;
            }
            g10 = g11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) fVar.f25110a;
            p293vb.s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.a(g10.f30991a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E8.b
    public Object k(int i10, Ab.d dVar) {
        s sVar;
        G g10;
        if (dVar instanceof s) {
            sVar = (s) dVar;
            int i11 = sVar.f25178d;
            if ((i11 & androidx.customview.widget.a.INVALID_ID) != 0) {
                sVar.f25178d = i11 - androidx.customview.widget.a.INVALID_ID;
            } else {
                sVar = new s(dVar);
            }
        } else {
            sVar = new s(dVar);
        }
        Object obj = sVar.f25176b;
        Object objE = Bb.b.e();
        int i12 = sVar.f25178d;
        if (i12 == 0) {
            p293vb.s.b(obj);
            G g11 = new G();
            Tb.G gB = Y.b();
            t tVar = new t(g11, this, i10, null);
            sVar.f25175a = g11;
            sVar.f25178d = 1;
            if (AbstractC0928g.g(gB, tVar, sVar) == objE) {
                return objE;
            }
            g10 = g11;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) sVar.f25175a;
            p293vb.s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.a(g10.f30991a);
    }

    @Override // E8.b
    public Object l(String str, String str2, String str3, boolean z10, boolean z11, int i10, String str4, String str5, long j10, String str6, Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new c(str, z10, i10, this, str2, str3, z11, str4, str5, j10, str6, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    @Override // E8.b
    public Object m(String str, Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new u(str, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    @Override // E8.b
    public Object n(Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new e(null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }
}
