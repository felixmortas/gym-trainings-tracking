package com.facebook;

import java.security.SecureRandom;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p286v4.C2315s;

/* JADX INFO: renamed from: com.facebook.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1512z extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20708a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SecureRandom f20709b = new SecureRandom();
    public static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: com.facebook.z$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1512z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(String str, boolean z10) {
        if (z10) {
            try {
                B4.e.g(str);
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? "" : message;
    }

    public C1512z(final String str) {
        super(str);
        if (str == null || !M.J() || f20709b.nextInt(100) <= 50) {
            return;
        }
        C2315s.a(C2315s.b.ErrorReport, new C2315s.a() { // from class: com.facebook.y
            @Override // p286v4.C2315s.a
            public final void a(boolean z10) {
                C1512z.b(str, z10);
            }
        });
    }

    public C1512z(String str, Throwable th) {
        super(str, th);
    }

    public C1512z(Throwable th) {
        super(th);
    }
}
