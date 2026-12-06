package com.onesignal.core.internal.backend.impl;

import M7.f;
import Rb.m;
import com.onesignal.common.g;
import io.sentry.ProfileChunk;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements M7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0399a f23845b = new C0399a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f23846a;

    /* JADX INFO: renamed from: com.onesignal.core.internal.backend.impl.a$a, reason: collision with other inner class name */
    public static final class C0399a {
        public /* synthetic */ C0399a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(String label) {
            q.g(label, "label");
            return d.f23874a.c(label);
        }

        private C0399a() {
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f23848b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f23850d;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23848b = obj;
            this.f23850d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, this);
        }
    }

    public a(R7.b http) {
        q.g(http, "http");
        this.f23846a = http;
    }

    private final String b(String str) {
        if (str == null || str.length() == 0) {
            return "<empty>";
        }
        String strD = m.D(m.D(str, '\n', ' ', false, 4, null), '\r', ' ', false, 4, null);
        if (strD.length() <= 200) {
            return strD;
        }
        return m.a1(strD, 200) + (char) 8230;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // M7.b
    public Object a(String str, Ab.d dVar) {
        b bVar;
        a aVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f23850d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f23850d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objA = bVar.f23848b;
        Object objE = Bb.b.e();
        int i11 = bVar.f23850d;
        if (i11 == 0) {
            s.b(objA);
            com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "FeatureFlagsBackendService.fetchRemoteFeatureFlags(appId=" + str + ')');
            String strB = g.f23679a.b();
            if (!f23845b.a(strB)) {
                com.onesignal.debug.internal.logging.a.x("FeatureFlagsBackendService: sdk version not usable for Turbine path (expected 6-digit label optional -suffix, e.g. 050801 or 050801-beta): '" + strB + '\'', null, 2, null);
                return f.b.f4779a;
            }
            String strA = d.f23874a.a(str, ProfileChunk.PLATFORM_ANDROID, strB);
            R7.b bVar2 = this.f23846a;
            bVar.f23847a = this;
            bVar.f23850d = 1;
            objA = bVar2.a(strA, null, bVar);
            if (objA == objE) {
                return objE;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) bVar.f23847a;
            s.b(objA);
        }
        R7.a aVar2 = (R7.a) objA;
        String strA2 = aVar2.a();
        if (!aVar2.f()) {
            String str2 = "FeatureFlagsBackendService: non-success status=" + aVar2.d() + " body=" + aVar.b(strA2);
            if (aVar2.e()) {
                com.onesignal.debug.internal.logging.a.x(str2, null, 2, null);
            } else {
                com.onesignal.debug.internal.logging.a.d(str2, null, 2, null);
            }
            return f.b.f4779a;
        }
        if (strA2 == null || m.b0(strA2)) {
            com.onesignal.debug.internal.logging.a.x("FeatureFlagsBackendService: empty body for success status=" + aVar2.d(), null, 2, null);
            return f.b.f4779a;
        }
        M7.g gVarE = com.onesignal.core.internal.backend.impl.b.f23851a.e(strA2);
        if (gVarE != null) {
            return new f.a(gVarE);
        }
        com.onesignal.debug.internal.logging.a.x("FeatureFlagsBackendService: response body is not valid Turbine feature-flags JSON: " + aVar.b(strA2), null, 2, null);
        return f.b.f4779a;
    }
}
