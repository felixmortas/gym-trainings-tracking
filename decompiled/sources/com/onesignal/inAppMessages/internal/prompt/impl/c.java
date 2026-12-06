package com.onesignal.inAppMessages.internal.prompt.impl;

import com.onesignal.notifications.k;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p134j8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f24744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.location.a f24745b;

    public c(k _notificationsManager, com.onesignal.location.a _locationManager) {
        q.g(_notificationsManager, "_notificationsManager");
        q.g(_locationManager, "_locationManager");
        this.f24744a = _notificationsManager;
        this.f24745b = _locationManager;
    }

    @Override // p134j8.a
    public b a(String promptType) {
        q.g(promptType, "promptType");
        if (q.b(promptType, "push")) {
            return new d(this.f24744a);
        }
        if (q.b(promptType, "location")) {
            return new a(this.f24745b);
        }
        return null;
    }
}
