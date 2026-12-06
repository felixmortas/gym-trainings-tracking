package com.onesignal.user.internal.operations.impl.executors;

import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.q;
import p010a9.p;
import p293vb.s;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements U7.d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f26062m = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.user.internal.operations.impl.executors.c f26063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L7.f f26064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Q7.a f26065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final W8.d f26066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f26067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f26068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.e f26069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f26070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final S7.a f26071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.onesignal.user.internal.jwt.c f26072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.onesignal.core.internal.config.impl.c f26073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final H7.c f26074l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f26076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f26077c;

        static {
            int[] iArr = new int[U7.b.values().length];
            try {
                iArr[U7.b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U7.b.FAIL_CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U7.b.FAIL_NORETRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f26075a = iArr;
            int[] iArr2 = new int[com.onesignal.common.f.a.values().length];
            try {
                iArr2[com.onesignal.common.f.a.RETRYABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[com.onesignal.common.f.a.UNAUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f26076b = iArr2;
            int[] iArr3 = new int[com.onesignal.user.internal.subscriptions.g.values().length];
            try {
                iArr3[com.onesignal.user.internal.subscriptions.g.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[com.onesignal.user.internal.subscriptions.g.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f26077c = iArr3;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f26080c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f26081d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f26082e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f26084g;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26082e = obj;
            this.f26084g |= androidx.customview.widget.a.INVALID_ID;
            return f.this.i(null, null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f26085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f26086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f26087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f26088d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f26090f;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f26088d = obj;
            this.f26090f |= androidx.customview.widget.a.INVALID_ID;
            return f.this.j(null, null, this);
        }
    }

    public f(com.onesignal.user.internal.operations.impl.executors.c _identityOperationExecutor, L7.f _application, Q7.a _deviceService, W8.d _userBackend, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, com.onesignal.user.internal.subscriptions.e _subscriptionsModelStore, com.onesignal.core.internal.config.b _configModelStore, S7.a _languageContext, com.onesignal.user.internal.jwt.c _jwtTokenStore, com.onesignal.core.internal.config.impl.c _identityVerificationService, H7.c _consistencyManager) {
        q.g(_identityOperationExecutor, "_identityOperationExecutor");
        q.g(_application, "_application");
        q.g(_deviceService, "_deviceService");
        q.g(_userBackend, "_userBackend");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        q.g(_subscriptionsModelStore, "_subscriptionsModelStore");
        q.g(_configModelStore, "_configModelStore");
        q.g(_languageContext, "_languageContext");
        q.g(_jwtTokenStore, "_jwtTokenStore");
        q.g(_identityVerificationService, "_identityVerificationService");
        q.g(_consistencyManager, "_consistencyManager");
        this.f26063a = _identityOperationExecutor;
        this.f26064b = _application;
        this.f26065c = _deviceService;
        this.f26066d = _userBackend;
        this.f26067e = _identityModelStore;
        this.f26068f = _propertiesModelStore;
        this.f26069g = _subscriptionsModelStore;
        this.f26070h = _configModelStore;
        this.f26071i = _languageContext;
        this.f26072j = _jwtTokenStore;
        this.f26073k = _identityVerificationService;
        this.f26074l = _consistencyManager;
    }

    private final Map e(p010a9.a aVar, Map map) {
        W8.i iVarA;
        Map mapZ = L.z(map);
        int i10 = b.f26077c[aVar.getType().ordinal()];
        if (i10 != 1) {
            iVarA = i10 != 2 ? W8.i.Companion.a(this.f26065c.c()) : W8.i.EMAIL;
        } else {
            iVarA = W8.i.SMS;
        }
        W8.i iVar = iVarA;
        String subscriptionId = !com.onesignal.common.c.f23648a.b(aVar.getSubscriptionId()) ? aVar.getSubscriptionId() : null;
        String subscriptionId2 = aVar.getSubscriptionId();
        String address = aVar.getAddress();
        Boolean boolValueOf = Boolean.valueOf(aVar.getEnabled());
        Integer numValueOf = Integer.valueOf(aVar.getStatus().b());
        String strB = com.onesignal.common.g.f23679a.b();
        String str = Build.MODEL;
        String str2 = Build.VERSION.RELEASE;
        Boolean boolValueOf2 = Boolean.valueOf(com.onesignal.common.j.f23688a.a());
        com.onesignal.common.b bVar = com.onesignal.common.b.f23646a;
        mapZ.put(subscriptionId2, new W8.h(subscriptionId, iVar, address, boolValueOf, numValueOf, strB, str, str2, boolValueOf2, bVar.b(this.f26064b.g()), bVar.a(this.f26064b.g()), AndroidUtils.f23642a.d(this.f26064b.g())));
        return mapZ;
    }

    private final Map f(p010a9.c cVar, Map map) {
        Map mapZ = L.z(map);
        mapZ.remove(cVar.getSubscriptionId());
        return mapZ;
    }

    private final Map g(p pVar, Map map) {
        Map mapZ = L.z(map);
        if (!mapZ.containsKey(pVar.getSubscriptionId())) {
            mapZ.put(pVar.getSubscriptionId(), new W8.h(pVar.getSubscriptionId(), null, null, null, null, null, null, null, null, null, null, null, 4094, null));
            return mapZ;
        }
        String subscriptionId = pVar.getSubscriptionId();
        String subscriptionId2 = pVar.getSubscriptionId();
        Object obj = map.get(pVar.getSubscriptionId());
        q.d(obj);
        W8.i iVarL = ((W8.h) obj).l();
        Object obj2 = map.get(pVar.getSubscriptionId());
        q.d(obj2);
        String strK = ((W8.h) obj2).k();
        Object obj3 = map.get(pVar.getSubscriptionId());
        q.d(obj3);
        Boolean boolE = ((W8.h) obj3).e();
        Object obj4 = map.get(pVar.getSubscriptionId());
        q.d(obj4);
        Integer numH = ((W8.h) obj4).h();
        Object obj5 = map.get(pVar.getSubscriptionId());
        q.d(obj5);
        String strJ = ((W8.h) obj5).j();
        Object obj6 = map.get(pVar.getSubscriptionId());
        q.d(obj6);
        String strC = ((W8.h) obj6).c();
        Object obj7 = map.get(pVar.getSubscriptionId());
        q.d(obj7);
        String strD = ((W8.h) obj7).d();
        Object obj8 = map.get(pVar.getSubscriptionId());
        q.d(obj8);
        Boolean boolI = ((W8.h) obj8).i();
        Object obj9 = map.get(pVar.getSubscriptionId());
        q.d(obj9);
        Integer numG = ((W8.h) obj9).g();
        Object obj10 = map.get(pVar.getSubscriptionId());
        q.d(obj10);
        String strB = ((W8.h) obj10).b();
        Object obj11 = map.get(pVar.getSubscriptionId());
        q.d(obj11);
        mapZ.put(subscriptionId, new W8.h(subscriptionId2, iVarL, strK, boolE, numH, strJ, strC, strD, boolI, numG, strB, ((W8.h) obj11).a()));
        return mapZ;
    }

    private final Map h(p010a9.q qVar, Map map) {
        Map mapZ = L.z(map);
        if (mapZ.containsKey(qVar.getSubscriptionId())) {
            String subscriptionId = qVar.getSubscriptionId();
            Object obj = map.get(qVar.getSubscriptionId());
            q.d(obj);
            String strF = ((W8.h) obj).f();
            Object obj2 = map.get(qVar.getSubscriptionId());
            q.d(obj2);
            W8.i iVarL = ((W8.h) obj2).l();
            String address = qVar.getAddress();
            Boolean boolValueOf = Boolean.valueOf(qVar.getEnabled());
            Integer numValueOf = Integer.valueOf(qVar.getStatus().b());
            Object obj3 = map.get(qVar.getSubscriptionId());
            q.d(obj3);
            String strJ = ((W8.h) obj3).j();
            Object obj4 = map.get(qVar.getSubscriptionId());
            q.d(obj4);
            String strC = ((W8.h) obj4).c();
            Object obj5 = map.get(qVar.getSubscriptionId());
            q.d(obj5);
            String strD = ((W8.h) obj5).d();
            Object obj6 = map.get(qVar.getSubscriptionId());
            q.d(obj6);
            Boolean boolI = ((W8.h) obj6).i();
            Object obj7 = map.get(qVar.getSubscriptionId());
            q.d(obj7);
            Integer numG = ((W8.h) obj7).g();
            Object obj8 = map.get(qVar.getSubscriptionId());
            q.d(obj8);
            String strB = ((W8.h) obj8).b();
            Object obj9 = map.get(qVar.getSubscriptionId());
            q.d(obj9);
            mapZ.put(subscriptionId, new W8.h(strF, iVarL, address, boolValueOf, numValueOf, strJ, strC, strD, boolI, numG, strB, ((W8.h) obj9).a()));
        }
        return mapZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:115:0x0313 A[Catch: a -> 0x0046, TryCatch #0 {a -> 0x0046, blocks: (B:14:0x0040, B:113:0x030d, B:115:0x0313, B:117:0x0329, B:21:0x0061, B:51:0x0148, B:53:0x0184, B:55:0x0196, B:57:0x01a4, B:59:0x01b7, B:60:0x01c3, B:62:0x01c9, B:63:0x01d3, B:65:0x01d9, B:70:0x01f3, B:72:0x01f7, B:73:0x01fb, B:75:0x0201, B:77:0x021c, B:79:0x0222, B:83:0x022c, B:85:0x0231, B:86:0x0235, B:88:0x023b, B:92:0x0254, B:94:0x0259, B:96:0x027d, B:97:0x028c, B:99:0x029e, B:102:0x02d0, B:101:0x02b4, B:103:0x02dc, B:105:0x02e5, B:107:0x02eb, B:43:0x00fe, B:44:0x011f, B:46:0x0125, B:47:0x0135), top: B:127:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0327  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object i(p010a9.f fVar, List list, Ab.d dVar) throws Exception {
        c cVar;
        Map map;
        List<p293vb.q> listB;
        Object objA;
        f fVar2;
        String str;
        List list2;
        Map map2;
        F7.b bVarC;
        p010a9.f fVar3;
        Map map3;
        Map map4;
        String str2;
        Object next;
        Object next2;
        Object next3;
        String strK;
        List listE;
        p010a9.f fVar4 = fVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f26084g;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f26084g = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        c cVar2 = cVar;
        Object obj = cVar2.f26082e;
        Object objE = Bb.b.e();
        int i11 = cVar2.f26084g;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    List list3 = (List) cVar2.f26081d;
                    Map map5 = (Map) cVar2.f26080c;
                    p010a9.f fVar5 = (p010a9.f) cVar2.f26079b;
                    f fVar6 = (f) cVar2.f26078a;
                    s.b(obj);
                    listB = list3;
                    fVar4 = fVar5;
                    fVar2 = fVar6;
                    map = map5;
                    objA = obj;
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) cVar2.f26081d;
                    map4 = (Map) cVar2.f26080c;
                    map3 = (Map) cVar2.f26079b;
                    fVar3 = (p010a9.f) cVar2.f26078a;
                    s.b(obj);
                    list2 = null;
                }
                str = str2;
                map2 = map4;
                map = map3;
                fVar4 = fVar3;
                if (map.isEmpty()) {
                    listE = list2;
                } else {
                    listE = AbstractC2399p.e(new p010a9.h(fVar4.getAppId(), str, fVar4.getExternalId()));
                }
                return new U7.a(U7.b.SUCCESS, map2, listE, null, 8, null);
            }
            s.b(obj);
            Map mapH = L.h();
            Map mapH2 = L.h();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("timezone_id", m.f23689a.a());
            linkedHashMap.put("language", this.f26071i.c());
            if (fVar4.getExternalId() != null) {
                mapH = L.z(mapH);
                String externalId = fVar4.getExternalId();
                q.d(externalId);
                mapH.put("external_id", externalId);
            }
            map = mapH;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                U7.f fVar7 = (U7.f) it.next();
                if (fVar7 instanceof p010a9.a) {
                    mapH2 = e((p010a9.a) fVar7, mapH2);
                } else if (fVar7 instanceof p) {
                    mapH2 = g((p) fVar7, mapH2);
                } else if (fVar7 instanceof p010a9.q) {
                    mapH2 = h((p010a9.q) fVar7, mapH2);
                } else {
                    if (!(fVar7 instanceof p010a9.c)) {
                        throw new Exception("Unrecognized operation: " + fVar7);
                    }
                    mapH2 = f((p010a9.c) fVar7, mapH2);
                }
            }
            listB = L.B(mapH2);
            String strD = com.onesignal.user.internal.operations.impl.executors.b.d(fVar4, this.f26072j, this.f26073k);
            W8.d dVar2 = this.f26066d;
            String appId = fVar4.getAppId();
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(listB, 10));
            Iterator it2 = listB.iterator();
            while (it2.hasNext()) {
                arrayList.add((W8.h) ((p293vb.q) it2.next()).d());
            }
            cVar2.f26078a = this;
            cVar2.f26079b = fVar4;
            cVar2.f26080c = map;
            cVar2.f26081d = listB;
            cVar2.f26084g = 1;
            objA = dVar2.a(appId, map, arrayList, linkedHashMap, strD, cVar2);
            if (objA != objE) {
                fVar2 = this;
            }
            return objE;
            W8.a aVar = (W8.a) objA;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Object obj2 = aVar.a().get("onesignal_id");
            q.d(obj2);
            String str3 = (String) obj2;
            linkedHashMap2.put(fVar4.getOnesignalId(), str3);
            com.onesignal.user.internal.identity.a aVar2 = (com.onesignal.user.internal.identity.a) fVar2.f26067e.a();
            com.onesignal.user.internal.properties.a aVar3 = (com.onesignal.user.internal.properties.a) fVar2.f26068f.a();
            if (q.b(aVar2.getOnesignalId(), fVar4.getOnesignalId())) {
                str = str3;
                com.onesignal.common.modeling.g.T0(aVar2, "onesignal_id", str, "HYDRATE", false, 8, null);
            } else {
                str = str3;
            }
            if (q.b(aVar3.getOnesignalId(), fVar4.getOnesignalId())) {
                com.onesignal.common.modeling.g.T0(aVar3, "onesignalId", str, "HYDRATE", false, 8, null);
            }
            Set setI0 = AbstractC2399p.I0(aVar.d());
            for (p293vb.q qVar : listB) {
                Iterator it3 = setI0.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!q.b(((W8.h) next).f(), qVar.c()));
                W8.h hVar = (W8.h) next;
                if (hVar == null) {
                    Iterator it4 = setI0.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                        W8.h hVar2 = (W8.h) next3;
                        if (q.b(hVar2.k(), ((W8.h) qVar.d()).k()) && (strK = hVar2.k()) != null && !Rb.m.b0(strK)) {
                            break;
                        }
                    }
                    hVar = (W8.h) next3;
                }
                if (hVar == null) {
                    Iterator it5 = setI0.iterator();
                    do {
                        if (!it5.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it5.next();
                    } while (((W8.h) next2).l() != ((W8.h) qVar.d()).l());
                    hVar = (W8.h) next2;
                }
                if (hVar != null) {
                    Object objC = qVar.c();
                    String strF = hVar.f();
                    q.d(strF);
                    linkedHashMap2.put(objC, strF);
                    if (q.b(((com.onesignal.core.internal.config.a) fVar2.f26070h.a()).getPushSubscriptionId(), qVar.c())) {
                        ((com.onesignal.core.internal.config.a) fVar2.f26070h.a()).j1(hVar.f());
                    }
                    com.onesignal.user.internal.subscriptions.d dVar3 = (com.onesignal.user.internal.subscriptions.d) fVar2.f26069g.i((String) qVar.c());
                    if (dVar3 != null) {
                        String strF2 = hVar.f();
                        q.d(strF2);
                        com.onesignal.common.modeling.g.T0(dVar3, "id", strF2, "HYDRATE", false, 8, null);
                    }
                } else {
                    com.onesignal.debug.internal.logging.a.f("LoginUserOperationExecutor.createUser response is missing subscription data for " + ((String) qVar.c()), null, 2, null);
                }
                O.a(setI0).remove(hVar);
            }
            list2 = null;
            if (fVar2.f26073k.b() && (bVarC = aVar.c()) != null) {
                H7.c cVar3 = fVar2.f26074l;
                G7.a aVar4 = G7.a.USER;
                cVar2.f26078a = fVar4;
                cVar2.f26079b = map;
                cVar2.f26080c = linkedHashMap2;
                cVar2.f26081d = str;
                cVar2.f26084g = 2;
                if (cVar3.c(str, aVar4, bVarC, cVar2) != objE) {
                    fVar3 = fVar4;
                    map3 = map;
                    map4 = linkedHashMap2;
                    str2 = str;
                    str = str2;
                    map2 = map4;
                    map = map3;
                    fVar4 = fVar3;
                }
                return objE;
            }
            map2 = linkedHashMap2;
            if (map.isEmpty()) {
                listE = AbstractC2399p.e(new p010a9.h(fVar4.getAppId(), str, fVar4.getExternalId()));
            } else {
                listE = list2;
            }
            return new U7.a(U7.b.SUCCESS, map2, listE, null, 8, null);
        } catch (I7.a e10) {
            int i12 = b.f26076b[com.onesignal.common.f.f23677a.b(e10.c()).ordinal()];
            if (i12 != 1) {
                return i12 != 2 ? new U7.a(U7.b.FAIL_PAUSE_OPREPO, null, null, null, 14, null) : new U7.a(U7.b.FAIL_UNAUTHORIZED, null, null, e10.b(), 6, null);
            }
            return new U7.a(U7.b.FAIL_RETRY, null, null, e10.b(), 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object j(p010a9.f fVar, List list, Ab.d dVar) throws Exception {
        d dVar2;
        f fVar2;
        String str;
        p010a9.f fVar3 = fVar;
        List list2 = list;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f26090f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f26090f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object objA = dVar2.f26088d;
        Object objE = Bb.b.e();
        int i11 = dVar2.f26090f;
        if (i11 == 0) {
            s.b(objA);
            if (list2 == null || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        U7.f fVar4 = (U7.f) it.next();
                        if ((fVar4 instanceof p010a9.a) || (fVar4 instanceof p)) {
                        }
                    } else if (fVar3.getExternalId() == null) {
                        return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
                    }
                }
            } else if (fVar3.getExternalId() == null) {
                return new U7.a(U7.b.FAIL_NORETRY, null, null, null, 14, null);
            }
            if (fVar3.getExistingOnesignalId() == null || fVar3.getExternalId() == null || this.f26073k.a()) {
                dVar2.f26090f = 1;
                Object objI = i(fVar3, list2, dVar2);
                if (objI != objE) {
                    return objI;
                }
            } else {
                com.onesignal.user.internal.operations.impl.executors.c cVar = this.f26063a;
                String appId = fVar3.getAppId();
                String existingOnesignalId = fVar3.getExistingOnesignalId();
                q.d(existingOnesignalId);
                String externalId = fVar3.getExternalId();
                String externalId2 = fVar3.getExternalId();
                q.d(externalId2);
                List listE = AbstractC2399p.e(new p010a9.i(appId, existingOnesignalId, externalId, "external_id", externalId2));
                dVar2.f26085a = this;
                dVar2.f26086b = fVar3;
                dVar2.f26087c = list2;
                dVar2.f26090f = 2;
                objA = cVar.a(listE, dVar2);
                if (objA != objE) {
                    fVar2 = this;
                }
            }
            return objE;
        }
        if (i11 == 1) {
            s.b(objA);
            return objA;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                s.b(objA);
                return objA;
            }
            if (i11 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objA);
            return objA;
        }
        List list3 = (List) dVar2.f26087c;
        p010a9.f fVar5 = (p010a9.f) dVar2.f26086b;
        fVar2 = (f) dVar2.f26085a;
        s.b(objA);
        list2 = list3;
        fVar3 = fVar5;
        U7.a aVar = (U7.a) objA;
        int i12 = b.f26075a[aVar.c().ordinal()];
        if (i12 == 1) {
            String existingOnesignalId2 = fVar3.getExistingOnesignalId();
            q.d(existingOnesignalId2);
            if (q.b(((com.onesignal.user.internal.identity.a) fVar2.f26067e.a()).getOnesignalId(), fVar3.getOnesignalId())) {
                str = existingOnesignalId2;
                com.onesignal.common.modeling.g.T0(fVar2.f26067e.a(), "onesignal_id", str, "HYDRATE", false, 8, null);
            } else {
                str = existingOnesignalId2;
            }
            if (q.b(((com.onesignal.user.internal.properties.a) fVar2.f26068f.a()).getOnesignalId(), fVar3.getOnesignalId())) {
                String str2 = str;
                com.onesignal.common.modeling.g.T0(fVar2.f26068f.a(), "onesignalId", str2, "HYDRATE", false, 8, null);
                str = str2;
            }
            return new U7.a(U7.b.SUCCESS_STARTING_ONLY, L.f(w.a(fVar3.getOnesignalId(), str)), null, null, 12, null);
        }
        if (i12 == 2) {
            com.onesignal.debug.internal.logging.a.d("LoginUserOperationExecutor now handling 409 response with \"code\": \"user-2\" by switching to user with \"external_id\": \"" + fVar3.getExternalId() + '\"', null, 2, null);
            dVar2.f26085a = null;
            dVar2.f26086b = null;
            dVar2.f26087c = null;
            dVar2.f26090f = 3;
            Object objI2 = fVar2.i(fVar3, list2, dVar2);
            if (objI2 != objE) {
                return objI2;
            }
        } else {
            if (i12 != 3) {
                return new U7.a(aVar.c(), null, null, null, 14, null);
            }
            com.onesignal.debug.internal.logging.a.f("LoginUserOperationExecutor encountered error. Attempt to recover by switching to user with \"external_id\": \"" + fVar3.getExternalId() + '\"', null, 2, null);
            dVar2.f26085a = null;
            dVar2.f26086b = null;
            dVar2.f26087c = null;
            dVar2.f26090f = 4;
            Object objI3 = fVar2.i(fVar3, list2, dVar2);
            if (objI3 != objE) {
                return objI3;
            }
        }
        return objE;
    }

    @Override // U7.d
    public Object a(List list, Ab.d dVar) throws Exception {
        com.onesignal.debug.internal.logging.a.d("LoginUserOperationExecutor(operation: " + list + ')', null, 2, null);
        U7.f fVar = (U7.f) AbstractC2399p.c0(list);
        if (fVar instanceof p010a9.f) {
            return j((p010a9.f) fVar, AbstractC2399p.X(list, 1), dVar);
        }
        throw new Exception("Unrecognized operation: " + fVar);
    }

    @Override // U7.d
    public List b() {
        return AbstractC2399p.e("login-user");
    }
}
