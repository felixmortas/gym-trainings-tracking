package com.google.android.gms.internal.auth;

import android.util.Base64;

/* JADX INFO: loaded from: classes2.dex */
public final class K1 implements I1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f21128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final M f21129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final M f21130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final M f21131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final M f21132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final M f21133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final M f21134g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final M f21135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final M f21136i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final M f21137j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final M f21138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final M f21139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final M f21140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final M f21141n;

    static {
        I iA = new I(A.a("com.google.android.gms.auth_account")).b().a();
        f21128a = iA.c("getTokenRefactor__account_data_service_sample_percentage", 0.0d);
        f21129b = iA.e("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        f21130c = iA.d("getTokenRefactor__account_manager_timeout_seconds", 20L);
        f21131d = iA.d("getTokenRefactor__android_id_shift", 0L);
        f21132e = iA.e("getTokenRefactor__authenticator_logic_improved", false);
        try {
            f21133f = iA.f("getTokenRefactor__blocked_packages", G1.m(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)), J1.f21126a);
            f21134g = iA.e("getTokenRefactor__chimera_get_token_evolved", true);
            f21135h = iA.d("getTokenRefactor__clear_token_timeout_seconds", 20L);
            f21136i = iA.d("getTokenRefactor__default_task_timeout_seconds", 20L);
            f21137j = iA.e("getTokenRefactor__gaul_accounts_api_evolved", false);
            f21138k = iA.e("getTokenRefactor__gaul_token_api_evolved", false);
            f21139l = iA.d("getTokenRefactor__get_token_timeout_seconds", 120L);
            f21140m = iA.e("getTokenRefactor__gms_account_authenticator_evolved", true);
            f21141n = iA.c("getTokenRefactor__gms_account_authenticator_sample_percentage", 0.0d);
        } catch (Exception e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // com.google.android.gms.internal.auth.I1
    public final G1 a() {
        return (G1) f21133f.b();
    }

    @Override // com.google.android.gms.internal.auth.I1
    public final boolean j() {
        return ((Boolean) f21138k.b()).booleanValue();
    }
}
