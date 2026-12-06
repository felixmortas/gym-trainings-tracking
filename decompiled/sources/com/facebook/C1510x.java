package com.facebook;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1510x extends C1512z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f20595e = new a(null);
    public static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20597d;

    /* JADX INFO: renamed from: com.facebook.x$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1510x(String str, int i10, String str2) {
        super(str);
        this.f20596c = i10;
        this.f20597d = str2;
    }

    @Override // com.facebook.C1512z, java.lang.Throwable
    public String toString() {
        String str = "{FacebookDialogException: errorCode: " + this.f20596c + ", message: " + getMessage() + ", url: " + this.f20597d + "}";
        kotlin.jvm.internal.q.f(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}
