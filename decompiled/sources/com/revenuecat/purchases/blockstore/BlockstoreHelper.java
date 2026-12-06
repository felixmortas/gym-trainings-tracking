package com.revenuecat.purchases.blockstore;

import Ab.d;
import Ab.i;
import M5.c;
import M5.e;
import Rb.C0867d;
import Tb.AbstractC0932i;
import Tb.J;
import Tb.K;
import Tb.R0;
import Tb.Y;
import android.content.Context;
import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.LogHandler;
import com.revenuecat.purchases.LogLevel;
import com.revenuecat.purchases.common.Config;
import com.revenuecat.purchases.common.LogWrapperKt;
import com.revenuecat.purchases.identity.IdentityManager;
import java.util.Map;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p197o6.AbstractC2263i;
import p197o6.InterfaceC2259e;
import p197o6.InterfaceC2260f;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class BlockstoreHelper {

    @Deprecated
    public static final int BLOCKSTORE_MAX_ENTRIES = 16;

    @Deprecated
    public static final String BLOCKSTORE_USER_ID_KEY = "com.revenuecat.purchases.app_user_id";
    private static final Companion Companion = new Companion(null);
    private final M5.b blockstoreClient;
    private final IdentityManager identityManager;
    private final J ioScope;
    private final J mainScope;

    /* JADX INFO: Access modifiers changed from: private */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final M5.b initializeBlockstoreClient(Context applicationContext) {
            q.g(applicationContext, "applicationContext");
            try {
                return M5.a.a(applicationContext);
            } catch (NoClassDefFoundError e10) {
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Cannot find Blockstore at runtime. Disabling automatic backups.", e10);
                return null;
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.blockstore.BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1, reason: invalid class name */
    @f(c = "com.revenuecat.purchases.blockstore.BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$1", f = "BlockstoreHelper.kt", l = {87, 100}, m = "invokeSuspend")
    static final class AnonymousClass1 extends l implements Function2 {
        final /* synthetic */ Function0 $callback;
        final /* synthetic */ String $currentUserId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Function0 function0, d dVar) {
            super(2, dVar);
            this.$currentUserId = str;
            this.$callback = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return BlockstoreHelper.this.new AnonymousClass1(this.$currentUserId, this.$callback, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((AnonymousClass1) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00a9, code lost:
        
            if (r8.aliasCurrentUserIdTo(r1, r7) == r0) goto L36;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 285
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.revenuecat.purchases.blockstore.BlockstoreHelper.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.blockstore.BlockstoreHelper$clearUserIdBackupIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.revenuecat.purchases.blockstore.BlockstoreHelper$clearUserIdBackupIfNeeded$1", f = "BlockstoreHelper.kt", l = {}, m = "invokeSuspend")
    static final class C18671 extends l implements Function2 {
        final /* synthetic */ M5.b $blockstoreClient;
        final /* synthetic */ Function0 $callback;
        final /* synthetic */ c $request;
        int label;

        /* JADX INFO: renamed from: com.revenuecat.purchases.blockstore.BlockstoreHelper$clearUserIdBackupIfNeeded$1$1, reason: invalid class name and collision with other inner class name */
        static final class C04981 extends r implements Function1 {
            final /* synthetic */ Function0 $callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C04981(Function0 function0) {
                super(1);
                this.$callback = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return H.f36859a;
            }

            public final void invoke(Boolean bool) {
                LogLevel logLevel = LogLevel.DEBUG;
                LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                    currentLogHandler.d("[Purchases] - " + logLevel.name(), "Block store cached UserID cleared if any");
                }
                this.$callback.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18671(M5.b bVar, c cVar, Function0 function0, d dVar) {
            super(2, dVar);
            this.$blockstoreClient = bVar;
            this.$request = cVar;
            this.$callback = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(Function0 function0, Exception exc) {
            LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Tried to clear Block store cached UserID but failed: " + exc.getMessage(), exc);
            function0.invoke();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return new C18671(this.$blockstoreClient, this.$request, this.$callback, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((C18671) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            AbstractC2263i abstractC2263iB = this.$blockstoreClient.b(this.$request);
            final C04981 c04981 = new C04981(this.$callback);
            AbstractC2263i abstractC2263iG = abstractC2263iB.g(new InterfaceC2260f() { // from class: com.revenuecat.purchases.blockstore.a
                @Override // p197o6.InterfaceC2260f
                public final void onSuccess(Object obj2) {
                    c04981.invoke(obj2);
                }
            });
            final Function0 function0 = this.$callback;
            abstractC2263iG.e(new InterfaceC2259e() { // from class: com.revenuecat.purchases.blockstore.b
                @Override // p197o6.InterfaceC2259e
                public final void onFailure(Exception exc) {
                    BlockstoreHelper.C18671.invokeSuspend$lambda$2(function0, exc);
                }
            });
            return H.f36859a;
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.blockstore.BlockstoreHelper$storeUserIdIfNeeded$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.revenuecat.purchases.blockstore.BlockstoreHelper$storeUserIdIfNeeded$1", f = "BlockstoreHelper.kt", l = {61, 67}, m = "invokeSuspend")
    static final class C18681 extends l implements Function2 {
        final /* synthetic */ String $currentUserId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18681(String str, d dVar) {
            super(2, dVar);
            this.$currentUserId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final d create(Object obj, d dVar) {
            return BlockstoreHelper.this.new C18681(this.$currentUserId, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, d dVar) {
            return ((C18681) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x003e, code lost:
        
            if (r1.storeUserIdIfNeeded(r6, r4, r5) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r5.label
                java.lang.String r2 = "[Purchases] - ERROR"
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L1e
                if (r1 != r3) goto L16
                p293vb.s.b(r6)     // Catch: java.lang.Exception -> L14
                goto L5d
            L14:
                r6 = move-exception
                goto L41
            L16:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1e:
                p293vb.s.b(r6)     // Catch: java.lang.Exception -> L22
                goto L32
            L22:
                r6 = move-exception
                goto L60
            L24:
                p293vb.s.b(r6)
                com.revenuecat.purchases.blockstore.BlockstoreHelper r6 = com.revenuecat.purchases.blockstore.BlockstoreHelper.this     // Catch: java.lang.Exception -> L22
                r5.label = r4     // Catch: java.lang.Exception -> L22
                java.lang.Object r6 = com.revenuecat.purchases.blockstore.BlockstoreHelper.access$getBlockstoreData(r6, r5)     // Catch: java.lang.Exception -> L22
                if (r6 != r0) goto L32
                goto L40
            L32:
                java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Exception -> L22
                com.revenuecat.purchases.blockstore.BlockstoreHelper r1 = com.revenuecat.purchases.blockstore.BlockstoreHelper.this     // Catch: java.lang.Exception -> L14
                java.lang.String r4 = r5.$currentUserId     // Catch: java.lang.Exception -> L14
                r5.label = r3     // Catch: java.lang.Exception -> L14
                java.lang.Object r6 = com.revenuecat.purchases.blockstore.BlockstoreHelper.access$storeUserIdIfNeeded(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L14
                if (r6 != r0) goto L5d
            L40:
                return r0
            L41:
                com.revenuecat.purchases.LogHandler r0 = com.revenuecat.purchases.common.LogWrapperKt.getCurrentLogHandler()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r3 = "Failed to store user Id in Block store: "
                r1.append(r3)
                java.lang.String r3 = r6.getMessage()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.e(r2, r1, r6)
            L5d:
                vb.H r6 = p293vb.H.f36859a
                return r6
            L60:
                com.revenuecat.purchases.LogHandler r0 = com.revenuecat.purchases.common.LogWrapperKt.getCurrentLogHandler()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r3 = "Failed to retrieve Block store data. Will not store userId. Error: "
                r1.append(r3)
                java.lang.String r3 = r6.getMessage()
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r0.e(r2, r1, r6)
                vb.H r6 = p293vb.H.f36859a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.revenuecat.purchases.blockstore.BlockstoreHelper.C18681.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public BlockstoreHelper(Context applicationContext, IdentityManager identityManager, M5.b bVar, J ioScope, J mainScope) {
        q.g(applicationContext, "applicationContext");
        q.g(identityManager, "identityManager");
        q.g(ioScope, "ioScope");
        q.g(mainScope, "mainScope");
        this.identityManager = identityManager;
        this.blockstoreClient = bVar;
        this.ioScope = ioScope;
        this.mainScope = mainScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(BlockstoreHelper blockstoreHelper, Function0 function0) {
        AbstractC0932i.d(blockstoreHelper.mainScope, null, null, new BlockstoreHelper$aliasCurrentAndStoredUserIdsIfNeeded$callCompletion$1(function0, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getBlockstoreData(d dVar) throws Throwable {
        M5.b bVar = this.blockstoreClient;
        if (bVar == null) {
            return L.h();
        }
        M5.d dVarA = new M5.d.a().b(true).a();
        q.f(dVarA, "Builder()\n            .s…rue)\n            .build()");
        final i iVar = new i(Bb.b.c(dVar));
        bVar.c(dVarA).g(new BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0(new BlockstoreHelper$getBlockstoreData$2$1(iVar))).e(new InterfaceC2259e() { // from class: com.revenuecat.purchases.blockstore.BlockstoreHelper$getBlockstoreData$2$2
            @Override // p197o6.InterfaceC2259e
            public final void onFailure(Exception it) {
                q.g(it, "it");
                d dVar2 = iVar;
                vb.r.a aVar = p293vb.r.f36884b;
                dVar2.resumeWith(p293vb.r.b(s.a(it)));
            }
        });
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            h.c(dVar);
        }
        return objA;
    }

    public final void aliasCurrentAndStoredUserIdsIfNeeded(Function0 callback) {
        q.g(callback, "callback");
        String currentAppUserID = this.identityManager.getCurrentAppUserID();
        if (IdentityManager.Companion.isUserIDAnonymous(currentAppUserID)) {
            AbstractC0932i.d(this.ioScope, null, null, new AnonymousClass1(currentAppUserID, callback, null), 3, null);
        } else {
            aliasCurrentAndStoredUserIdsIfNeeded$callCompletion(this, callback);
        }
    }

    public final void clearUserIdBackupIfNeeded(Function0 callback) {
        q.g(callback, "callback");
        M5.b bVar = this.blockstoreClient;
        if (bVar == null) {
            callback.invoke();
            return;
        }
        c cVarA = new c.a().b(AbstractC2399p.e(BLOCKSTORE_USER_ID_KEY)).a();
        q.f(cVarA, "Builder()\n            .s…EY))\n            .build()");
        AbstractC0932i.d(this.ioScope, null, null, new C18671(bVar, cVarA, callback, null), 3, null);
    }

    public final void storeUserIdIfNeeded(CustomerInfo customerInfo) {
        q.g(customerInfo, "customerInfo");
        if (this.blockstoreClient == null) {
            return;
        }
        String currentAppUserID = this.identityManager.getCurrentAppUserID();
        if (!IdentityManager.Companion.isUserIDAnonymous(currentAppUserID) || customerInfo.getAllPurchasedProductIds().isEmpty()) {
            return;
        }
        AbstractC0932i.d(this.ioScope, null, null, new C18681(currentAppUserID, null), 3, null);
    }

    public /* synthetic */ BlockstoreHelper(Context context, IdentityManager identityManager, M5.b bVar, J j10, J j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, identityManager, (i10 & 4) != 0 ? Companion.initializeBlockstoreClient(context) : bVar, (i10 & 8) != 0 ? K.a(R0.b(null, 1, null).i0(Y.b().r1(1))) : j10, (i10 & 16) != 0 ? K.a(R0.b(null, 1, null).i0(Y.c())) : j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object storeUserIdIfNeeded(Map<String, ? extends e.a> map, String str, d dVar) throws Throwable {
        M5.b bVar = this.blockstoreClient;
        if (bVar == null) {
            return H.f36859a;
        }
        if (map.get(BLOCKSTORE_USER_ID_KEY) != null) {
            LogLevel logLevel = LogLevel.DEBUG;
            LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
            if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                currentLogHandler.d("[Purchases] - " + logLevel.name(), "Block store: Not storing user id since there is one already present.");
            }
            return H.f36859a;
        }
        if (map.size() >= 16) {
            LogLevel logLevel2 = LogLevel.DEBUG;
            LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
            if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                currentLogHandler2.d("[Purchases] - " + logLevel2.name(), "Block store: Not storing user id since block store is already full.");
            }
            return H.f36859a;
        }
        LogLevel logLevel3 = LogLevel.DEBUG;
        LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
        if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
            currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "Block store: Storing UserID: " + str + " in Block store.");
        }
        M5.f.a aVar = new M5.f.a();
        byte[] bytes = str.getBytes(C0867d.f6524b);
        q.f(bytes, "getBytes(...)");
        M5.f fVarA = aVar.b(bytes).c(BLOCKSTORE_USER_ID_KEY).d(true).a();
        q.f(fVarA, "Builder()\n            .s…rue)\n            .build()");
        final i iVar = new i(Bb.b.c(dVar));
        bVar.a(fVarA).g(new BlockstoreHelper$sam$com_google_android_gms_tasks_OnSuccessListener$0(new BlockstoreHelper$storeUserIdIfNeeded$6$1(iVar, str))).e(new InterfaceC2259e() { // from class: com.revenuecat.purchases.blockstore.BlockstoreHelper$storeUserIdIfNeeded$6$2
            @Override // p197o6.InterfaceC2259e
            public final void onFailure(Exception it) {
                q.g(it, "it");
                d dVar2 = iVar;
                vb.r.a aVar2 = p293vb.r.f36884b;
                dVar2.resumeWith(p293vb.r.b(s.a(it)));
            }
        });
        Object objA = iVar.a();
        if (objA == Bb.b.e()) {
            h.c(dVar);
        }
        return objA == Bb.b.e() ? objA : H.f36859a;
    }
}
