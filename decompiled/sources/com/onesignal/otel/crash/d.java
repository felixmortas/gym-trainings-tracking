package com.onesignal.otel.crash;

import X9.g;
import java.io.IOException;
import java.time.Instant;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p067ea.h;
import p293vb.AbstractC2327e;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements com.onesignal.otel.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f25701c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.otel.e f25702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.otel.c f25703b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f25708e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25710g;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25708e = obj;
            this.f25710g |= androidx.customview.widget.a.INVALID_ID;
            return d.this.d(null, null, null, false, this);
        }
    }

    public d(com.onesignal.otel.e openTelemetry, com.onesignal.otel.c logger) {
        q.g(openTelemetry, "openTelemetry");
        q.g(logger, "logger");
        this.f25702a = openTelemetry;
        this.f25703b = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Thread thread, Throwable th, h hVar, boolean z10, Ab.d dVar) throws IOException {
        b bVar;
        d dVar2;
        g gVarA;
        String str;
        d dVar3;
        String str2;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25710g;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25710g = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f25708e;
        Object objE = Bb.b.e();
        int i11 = bVar.f25710g;
        if (i11 == 0) {
            s.b(obj);
            String str3 = z10 ? "Crash report" : "Non-fatal report";
            try {
                com.onesignal.otel.c cVar = this.f25703b;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("OtelCrashReporter: Starting to save ");
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                q.f(lowerCase, "toLowerCase(...)");
                sb2.append(lowerCase);
                sb2.append(" for ");
                sb2.append(th.getClass().getSimpleName());
                cVar.b(sb2.toString());
                X9.h hVarA = g.a();
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                gVarA = hVarA.d("exception.message", message).d("exception.stacktrace", AbstractC2327e.b(th)).d("exception.type", th.getClass().getName()).d("ossdk.exception.thread.name", thread.getName()).f("ossdk.crash.fatal", z10).a();
                this.f25703b.debug("OtelCrashReporter: Creating log record with attributes...");
                com.onesignal.otel.e eVar = this.f25702a;
                bVar.f25704a = this;
                bVar.f25705b = hVar;
                bVar.f25706c = str3;
                bVar.f25707d = gVarA;
                bVar.f25710g = 1;
                Object objA = eVar.a(bVar);
                if (objA != objE) {
                    String str4 = str3;
                    obj = objA;
                    str = str4;
                    dVar3 = this;
                }
                return objE;
            } catch (IOException e10) {
                e = e10;
                dVar2 = this;
                dVar2.f25703b.a("OtelCrashReporter: IO error saving crash report: " + e.getMessage());
                throw e;
            } catch (RuntimeException e11) {
                e = e11;
                dVar2 = this;
                dVar2.f25703b.a("OtelCrashReporter: Failed to save crash report: " + e.getMessage() + " - " + e.getClass().getSimpleName());
                throw e;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) bVar.f25705b;
            dVar2 = (d) bVar.f25704a;
            try {
                s.b(obj);
                dVar2.f25703b.b("OtelCrashReporter: ✅ " + str2 + " saved and flushed successfully to disk");
                return H.f36859a;
            } catch (IOException e12) {
                e = e12;
                dVar2.f25703b.a("OtelCrashReporter: IO error saving crash report: " + e.getMessage());
                throw e;
            } catch (RuntimeException e13) {
                e = e13;
                dVar2.f25703b.a("OtelCrashReporter: Failed to save crash report: " + e.getMessage() + " - " + e.getClass().getSimpleName());
                throw e;
            }
        }
        gVarA = (g) bVar.f25707d;
        str = (String) bVar.f25706c;
        hVar = (h) bVar.f25705b;
        dVar3 = (d) bVar.f25704a;
        try {
            s.b(obj);
        } catch (IOException e14) {
            e = e14;
            dVar2 = dVar3;
            dVar2.f25703b.a("OtelCrashReporter: IO error saving crash report: " + e.getMessage());
            throw e;
        } catch (RuntimeException e15) {
            e = e15;
            dVar2 = dVar3;
            dVar2.f25703b.a("OtelCrashReporter: Failed to save crash report: " + e.getMessage() + " - " + e.getClass().getSimpleName());
            throw e;
        }
        ((p067ea.d) obj).a(gVarA).e(hVar).c(Instant.now()).f();
        com.onesignal.otel.c cVar2 = dVar3.f25703b;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("OtelCrashReporter: Flushing ");
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        q.f(lowerCase2, "toLowerCase(...)");
        sb3.append(lowerCase2);
        sb3.append(" to disk...");
        cVar2.debug(sb3.toString());
        com.onesignal.otel.e eVar2 = dVar3.f25702a;
        bVar.f25704a = dVar3;
        bVar.f25705b = str;
        bVar.f25706c = null;
        bVar.f25707d = null;
        bVar.f25710g = 2;
        if (eVar2.c(bVar) != objE) {
            str2 = str;
            dVar2 = dVar3;
            dVar2.f25703b.b("OtelCrashReporter: ✅ " + str2 + " saved and flushed successfully to disk");
            return H.f36859a;
        }
        return objE;
    }

    @Override // com.onesignal.otel.b
    public Object a(Thread thread, Throwable th, Ab.d dVar) throws IOException {
        Object objD = d(thread, th, h.WARN, false, dVar);
        return objD == Bb.b.e() ? objD : H.f36859a;
    }

    @Override // com.onesignal.otel.b
    public Object b(Thread thread, Throwable th, Ab.d dVar) throws IOException {
        Object objD = d(thread, th, h.FATAL, true, dVar);
        return objD == Bb.b.e() ? objD : H.f36859a;
    }
}
