package com.onesignal.otel.attributes;

import com.onesignal.otel.g;
import java.util.Collections;
import java.util.Map;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.q;
import p293vb.s;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f25683a;

    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25688e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f25689f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f25691h;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25689f = obj;
            this.f25691h |= androidx.customview.widget.a.INVALID_ID;
            return b.this.a(this);
        }
    }

    public b(g platformProvider) {
        q.g(platformProvider, "platformProvider");
        this.f25683a = platformProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Ab.d dVar) {
        a aVar;
        p293vb.q[] qVarArr;
        String str;
        b bVar;
        int i10;
        p293vb.q[] qVarArr2;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i11 = aVar.f25691h;
            if ((i11 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f25691h = i11 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objO = aVar.f25689f;
        Object objE = Bb.b.e();
        int i12 = aVar.f25691h;
        if (i12 == 0) {
            s.b(objO);
            qVarArr = new p293vb.q[10];
            g gVar = this.f25683a;
            aVar.f25684a = this;
            aVar.f25685b = qVarArr;
            aVar.f25686c = qVarArr;
            str = "ossdk.install_id";
            aVar.f25687d = "ossdk.install_id";
            aVar.f25688e = 0;
            aVar.f25691h = 1;
            objO = gVar.o(aVar);
            if (objO == objE) {
                return objE;
            }
            bVar = this;
            i10 = 0;
            qVarArr2 = qVarArr;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = aVar.f25688e;
            str = (String) aVar.f25687d;
            qVarArr = (p293vb.q[]) aVar.f25686c;
            qVarArr2 = (p293vb.q[]) aVar.f25685b;
            bVar = (b) aVar.f25684a;
            s.b(objO);
        }
        qVarArr[i10] = w.a(str, objO);
        qVarArr2[1] = w.a("ossdk.sdk_base", bVar.f25683a.g());
        qVarArr2[2] = w.a("ossdk.sdk_base_version", bVar.f25683a.q());
        qVarArr2[3] = w.a("ossdk.app_package_id", bVar.f25683a.n());
        qVarArr2[4] = w.a("ossdk.app_version", bVar.f25683a.s());
        qVarArr2[5] = w.a("device.manufacturer", bVar.f25683a.r());
        qVarArr2[6] = w.a("device.model.identifier", bVar.f25683a.k());
        qVarArr2[7] = w.a("os.name", bVar.f25683a.u());
        qVarArr2[8] = w.a("os.version", bVar.f25683a.l());
        qVarArr2[9] = w.a("os.build_id", bVar.f25683a.i());
        Map mapM = L.m(qVarArr2);
        c.a(c.a(mapM, "ossdk.sdk_wrapper", bVar.f25683a.p()), "ossdk.sdk_wrapper_version", bVar.f25683a.c());
        Map mapUnmodifiableMap = Collections.unmodifiableMap(mapM);
        q.f(mapUnmodifiableMap, "unmodifiableMap(...)");
        return mapUnmodifiableMap;
    }
}
