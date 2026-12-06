package com.onesignal.notifications.internal.receivereceipt.impl;

import Bb.b;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements L8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q7.a f25529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p290v8.a f25530b;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.receivereceipt.impl.a$a, reason: collision with other inner class name */
    static final class C0461a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25531a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25533c;

        C0461a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25531a = obj;
            this.f25533c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, null, null, this);
        }
    }

    public a(Q7.a _deviceService, p290v8.a _backend) {
        q.g(_deviceService, "_deviceService");
        q.g(_backend, "_backend");
        this.f25529a = _deviceService;
        this.f25530b = _backend;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // L8.a
    public Object a(String str, String str2, String str3, Ab.d dVar) {
        C0461a c0461a;
        if (dVar instanceof C0461a) {
            c0461a = (C0461a) dVar;
            int i10 = c0461a.f25533c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0461a.f25533c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0461a = new C0461a(dVar);
            }
        } else {
            c0461a = new C0461a(dVar);
        }
        C0461a c0461a2 = c0461a;
        Object obj = c0461a2.f25531a;
        Object objE = b.e();
        int i11 = c0461a2.f25533c;
        try {
            if (i11 == 0) {
                s.b(obj);
                Q7.a.EnumC0135a enumC0135aC = this.f25529a.c();
                p290v8.a aVar = this.f25530b;
                c0461a2.f25533c = 1;
                if (aVar.b(str, str3, str2, enumC0135aC, c0461a2) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
        } catch (I7.a e10) {
            com.onesignal.debug.internal.logging.a.k("Receive receipt failed with statusCode: " + e10.c() + " response: " + e10.a(), null, 2, null);
        }
        return H.f36859a;
    }
}
