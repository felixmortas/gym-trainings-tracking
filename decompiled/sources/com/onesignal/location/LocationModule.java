package com.onesignal.location;

import L7.f;
import com.onesignal.location.internal.controller.impl.d;
import com.onesignal.location.internal.controller.impl.h;
import com.onesignal.location.internal.controller.impl.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class LocationModule implements J7.a {

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24893a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p225q8.a invoke(K7.a it) {
            q.g(it, "it");
            Q7.a aVar = (Q7.a) it.l(Q7.a.class);
            if (aVar.g() && p212p8.b.f34550a.a()) {
                return new com.onesignal.location.internal.controller.impl.b((f) it.l(f.class), (h) it.l(h.class));
            }
            return (aVar.d() && p212p8.b.f34550a.b()) ? new d((f) it.l(f.class)) : new i();
        }
    }

    @Override // J7.a
    public void a(K7.b builder) {
        q.g(builder, "builder");
        builder.b(com.onesignal.location.internal.permissions.b.class).b(com.onesignal.location.internal.permissions.b.class).b(com.onesignal.core.internal.startup.b.class);
        builder.b(com.onesignal.location.internal.controller.impl.a.class).b(h.class);
        builder.c(a.f24893a).b(p225q8.a.class);
        builder.b(p251s8.a.class).b(p238r8.a.class);
        builder.b(p199o8.a.class).b(p186n8.a.class);
        builder.b(p173m8.a.class).b(N7.b.class);
        builder.b(com.onesignal.location.internal.a.class).b(com.onesignal.location.a.class).b(com.onesignal.core.internal.startup.b.class);
    }
}
