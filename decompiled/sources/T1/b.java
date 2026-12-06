package T1;

import android.net.Uri;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0161b f7552i = new C0161b(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f7553j = new b(null, false, false, false, false, 0, 0, null, SetSpanOperation.SPAN_MAX_PRIORITY, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f7554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f7559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f7560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set f7561h;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f7562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f7563b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f7566e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private l f7564c = l.NOT_REQUIRED;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f7567f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f7568g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Set f7569h = new LinkedHashSet();

        public final b a() {
            Set setJ0 = AbstractC2399p.J0(this.f7569h);
            long j10 = this.f7567f;
            long j11 = this.f7568g;
            return new b(this.f7564c, this.f7562a, this.f7563b, this.f7565d, this.f7566e, j10, j11, setJ0);
        }

        public final a b(l networkType) {
            kotlin.jvm.internal.q.g(networkType, "networkType");
            this.f7564c = networkType;
            return this;
        }
    }

    /* JADX INFO: renamed from: T1.b$b, reason: collision with other inner class name */
    public static final class C0161b {
        public /* synthetic */ C0161b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0161b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f7570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f7571b;

        public c(Uri uri, boolean z10) {
            kotlin.jvm.internal.q.g(uri, "uri");
            this.f7570a = uri;
            this.f7571b = z10;
        }

        public final Uri a() {
            return this.f7570a;
        }

        public final boolean b() {
            return this.f7571b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!kotlin.jvm.internal.q.b(c.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            c cVar = (c) obj;
            return kotlin.jvm.internal.q.b(this.f7570a, cVar.f7570a) && this.f7571b == cVar.f7571b;
        }

        public int hashCode() {
            return (this.f7570a.hashCode() * 31) + Boolean.hashCode(this.f7571b);
        }
    }

    public b(l requiredNetworkType, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set contentUriTriggers) {
        kotlin.jvm.internal.q.g(requiredNetworkType, "requiredNetworkType");
        kotlin.jvm.internal.q.g(contentUriTriggers, "contentUriTriggers");
        this.f7554a = requiredNetworkType;
        this.f7555b = z10;
        this.f7556c = z11;
        this.f7557d = z12;
        this.f7558e = z13;
        this.f7559f = j10;
        this.f7560g = j11;
        this.f7561h = contentUriTriggers;
    }

    public final long a() {
        return this.f7560g;
    }

    public final long b() {
        return this.f7559f;
    }

    public final Set c() {
        return this.f7561h;
    }

    public final l d() {
        return this.f7554a;
    }

    public final boolean e() {
        return !this.f7561h.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !kotlin.jvm.internal.q.b(b.class, obj.getClass())) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f7555b == bVar.f7555b && this.f7556c == bVar.f7556c && this.f7557d == bVar.f7557d && this.f7558e == bVar.f7558e && this.f7559f == bVar.f7559f && this.f7560g == bVar.f7560g && this.f7554a == bVar.f7554a) {
            return kotlin.jvm.internal.q.b(this.f7561h, bVar.f7561h);
        }
        return false;
    }

    public final boolean f() {
        return this.f7557d;
    }

    public final boolean g() {
        return this.f7555b;
    }

    public final boolean h() {
        return this.f7556c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f7554a.hashCode() * 31) + (this.f7555b ? 1 : 0)) * 31) + (this.f7556c ? 1 : 0)) * 31) + (this.f7557d ? 1 : 0)) * 31) + (this.f7558e ? 1 : 0)) * 31;
        long j10 = this.f7559f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f7560g;
        return ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f7561h.hashCode();
    }

    public final boolean i() {
        return this.f7558e;
    }

    public /* synthetic */ b(l lVar, boolean z10, boolean z11, boolean z12, boolean z13, long j10, long j11, Set set, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? l.NOT_REQUIRED : lVar, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13, (i10 & 32) != 0 ? -1L : j10, (i10 & 64) != 0 ? -1L : j11, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? U.e() : set);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(b other) {
        kotlin.jvm.internal.q.g(other, "other");
        boolean z10 = other.f7555b;
        boolean z11 = other.f7556c;
        this(other.f7554a, z10, z11, other.f7557d, other.f7558e, other.f7559f, other.f7560g, other.f7561h);
    }
}
