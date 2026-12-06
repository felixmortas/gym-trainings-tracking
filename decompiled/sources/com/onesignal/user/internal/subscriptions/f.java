package com.onesignal.user.internal.subscriptions;

import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.U;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v0 com.onesignal.user.internal.subscriptions.f, still in use, count: 1, list:
  (r4v0 com.onesignal.user.internal.subscriptions.f) from 0x00f8: FILLED_NEW_ARRAY 
  (r4v0 com.onesignal.user.internal.subscriptions.f)
  (r5v0 com.onesignal.user.internal.subscriptions.f)
  (r6v0 com.onesignal.user.internal.subscriptions.f)
  (r7v0 com.onesignal.user.internal.subscriptions.f)
  (r8v0 com.onesignal.user.internal.subscriptions.f)
  (r9v0 com.onesignal.user.internal.subscriptions.f)
  (r10v0 com.onesignal.user.internal.subscriptions.f)
 A[WRAPPED] (LINE:249) elemType: com.onesignal.user.internal.subscriptions.f
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    SUBSCRIBED(1),
    NO_PERMISSION(0),
    UNSUBSCRIBE(-2),
    MISSING_JETPACK_LIBRARY(-3),
    MISSING_FIREBASE_FCM_LIBRARY(-4),
    OUTDATED_JETPACK_LIBRARY(-5),
    INVALID_FCM_SENDER_ID(-6),
    OUTDATED_GOOGLE_PLAY_SERVICES_APP(-7),
    FIREBASE_FCM_INIT_ERROR(-8),
    FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE(-9),
    FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER(-11),
    FIREBASE_FCM_ERROR_MISC_EXCEPTION(-12),
    HMS_TOKEN_TIMEOUT(-25),
    HMS_ARGUMENTS_INVALID(-26),
    HMS_API_EXCEPTION_OTHER(-27),
    MISSING_HMS_PUSHKIT_LIBRARY(-28),
    FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED(-29),
    DISABLED_FROM_REST_API_DEFAULT_REASON(-30),
    ERROR(9999);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    public static final a Companion = new a(null);
    private static final Set<f> RETRYABLE_TOKEN_ERRORS = U.i(new f(-8), new f(-9), new f(-11), new f(-12), new f(-25), new f(-27), new f(-29));

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(int i10) {
            for (f fVar : f.values()) {
                if (fVar.b() == i10) {
                    return fVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    static {
    }

    private f(int i10) {
        super(str, i);
        this.value = i10;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final int b() {
        return this.value;
    }

    public final boolean c() {
        return RETRYABLE_TOKEN_ERRORS.contains(this);
    }
}
