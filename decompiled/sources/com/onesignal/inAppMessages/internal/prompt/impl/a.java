package com.onesignal.inAppMessages.internal.prompt.impl;

import kotlin.jvm.internal.q;
import p293vb.o;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.location.a f24739b;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.prompt.impl.a$a, reason: collision with other inner class name */
    static final class C0431a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f24740a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24742c;

        C0431a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24740a = obj;
            this.f24742c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.b(this);
        }
    }

    public a(com.onesignal.location.a _locationManager) {
        q.g(_locationManager, "_locationManager");
        this.f24739b = _locationManager;
    }

    @Override // com.onesignal.inAppMessages.internal.prompt.impl.b
    public String a() {
        return "location";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.inAppMessages.internal.prompt.impl.b
    public Object b(Ab.d dVar) {
        C0431a c0431a;
        if (dVar instanceof C0431a) {
            c0431a = (C0431a) dVar;
            int i10 = c0431a.f24742c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0431a.f24742c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0431a = new C0431a(dVar);
            }
        } else {
            c0431a = new C0431a(dVar);
        }
        Object objC = c0431a.f24740a;
        Object objE = Bb.b.e();
        int i11 = c0431a.f24742c;
        if (i11 == 0) {
            s.b(objC);
            com.onesignal.location.a aVar = this.f24739b;
            c0431a.f24742c = 1;
            objC = aVar.c(c0431a);
            if (objC == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objC);
        }
        boolean zBooleanValue = ((Boolean) objC).booleanValue();
        if (zBooleanValue) {
            return b.a.PERMISSION_GRANTED;
        }
        if (zBooleanValue) {
            throw new o();
        }
        return b.a.PERMISSION_DENIED;
    }
}
