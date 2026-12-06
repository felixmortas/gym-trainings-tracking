package com.google.firebase.messaging;

import S5.AbstractC0903o;
import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f23501d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f23504c;

    private c0(String str, String str2) {
        this.f23502a = d(str2, str);
        this.f23503b = str;
        this.f23504c = str + "!" + str2;
    }

    static c0 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new c0(strArrSplit[0], strArrSplit[1]);
    }

    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f23501d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public String b() {
        return this.f23503b;
    }

    public String c() {
        return this.f23502a;
    }

    public String e() {
        return this.f23504c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f23502a.equals(c0Var.f23502a) && this.f23503b.equals(c0Var.f23503b);
    }

    public int hashCode() {
        return AbstractC0903o.b(this.f23503b, this.f23502a);
    }
}
