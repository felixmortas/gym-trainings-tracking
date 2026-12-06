package com.onesignal.notifications.internal.registration.impl;

import com.onesignal.common.AndroidUtils;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements M8.a, com.onesignal.notifications.internal.registration.impl.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f25553d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Q7.a f25554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.onesignal.core.internal.config.b f25555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.notifications.internal.registration.impl.a f25556c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f25558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25559c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25561e;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25559c = obj;
            this.f25561e |= androidx.customview.widget.a.INVALID_ID;
            return f.this.f(null, 0, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25563b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25565d;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25563b = obj;
            this.f25565d |= androidx.customview.widget.a.INVALID_ID;
            return f.this.j(null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25566a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25567b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25568c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f25569d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25571f;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25569d = obj;
            this.f25571f |= androidx.customview.widget.a.INVALID_ID;
            return f.this.n(null, this);
        }
    }

    public f(Q7.a _deviceService, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.notifications.internal.registration.impl.a _upgradePrompt) {
        q.g(_deviceService, "_deviceService");
        q.g(_configModelStore, "_configModelStore");
        q.g(_upgradePrompt, "_upgradePrompt");
        this.f25554a = _deviceService;
        this.f25555b = _configModelStore;
        this.f25556c = _upgradePrompt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x011c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00e0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00fe, please report this as an issue */
    public final Object f(String str, int i10, Ab.d dVar) {
        b bVar;
        f fVar;
        com.onesignal.user.internal.subscriptions.f fVarL;
        String strJ;
        Exception exc;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i11 = bVar.f25561e;
            if ((i11 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25561e = i11 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objI = bVar.f25559c;
        Object objE = Bb.b.e();
        int i12 = bVar.f25561e;
        if (i12 == 0) {
            s.b(objI);
            try {
                bVar.f25557a = this;
                bVar.f25558b = i10;
                bVar.f25561e = 1;
                objI = i(str, bVar);
                if (objI == objE) {
                    return objE;
                }
                fVar = this;
            } catch (IOException e10) {
                e = e10;
                fVar = this;
                fVarL = fVar.l(e);
                strJ = AndroidUtils.f23642a.j(e);
                if (q.b("SERVICE_NOT_AVAILABLE", strJ)) {
                }
                exc = new Exception(e);
                if (i10 >= 4) {
                    com.onesignal.debug.internal.logging.a.j("Retry count of 5 exceed! Could not get a " + fVar.h() + " Token.", exc);
                } else {
                    com.onesignal.debug.internal.logging.a.j("'Google Play services' returned " + strJ + " error. Current retry count: " + i10, exc);
                    if (i10 == 2) {
                        return new M8.a.C0101a(null, fVarL);
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                fVar = this;
                com.onesignal.debug.internal.logging.a.w("Unknown error getting " + fVar.h() + " Token", th);
                return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_ERROR_MISC_EXCEPTION);
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = bVar.f25558b;
            fVar = (f) bVar.f25557a;
            try {
                s.b(objI);
            } catch (IOException e11) {
                e = e11;
                fVarL = fVar.l(e);
                strJ = AndroidUtils.f23642a.j(e);
                if (q.b("SERVICE_NOT_AVAILABLE", strJ) && !q.b("AUTHENTICATION_FAILED", strJ)) {
                    com.onesignal.debug.internal.logging.a.w("Error Getting " + fVar.h() + " Token", new Exception(e));
                    return new M8.a.C0101a(null, fVarL);
                }
                exc = new Exception(e);
                if (i10 >= 4) {
                    com.onesignal.debug.internal.logging.a.j("Retry count of 5 exceed! Could not get a " + fVar.h() + " Token.", exc);
                } else {
                    com.onesignal.debug.internal.logging.a.j("'Google Play services' returned " + strJ + " error. Current retry count: " + i10, exc);
                    if (i10 == 2) {
                        return new M8.a.C0101a(null, fVarL);
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                com.onesignal.debug.internal.logging.a.w("Unknown error getting " + fVar.h() + " Token", th);
                return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_ERROR_MISC_EXCEPTION);
            }
        }
        String str2 = (String) objI;
        com.onesignal.debug.internal.logging.a.k("Device registered, push token = " + str2, null, 2, null);
        return new M8.a.C0101a(str2, com.onesignal.user.internal.subscriptions.f.SUBSCRIBED);
    }

    static /* synthetic */ Object g(f fVar, String str, Ab.d dVar) throws Exception {
        throw new Exception("Google has no callback mechanism for push registration!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.onesignal.notifications.internal.registration.impl.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.onesignal.notifications.internal.registration.impl.f] */
    /* JADX WARN: Type inference failed for: r7v6 */
    public final Object j(String str, Ab.d dVar) {
        c cVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f25565d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f25565d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object objN = cVar.f25563b;
        Object objE = Bb.b.e();
        int i11 = cVar.f25565d;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    s.b(objN);
                    return (M8.a.C0101a) objN;
                }
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(objN);
                com.onesignal.debug.internal.logging.a.x("'Google Play services' app not installed or disabled on the device.", null, 2, null);
                return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.OUTDATED_GOOGLE_PLAY_SERVICES_APP);
            }
            s.b(objN);
            try {
                if (this.f25554a.b()) {
                    cVar.f25562a = this;
                    cVar.f25565d = 1;
                    objN = n(str, cVar);
                    if (objN != objE) {
                        return (M8.a.C0101a) objN;
                    }
                } else {
                    com.onesignal.notifications.internal.registration.impl.a aVar = this.f25556c;
                    cVar.f25562a = this;
                    cVar.f25565d = 2;
                    if (aVar.f(cVar) != objE) {
                        com.onesignal.debug.internal.logging.a.x("'Google Play services' app not installed or disabled on the device.", null, 2, null);
                        return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.OUTDATED_GOOGLE_PLAY_SERVICES_APP);
                    }
                }
                return objE;
            } catch (Throwable th) {
                th = th;
                str = this;
                com.onesignal.debug.internal.logging.a.w("Could not register with " + str.h() + " due to an issue with your AndroidManifest.xml or with 'Google Play services'.", th);
                return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_INIT_ERROR);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final boolean k(String str) {
        try {
            q.d(str);
            Float.parseFloat(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private final com.onesignal.user.internal.subscriptions.f l(Throwable th) {
        String strJ = AndroidUtils.f23642a.j(th);
        if (!(th instanceof IOException)) {
            return com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_ERROR_MISC_EXCEPTION;
        }
        if (q.b(strJ, "SERVICE_NOT_AVAILABLE")) {
            return com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE;
        }
        return q.b(strJ, "AUTHENTICATION_FAILED") ? com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED : com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER;
    }

    static /* synthetic */ Object m(f fVar, Ab.d dVar) {
        if (!((com.onesignal.core.internal.config.a) fVar.f25555b.a()).isInitializedWithRemote()) {
            return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_INIT_ERROR);
        }
        if (!fVar.f25554a.e()) {
            com.onesignal.debug.internal.logging.a.x("The Firebase FCM library is missing! Please make sure to include it in your project.", null, 2, null);
            return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.MISSING_FIREBASE_FCM_LIBRARY);
        }
        if (!fVar.k(((com.onesignal.core.internal.config.a) fVar.f25555b.a()).getGoogleProjectNumber())) {
            com.onesignal.debug.internal.logging.a.x("Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard.", null, 2, null);
            return new M8.a.C0101a(null, com.onesignal.user.internal.subscriptions.f.INVALID_FCM_SENDER_ID);
        }
        String googleProjectNumber = ((com.onesignal.core.internal.config.a) fVar.f25555b.a()).getGoogleProjectNumber();
        q.d(googleProjectNumber);
        return fVar.j(googleProjectNumber, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007e, code lost:
    
        if (Tb.U.a(r6, r0) == r1) goto L28;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007e -> B:29:0x0081). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(java.lang.String r10, Ab.d r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.onesignal.notifications.internal.registration.impl.f.d
            if (r0 == 0) goto L13
            r0 = r11
            com.onesignal.notifications.internal.registration.impl.f$d r0 = (com.onesignal.notifications.internal.registration.impl.f.d) r0
            int r1 = r0.f25571f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25571f = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.registration.impl.f$d r0 = new com.onesignal.notifications.internal.registration.impl.f$d
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f25569d
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f25571f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            int r10 = r0.f25568c
            java.lang.Object r2 = r0.f25567b
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.f25566a
            com.onesignal.notifications.internal.registration.impl.f r5 = (com.onesignal.notifications.internal.registration.impl.f) r5
            p293vb.s.b(r11)
            goto L81
        L36:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3e:
            int r10 = r0.f25568c
            java.lang.Object r2 = r0.f25567b
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.f25566a
            com.onesignal.notifications.internal.registration.impl.f r5 = (com.onesignal.notifications.internal.registration.impl.f) r5
            p293vb.s.b(r11)
            goto L68
        L4c:
            p293vb.s.b(r11)
            r11 = 0
            r2 = r9
        L51:
            r5 = 5
            if (r11 >= r5) goto L86
            r0.f25566a = r2
            r0.f25567b = r10
            r0.f25568c = r11
            r0.f25571f = r4
            java.lang.Object r5 = r2.f(r10, r11, r0)
            if (r5 != r1) goto L63
            goto L80
        L63:
            r8 = r2
            r2 = r10
            r10 = r11
            r11 = r5
            r5 = r8
        L68:
            M8.a$a r11 = (M8.a.C0101a) r11
            if (r11 == 0) goto L6d
            return r11
        L6d:
            int r11 = r10 + 1
            int r11 = r11 * 10000
            long r6 = (long) r11
            r0.f25566a = r5
            r0.f25567b = r2
            r0.f25568c = r10
            r0.f25571f = r3
            java.lang.Object r11 = Tb.U.a(r6, r0)
            if (r11 != r1) goto L81
        L80:
            return r1
        L81:
            int r11 = r10 + 1
            r10 = r2
            r2 = r5
            goto L51
        L86:
            M8.a$a r10 = new M8.a$a
            r11 = 0
            com.onesignal.user.internal.subscriptions.f r0 = com.onesignal.user.internal.subscriptions.f.FIREBASE_FCM_INIT_ERROR
            r10.<init>(r11, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.registration.impl.f.n(java.lang.String, Ab.d):java.lang.Object");
    }

    @Override // com.onesignal.notifications.internal.registration.impl.d
    public Object a(String str, Ab.d dVar) {
        return g(this, str, dVar);
    }

    @Override // M8.a
    public Object b(Ab.d dVar) {
        return m(this, dVar);
    }

    public abstract String h();

    public abstract Object i(String str, Ab.d dVar);
}
