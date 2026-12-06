package com.onesignal.core.internal.features;

import Qb.j;
import com.onesignal.common.modeling.e;
import com.onesignal.common.modeling.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p306wb.AbstractC2399p;
import p306wb.L;
import p306wb.U;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements com.onesignal.core.internal.features.d, e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f23968c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f23969d = U.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f23970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Map f23971b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f23973b;

        static {
            int[] iArr = new int[com.onesignal.core.internal.features.a.values().length];
            try {
                iArr[com.onesignal.core.internal.features.a.IMMEDIATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.onesignal.core.internal.features.a.APP_STARTUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23972a = iArr;
            int[] iArr2 = new int[com.onesignal.core.internal.features.b.values().length];
            try {
                iArr2[com.onesignal.core.internal.features.b.SDK_IDENTITY_VERIFICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            f23973b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.features.c$c, reason: collision with other inner class name */
    static final class C0409c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0409c f23974a = new C0409c();

        C0409c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Map.Entry it) {
            q.g(it, "it");
            return (Boolean) it.getValue();
        }
    }

    static final class d extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f23975a = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Map.Entry it) {
            q.g(it, "it");
            return ((com.onesignal.core.internal.features.b) it.getKey()).e();
        }
    }

    public c(com.onesignal.core.internal.config.b configModelStore) {
        q.g(configModelStore, "configModelStore");
        this.f23970a = configModelStore;
        this.f23971b = L.h();
        com.onesignal.debug.internal.logging.a.d("OneSignal: FeatureManager initializing from cached config features", null, 2, null);
        try {
            g((com.onesignal.core.internal.config.a) configModelStore.a(), true);
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.e("OneSignal: Failed to initialize feature states from cached config", th);
        }
        this.f23970a.B(this);
    }

    private final void c(com.onesignal.core.internal.features.b bVar, boolean z10) {
        int i10 = b.f23973b[bVar.ordinal()];
    }

    private final String e(String str) {
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append(Character.toLowerCase(str.charAt(i10)));
        }
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    private final void g(com.onesignal.core.internal.config.a aVar, boolean z10) {
        List<String> sdkRemoteFeatureFlags = aVar.getSdkRemoteFeatureFlags();
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(sdkRemoteFeatureFlags, 10));
        Iterator<T> it = sdkRemoteFeatureFlags.iterator();
        while (it.hasNext()) {
            arrayList.add(e((String) it.next()));
        }
        Set set = f23969d;
        ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(set, 10));
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            arrayList2.add(e((String) it2.next()));
        }
        Set setJ0 = AbstractC2399p.J0(AbstractC2399p.q0(arrayList, arrayList2));
        Set set2 = f23969d;
        if (!set2.isEmpty()) {
            com.onesignal.debug.internal.logging.a.x("OneSignal: Local feature override enabled for testing only: " + set2, null, 2, null);
        }
        Map mapZ = L.z(this.f23971b);
        for (com.onesignal.core.internal.features.b bVar : com.onesignal.core.internal.features.b.c()) {
            boolean zF = bVar.f(setJ0);
            int i10 = b.f23972a[bVar.b().ordinal()];
            if (i10 == 1) {
                mapZ.put(bVar, Boolean.valueOf(zF));
                c(bVar, zF);
            } else if (i10 == 2) {
                boolean zContainsKey = mapZ.containsKey(bVar);
                if (z10 || !zContainsKey) {
                    mapZ.put(bVar, Boolean.valueOf(zF));
                    c(bVar, zF);
                } else {
                    Boolean bool = (Boolean) mapZ.get(bVar);
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (zBooleanValue != zF) {
                        com.onesignal.debug.internal.logging.a.k("OneSignal: Feature " + bVar.e() + " changed remotely to " + zF + " but is NEXT_RUN, keeping current run value=" + zBooleanValue, null, 2, null);
                    }
                }
            }
        }
        this.f23971b = mapZ;
    }

    @Override // com.onesignal.core.internal.features.d
    public List a() {
        return j.v(j.r(j.k(AbstractC2399p.T(this.f23971b.entrySet()), C0409c.f23974a), d.f23975a));
    }

    @Override // com.onesignal.core.internal.features.d
    public boolean b(com.onesignal.core.internal.features.b feature) {
        q.g(feature, "feature");
        Boolean bool = (Boolean) this.f23971b.get(feature);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.onesignal.common.modeling.e
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        if (q.b(args.e(), "sdkRemoteFeatureFlags") || q.b(args.e(), "sdkRemoteFeatureFlagMetadata")) {
            com.onesignal.debug.internal.logging.a.d("OneSignal: FeatureManager.onModelUpdated(property=" + args.e() + ", tag=" + tag + ')', null, 2, null);
            try {
                g((com.onesignal.core.internal.config.a) this.f23970a.a(), false);
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.a.e("OneSignal: Failed to refresh features on model update", th);
            }
        }
    }

    @Override // com.onesignal.common.modeling.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void M(com.onesignal.core.internal.config.a model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        com.onesignal.debug.internal.logging.a.d("OneSignal: FeatureManager.onModelReplaced(tag=" + tag + ')', null, 2, null);
        if (q.b(tag, "HYDRATE") || q.b(tag, "NORMAL")) {
            try {
                g(model, false);
            } catch (Throwable th) {
                com.onesignal.debug.internal.logging.a.e("OneSignal: Failed to refresh features on model replace", th);
            }
        }
    }
}
