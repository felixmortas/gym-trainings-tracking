package com.onesignal.common;

import java.util.List;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f23679a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Lazy f23680b = p293vb.k.a(a.f23681a);

    static final class a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23681a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return g.f23679a.a("5.9.8");
        }
    }

    private g() {
    }

    public final String a(String version) {
        String strK0;
        String strK1;
        String strK2;
        kotlin.jvm.internal.q.g(version, "version");
        List listZ0 = Rb.m.z0(version, new String[]{"-"}, false, 2, 2, null);
        List listZ1 = Rb.m.z0((CharSequence) listZ0.get(0), new String[]{"."}, false, 0, 6, null);
        String str = (String) AbstractC2399p.f0(listZ1, 0);
        String str2 = "00";
        if (str == null || (strK0 = Rb.m.k0(str, 2, '0')) == null) {
            strK0 = "00";
        }
        String str3 = (String) AbstractC2399p.f0(listZ1, 1);
        if (str3 == null || (strK1 = Rb.m.k0(str3, 2, '0')) == null) {
            strK1 = "00";
        }
        String str4 = (String) AbstractC2399p.f0(listZ1, 2);
        if (str4 != null && (strK2 = Rb.m.k0(str4, 2, '0')) != null) {
            str2 = strK2;
        }
        String str5 = strK0 + strK1 + str2;
        if (listZ0.size() <= 1) {
            return str5;
        }
        return str5 + '-' + ((String) listZ0.get(1));
    }

    public final String b() {
        return (String) f23680b.getValue();
    }

    public final boolean c(String email) {
        kotlin.jvm.internal.q.g(email, "email");
        if (email.length() == 0) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\])|(([a-zA-Z\\-0-9]+\\.)+[a-zA-Z]{2,}))$");
        kotlin.jvm.internal.q.f(patternCompile, "compile(...)");
        return patternCompile.matcher(email).matches();
    }

    public final boolean d(String number) {
        kotlin.jvm.internal.q.g(number, "number");
        if (number.length() == 0) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^\\+?[1-9]\\d{1,14}$");
        kotlin.jvm.internal.q.f(patternCompile, "compile(...)");
        return patternCompile.matcher(number).matches();
    }
}
