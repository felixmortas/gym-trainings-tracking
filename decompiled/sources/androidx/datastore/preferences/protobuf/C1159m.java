package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1159m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f13390b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile C1159m f13391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C1159m f13392d = new C1159m(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f13393a = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f13394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13395b;

        a(Object obj, int i10) {
            this.f13394a = obj;
            this.f13395b = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f13394a == aVar.f13394a && this.f13395b == aVar.f13395b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f13394a) * 65535) + this.f13395b;
        }
    }

    C1159m(boolean z10) {
    }

    public static C1159m b() {
        C1159m c1159mA;
        if (!f13390b) {
            return f13392d;
        }
        C1159m c1159m = f13391c;
        if (c1159m != null) {
            return c1159m;
        }
        synchronized (C1159m.class) {
            try {
                c1159mA = f13391c;
                if (c1159mA == null) {
                    c1159mA = AbstractC1158l.a();
                    f13391c = c1159mA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1159mA;
    }

    public AbstractC1165t.c a(J j10, int i10) {
        android.support.v4.media.session.b.a(this.f13393a.get(new a(j10, i10)));
        return null;
    }
}
