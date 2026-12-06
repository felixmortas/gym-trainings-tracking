package p193o2;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p219q2.b;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f33254e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f33255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f33256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f33257c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33258d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(ReadableMap readableMap) {
            if (readableMap != null && readableMap.hasKey("type")) {
                f fVar = new f();
                fVar.g(b.g(readableMap, "type"));
                fVar.f(b.g(readableMap, "licenseServer"));
                fVar.h(b.b(readableMap, "multiDrm", false));
                ReadableArray readableArrayA = b.a(readableMap, "headers");
                if (fVar.c() != null && fVar.b() != null) {
                    if (readableArrayA != null) {
                        ArrayList arrayList = new ArrayList();
                        int size = readableArrayA.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ReadableMap map = readableArrayA.getMap(i10);
                            arrayList.add(b.g(map, SubscriberAttributeKt.JSON_NAME_KEY));
                            arrayList.add(b.g(map, "value"));
                        }
                        fVar.e((String[]) arrayList.toArray(new String[0]));
                    }
                    return fVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    public final String[] a() {
        return this.f33257c;
    }

    public final String b() {
        return this.f33256b;
    }

    public final String c() {
        return this.f33255a;
    }

    public final boolean d() {
        return this.f33258d;
    }

    public final void e(String[] strArr) {
        q.g(strArr, "<set-?>");
        this.f33257c = strArr;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof f)) {
            f fVar = (f) obj;
            if (q.b(this.f33255a, fVar.f33255a) && q.b(this.f33256b, fVar.f33256b) && this.f33258d == fVar.f33258d && AbstractC2392i.c(this.f33257c, fVar.f33257c)) {
                return true;
            }
        }
        return false;
    }

    public final void f(String str) {
        this.f33256b = str;
    }

    public final void g(String str) {
        this.f33255a = str;
    }

    public final void h(boolean z10) {
        this.f33258d = z10;
    }
}
