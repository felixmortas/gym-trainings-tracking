package com.onesignal.user.internal.subscriptions.impl;

import L7.f;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.modeling.h;
import com.onesignal.user.internal.i;
import com.onesignal.user.internal.j;
import com.onesignal.user.internal.subscriptions.g;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.o;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.onesignal.user.internal.subscriptions.b, com.onesignal.common.modeling.c, com.onesignal.session.internal.session.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f26170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.session.internal.session.b f26171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.e f26172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.common.events.b f26173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.onesignal.user.internal.subscriptions.c f26174e;

    /* JADX INFO: renamed from: com.onesignal.user.internal.subscriptions.impl.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0480a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26175a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g.PUSH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26175a = iArr;
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p080f9.e f26176a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(p080f9.e eVar) {
            super(1);
            this.f26176a = eVar;
        }

        public final void a(com.onesignal.user.internal.subscriptions.a it) {
            q.g(it, "it");
            it.u(this.f26176a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.user.internal.subscriptions.a) obj);
            return H.f36859a;
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p080f9.e f26177a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p080f9.e eVar) {
            super(1);
            this.f26177a = eVar;
        }

        public final void a(p080f9.c it) {
            q.g(it, "it");
            it.onPushSubscriptionChange(new p080f9.f(((com.onesignal.user.internal.g) this.f26177a).j(), ((com.onesignal.user.internal.g) this.f26177a).k()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p080f9.c) obj);
            return H.f36859a;
        }
    }

    static final class d extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p080f9.e f26178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f26179b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(p080f9.e eVar, h hVar) {
            super(1);
            this.f26178a = eVar;
            this.f26179b = hVar;
        }

        public final void a(com.onesignal.user.internal.subscriptions.a it) {
            q.g(it, "it");
            it.E(this.f26178a, this.f26179b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.user.internal.subscriptions.a) obj);
            return H.f36859a;
        }
    }

    static final class e extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p080f9.e f26180a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(p080f9.e eVar) {
            super(1);
            this.f26180a = eVar;
        }

        public final void a(com.onesignal.user.internal.subscriptions.a it) {
            q.g(it, "it");
            it.D(this.f26180a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.user.internal.subscriptions.a) obj);
            return H.f36859a;
        }
    }

    public a(f _applicationService, com.onesignal.session.internal.session.b _sessionService, com.onesignal.user.internal.subscriptions.e _subscriptionModelStore) {
        q.g(_applicationService, "_applicationService");
        q.g(_sessionService, "_sessionService");
        q.g(_subscriptionModelStore, "_subscriptionModelStore");
        this.f26170a = _applicationService;
        this.f26171b = _sessionService;
        this.f26172c = _subscriptionModelStore;
        this.f26173d = new com.onesignal.common.events.b();
        this.f26174e = new com.onesignal.user.internal.subscriptions.c(AbstractC2399p.k(), new j());
        Iterator it = _subscriptionModelStore.j().iterator();
        while (it.hasNext()) {
            F((com.onesignal.user.internal.subscriptions.d) it.next());
        }
        this.f26172c.B(this);
        this.f26171b.B(this);
    }

    private final void F(com.onesignal.user.internal.subscriptions.d dVar) {
        p080f9.e eVarN = N(dVar);
        List listH0 = AbstractC2399p.H0(J().a());
        if (dVar.getType() == g.PUSH) {
            p080f9.b bVarC = J().c();
            q.e(bVarC, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
            com.onesignal.user.internal.g gVar = (com.onesignal.user.internal.g) bVarC;
            q.e(eVarN, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
            ((com.onesignal.user.internal.g) eVarN).i().j(gVar.i());
            listH0.remove(gVar);
        }
        listH0.add(eVarN);
        T(new com.onesignal.user.internal.subscriptions.c(listH0, new j()));
        this.f26173d.d(new b(eVarN));
    }

    private final p080f9.e N(com.onesignal.user.internal.subscriptions.d dVar) {
        int i10 = C0480a.f26175a[dVar.getType().ordinal()];
        if (i10 == 1) {
            return new com.onesignal.user.internal.h(dVar);
        }
        if (i10 == 2) {
            return new com.onesignal.user.internal.c(dVar);
        }
        if (i10 == 3) {
            return new com.onesignal.user.internal.g(dVar);
        }
        throw new o();
    }

    private final void Q() {
        p080f9.e eVarC = J().c();
        if (eVarC instanceof j) {
            return;
        }
        q.e(eVarC, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        com.onesignal.user.internal.subscriptions.d dVarG = ((i) eVarC).g();
        dVarG.d1(com.onesignal.common.g.f23679a.b());
        String RELEASE = Build.VERSION.RELEASE;
        q.f(RELEASE, "RELEASE");
        dVarG.a1(RELEASE);
        String strA = com.onesignal.common.b.f23646a.a(this.f26170a.g());
        if (strA != null) {
            dVarG.Z0(strA);
        }
        String strD = AndroidUtils.f23642a.d(this.f26170a.g());
        if (strD != null) {
            dVarG.Y0(strD);
        }
    }

    private final void R(p080f9.e eVar) {
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "SubscriptionManager.removeSubscription(subscription: " + eVar + ')');
        com.onesignal.common.modeling.b.a.e(this.f26172c, eVar.getId(), null, 2, null);
    }

    private final void S(p080f9.e eVar) {
        List listH0 = AbstractC2399p.H0(J().a());
        listH0.remove(eVar);
        T(new com.onesignal.user.internal.subscriptions.c(listH0, new j()));
        this.f26173d.d(new e(eVar));
    }

    private final void a(g gVar, String str, com.onesignal.user.internal.subscriptions.f fVar) {
        String strA = gVar != g.PUSH ? com.onesignal.common.i.f23685a.a(str) : str;
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "SubscriptionManager.addSubscription(type: " + gVar + ", address: " + strA + ')');
        com.onesignal.user.internal.subscriptions.d dVar = new com.onesignal.user.internal.subscriptions.d();
        dVar.v0(com.onesignal.common.c.f23648a.a());
        dVar.c1(true);
        dVar.f1(gVar);
        dVar.X0(str);
        if (fVar == null) {
            fVar = com.onesignal.user.internal.subscriptions.f.SUBSCRIBED;
        }
        dVar.e1(fVar);
        com.onesignal.common.modeling.b.a.b(this.f26172c, dVar, null, 2, null);
    }

    static /* synthetic */ void s(a aVar, g gVar, String str, com.onesignal.user.internal.subscriptions.f fVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            fVar = null;
        }
        aVar.a(gVar, str, fVar);
    }

    @Override // com.onesignal.user.internal.subscriptions.b
    public com.onesignal.user.internal.subscriptions.d A() {
        p080f9.b bVarC = J().c();
        q.e(bVarC, "null cannot be cast to non-null type com.onesignal.user.internal.PushSubscription");
        return ((com.onesignal.user.internal.g) bVarC).g();
    }

    @Override // com.onesignal.user.internal.subscriptions.b
    public void D(String email) {
        q.g(email, "email");
        s(this, g.EMAIL, email, null, 4, null);
    }

    @Override // com.onesignal.user.internal.subscriptions.b
    public void I(String sms) {
        q.g(sms, "sms");
        s(this, g.SMS, sms, null, 4, null);
    }

    @Override // com.onesignal.user.internal.subscriptions.b
    public com.onesignal.user.internal.subscriptions.c J() {
        return this.f26174e;
    }

    @Override // com.onesignal.common.modeling.c
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void v(com.onesignal.user.internal.subscriptions.d model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        F(model);
    }

    @Override // com.onesignal.common.modeling.c
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void j(com.onesignal.user.internal.subscriptions.d model, String tag) {
        Object next;
        q.g(model, "model");
        q.g(tag, "tag");
        if (model.getType() == g.PUSH) {
            return;
        }
        Iterator it = J().a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!q.b(((p080f9.e) next).getId(), model.getId()));
        p080f9.e eVar = (p080f9.e) next;
        if (eVar != null) {
            S(eVar);
        }
    }

    public void T(com.onesignal.user.internal.subscriptions.c cVar) {
        q.g(cVar, "<set-?>");
        this.f26174e = cVar;
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void B(com.onesignal.user.internal.subscriptions.a handler) {
        q.g(handler, "handler");
        this.f26173d.B(handler);
    }

    @Override // com.onesignal.common.modeling.c
    public void d(h args, String tag) {
        Object next;
        p080f9.e eVar;
        com.onesignal.common.modeling.g gVarA;
        q.g(args, "args");
        q.g(tag, "tag");
        Iterator it = J().a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            eVar = (p080f9.e) next;
            gVarA = args.a();
            q.e(eVar, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        } while (!q.b(gVarA, ((i) eVar).g()));
        p080f9.e eVar2 = (p080f9.e) next;
        if (eVar2 == null) {
            com.onesignal.common.modeling.g gVarA2 = args.a();
            q.e(gVarA2, "null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionModel");
            F((com.onesignal.user.internal.subscriptions.d) gVarA2);
        } else {
            if (eVar2 instanceof com.onesignal.user.internal.g) {
                ((com.onesignal.user.internal.g) eVar2).i().h(new c(eVar2));
            }
            this.f26173d.d(new d(eVar2, args));
        }
    }

    @Override // com.onesignal.user.internal.subscriptions.b
    public void e(String str, com.onesignal.user.internal.subscriptions.f pushTokenStatus) {
        q.g(pushTokenStatus, "pushTokenStatus");
        p080f9.e eVarC = J().c();
        if (eVarC instanceof j) {
            g gVar = g.PUSH;
            if (str == null) {
                str = "";
            }
            a(gVar, str, pushTokenStatus);
            return;
        }
        q.e(eVarC, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription");
        com.onesignal.user.internal.subscriptions.d dVarG = ((i) eVarC).g();
        if (str != null) {
            dVarG.X0(str);
        }
        boolean z10 = false;
        boolean z11 = str == null && pushTokenStatus.c();
        if (dVarG.getStatus() == com.onesignal.user.internal.subscriptions.f.SUBSCRIBED && dVarG.getAddress().length() > 0) {
            z10 = true;
        }
        if (!z11 || !z10) {
            dVarG.e1(pushTokenStatus);
            return;
        }
        com.onesignal.debug.internal.logging.a.x("SubscriptionManager: ignoring transient push token status " + pushTokenStatus + " (" + pushTokenStatus.b() + ").", null, 2, null);
    }

    @Override // com.onesignal.user.internal.subscriptions.b
    public void f(String sms) throws NoSuchAlgorithmException {
        Object next;
        q.g(sms, "sms");
        String strA = com.onesignal.common.i.f23685a.a(sms);
        Iterator it = J().d().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            p080f9.d dVar = (p080f9.d) next;
            if (dVar instanceof com.onesignal.user.internal.h) {
                com.onesignal.user.internal.h hVar = (com.onesignal.user.internal.h) dVar;
                if (q.b(hVar.g().getAddress(), sms) || q.b(hVar.g().getAddress(), strA)) {
                    break;
                }
            }
        }
        p080f9.d dVar2 = (p080f9.d) next;
        if (dVar2 != null) {
            R(dVar2);
        }
    }

    @Override // com.onesignal.session.internal.session.a
    public void h(long j10) {
    }

    @Override // com.onesignal.session.internal.session.a
    public void i() {
    }

    @Override // com.onesignal.session.internal.session.a
    public void y() {
        Q();
    }

    @Override // com.onesignal.user.internal.subscriptions.b
    public void z(String email) throws NoSuchAlgorithmException {
        Object next;
        q.g(email, "email");
        String strA = com.onesignal.common.i.f23685a.a(email);
        Iterator it = J().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            p080f9.a aVar = (p080f9.a) next;
            if (aVar instanceof com.onesignal.user.internal.c) {
                com.onesignal.user.internal.c cVar = (com.onesignal.user.internal.c) aVar;
                if (q.b(cVar.g().getAddress(), email) || q.b(cVar.g().getAddress(), strA)) {
                    break;
                }
            }
        }
        p080f9.a aVar2 = (p080f9.a) next;
        if (aVar2 != null) {
            R(aVar2);
        }
    }
}
