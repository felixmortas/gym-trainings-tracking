package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1731z1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile C1731z1 f21832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C1731z1 f21833c = new C1731z1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f21834a = Collections.EMPTY_MAP;

    C1731z1(boolean z10) {
    }

    public static C1731z1 a() {
        C1731z1 c1731z1 = f21832b;
        if (c1731z1 != null) {
            return c1731z1;
        }
        synchronized (C1731z1.class) {
            try {
                C1731z1 c1731z2 = f21832b;
                if (c1731z2 != null) {
                    return c1731z2;
                }
                int i10 = C1672m2.f21745d;
                C1731z1 c1731z1A = F1.a(C1731z1.class);
                f21832b = c1731z1A;
                return c1731z1A;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final I1 b(InterfaceC1637f2 interfaceC1637f2, int i10) {
        android.support.v4.media.session.b.a(this.f21834a.get(new C1727y1(interfaceC1637f2, i10)));
        return null;
    }
}
