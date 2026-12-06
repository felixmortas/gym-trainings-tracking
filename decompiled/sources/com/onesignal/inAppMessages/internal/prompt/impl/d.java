package com.onesignal.inAppMessages.internal.prompt.impl;

import com.onesignal.notifications.k;
import kotlin.jvm.internal.q;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f24746b;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f24747a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24749c;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24747a = obj;
            this.f24749c |= androidx.customview.widget.a.INVALID_ID;
            return d.this.b(this);
        }
    }

    public d(k _notificationsManager) {
        q.g(_notificationsManager, "_notificationsManager");
        this.f24746b = _notificationsManager;
    }

    @Override // com.onesignal.inAppMessages.internal.prompt.impl.b
    public String a() {
        return "push";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.inAppMessages.internal.prompt.impl.b
    public Object b(Ab.d dVar) {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f24749c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f24749c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objF = aVar.f24747a;
        Object objE = Bb.b.e();
        int i11 = aVar.f24749c;
        if (i11 == 0) {
            s.b(objF);
            k kVar = this.f24746b;
            aVar.f24749c = 1;
            objF = kVar.f(true, aVar);
            if (objF == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objF);
        }
        return ((Boolean) objF).booleanValue() ? b.a.PERMISSION_GRANTED : b.a.PERMISSION_DENIED;
    }
}
