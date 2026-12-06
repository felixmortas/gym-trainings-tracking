package com.onesignal.inAppMessages.internal.prompt.impl;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24743a;

    public enum a {
        PERMISSION_GRANTED,
        PERMISSION_DENIED,
        LOCATION_PERMISSIONS_MISSING_MANIFEST,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    }

    public abstract String a();

    public abstract Object b(Ab.d dVar);

    public final boolean c() {
        return this.f24743a;
    }

    public final void d(boolean z10) {
        this.f24743a = z10;
    }

    public String toString() {
        return "OSInAppMessagePrompt{key=" + a() + " prompted=" + this.f24743a + '}';
    }
}
