package com.onesignal.notifications;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f25017c;

    public a() {
        this(null, null, null, 7, null);
    }

    public a(String str, String str2, String str3) {
        this.f25015a = str;
        this.f25016b = str2;
        this.f25017c = str3;
    }

    public /* synthetic */ a(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
