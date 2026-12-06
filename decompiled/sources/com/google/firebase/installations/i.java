package com.google.firebase.installations;

import android.text.TextUtils;
import com.revenuecat.purchases.common.Constants;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f23393b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f23394c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static i f23395d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p133j7.a f23396a;

    private i(p133j7.a aVar) {
        this.f23396a = aVar;
    }

    public static i c() {
        return d(p133j7.b.b());
    }

    public static i d(p133j7.a aVar) {
        if (f23395d == null) {
            f23395d = new i(aVar);
        }
        return f23395d;
    }

    static boolean g(String str) {
        return f23394c.matcher(str).matches();
    }

    static boolean h(String str) {
        return str.contains(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
    }

    public long a() {
        return this.f23396a.a();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(p106h7.d dVar) {
        return TextUtils.isEmpty(dVar.b()) || dVar.h() + dVar.c() < b() + f23393b;
    }
}
