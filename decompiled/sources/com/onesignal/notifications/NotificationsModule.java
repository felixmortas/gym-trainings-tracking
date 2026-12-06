package com.onesignal.notifications;

import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsModule implements J7.a {

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25013a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p264t8.a invoke(K7.a it) {
            q.g(it, "it");
            return p277u8.a.f36220i.c() ? new p277u8.a((L7.f) it.l(L7.f.class), (com.onesignal.core.internal.config.b) it.l(com.onesignal.core.internal.config.b.class), (X7.a) it.l(X7.a.class)) : new p277u8.b();
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f25014a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(K7.a it) {
            q.g(it, "it");
            Q7.a aVar = (Q7.a) it.l(Q7.a.class);
            if (aVar.f()) {
                return new com.onesignal.notifications.internal.registration.impl.e((L7.f) it.l(L7.f.class));
            }
            if (aVar.g()) {
                return aVar.e() ? new com.onesignal.notifications.internal.registration.impl.g((com.onesignal.core.internal.config.b) it.l(com.onesignal.core.internal.config.b.class), (L7.f) it.l(L7.f.class), (com.onesignal.notifications.internal.registration.impl.a) it.l(com.onesignal.notifications.internal.registration.impl.a.class), aVar) : new com.onesignal.notifications.internal.registration.impl.i();
            }
            return new com.onesignal.notifications.internal.registration.impl.h(aVar, (L7.f) it.l(L7.f.class));
        }
    }

    @Override // J7.a
    public void a(K7.b builder) {
        q.g(builder, "builder");
        builder.b(com.onesignal.notifications.internal.backend.impl.a.class).b(p290v8.a.class);
        builder.b(NotificationRestoreWorkManager.class).b(N8.b.class);
        builder.b(com.onesignal.notifications.internal.data.impl.a.class).b(E8.a.class);
        builder.b(com.onesignal.notifications.internal.badges.impl.a.class).b(p303w8.a.class);
        builder.b(com.onesignal.notifications.internal.data.impl.b.class).b(E8.b.class);
        builder.b(NotificationGenerationWorkManager.class).b(G8.b.class);
        builder.b(A8.a.class).b(p342z8.a.class);
        builder.b(C8.d.class).b(B8.a.class);
        builder.b(com.onesignal.notifications.internal.limiting.impl.a.class).b(I8.a.class);
        builder.b(com.onesignal.notifications.internal.display.impl.c.class).b(F8.b.class);
        builder.b(com.onesignal.notifications.internal.display.impl.d.class).b(F8.c.class);
        builder.b(com.onesignal.notifications.internal.display.impl.b.class).b(F8.a.class);
        builder.b(com.onesignal.notifications.internal.generation.impl.a.class).b(G8.a.class);
        builder.b(com.onesignal.notifications.internal.restoration.impl.a.class).b(N8.a.class);
        builder.b(com.onesignal.notifications.internal.summary.impl.a.class).b(O8.a.class);
        builder.b(com.onesignal.notifications.internal.open.impl.b.class).b(J8.a.class);
        builder.b(com.onesignal.notifications.internal.open.impl.c.class).b(J8.b.class);
        builder.b(com.onesignal.notifications.internal.permissions.impl.b.class).b(K8.b.class);
        builder.b(com.onesignal.notifications.internal.lifecycle.impl.a.class).b(H8.b.class).b(com.onesignal.notifications.internal.a.class);
        builder.c(a.f25013a).b(p264t8.a.class);
        builder.c(b.f25014a).b(M8.a.class).b(com.onesignal.notifications.internal.registration.impl.d.class);
        builder.b(com.onesignal.notifications.internal.registration.impl.a.class).b(com.onesignal.notifications.internal.registration.impl.a.class);
        builder.b(com.onesignal.notifications.internal.pushtoken.b.class).b(com.onesignal.notifications.internal.pushtoken.a.class);
        builder.b(ReceiveReceiptWorkManager.class).b(L8.b.class);
        builder.b(com.onesignal.notifications.internal.receivereceipt.impl.a.class).b(L8.a.class);
        builder.b(com.onesignal.notifications.internal.listeners.a.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.notifications.internal.h.class).b(k.class);
    }
}
