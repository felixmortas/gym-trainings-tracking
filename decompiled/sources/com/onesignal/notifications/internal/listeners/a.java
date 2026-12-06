package com.onesignal.notifications.internal.listeners;

import Ab.d;
import com.onesignal.common.modeling.e;
import com.onesignal.common.modeling.h;
import com.onesignal.notifications.internal.pushtoken.c;
import com.onesignal.notifications.k;
import com.onesignal.notifications.l;
import com.onesignal.user.internal.subscriptions.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.onesignal.core.internal.startup.b, e, l, com.onesignal.user.internal.subscriptions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B8.a f25425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.notifications.internal.pushtoken.a f25426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k f25427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.b f25428e;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.listeners.a$a, reason: collision with other inner class name */
    static final class C0456a extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25429a;

        C0456a(d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return a.this.new C0456a(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((C0456a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25429a;
            if (i10 == 0) {
                s.b(obj);
                k kVar = a.this.f25427d;
                this.f25429a = 1;
                if (kVar.f(true, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25431a;

        b(d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(d dVar) {
            return a.this.new b(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25431a;
            if (i10 == 0) {
                s.b(obj);
                com.onesignal.notifications.internal.pushtoken.a aVar = a.this.f25426c;
                this.f25431a = 1;
                obj = aVar.a(this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            c cVar = (c) obj;
            a.this.f25428e.e(cVar.b(), a.this.f25427d.k() ? cVar.a() : f.NO_PERMISSION);
            return H.f36859a;
        }
    }

    public a(com.onesignal.core.internal.config.b _configModelStore, B8.a _channelManager, com.onesignal.notifications.internal.pushtoken.a _pushTokenManager, k _notificationsManager, com.onesignal.user.internal.subscriptions.b _subscriptionManager) {
        q.g(_configModelStore, "_configModelStore");
        q.g(_channelManager, "_channelManager");
        q.g(_pushTokenManager, "_pushTokenManager");
        q.g(_notificationsManager, "_notificationsManager");
        q.g(_subscriptionManager, "_subscriptionManager");
        this.f25424a = _configModelStore;
        this.f25425b = _channelManager;
        this.f25426c = _pushTokenManager;
        this.f25427d = _notificationsManager;
        this.f25428e = _subscriptionManager;
    }

    private final boolean e() {
        com.onesignal.user.internal.subscriptions.d dVarA = this.f25428e.A();
        return dVarA.getId().length() == 0 || dVarA.getStatus() != f.SUBSCRIBED;
    }

    private final void g() {
        this.f25428e.J().c();
        com.onesignal.common.threading.c.d(new b(null));
    }

    @Override // com.onesignal.user.internal.subscriptions.a
    public void D(p080f9.e subscription) {
        q.g(subscription, "subscription");
    }

    @Override // com.onesignal.user.internal.subscriptions.a
    public void E(p080f9.e subscription, h args) {
        q.g(subscription, "subscription");
        q.g(args, "args");
        if (q.b(args.d(), "optedIn") && q.b(args.b(), Boolean.TRUE) && !this.f25427d.k()) {
            com.onesignal.common.threading.c.d(new C0456a(null));
        }
    }

    @Override // com.onesignal.common.modeling.e
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
    }

    @Override // com.onesignal.common.modeling.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void M(com.onesignal.core.internal.config.a model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        if (q.b(tag, "HYDRATE")) {
            this.f25425b.b(model.getNotificationChannels());
            g();
        }
    }

    @Override // com.onesignal.notifications.l
    public void onNotificationPermissionChange(boolean z10) {
        g();
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f25424a.B(this);
        this.f25427d.a(this);
        this.f25428e.B(this);
        if (this.f25427d.k() && e()) {
            g();
        }
    }

    @Override // com.onesignal.user.internal.subscriptions.a
    public void u(p080f9.e subscription) {
        q.g(subscription, "subscription");
    }
}
