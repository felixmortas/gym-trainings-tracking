package com.google.firebase.installations;

import R6.j;

/* JADX INFO: loaded from: classes2.dex */
public class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f23385a;

    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public d(a aVar) {
        this.f23385a = aVar;
    }

    public d(String str, a aVar) {
        super(str);
        this.f23385a = aVar;
    }
}
