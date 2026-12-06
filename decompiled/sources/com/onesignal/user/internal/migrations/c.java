package com.onesignal.user.internal.migrations;

import com.onesignal.user.internal.subscriptions.e;
import com.onesignal.user.internal.subscriptions.g;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f26013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f26014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f26015c;

    static final class a extends r implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.onesignal.user.internal.subscriptions.d invoke() {
            Object next;
            Iterator it = c.this.f26014b.j().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (((com.onesignal.user.internal.subscriptions.d) next).getType() == g.PUSH) {
                    return (com.onesignal.user.internal.subscriptions.d) next;
                }
            }
            next = null;
            return (com.onesignal.user.internal.subscriptions.d) next;
        }
    }

    public c(com.onesignal.core.internal.config.b _configModelStore, e _subscriptionModelStore) {
        q.g(_configModelStore, "_configModelStore");
        q.g(_subscriptionModelStore, "_subscriptionModelStore");
        this.f26013a = _configModelStore;
        this.f26014b = _subscriptionModelStore;
        this.f26015c = k.a(new a());
    }

    @Override // com.onesignal.user.internal.migrations.a
    public void F() {
        com.onesignal.core.internal.config.a aVar = (com.onesignal.core.internal.config.a) this.f26013a.a();
        com.onesignal.user.internal.subscriptions.d dVarB = b();
        aVar.j1(dVarB != null ? dVarB.getId() : null);
    }

    @Override // com.onesignal.user.internal.migrations.a
    public boolean N() {
        return ((com.onesignal.core.internal.config.a) this.f26013a.a()).getPushSubscriptionId() == null && b() != null;
    }

    public final com.onesignal.user.internal.subscriptions.d b() {
        return (com.onesignal.user.internal.subscriptions.d) this.f26015c.getValue();
    }

    @Override // com.onesignal.user.internal.migrations.a
    public String s() {
        return "Recovering missing push subscription ID in the config model store.";
    }
}
