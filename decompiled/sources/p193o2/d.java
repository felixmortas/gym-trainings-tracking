package p193o2;

import Ob.g;
import Ob.k;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import io.sentry.SentryBaseEvent;
import io.sentry.cache.EnvelopeCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p219q2.b;
import p293vb.q;
import p306wb.AbstractC2399p;
import p306wb.I;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f33232f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f33233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f33234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f33235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f33236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f33237e;

    public static final class a {

        /* JADX INFO: renamed from: o2.d$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0602a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f33238a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.String.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f33238a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0051  */
        private final List b(ReadableArray readableArray) {
            Object objValueOf;
            if (readableArray == null) {
                return AbstractC2399p.k();
            }
            g gVarQ = k.q(0, readableArray.size());
            ArrayList arrayList = new ArrayList();
            Iterator it = gVarQ.iterator();
            while (it.hasNext()) {
                ReadableMap map = readableArray.getMap(((I) it).b());
                q qVar = null;
                String string = map != null ? map.getString(SubscriberAttributeKt.JSON_NAME_KEY) : null;
                ReadableType type = map != null ? map.getType("value") : null;
                int i10 = type == null ? -1 : C0602a.f33238a[type.ordinal()];
                if (i10 != 1) {
                    if (i10 == 2 && map != null) {
                        objValueOf = map.getString("value");
                    } else {
                        objValueOf = null;
                    }
                } else if (map != null) {
                    objValueOf = Double.valueOf(map.getDouble("value"));
                } else {
                    objValueOf = null;
                }
                if (string != null && objValueOf != null) {
                    qVar = new q(string, objValueOf);
                }
                if (qVar != null) {
                    arrayList.add(qVar);
                }
            }
            return arrayList;
        }

        public final d a(ReadableMap readableMap) {
            if (readableMap == null) {
                return null;
            }
            return new d(b(readableMap.getArray("object")), b(readableMap.getArray(SentryBaseEvent.JsonKeys.REQUEST)), b(readableMap.getArray(EnvelopeCache.PREFIX_CURRENT_SESSION_FILE)), b(readableMap.getArray("status")), b.e(readableMap, "mode", 1));
        }

        private a() {
        }
    }

    public d(List cmcdObject, List cmcdRequest, List cmcdSession, List cmcdStatus, int i10) {
        kotlin.jvm.internal.q.g(cmcdObject, "cmcdObject");
        kotlin.jvm.internal.q.g(cmcdRequest, "cmcdRequest");
        kotlin.jvm.internal.q.g(cmcdSession, "cmcdSession");
        kotlin.jvm.internal.q.g(cmcdStatus, "cmcdStatus");
        this.f33233a = cmcdObject;
        this.f33234b = cmcdRequest;
        this.f33235c = cmcdSession;
        this.f33236d = cmcdStatus;
        this.f33237e = i10;
    }

    public final List a() {
        return this.f33233a;
    }

    public final List b() {
        return this.f33234b;
    }

    public final List c() {
        return this.f33235c;
    }

    public final List d() {
        return this.f33236d;
    }

    public final int e() {
        return this.f33237e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.q.b(this.f33233a, dVar.f33233a) && kotlin.jvm.internal.q.b(this.f33234b, dVar.f33234b) && kotlin.jvm.internal.q.b(this.f33235c, dVar.f33235c) && kotlin.jvm.internal.q.b(this.f33236d, dVar.f33236d) && this.f33237e == dVar.f33237e;
    }

    public int hashCode() {
        return (((((((this.f33233a.hashCode() * 31) + this.f33234b.hashCode()) * 31) + this.f33235c.hashCode()) * 31) + this.f33236d.hashCode()) * 31) + Integer.hashCode(this.f33237e);
    }

    public String toString() {
        return "CMCDProps(cmcdObject=" + this.f33233a + ", cmcdRequest=" + this.f33234b + ", cmcdSession=" + this.f33235c + ", cmcdStatus=" + this.f33236d + ", mode=" + this.f33237e + ")";
    }
}
