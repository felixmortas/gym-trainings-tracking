package com.onesignal.notifications.internal;

import com.onesignal.notifications.j;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f25250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f25251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25252c;

    public g(c notification) {
        q.g(notification, "notification");
        this.f25250a = notification;
    }

    @Override // com.onesignal.notifications.j
    public void b() {
        f(false);
    }

    public final boolean c() {
        return this.f25252c;
    }

    @Override // com.onesignal.notifications.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public c a() {
        return this.f25250a;
    }

    public final boolean e() {
        return this.f25251b;
    }

    public void f(boolean z10) {
        com.onesignal.debug.internal.logging.a.d("NotificationWillDisplayEvent.preventDefault(" + z10 + ')', null, 2, null);
        if (this.f25251b && z10) {
            a().y().b(Boolean.FALSE);
        }
        this.f25251b = true;
        this.f25252c = z10;
    }
}
