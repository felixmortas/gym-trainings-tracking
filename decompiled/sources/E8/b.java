package E8;

import Ab.d;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    public static final class a {
        public static /* synthetic */ Object a(b bVar, int i10, boolean z10, String str, boolean z11, d dVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markAsConsumed");
            }
            if ((i11 & 4) != 0) {
                str = null;
            }
            String str2 = str;
            if ((i11 & 8) != 0) {
                z11 = true;
            }
            return bVar.h(i10, z10, str2, z11, dVar);
        }
    }

    /* JADX INFO: renamed from: E8.b$b, reason: collision with other inner class name */
    public static final class C0043b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f2013c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f2014d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f2015e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f2016f;

        public C0043b(int i10, String id, String fullData, long j10, String str, String str2) {
            q.g(id, "id");
            q.g(fullData, "fullData");
            this.f2011a = i10;
            this.f2012b = id;
            this.f2013c = fullData;
            this.f2014d = j10;
            this.f2015e = str;
            this.f2016f = str2;
        }

        public final int a() {
            return this.f2011a;
        }

        public final long b() {
            return this.f2014d;
        }

        public final String c() {
            return this.f2013c;
        }

        public final String d() {
            return this.f2012b;
        }

        public final String e() {
            return this.f2016f;
        }

        public final String f() {
            return this.f2015e;
        }
    }

    Object a(int i10, String str, d dVar);

    Object b(d dVar);

    Object c(String str, d dVar);

    Object d(List list, d dVar);

    Object e(int i10, int i11, d dVar);

    Object f(int i10, d dVar);

    Object g(String str, d dVar);

    Object h(int i10, boolean z10, String str, boolean z11, d dVar);

    Object i(String str, boolean z10, d dVar);

    Object j(String str, d dVar);

    Object k(int i10, d dVar);

    Object l(String str, String str2, String str3, boolean z10, boolean z11, int i10, String str4, String str5, long j10, String str6, d dVar);

    Object m(String str, d dVar);

    Object n(d dVar);
}
