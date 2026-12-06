package com.onesignal.user.internal.operations.impl.executors;

import com.onesignal.common.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.s;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements U7.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f26092j = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W8.d f26093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f26094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f26095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.e f26096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f26097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final X8.a f26098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p038c9.a f26099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f26100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f26101i;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f26103b;

        static {
            int[] iArr = new int[W8.i.values().length];
            try {
                iArr[W8.i.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[W8.i.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f26102a = iArr;
            int[] iArr2 = new int[com.onesignal.common.f.a.values().length];
            try {
                iArr2[com.onesignal.common.f.a.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[com.onesignal.common.f.a.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[com.onesignal.common.f.a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f26103b = iArr2;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26105b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f26106c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f26108e;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26106c = obj;
            this.f26108e |= androidx.customview.widget.a.INVALID_ID;
            return h.this.e(null, this);
        }
    }

    public h(W8.d _userBackend, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, com.onesignal.user.internal.subscriptions.e _subscriptionsModelStore, com.onesignal.core.internal.config.b _configModelStore, X8.a _buildUserService, p038c9.a _newRecordState, com.onesignal.user.internal.jwt.c _jwtTokenStore, com.onesignal.core.internal.config.impl.c _identityVerificationService) {
        q.g(_userBackend, "_userBackend");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        q.g(_subscriptionsModelStore, "_subscriptionsModelStore");
        q.g(_configModelStore, "_configModelStore");
        q.g(_buildUserService, "_buildUserService");
        q.g(_newRecordState, "_newRecordState");
        q.g(_jwtTokenStore, "_jwtTokenStore");
        q.g(_identityVerificationService, "_identityVerificationService");
        this.f26093a = _userBackend;
        this.f26094b = _identityModelStore;
        this.f26095c = _propertiesModelStore;
        this.f26096d = _subscriptionsModelStore;
        this.f26097e = _configModelStore;
        this.f26098f = _buildUserService;
        this.f26099g = _newRecordState;
        this.f26100h = _jwtTokenStore;
        this.f26101i = _identityVerificationService;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    private final p010a9.q d(p010a9.h hVar, W8.h hVar2, String str) {
        boolean z10;
        com.onesignal.user.internal.subscriptions.d dVar = (com.onesignal.user.internal.subscriptions.d) this.f26096d.i(str);
        if (dVar != null && dVar.getType() == com.onesignal.user.internal.subscriptions.g.PUSH) {
            p293vb.q qVarA = p024b9.c.f16951e.a(dVar);
            boolean zBooleanValue = ((Boolean) qVarA.a()).booleanValue();
            com.onesignal.user.internal.subscriptions.f fVar = (com.onesignal.user.internal.subscriptions.f) qVarA.b();
            if (q.b(hVar2.e(), Boolean.TRUE)) {
                Integer numH = hVar2.h();
                if ((numH != null ? numH.intValue() : 0) > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (zBooleanValue && !z10) {
                com.onesignal.debug.internal.logging.a.k("RefreshUserOperationExecutor: push subscription " + str + " diverged from server (server enabled=" + hVar2.e() + " notificationTypes=" + hVar2.h() + "; local opted-in and SUBSCRIBED). Enqueuing follow-up update-subscription op to re-assert local truth via PATCH /subscriptions/{id}.", null, 2, null);
                return new p010a9.q(hVar.getAppId(), hVar.getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f26094b.a()).getExternalId(), str, dVar.getType(), zBooleanValue, dVar.getAddress(), fVar);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x0276 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0278  */
    /* JADX WARN: Code duplicated, block: B:109:0x027b  */
    /* JADX WARN: Code duplicated, block: B:110:0x028a  */
    /* JADX WARN: Code duplicated, block: B:118:0x02be  */
    /* JADX WARN: Code duplicated, block: B:119:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:121:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:129:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x008e A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x009f A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6 A[Catch: a -> 0x003c, LOOP:0: B:29:0x00b0->B:31:0x00b6, LOOP_END, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00de A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f3 A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0108 A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x011e A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0166 A[Catch: a -> 0x003c, TRY_LEAVE, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0183  */
    /* JADX WARN: Code duplicated, block: B:55:0x0190 A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0197 A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x01a4 A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x01bc A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01bf A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01c2 A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x0204  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:98:0x024a A[Catch: a -> 0x003c, TryCatch #0 {a -> 0x003c, blocks: (B:13:0x0038, B:24:0x0076, B:26:0x008e, B:28:0x009f, B:29:0x00b0, B:31:0x00b6, B:32:0x00c8, B:34:0x00de, B:35:0x00e9, B:37:0x00f3, B:38:0x00fe, B:40:0x0108, B:41:0x0118, B:43:0x011e, B:45:0x012a, B:46:0x013d, B:47:0x0160, B:49:0x0166, B:53:0x0185, B:55:0x0190, B:58:0x019e, B:60:0x01a4, B:61:0x01a6, B:64:0x01bc, B:67:0x01c4, B:69:0x01cf, B:73:0x01da, B:76:0x01e5, B:79:0x01f0, B:82:0x01fb, B:85:0x0206, B:87:0x0211, B:88:0x0216, B:91:0x0222, B:65:0x01bf, B:66:0x01c2, B:57:0x0197, B:93:0x022a, B:95:0x0234, B:96:0x0237, B:98:0x024a, B:100:0x0253), top: B:124:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0251  */
    public final Object e(p010a9.h hVar, Ab.d dVar) {
        c cVar;
        h hVar2;
        int i10;
        W8.a aVar;
        com.onesignal.user.internal.identity.a aVar2;
        com.onesignal.user.internal.properties.a aVar3;
        String pushSubscriptionId;
        ArrayList arrayList;
        p010a9.q qVarD;
        List listE;
        com.onesignal.user.internal.subscriptions.d dVar2;
        com.onesignal.user.internal.subscriptions.d dVar3;
        String strK;
        Integer numH;
        int iB;
        com.onesignal.user.internal.subscriptions.f fVarA;
        int i11;
        com.onesignal.user.internal.subscriptions.g gVar;
        boolean z10;
        String strJ;
        String strD;
        String strB;
        String strA;
        p010a9.h hVar3 = hVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i12 = cVar.f26108e;
            if ((i12 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f26108e = i12 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        c cVar2 = cVar;
        Object objB = cVar2.f26106c;
        Object objE = Bb.b.e();
        int i13 = cVar2.f26108e;
        if (i13 != 0) {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar3 = (p010a9.h) cVar2.f26105b;
            hVar2 = (h) cVar2.f26104a;
            try {
                s.b(objB);
                aVar = (W8.a) objB;
                if (!q.b(hVar3.getOnesignalId(), ((com.onesignal.user.internal.identity.a) hVar2.f26094b.a()).getOnesignalId())) {
                    return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
                }
                aVar2 = new com.onesignal.user.internal.identity.a();
                for (Map.Entry entry : aVar.a().entrySet()) {
                    aVar2.put(entry.getKey(), entry.getValue());
                }
                aVar3 = new com.onesignal.user.internal.properties.a();
                aVar3.f1(hVar3.getOnesignalId());
                if (aVar.b().a() != null) {
                    aVar3.X0(aVar.b().a());
                }
                if (aVar.b().c() != null) {
                    aVar3.Y0(aVar.b().c());
                }
                if (aVar.b().f() != null) {
                    for (Map.Entry entry2 : aVar.b().f().entrySet()) {
                        if (entry2.getValue() != null) {
                            com.onesignal.common.modeling.f tags = aVar3.getTags();
                            Object key = entry2.getKey();
                            Object value = entry2.getValue();
                            q.d(value);
                            tags.put(key, value);
                        }
                    }
                }
                aVar3.g1(m.f23689a.a());
                pushSubscriptionId = ((com.onesignal.core.internal.config.a) hVar2.f26097e.a()).getPushSubscriptionId();
                arrayList = new ArrayList();
                qVarD = null;
                for (W8.h hVar4 : aVar.d()) {
                    dVar3 = new com.onesignal.user.internal.subscriptions.d();
                    String strF = hVar4.f();
                    q.d(strF);
                    dVar3.v0(strF);
                    strK = hVar4.k();
                    if (strK == null) {
                        strK = "";
                    }
                    dVar3.X0(strK);
                    com.onesignal.user.internal.subscriptions.f.a aVar4 = com.onesignal.user.internal.subscriptions.f.Companion;
                    numH = hVar4.h();
                    if (numH != null) {
                        iB = numH.intValue();
                    } else {
                        iB = com.onesignal.user.internal.subscriptions.f.SUBSCRIBED.b();
                    }
                    fVarA = aVar4.a(iB);
                    if (fVarA == null) {
                        fVarA = com.onesignal.user.internal.subscriptions.f.SUBSCRIBED;
                    }
                    dVar3.e1(fVarA);
                    W8.i iVarL = hVar4.l();
                    q.d(iVarL);
                    i11 = b.f26102a[iVarL.ordinal()];
                    if (i11 != 1) {
                        gVar = com.onesignal.user.internal.subscriptions.g.EMAIL;
                    } else if (i11 != 2) {
                        gVar = com.onesignal.user.internal.subscriptions.g.PUSH;
                    } else {
                        gVar = com.onesignal.user.internal.subscriptions.g.SMS;
                    }
                    dVar3.f1(gVar);
                    if (dVar3.getStatus() != com.onesignal.user.internal.subscriptions.f.UNSUBSCRIBE || dVar3.getStatus() == com.onesignal.user.internal.subscriptions.f.DISABLED_FROM_REST_API_DEFAULT_REASON) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    dVar3.c1(z10);
                    strJ = hVar4.j();
                    if (strJ == null) {
                        strJ = "";
                    }
                    dVar3.d1(strJ);
                    strD = hVar4.d();
                    if (strD == null) {
                        strD = "";
                    }
                    dVar3.a1(strD);
                    strB = hVar4.b();
                    if (strB == null) {
                        strB = "";
                    }
                    dVar3.Z0(strB);
                    strA = hVar4.a();
                    if (strA == null) {
                        strA = "";
                    }
                    dVar3.Y0(strA);
                    if (dVar3.getType() != com.onesignal.user.internal.subscriptions.g.PUSH) {
                        arrayList.add(dVar3);
                    } else if (!q.b(hVar4.f(), pushSubscriptionId) && qVarD == null) {
                        qVarD = hVar2.d(hVar3, hVar4, pushSubscriptionId);
                    }
                }
                if (pushSubscriptionId != null && (dVar2 = (com.onesignal.user.internal.subscriptions.d) hVar2.f26096d.i(pushSubscriptionId)) != null) {
                    arrayList.add(dVar2);
                }
                hVar2.f26094b.m(aVar2, "HYDRATE");
                hVar2.f26095c.m(aVar3, "HYDRATE");
                hVar2.f26096d.p(arrayList, "HYDRATE");
                U7.b bVar = U7.b.SUCCESS;
                if (qVarD != null) {
                    listE = AbstractC2399p.e(qVarD);
                } else {
                    listE = null;
                }
                return new U7.a(bVar, null, listE, null, 10, null);
            } catch (I7.a e10) {
                e = e10;
                i10 = b.f26103b[com.onesignal.common.f.f23677a.b(e.c()).ordinal()];
                if (i10 != 1) {
                    return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                }
                if (i10 != 2) {
                    return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e.b(), 6, null);
                }
                if (i10 != 3) {
                    return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                }
                if (e.c() != 404 && hVar2.f26099g.c(hVar3.getOnesignalId())) {
                    return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
                }
                List listA = hVar2.f26098f.a(hVar3.getAppId(), hVar3.getOnesignalId());
                return listA == null ? new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null) : new U7.a(U7.b.FAIL_RETRY, null, listA, e.b(), 2, null);
            }
        }
        s.b(objB);
        d dVarA = com.onesignal.user.internal.operations.impl.executors.b.a(hVar3, hVar3.getOnesignalId(), this.f26100h, this.f26101i);
        try {
            W8.d dVar4 = this.f26093a;
            String appId = hVar3.getAppId();
            String strA2 = dVarA.a();
            String strB2 = dVarA.b();
            String strC = dVarA.c();
            cVar2.f26104a = this;
            cVar2.f26105b = hVar3;
            cVar2.f26108e = 1;
            objB = dVar4.b(appId, strA2, strB2, strC, cVar2);
            if (objB == objE) {
                return objE;
            }
            hVar2 = this;
            aVar = (W8.a) objB;
            if (!q.b(hVar3.getOnesignalId(), ((com.onesignal.user.internal.identity.a) hVar2.f26094b.a()).getOnesignalId())) {
                return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
            }
            aVar2 = new com.onesignal.user.internal.identity.a();
            while (r6.hasNext()) {
                aVar2.put(entry.getKey(), entry.getValue());
            }
            aVar3 = new com.onesignal.user.internal.properties.a();
            aVar3.f1(hVar3.getOnesignalId());
            if (aVar.b().a() != null) {
                aVar3.X0(aVar.b().a());
            }
            if (aVar.b().c() != null) {
                aVar3.Y0(aVar.b().c());
            }
            if (aVar.b().f() != null) {
                while (r7.hasNext()) {
                    if (entry2.getValue() != null) {
                        com.onesignal.common.modeling.f tags2 = aVar3.getTags();
                        Object key2 = entry2.getKey();
                        Object value2 = entry2.getValue();
                        q.d(value2);
                        tags2.put(key2, value2);
                    }
                }
            }
            aVar3.g1(m.f23689a.a());
            pushSubscriptionId = ((com.onesignal.core.internal.config.a) hVar2.f26097e.a()).getPushSubscriptionId();
            arrayList = new ArrayList();
            qVarD = null;
            while (r0.hasNext()) {
                dVar3 = new com.onesignal.user.internal.subscriptions.d();
                String strF2 = hVar4.f();
                q.d(strF2);
                dVar3.v0(strF2);
                strK = hVar4.k();
                if (strK == null) {
                    strK = "";
                }
                dVar3.X0(strK);
                com.onesignal.user.internal.subscriptions.f.a aVar5 = com.onesignal.user.internal.subscriptions.f.Companion;
                numH = hVar4.h();
                if (numH != null) {
                    iB = numH.intValue();
                } else {
                    iB = com.onesignal.user.internal.subscriptions.f.SUBSCRIBED.b();
                }
                fVarA = aVar5.a(iB);
                if (fVarA == null) {
                    fVarA = com.onesignal.user.internal.subscriptions.f.SUBSCRIBED;
                }
                dVar3.e1(fVarA);
                W8.i iVarL2 = hVar4.l();
                q.d(iVarL2);
                i11 = b.f26102a[iVarL2.ordinal()];
                if (i11 != 1) {
                    gVar = com.onesignal.user.internal.subscriptions.g.EMAIL;
                } else if (i11 != 2) {
                    gVar = com.onesignal.user.internal.subscriptions.g.PUSH;
                } else {
                    gVar = com.onesignal.user.internal.subscriptions.g.SMS;
                }
                dVar3.f1(gVar);
                if (dVar3.getStatus() != com.onesignal.user.internal.subscriptions.f.UNSUBSCRIBE) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                dVar3.c1(z10);
                strJ = hVar4.j();
                if (strJ == null) {
                    strJ = "";
                }
                dVar3.d1(strJ);
                strD = hVar4.d();
                if (strD == null) {
                    strD = "";
                }
                dVar3.a1(strD);
                strB = hVar4.b();
                if (strB == null) {
                    strB = "";
                }
                dVar3.Z0(strB);
                strA = hVar4.a();
                if (strA == null) {
                    strA = "";
                }
                dVar3.Y0(strA);
                if (dVar3.getType() != com.onesignal.user.internal.subscriptions.g.PUSH) {
                    arrayList.add(dVar3);
                } else if (!q.b(hVar4.f(), pushSubscriptionId)) {
                }
            }
            if (pushSubscriptionId != null) {
                arrayList.add(dVar2);
            }
            hVar2.f26094b.m(aVar2, "HYDRATE");
            hVar2.f26095c.m(aVar3, "HYDRATE");
            hVar2.f26096d.p(arrayList, "HYDRATE");
            U7.b bVar2 = U7.b.SUCCESS;
            if (qVarD != null) {
                listE = AbstractC2399p.e(qVarD);
            } else {
                listE = null;
            }
            return new U7.a(bVar2, null, listE, null, 10, null);
        } catch (I7.a e11) {
            e = e11;
            hVar2 = this;
            i10 = b.f26103b[com.onesignal.common.f.f23677a.b(e.c()).ordinal()];
            if (i10 != 1) {
                return new U7.a(U7.b.FAIL_RETRY, null, null, e.b(), 6, null);
            }
            if (i10 != 2) {
                return new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e.b(), 6, null);
            }
            if (i10 != 3) {
                return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
            }
            if (e.c() != 404) {
            }
            List listA2 = hVar2.f26098f.a(hVar3.getAppId(), hVar3.getOnesignalId());
            if (listA2 == null) {
            }
        }
    }

    @Override // U7.d
    public Object a(List list, Ab.d dVar) throws Exception {
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "RefreshUserOperationExecutor(operation: " + list + ')');
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!(((U7.f) it.next()) instanceof p010a9.h)) {
                    throw new Exception("Unrecognized operation(s)! Attempted operations:\n" + list);
                }
            }
        }
        U7.f fVar = (U7.f) AbstractC2399p.c0(list);
        if (fVar instanceof p010a9.h) {
            return e((p010a9.h) fVar, dVar);
        }
        throw new Exception("Unrecognized operation: " + fVar);
    }

    @Override // U7.d
    public List b() {
        return AbstractC2399p.e("refresh-user");
    }
}
