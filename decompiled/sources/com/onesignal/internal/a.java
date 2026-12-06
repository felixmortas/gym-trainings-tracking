package com.onesignal.internal;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum a {
    NOT_STARTED,
    IN_PROGRESS,
    SUCCESS,
    FAILED;

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());

    public final boolean b() {
        return this == IN_PROGRESS || this == SUCCESS;
    }
}
