package V2;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class U implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8627b = new a(null);
    private static final long serialVersionUID = 20160629001L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f8628a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f8629b = new a(null);
        private static final long serialVersionUID = 20160629001L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap f8630a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(HashMap proxyEvents) {
            kotlin.jvm.internal.q.g(proxyEvents, "proxyEvents");
            this.f8630a = proxyEvents;
        }

        private final Object readResolve() {
            return new U(this.f8630a);
        }
    }

    public U() {
        this.f8628a = new HashMap();
    }

    private final Object writeReplace() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return new b(this.f8628a);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final void a(C0997a accessTokenAppIdPair, List appEvents) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(accessTokenAppIdPair, "accessTokenAppIdPair");
            kotlin.jvm.internal.q.g(appEvents, "appEvents");
            if (!this.f8628a.containsKey(accessTokenAppIdPair)) {
                this.f8628a.put(accessTokenAppIdPair, AbstractC2399p.H0(appEvents));
                return;
            }
            List list = (List) this.f8628a.get(accessTokenAppIdPair);
            if (list != null) {
                list.addAll(appEvents);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final Set b() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            Set setEntrySet = this.f8628a.entrySet();
            kotlin.jvm.internal.q.f(setEntrySet, "events.entries");
            return setEntrySet;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public U(HashMap appEventMap) {
        kotlin.jvm.internal.q.g(appEventMap, "appEventMap");
        HashMap map = new HashMap();
        this.f8628a = map;
        map.putAll(appEventMap);
    }
}
