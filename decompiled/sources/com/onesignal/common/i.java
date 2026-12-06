package com.onesignal.common;

import Rb.C0867d;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f23685a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Rb.j f23686b = new Rb.j("^[a-f0-9]{64}$");

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23687a = new a();

        a() {
            super(1);
        }

        public final CharSequence invoke(byte b10) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            kotlin.jvm.internal.q.f(str, "format(...)");
            return str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).byteValue());
        }
    }

    private i() {
    }

    public final String a(String value) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.q.g(value, "value");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = value.getBytes(C0867d.f6524b);
        kotlin.jvm.internal.q.f(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.q.d(bArrDigest);
        return AbstractC2392i.V(bArrDigest, "", null, null, 0, null, a.f23687a, 30, null);
    }

    public final boolean b(String value) {
        kotlin.jvm.internal.q.g(value, "value");
        return f23686b.d(value);
    }
}
