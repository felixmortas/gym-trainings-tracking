package com.onesignal.location.internal.permissions;

import android.app.Activity;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.permissions.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f.a, com.onesignal.core.internal.startup.b, com.onesignal.common.events.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f24998f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f24999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L7.f f25000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.common.threading.e f25001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.common.events.b f25002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25003e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.location.internal.permissions.b$b, reason: collision with other inner class name */
    static final class C0445b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0445b f25004a = new C0445b();

        C0445b() {
            super(1);
        }

        public final void a(com.onesignal.location.internal.permissions.a it) {
            q.g(it, "it");
            it.b(true);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.location.internal.permissions.a) obj);
            return H.f36859a;
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f25005a = new c();

        c() {
            super(1);
        }

        public final void a(com.onesignal.location.internal.permissions.a it) {
            q.g(it, "it");
            it.b(false);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.location.internal.permissions.a) obj);
            return H.f36859a;
        }
    }

    public static final class d implements L7.d {
        d() {
        }

        @Override // L7.d
        public void a(Activity activity) {
            q.g(activity, "activity");
            if (activity instanceof PermissionsActivity) {
                return;
            }
            b.this.f25000b.i(this);
            b.Q(b.this, activity);
        }

        @Override // L7.d
        public void onActivityStopped(Activity activity) {
            q.g(activity, "activity");
        }
    }

    public static final class e implements com.onesignal.core.internal.permissions.e.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f25008b;

        public static final class a extends L7.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f25009a;

            /* JADX INFO: renamed from: com.onesignal.location.internal.permissions.b$e$a$a, reason: collision with other inner class name */
            static final class C0446a extends r implements Function1 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ boolean f25010a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0446a(boolean z10) {
                    super(1);
                    this.f25010a = z10;
                }

                public final void a(com.onesignal.location.internal.permissions.a it) {
                    q.g(it, "it");
                    it.b(this.f25010a);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((com.onesignal.location.internal.permissions.a) obj);
                    return H.f36859a;
                }
            }

            a(b bVar) {
                this.f25009a = bVar;
            }

            @Override // L7.c, L7.e
            public void v(boolean z10) {
                if (z10) {
                    return;
                }
                super.v(false);
                this.f25009a.f25000b.e(this);
                boolean zO = AndroidUtils.f23642a.o(this.f25009a.f25003e, true, this.f25009a.f25000b);
                this.f25009a.f25001c.b(Boolean.valueOf(zO));
                this.f25009a.f25002d.d(new C0446a(zO));
            }
        }

        /* JADX INFO: renamed from: com.onesignal.location.internal.permissions.b$e$b, reason: collision with other inner class name */
        static final class C0447b extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0447b f25011a = new C0447b();

            C0447b() {
                super(1);
            }

            public final void a(com.onesignal.location.internal.permissions.a it) {
                q.g(it, "it");
                it.b(false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((com.onesignal.location.internal.permissions.a) obj);
                return H.f36859a;
            }
        }

        e(Activity activity) {
            this.f25008b = activity;
        }

        @Override // com.onesignal.core.internal.permissions.e.a
        public void a() {
            b.this.f25000b.j(new a(b.this));
            com.onesignal.location.internal.permissions.c.f25012a.a(this.f25008b);
        }

        @Override // com.onesignal.core.internal.permissions.e.a
        public void b() {
            b.this.f25001c.b(Boolean.FALSE);
            b.this.f25002d.d(C0447b.f25011a);
        }
    }

    public b(f _requestPermission, L7.f _applicationService) {
        q.g(_requestPermission, "_requestPermission");
        q.g(_applicationService, "_applicationService");
        this.f24999a = _requestPermission;
        this.f25000b = _applicationService;
        this.f25001c = new com.onesignal.common.threading.e();
        this.f25002d = new com.onesignal.common.events.b();
        this.f25003e = "";
    }

    private final boolean P() {
        Activity activityB = this.f25000b.b();
        if (activityB == null || (activityB instanceof PermissionsActivity)) {
            this.f25000b.k(new d());
            return true;
        }
        Q(this, activityB);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(b bVar, Activity activity) {
        com.onesignal.core.internal.permissions.e eVar = com.onesignal.core.internal.permissions.e.f24091a;
        String string = activity.getString(com.onesignal.location.b.f24894a);
        q.f(string, "getString(...)");
        String string2 = activity.getString(com.onesignal.location.b.f24895b);
        q.f(string2, "getString(...)");
        eVar.e(activity, string, string2, bVar.new e(activity));
    }

    public final Object O(boolean z10, String str, Ab.d dVar) {
        this.f25003e = str;
        this.f24999a.a(z10, "LOCATION", str, b.class);
        return this.f25001c.a(dVar);
    }

    public void R(com.onesignal.location.internal.permissions.a handler) {
        q.g(handler, "handler");
        this.f25002d.B(handler);
    }

    @Override // com.onesignal.core.internal.permissions.f.a
    public void a() {
        this.f25001c.b(Boolean.TRUE);
        this.f25002d.d(C0445b.f25004a);
    }

    @Override // com.onesignal.core.internal.permissions.f.a
    public void d(boolean z10) {
        if (z10 ? P() : false) {
            return;
        }
        this.f25001c.b(Boolean.FALSE);
        this.f25002d.d(c.f25005a);
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f24999a.b("LOCATION", this);
    }
}
