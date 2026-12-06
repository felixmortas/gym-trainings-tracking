package com.onesignal.otel;

import java.time.Instant;
import java.util.Locale;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f25743a = new n();

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f25747d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25749f;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25747d = obj;
            this.f25749f |= androidx.customview.widget.a.INVALID_ID;
            return n.this.a(null, null, null, null, null, null, this);
        }
    }

    private n() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(f fVar, String str, String str2, String str3, String str4, String str5, Ab.d dVar) {
        a aVar;
        p067ea.h hVar;
        X9.g gVar;
        p067ea.h hVar2;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f25749f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f25749f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f25747d;
        Object objE = Bb.b.e();
        int i11 = aVar.f25749f;
        if (i11 == 0) {
            s.b(obj);
            String upperCase = str.toUpperCase(Locale.ROOT);
            q.f(upperCase, "toUpperCase(...)");
            switch (upperCase) {
                case "INFO":
                    hVar = p067ea.h.INFO;
                    break;
                case "WARN":
                    hVar = p067ea.h.WARN;
                    break;
                case "DEBUG":
                    hVar = p067ea.h.DEBUG;
                    break;
                case "ERROR":
                    hVar = p067ea.h.ERROR;
                    break;
                case "FATAL":
                    hVar = p067ea.h.FATAL;
                    break;
                case "VERBOSE":
                    hVar = p067ea.h.TRACE;
                    break;
                default:
                    hVar = p067ea.h.INFO;
                    break;
            }
            X9.h hVarD = X9.g.a().d("log.message", str2).d("log.level", str);
            if (str3 != null) {
                hVarD.d("exception.type", str3);
            }
            if (str4 != null) {
                hVarD.d("exception.message", str4);
            }
            if (str5 != null) {
                hVarD.d("exception.stacktrace", str5);
            }
            X9.g gVarA = hVarD.a();
            aVar.f25744a = str2;
            aVar.f25745b = hVar;
            aVar.f25746c = gVarA;
            aVar.f25749f = 1;
            Object objA = fVar.a(aVar);
            if (objA == objE) {
                return objE;
            }
            p067ea.h hVar3 = hVar;
            obj = objA;
            gVar = gVarA;
            hVar2 = hVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar = (X9.g) aVar.f25746c;
            hVar2 = (p067ea.h) aVar.f25745b;
            str2 = (String) aVar.f25744a;
            s.b(obj);
        }
        p067ea.d dVar2 = (p067ea.d) obj;
        dVar2.a(gVar);
        dVar2.e(hVar2);
        dVar2.g(str2);
        dVar2.c(Instant.now());
        dVar2.f();
        return H.f36859a;
    }
}
