package com.facebook;

import android.content.ContentProvider;
import java.util.Arrays;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1509w extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20593a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f20594b = AbstractC1509w.class.getName();

    /* JADX INFO: renamed from: com.facebook.w$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(String str, UUID callId, String str2) {
            kotlin.jvm.internal.q.g(callId, "callId");
            kotlin.jvm.internal.N n10 = kotlin.jvm.internal.N.f30998a;
            String str3 = String.format("%s%s/%s/%s", Arrays.copyOf(new Object[]{"content://com.facebook.app.FacebookContentProvider", str, callId.toString(), str2}, 4));
            kotlin.jvm.internal.q.f(str3, "format(format, *args)");
            return str3;
        }

        private a() {
        }
    }
}
