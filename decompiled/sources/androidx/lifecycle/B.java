package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f14007f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Class[] f14008g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f14009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f14010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f14011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f14012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.savedstate.a.c f14013e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final B a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new B();
                }
                HashMap map = new HashMap();
                for (String key : bundle2.keySet()) {
                    kotlin.jvm.internal.q.f(key, "key");
                    map.put(key, bundle2.get(key));
                }
                return new B(map);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = parcelableArrayList.get(i10);
                kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
            }
            return new B(linkedHashMap);
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : B.f14008g) {
                kotlin.jvm.internal.q.d(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public B(Map initialState) {
        kotlin.jvm.internal.q.g(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f14009a = linkedHashMap;
        this.f14010b = new LinkedHashMap();
        this.f14011c = new LinkedHashMap();
        this.f14012d = new LinkedHashMap();
        this.f14013e = new androidx.savedstate.a.c() { // from class: androidx.lifecycle.A
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return B.d(this.f14006a);
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(B this$0) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        for (Map.Entry entry : p306wb.L.x(this$0.f14010b).entrySet()) {
            this$0.e((String) entry.getKey(), ((androidx.savedstate.a.c) entry.getValue()).a());
        }
        Set<String> setKeySet = this$0.f14009a.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(this$0.f14009a.get(str));
        }
        return I.d.a(p293vb.w.a("keys", arrayList), p293vb.w.a("values", arrayList2));
    }

    public final androidx.savedstate.a.c c() {
        return this.f14013e;
    }

    public final void e(String key, Object obj) {
        kotlin.jvm.internal.q.g(key, "key");
        if (!f14007f.b(obj)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't put value with type ");
            kotlin.jvm.internal.q.d(obj);
            sb2.append(obj.getClass());
            sb2.append(" into saved state");
            throw new IllegalArgumentException(sb2.toString());
        }
        Object obj2 = this.f14011c.get(key);
        u uVar = obj2 instanceof u ? (u) obj2 : null;
        if (uVar != null) {
            uVar.n(obj);
        } else {
            this.f14009a.put(key, obj);
        }
        Wb.r rVar = (Wb.r) this.f14012d.get(key);
        if (rVar == null) {
            return;
        }
        rVar.setValue(obj);
    }

    public B() {
        this.f14009a = new LinkedHashMap();
        this.f14010b = new LinkedHashMap();
        this.f14011c = new LinkedHashMap();
        this.f14012d = new LinkedHashMap();
        this.f14013e = new androidx.savedstate.a.c() { // from class: androidx.lifecycle.A
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return B.d(this.f14006a);
            }
        };
    }
}
