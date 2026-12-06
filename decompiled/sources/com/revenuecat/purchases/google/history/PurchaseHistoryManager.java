package com.revenuecat.purchases.google.history;

import Bb.b;
import Tb.AbstractC0961x;
import Tb.AbstractC0964y0;
import Tb.C0942n;
import Tb.InterfaceC0940m;
import Tb.InterfaceC0956u0;
import Tb.InterfaceC0957v;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.android.vending.billing.IInAppBillingService;
import com.revenuecat.purchases.LogHandler;
import com.revenuecat.purchases.LogLevel;
import com.revenuecat.purchases.ProductType;
import com.revenuecat.purchases.common.Config;
import com.revenuecat.purchases.common.LogWrapperKt;
import com.revenuecat.purchases.google.ErrorsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2193o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p041cc.a;
import p041cc.c;
import p293vb.H;
import p293vb.r;
import p293vb.s;
import p293vb.w;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class PurchaseHistoryManager {
    public static final Companion Companion = new Companion(null);
    private static final int MAX_PAGINATION_PAGES = 50;
    private IInAppBillingService billingService;
    private InterfaceC0957v connectDeferred;
    private final Context context;
    private final a operationsMutex;
    private final Map<String, InterfaceC0957v> queryDeferreds;
    private ServiceConnection serviceConnection;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.google.history.PurchaseHistoryManager$connect$1, reason: invalid class name */
    @f(c = "com.revenuecat.purchases.google.history.PurchaseHistoryManager", f = "PurchaseHistoryManager.kt", l = {347, 374, 379, 347, 347}, m = "connect")
    static final class AnonymousClass1 extends d {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            return PurchaseHistoryManager.this.connect(this);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.google.history.PurchaseHistoryManager$disconnect$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.revenuecat.purchases.google.history.PurchaseHistoryManager", f = "PurchaseHistoryManager.kt", l = {346}, m = "disconnect")
    static final class C18991 extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C18991(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            return PurchaseHistoryManager.this.disconnect(this);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.google.history.PurchaseHistoryManager$queryAllPurchaseHistory$1, reason: invalid class name and case insensitive filesystem */
    @f(c = "com.revenuecat.purchases.google.history.PurchaseHistoryManager", f = "PurchaseHistoryManager.kt", l = {355, 382, 355, 355}, m = "queryAllPurchaseHistory")
    static final class C19001 extends d {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C19001(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= androidx.customview.widget.a.INVALID_ID;
            return PurchaseHistoryManager.this.queryAllPurchaseHistory(null, this);
        }
    }

    public PurchaseHistoryManager(Context context) {
        q.g(context, "context");
        this.context = context;
        this.operationsMutex = c.b(false, 1, null);
        this.queryDeferreds = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanup() {
        InterfaceC0957v interfaceC0957v = this.connectDeferred;
        if (interfaceC0957v != null) {
            InterfaceC0956u0.a.a(interfaceC0957v, null, 1, null);
        }
        Iterator<Map.Entry<String, InterfaceC0957v>> it = this.queryDeferreds.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC0956u0.a.a(it.next().getValue(), null, 1, null);
        }
        ServiceConnection serviceConnection = this.serviceConnection;
        if (serviceConnection != null) {
            try {
                this.context.unbindService(serviceConnection);
                LogLevel logLevel = LogLevel.DEBUG;
                LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                    currentLogHandler.d("[Purchases] - " + logLevel.name(), "AIDL Billing service disconnected");
                }
            } catch (Throwable th) {
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error disconnecting from AIDL Billing service", th);
            }
        }
        this.billingService = null;
        this.serviceConnection = null;
        this.connectDeferred = null;
        this.queryDeferreds.clear();
    }

    private final <T> Object getOrExecute(Function0 function0, Function1 function1, String str, boolean z10, Function1 function2, Ab.d dVar) {
        p293vb.q qVarA;
        a aVar = this.operationsMutex;
        AbstractC2193o.c(0);
        aVar.a(null, dVar);
        AbstractC2193o.c(1);
        try {
            InterfaceC0957v interfaceC0957v = (InterfaceC0957v) function0.invoke();
            if (interfaceC0957v != null) {
                if (interfaceC0957v.isCompleted()) {
                    LogLevel logLevel = LogLevel.DEBUG;
                    LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                        currentLogHandler.d("[Purchases] - " + logLevel.name(), str + " (already completed)");
                        H h10 = H.f36859a;
                    }
                } else {
                    LogLevel logLevel2 = LogLevel.DEBUG;
                    LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                        currentLogHandler2.d("[Purchases] - " + logLevel2.name(), str);
                        H h11 = H.f36859a;
                    }
                }
                qVarA = w.a(interfaceC0957v, Boolean.FALSE);
            } else {
                InterfaceC0957v interfaceC0957vB = AbstractC0961x.b(null, 1, null);
                function1.invoke(interfaceC0957vB);
                qVarA = w.a(interfaceC0957vB, Boolean.TRUE);
            }
            AbstractC2193o.b(1);
            aVar.c(null);
            AbstractC2193o.a(1);
            InterfaceC0957v interfaceC0957v2 = (InterfaceC0957v) qVarA.a();
            try {
                if (!((Boolean) qVarA.b()).booleanValue()) {
                    AbstractC2193o.c(0);
                    Object objV = interfaceC0957v2.v(dVar);
                    AbstractC2193o.c(1);
                    return objV;
                }
                try {
                    try {
                        Object objInvoke = function2.invoke(dVar);
                        interfaceC0957v2.b0(objInvoke);
                        AbstractC2193o.b(1);
                        if (z10) {
                            a aVar2 = this.operationsMutex;
                            AbstractC2193o.c(0);
                            aVar2.a(null, dVar);
                            AbstractC2193o.c(1);
                            try {
                                function1.invoke(null);
                                H h12 = H.f36859a;
                                AbstractC2193o.b(1);
                                aVar2.c(null);
                                AbstractC2193o.a(1);
                            } catch (Throwable th) {
                                AbstractC2193o.b(1);
                                aVar2.c(null);
                                AbstractC2193o.a(1);
                                throw th;
                            }
                        }
                        AbstractC2193o.a(1);
                        return objInvoke;
                    } catch (CancellationException e10) {
                        InterfaceC0956u0.a.a(interfaceC0957v2, null, 1, null);
                        throw e10;
                    }
                } catch (Throwable th2) {
                    interfaceC0957v2.a0(th2);
                    throw th2;
                }
            } catch (Throwable th3) {
                AbstractC2193o.b(1);
                if (z10) {
                    a aVar3 = this.operationsMutex;
                    AbstractC2193o.c(0);
                    aVar3.a(null, dVar);
                    AbstractC2193o.c(1);
                    try {
                        function1.invoke(null);
                        H h13 = H.f36859a;
                        AbstractC2193o.b(1);
                        aVar3.c(null);
                        AbstractC2193o.a(1);
                    } catch (Throwable th4) {
                        AbstractC2193o.b(1);
                        aVar3.c(null);
                        AbstractC2193o.a(1);
                        throw th4;
                    }
                }
                AbstractC2193o.a(1);
                throw th3;
            }
        } catch (Throwable th5) {
            AbstractC2193o.b(1);
            aVar.c(null);
            AbstractC2193o.a(1);
            throw th5;
        }
    }

    static /* synthetic */ Object getOrExecute$default(PurchaseHistoryManager purchaseHistoryManager, Function0 function0, Function1 function1, String str, boolean z10, Function1 function2, Ab.d dVar, int i10, Object obj) {
        p293vb.q qVarA;
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        a aVar = purchaseHistoryManager.operationsMutex;
        AbstractC2193o.c(0);
        aVar.a(null, dVar);
        AbstractC2193o.c(1);
        try {
            InterfaceC0957v interfaceC0957v = (InterfaceC0957v) function0.invoke();
            if (interfaceC0957v != null) {
                if (interfaceC0957v.isCompleted()) {
                    LogLevel logLevel = LogLevel.DEBUG;
                    LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                        currentLogHandler.d("[Purchases] - " + logLevel.name(), str + " (already completed)");
                    }
                } else {
                    LogLevel logLevel2 = LogLevel.DEBUG;
                    LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                        currentLogHandler2.d("[Purchases] - " + logLevel2.name(), str);
                    }
                }
                qVarA = w.a(interfaceC0957v, Boolean.FALSE);
            } else {
                InterfaceC0957v interfaceC0957vB = AbstractC0961x.b(null, 1, null);
                function1.invoke(interfaceC0957vB);
                qVarA = w.a(interfaceC0957vB, Boolean.TRUE);
            }
            AbstractC2193o.b(1);
            aVar.c(null);
            AbstractC2193o.a(1);
            InterfaceC0957v interfaceC0957v2 = (InterfaceC0957v) qVarA.a();
            try {
                if (!((Boolean) qVarA.b()).booleanValue()) {
                    AbstractC2193o.c(0);
                    Object objV = interfaceC0957v2.v(dVar);
                    AbstractC2193o.c(1);
                    return objV;
                }
                try {
                    AbstractC2193o.c(0);
                    Object objInvoke = function2.invoke(dVar);
                    AbstractC2193o.c(1);
                    interfaceC0957v2.b0(objInvoke);
                    AbstractC2193o.b(1);
                    if (z10) {
                        a aVar2 = purchaseHistoryManager.operationsMutex;
                        AbstractC2193o.c(0);
                        aVar2.a(null, dVar);
                        AbstractC2193o.c(1);
                        try {
                            function1.invoke(null);
                            H h10 = H.f36859a;
                            AbstractC2193o.b(1);
                            aVar2.c(null);
                            AbstractC2193o.a(1);
                        } catch (Throwable th) {
                            AbstractC2193o.b(1);
                            aVar2.c(null);
                            AbstractC2193o.a(1);
                            throw th;
                        }
                    }
                    AbstractC2193o.a(1);
                    return objInvoke;
                } catch (CancellationException e10) {
                    InterfaceC0956u0.a.a(interfaceC0957v2, null, 1, null);
                    throw e10;
                } catch (Throwable th2) {
                    interfaceC0957v2.a0(th2);
                    throw th2;
                }
            } catch (Throwable th3) {
                AbstractC2193o.b(1);
                if (z10) {
                    a aVar3 = purchaseHistoryManager.operationsMutex;
                    AbstractC2193o.c(0);
                    aVar3.a(null, dVar);
                    AbstractC2193o.c(1);
                    try {
                        function1.invoke(null);
                        H h11 = H.f36859a;
                        AbstractC2193o.b(1);
                        aVar3.c(null);
                        AbstractC2193o.a(1);
                    } catch (Throwable th4) {
                        AbstractC2193o.b(1);
                        aVar3.c(null);
                        AbstractC2193o.a(1);
                        throw th4;
                    }
                }
                AbstractC2193o.a(1);
                throw th3;
            }
        } catch (Throwable th5) {
            AbstractC2193o.b(1);
            aVar.c(null);
            AbstractC2193o.a(1);
            throw th5;
        }
    }

    private final PurchaseHistoryResult parseResponse(Bundle bundle) {
        PurchaseHistoryRecord purchaseHistoryRecord;
        int i10 = bundle.getInt(BillingConstants.RESPONSE_CODE, -1);
        if (i10 != 0) {
            LogLevel logLevel = LogLevel.WARN;
            LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
            if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                currentLogHandler.w("[Purchases] - " + logLevel.name(), "Purchase history query returned non-OK response: " + ErrorsKt.getBillingResponseCodeName(i10));
            }
            return new PurchaseHistoryResult(i10, AbstractC2399p.k(), null);
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(BillingConstants.INAPP_PURCHASE_DATA_LIST);
        if (stringArrayList == null) {
            stringArrayList = new ArrayList<>();
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList(BillingConstants.INAPP_DATA_SIGNATURE_LIST);
        if (stringArrayList2 == null) {
            stringArrayList2 = new ArrayList<>();
        }
        String string = bundle.getString(BillingConstants.INAPP_CONTINUATION_TOKEN);
        List<p293vb.q> listK0 = AbstractC2399p.K0(stringArrayList, stringArrayList2);
        ArrayList arrayList = new ArrayList();
        for (p293vb.q qVar : listK0) {
            String purchaseJson = (String) qVar.a();
            String signature = (String) qVar.b();
            PurchaseData.Companion companion = PurchaseData.Companion;
            q.f(purchaseJson, "purchaseJson");
            PurchaseData purchaseDataFromJson = companion.fromJson(purchaseJson);
            if (purchaseDataFromJson != null) {
                q.f(signature, "signature");
                purchaseHistoryRecord = new PurchaseHistoryRecord(purchaseDataFromJson, signature, purchaseJson);
            } else {
                LogLevel logLevel2 = LogLevel.WARN;
                LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                    currentLogHandler2.w("[Purchases] - " + logLevel2.name(), "Failed to parse purchase data: " + purchaseJson);
                }
                purchaseHistoryRecord = null;
            }
            if (purchaseHistoryRecord != null) {
                arrayList.add(purchaseHistoryRecord);
            }
        }
        LogLevel logLevel3 = LogLevel.DEBUG;
        LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
        if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
            currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "Parsed " + arrayList.size() + " purchase history records from AIDL.");
        }
        return new PurchaseHistoryResult(i10, arrayList, string);
    }

    public static /* synthetic */ Object queryAllPurchaseHistory$default(PurchaseHistoryManager purchaseHistoryManager, String str, Ab.d dVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "inapp";
        }
        return purchaseHistoryManager.queryAllPurchaseHistory(str, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PurchaseHistoryResult queryPurchaseHistory(String str, String str2) {
        if (this.billingService == null) {
            return new PurchaseHistoryResult(2, AbstractC2399p.k(), null);
        }
        try {
            Bundle bundle = new Bundle();
            LogLevel logLevel = LogLevel.DEBUG;
            LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
            if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                currentLogHandler.d("[Purchases] - " + logLevel.name(), "Calling getPurchaseHistory via AIDL with API version 7, type=" + str);
            }
            IInAppBillingService iInAppBillingService = this.billingService;
            q.d(iInAppBillingService);
            Bundle response = iInAppBillingService.getPurchaseHistory(7, this.context.getPackageName(), str, str2, bundle);
            q.f(response, "response");
            return parseResponse(response);
        } catch (Throwable th) {
            LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error querying purchase history via AIDL", th);
            return new PurchaseHistoryResult(6, AbstractC2399p.k(), null);
        }
    }

    static /* synthetic */ PurchaseHistoryResult queryPurchaseHistory$default(PurchaseHistoryManager purchaseHistoryManager, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "inapp";
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return purchaseHistoryManager.queryPurchaseHistory(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0205  */
    /* JADX WARN: Code duplicated, block: B:77:0x021b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x022c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object connect(Ab.d dVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        a aVar;
        Throwable th;
        PurchaseHistoryManager purchaseHistoryManager;
        a aVar2;
        String str;
        final PurchaseHistoryManager purchaseHistoryManager2;
        PurchaseHistoryManager purchaseHistoryManager3;
        int i10;
        p293vb.q qVarA;
        InterfaceC0957v interfaceC0957v;
        int i11;
        PurchaseHistoryManager purchaseHistoryManager4;
        a aVar3;
        Object obj;
        PurchaseHistoryManager purchaseHistoryManager5;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i12 = anonymousClass1.label;
            if ((i12 & androidx.customview.widget.a.INVALID_ID) != 0) {
                anonymousClass1.label = i12 - androidx.customview.widget.a.INVALID_ID;
            } else {
                anonymousClass1 = new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(dVar);
        }
        Object objY = anonymousClass1.result;
        Object objE = b.e();
        int i13 = anonymousClass1.label;
        try {
            try {
                if (i13 == 0) {
                    s.b(objY);
                    aVar2 = this.operationsMutex;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = this;
                    str = "Connection already in progress or completed, hooking into existing operation";
                    anonymousClass1.L$2 = "Connection already in progress or completed, hooking into existing operation";
                    anonymousClass1.L$3 = aVar2;
                    anonymousClass1.I$0 = 0;
                    anonymousClass1.label = 1;
                    if (aVar2.a(null, anonymousClass1) != objE) {
                        purchaseHistoryManager2 = this;
                        purchaseHistoryManager3 = purchaseHistoryManager2;
                        i10 = 0;
                    }
                    return objE;
                }
                if (i13 != 1) {
                    if (i13 == 2) {
                        s.b(objY);
                        return objY;
                    }
                    if (i13 == 3) {
                        i11 = anonymousClass1.I$0;
                        interfaceC0957v = (InterfaceC0957v) anonymousClass1.L$2;
                        purchaseHistoryManager4 = (PurchaseHistoryManager) anonymousClass1.L$1;
                        PurchaseHistoryManager purchaseHistoryManager6 = (PurchaseHistoryManager) anonymousClass1.L$0;
                        try {
                            s.b(objY);
                            purchaseHistoryManager2 = purchaseHistoryManager6;
                            try {
                                interfaceC0957v.b0(objY);
                                if (i11 != 0) {
                                    return objY;
                                }
                                aVar3 = purchaseHistoryManager4.operationsMutex;
                                anonymousClass1.L$0 = purchaseHistoryManager2;
                                anonymousClass1.L$1 = objY;
                                anonymousClass1.L$2 = aVar3;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 4;
                                if (aVar3.a(null, anonymousClass1) != objE) {
                                    obj = objY;
                                    purchaseHistoryManager5 = purchaseHistoryManager2;
                                }
                                return objE;
                            } catch (CancellationException e10) {
                                e = e10;
                                InterfaceC0956u0.a.a(interfaceC0957v, null, 1, null);
                                throw e;
                            } catch (Throwable th2) {
                                th = th2;
                                interfaceC0957v.a0(th);
                                throw th;
                            }
                        } catch (CancellationException e11) {
                            e = e11;
                            InterfaceC0956u0.a.a(interfaceC0957v, null, 1, null);
                            throw e;
                        } catch (Throwable th3) {
                            th = th3;
                            interfaceC0957v.a0(th);
                            throw th;
                        }
                    }
                    if (i13 != 4) {
                        if (i13 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar = (a) anonymousClass1.L$2;
                        th = (Throwable) anonymousClass1.L$1;
                        PurchaseHistoryManager purchaseHistoryManager7 = (PurchaseHistoryManager) anonymousClass1.L$0;
                        s.b(objY);
                        purchaseHistoryManager = purchaseHistoryManager7;
                        try {
                            purchaseHistoryManager.connectDeferred = null;
                            H h10 = H.f36859a;
                            throw th;
                        } finally {
                            aVar.c(null);
                        }
                    }
                    aVar3 = (a) anonymousClass1.L$2;
                    obj = anonymousClass1.L$1;
                    purchaseHistoryManager5 = (PurchaseHistoryManager) anonymousClass1.L$0;
                    s.b(objY);
                    try {
                        purchaseHistoryManager5.connectDeferred = null;
                        H h11 = H.f36859a;
                        return obj;
                    } finally {
                        aVar3.c(null);
                    }
                }
                i10 = anonymousClass1.I$0;
                aVar2 = (a) anonymousClass1.L$3;
                str = (String) anonymousClass1.L$2;
                purchaseHistoryManager3 = (PurchaseHistoryManager) anonymousClass1.L$1;
                purchaseHistoryManager2 = (PurchaseHistoryManager) anonymousClass1.L$0;
                s.b(objY);
                InterfaceC0957v interfaceC0957v2 = purchaseHistoryManager2.connectDeferred;
                if (interfaceC0957v2 != null) {
                    if (interfaceC0957v2.isCompleted()) {
                        LogLevel logLevel = LogLevel.DEBUG;
                        LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                        if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                            currentLogHandler.d("[Purchases] - " + logLevel.name(), str + " (already completed)");
                        }
                    } else {
                        LogLevel logLevel2 = LogLevel.DEBUG;
                        LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                        if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                            currentLogHandler2.d("[Purchases] - " + logLevel2.name(), str);
                        }
                    }
                    qVarA = w.a(interfaceC0957v2, kotlin.coroutines.jvm.internal.b.a(false));
                } else {
                    InterfaceC0957v interfaceC0957vB = AbstractC0961x.b(null, 1, null);
                    purchaseHistoryManager2.connectDeferred = interfaceC0957vB;
                    qVarA = w.a(interfaceC0957vB, kotlin.coroutines.jvm.internal.b.a(true));
                }
                aVar2.c(null);
                InterfaceC0957v interfaceC0957v3 = (InterfaceC0957v) qVarA.a();
                if (((Boolean) qVarA.b()).booleanValue()) {
                    try {
                        anonymousClass1.L$0 = purchaseHistoryManager2;
                        anonymousClass1.L$1 = purchaseHistoryManager3;
                        anonymousClass1.L$2 = interfaceC0957v3;
                        anonymousClass1.L$3 = anonymousClass1;
                        anonymousClass1.I$0 = i10;
                        anonymousClass1.label = 3;
                        final C0942n c0942n = new C0942n(b.c(anonymousClass1), 1);
                        c0942n.B();
                        ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.revenuecat.purchases.google.history.PurchaseHistoryManager$connect$4$1$connection$1
                            @Override // android.content.ServiceConnection
                            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                                LogLevel logLevel3 = LogLevel.DEBUG;
                                LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                                Config config = Config.INSTANCE;
                                if (config.getLogLevel().compareTo(logLevel3) <= 0) {
                                    currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "AIDL Billing service connected");
                                }
                                if (c0942n.b()) {
                                    purchaseHistoryManager2.billingService = IInAppBillingService.Stub.asInterface(iBinder);
                                    purchaseHistoryManager2.serviceConnection = this;
                                    InterfaceC0940m interfaceC0940m = c0942n;
                                    r.a aVar4 = r.f36884b;
                                    interfaceC0940m.resumeWith(r.b(Boolean.TRUE));
                                    return;
                                }
                                LogHandler currentLogHandler4 = LogWrapperKt.getCurrentLogHandler();
                                if (config.getLogLevel().compareTo(logLevel3) <= 0) {
                                    currentLogHandler4.d("[Purchases] - " + logLevel3.name(), "AIDL Billing service connected after cancellation, cleaning up");
                                }
                                purchaseHistoryManager2.cleanup();
                            }

                            @Override // android.content.ServiceConnection
                            public void onServiceDisconnected(ComponentName componentName) {
                                LogLevel logLevel3 = LogLevel.DEBUG;
                                LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                                if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                                    currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "AIDL Billing service disconnected");
                                }
                                purchaseHistoryManager2.cleanup();
                            }
                        };
                        c0942n.f(new PurchaseHistoryManager$connect$4$1$1(purchaseHistoryManager2));
                        try {
                            Intent intent = new Intent(BillingConstants.BILLING_SERVICE_ACTION);
                            intent.setPackage(BillingConstants.VENDING_PACKAGE);
                            if (!purchaseHistoryManager2.context.bindService(intent, serviceConnection, 1)) {
                                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Failed to bind to AIDL billing service", null);
                                r.a aVar4 = r.f36884b;
                                c0942n.resumeWith(r.b(s.a(new Exception("Failed to bind to Google Play billing service"))));
                            }
                        } catch (Throwable th4) {
                            LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error binding to AIDL billing service", th4);
                            r.a aVar5 = r.f36884b;
                            c0942n.resumeWith(r.b(s.a(th4)));
                        }
                        objY = c0942n.y();
                        if (objY == b.e()) {
                            h.c(anonymousClass1);
                        }
                        if (objY != objE) {
                            i11 = i10;
                            interfaceC0957v = interfaceC0957v3;
                            purchaseHistoryManager4 = purchaseHistoryManager3;
                            interfaceC0957v.b0(objY);
                            if (i11 != 0) {
                                return objY;
                            }
                            aVar3 = purchaseHistoryManager4.operationsMutex;
                            anonymousClass1.L$0 = purchaseHistoryManager2;
                            anonymousClass1.L$1 = objY;
                            anonymousClass1.L$2 = aVar3;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 4;
                            if (aVar3.a(null, anonymousClass1) != objE) {
                                obj = objY;
                                purchaseHistoryManager5 = purchaseHistoryManager2;
                                purchaseHistoryManager5.connectDeferred = null;
                                H h12 = H.f36859a;
                                return obj;
                            }
                        }
                    } catch (CancellationException e12) {
                        e = e12;
                        interfaceC0957v = interfaceC0957v3;
                        InterfaceC0956u0.a.a(interfaceC0957v, null, 1, null);
                        throw e;
                    } catch (Throwable th5) {
                        th = th5;
                        interfaceC0957v = interfaceC0957v3;
                        interfaceC0957v.a0(th);
                        throw th;
                    }
                } else {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 2;
                    Object objV = interfaceC0957v3.v(anonymousClass1);
                    if (objV != objE) {
                        return objV;
                    }
                }
            } catch (Throwable th6) {
                aVar2.c(null);
                throw th6;
            }
        } catch (Throwable th7) {
            if ("[Purchases] - ERROR" == 0) {
                throw th7;
            }
            aVar = null.operationsMutex;
            anonymousClass1.L$0 = 3;
            anonymousClass1.L$1 = th7;
            anonymousClass1.L$2 = aVar;
            anonymousClass1.L$3 = null;
            anonymousClass1.label = 5;
            if (aVar.a(null, anonymousClass1) != objE) {
                th = th7;
                purchaseHistoryManager = 3;
            }
            return objE;
        }
        return objE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object disconnect(Ab.d dVar) {
        C18991 c18991;
        PurchaseHistoryManager purchaseHistoryManager;
        a aVar;
        if (dVar instanceof C18991) {
            c18991 = (C18991) dVar;
            int i10 = c18991.label;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c18991.label = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c18991 = new C18991(dVar);
            }
        } else {
            c18991 = new C18991(dVar);
        }
        Object obj = c18991.result;
        Object objE = b.e();
        int i11 = c18991.label;
        if (i11 == 0) {
            s.b(obj);
            a aVar2 = this.operationsMutex;
            c18991.L$0 = this;
            c18991.L$1 = aVar2;
            c18991.label = 1;
            if (aVar2.a(null, c18991) == objE) {
                return objE;
            }
            purchaseHistoryManager = this;
            aVar = aVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) c18991.L$1;
            purchaseHistoryManager = (PurchaseHistoryManager) c18991.L$0;
            s.b(obj);
        }
        try {
            purchaseHistoryManager.cleanup();
            H h10 = H.f36859a;
            return H.f36859a;
        } finally {
            aVar.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object queryAllPurchaseHistory(String str, Ab.d dVar) throws Throwable {
        C19001 c19001;
        String str2;
        a aVar;
        String str3;
        PurchaseHistoryManager purchaseHistoryManager;
        int i10;
        Object obj;
        InterfaceC0957v interfaceC0957v;
        p293vb.q qVarA;
        InterfaceC0957v interfaceC0957v2;
        a aVar2;
        Object obj2;
        Throwable th;
        String str4;
        PurchaseHistoryManager purchaseHistoryManager2;
        int i11;
        CancellationException cancellationException;
        a aVar3;
        Object obj3;
        List list;
        String str5;
        if (dVar instanceof C19001) {
            c19001 = (C19001) dVar;
            int i12 = c19001.label;
            if ((i12 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c19001.label = i12 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c19001 = new C19001(dVar);
            }
        } else {
            c19001 = new C19001(dVar);
        }
        Object obj4 = c19001.result;
        Object objE = b.e();
        int i13 = c19001.label;
        int i14 = 1;
        CancellationException cancellationException2 = null;
        try {
            try {
                try {
                    if (i13 == 0) {
                        s.b(obj4);
                        str2 = "Query for type " + str + " already in progress, hooking into existing operation";
                        aVar = this.operationsMutex;
                        c19001.L$0 = this;
                        c19001.L$1 = str;
                        c19001.L$2 = str2;
                        c19001.L$3 = aVar;
                        c19001.I$0 = 1;
                        c19001.label = 1;
                        if (aVar.a(null, c19001) != objE) {
                            str3 = str;
                            purchaseHistoryManager = this;
                            i10 = 1;
                        }
                        return objE;
                    }
                    if (i13 != 1) {
                        if (i13 == 2) {
                            s.b(obj4);
                            return obj4;
                        }
                        if (i13 == 3) {
                            aVar3 = (a) c19001.L$3;
                            list = (List) c19001.L$2;
                            str5 = (String) c19001.L$1;
                            PurchaseHistoryManager purchaseHistoryManager3 = (PurchaseHistoryManager) c19001.L$0;
                            s.b(obj4);
                            purchaseHistoryManager = purchaseHistoryManager3;
                            obj3 = null;
                            a aVar4 = aVar3;
                            try {
                                purchaseHistoryManager.queryDeferreds.remove(str5);
                                H h10 = H.f36859a;
                                return list;
                            } finally {
                                aVar4.c(obj3);
                            }
                        }
                        if (i13 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        a aVar5 = (a) c19001.L$3;
                        th = (Throwable) c19001.L$2;
                        str4 = (String) c19001.L$1;
                        purchaseHistoryManager2 = (PurchaseHistoryManager) c19001.L$0;
                        s.b(obj4);
                        aVar2 = aVar5;
                        obj2 = null;
                        try {
                            purchaseHistoryManager2.queryDeferreds.remove(str4);
                            H h11 = H.f36859a;
                            throw th;
                        } finally {
                            aVar2.c(obj2);
                        }
                    }
                    int i15 = c19001.I$0;
                    aVar = (a) c19001.L$3;
                    str2 = (String) c19001.L$2;
                    str3 = (String) c19001.L$1;
                    purchaseHistoryManager = (PurchaseHistoryManager) c19001.L$0;
                    s.b(obj4);
                    i10 = i15;
                    if (((Boolean) qVarA.b()).booleanValue()) {
                        try {
                            try {
                                ArrayList arrayList = new ArrayList();
                                kotlin.jvm.internal.H h12 = new kotlin.jvm.internal.H();
                                String str6 = null;
                                while (true) {
                                    try {
                                        if (h12.f30992a < 50) {
                                            PurchaseHistoryResult purchaseHistoryResultQueryPurchaseHistory = purchaseHistoryManager.queryPurchaseHistory(str3, str6);
                                            if (purchaseHistoryResultQueryPurchaseHistory.isSuccess()) {
                                                arrayList.addAll(purchaseHistoryResultQueryPurchaseHistory.getRecords());
                                                String continuationToken = purchaseHistoryResultQueryPurchaseHistory.getContinuationToken();
                                                h12.f30992a += i14;
                                                LogLevel logLevel = LogLevel.DEBUG;
                                                LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                                                if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                                                    currentLogHandler.d("[Purchases] - " + logLevel.name(), "Retrieved " + purchaseHistoryResultQueryPurchaseHistory.getRecords().size() + " records from AIDL queryPurchaseHistory (page " + h12.f30992a + ')');
                                                }
                                                if (continuationToken == null || !AbstractC0964y0.i(c19001.getContext())) {
                                                    break;
                                                    break;
                                                }
                                                str6 = continuationToken;
                                                i14 = 1;
                                                cancellationException2 = null;
                                            } else {
                                                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "Error querying purchase history through AIDL: " + purchaseHistoryResultQueryPurchaseHistory.getResponseCodeString(), cancellationException2);
                                            }
                                        } else {
                                            LogLevel logLevel2 = LogLevel.WARN;
                                            LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                                            if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                                                currentLogHandler2.w("[Purchases] - " + logLevel2.name(), "Reached maximum pagination limit for AIDL purchase history (50 pages). Will stop querying further pages.");
                                            }
                                        }
                                        break;
                                    } catch (CancellationException e10) {
                                        e = e10;
                                        i11 = i14;
                                        cancellationException = cancellationException2;
                                        InterfaceC0956u0.a.a(interfaceC0957v2, cancellationException, i11, cancellationException);
                                        throw e;
                                    }
                                }
                                ProductType productType = q.b(str3, "subs") ? ProductType.SUBS : ProductType.INAPP;
                                ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(arrayList, 10));
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add(((PurchaseHistoryRecord) it.next()).toStoreTransaction(productType));
                                }
                                interfaceC0957v2.b0(arrayList2);
                                if (i10 == 0) {
                                    return arrayList2;
                                }
                                aVar3 = purchaseHistoryManager.operationsMutex;
                                c19001.L$0 = purchaseHistoryManager;
                                c19001.L$1 = str3;
                                c19001.L$2 = arrayList2;
                                c19001.L$3 = aVar3;
                                c19001.label = 3;
                                obj3 = null;
                                if (aVar3.a(null, c19001) != objE) {
                                    list = arrayList2;
                                    str5 = str3;
                                    a aVar6 = aVar3;
                                    purchaseHistoryManager.queryDeferreds.remove(str5);
                                    H h13 = H.f36859a;
                                    return list;
                                }
                            } catch (Throwable th2) {
                                interfaceC0957v2.a0(th2);
                                throw th2;
                            }
                        } catch (CancellationException e11) {
                            e = e11;
                            i11 = 1;
                            cancellationException = null;
                        }
                    } else {
                        c19001.L$0 = null;
                        c19001.L$1 = null;
                        c19001.L$2 = null;
                        c19001.L$3 = null;
                        c19001.label = 2;
                        Object objV = interfaceC0957v2.v(c19001);
                        if (objV != objE) {
                            return objV;
                        }
                    }
                } catch (Throwable th3) {
                    if (i10 == 0) {
                        throw th3;
                    }
                    aVar2 = purchaseHistoryManager.operationsMutex;
                    c19001.L$0 = purchaseHistoryManager;
                    c19001.L$1 = str3;
                    c19001.L$2 = th3;
                    c19001.L$3 = aVar2;
                    c19001.label = 4;
                    obj2 = null;
                    if (aVar2.a(null, c19001) != objE) {
                        th = th3;
                        str4 = str3;
                        purchaseHistoryManager2 = purchaseHistoryManager;
                        purchaseHistoryManager2.queryDeferreds.remove(str4);
                        H h14 = H.f36859a;
                        throw th;
                    }
                }
                if (interfaceC0957v != null) {
                    if (interfaceC0957v.isCompleted()) {
                        LogLevel logLevel3 = LogLevel.DEBUG;
                        LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                        if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                            currentLogHandler3.d("[Purchases] - " + logLevel3.name(), str2 + " (already completed)");
                        }
                    } else {
                        LogLevel logLevel4 = LogLevel.DEBUG;
                        LogHandler currentLogHandler4 = LogWrapperKt.getCurrentLogHandler();
                        if (Config.INSTANCE.getLogLevel().compareTo(logLevel4) <= 0) {
                            currentLogHandler4.d("[Purchases] - " + logLevel4.name(), str2);
                        }
                    }
                    qVarA = w.a(interfaceC0957v, kotlin.coroutines.jvm.internal.b.a(false));
                } else {
                    InterfaceC0957v interfaceC0957vB = AbstractC0961x.b(null, 1, null);
                    if (interfaceC0957vB != null) {
                        purchaseHistoryManager.queryDeferreds.put(str3, interfaceC0957vB);
                    } else {
                        purchaseHistoryManager.queryDeferreds.remove(str3);
                    }
                    qVarA = w.a(interfaceC0957vB, kotlin.coroutines.jvm.internal.b.a(true));
                }
                aVar.c(null);
                interfaceC0957v2 = (InterfaceC0957v) qVarA.a();
                return objE;
            } catch (Throwable th4) {
                th = th4;
                obj = null;
                aVar.c(obj);
                throw th;
            }
            interfaceC0957v = (InterfaceC0957v) purchaseHistoryManager.queryDeferreds.get(str3);
        } catch (Throwable th5) {
            th = th5;
            obj = null;
        }
    }
}
