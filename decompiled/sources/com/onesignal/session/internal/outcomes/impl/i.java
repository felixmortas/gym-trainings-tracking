package com.onesignal.session.internal.outcomes.impl;

import java.util.Set;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W7.a f25828a;

    public i(W7.a preferences) {
        q.g(preferences, "preferences");
        this.f25828a = preferences;
    }

    @Override // com.onesignal.session.internal.outcomes.impl.c
    public Set a() {
        return this.f25828a.a("OneSignal", "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", null);
    }

    @Override // com.onesignal.session.internal.outcomes.impl.c
    public void b(Set set) {
        this.f25828a.d("OneSignal", "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", set);
    }
}
