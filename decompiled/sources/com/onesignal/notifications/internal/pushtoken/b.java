package com.onesignal.notifications.internal.pushtoken;

import com.onesignal.user.internal.subscriptions.f;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.q;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.onesignal.notifications.internal.pushtoken.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final M8.a f25508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q7.a f25509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f25510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25511d;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25512a;

        static {
            int[] iArr = new int[Q7.a.b.values().length];
            try {
                iArr[Q7.a.b.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q7.a.b.OUTDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f25512a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.pushtoken.b$b, reason: collision with other inner class name */
    static final class C0460b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25514b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25516d;

        C0460b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25514b = obj;
            this.f25516d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.a(this);
        }
    }

    public b(M8.a _pushRegistrator, Q7.a _deviceService) {
        q.g(_pushRegistrator, "_pushRegistrator");
        q.g(_deviceService, "_deviceService");
        this.f25508a = _pushRegistrator;
        this.f25509b = _deviceService;
        this.f25510c = f.NO_PERMISSION;
    }

    private final boolean b(f fVar) {
        return fVar.b() < -6;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.notifications.internal.pushtoken.a
    public Object a(Ab.d dVar) {
        C0460b c0460b;
        b bVar;
        f fVar;
        if (dVar instanceof C0460b) {
            c0460b = (C0460b) dVar;
            int i10 = c0460b.f25516d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0460b.f25516d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0460b = new C0460b(dVar);
            }
        } else {
            c0460b = new C0460b(dVar);
        }
        Object objB = c0460b.f25514b;
        Object objE = Bb.b.e();
        int i11 = c0460b.f25516d;
        if (i11 == 0) {
            s.b(objB);
            int i12 = a.f25512a[this.f25509b.h().ordinal()];
            if (i12 == 1) {
                com.onesignal.debug.internal.logging.a.k("Could not find the Jetpack/AndroidX. Please make sure it has been correctly added to your project.", null, 2, null);
                this.f25510c = f.MISSING_JETPACK_LIBRARY;
            } else if (i12 != 2) {
                M8.a aVar = this.f25508a;
                c0460b.f25513a = this;
                c0460b.f25516d = 1;
                objB = aVar.b(c0460b);
                if (objB == objE) {
                    return objE;
                }
                bVar = this;
            } else {
                com.onesignal.debug.internal.logging.a.k("The included Jetpack/AndroidX Library is too old or incomplete.", null, 2, null);
                this.f25510c = f.OUTDATED_JETPACK_LIBRARY;
            }
            bVar = this;
            return new c(bVar.f25511d, bVar.f25510c);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bVar = (b) c0460b.f25513a;
        s.b(objB);
        M8.a.C0101a c0101a = (M8.a.C0101a) objB;
        int iB = c0101a.b().b();
        f fVar2 = f.SUBSCRIBED;
        if (iB == fVar2.b()) {
            bVar.f25510c = c0101a.b();
        } else if (c0101a.b().b() < fVar2.b()) {
            if (bVar.f25511d == null && ((fVar = bVar.f25510c) == f.NO_PERMISSION || bVar.b(fVar))) {
                bVar.f25510c = c0101a.b();
            }
        } else if (bVar.b(bVar.f25510c)) {
            bVar.f25510c = c0101a.b();
        }
        bVar.f25511d = c0101a.a();
        return new c(bVar.f25511d, bVar.f25510c);
    }
}
