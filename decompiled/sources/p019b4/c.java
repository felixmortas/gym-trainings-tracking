package p019b4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16861c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f16862d = new c("UNKNOWN", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f16864b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public interface b {
        c determineFormat(byte[] bArr, int i10);

        int getHeaderSize();
    }

    public c(String name, String str) {
        q.g(name, "name");
        this.f16863a = name;
        this.f16864b = str;
    }

    public final String a() {
        return this.f16863a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return q.b(this.f16863a, cVar.f16863a) && q.b(this.f16864b, cVar.f16864b);
    }

    public int hashCode() {
        int iHashCode = this.f16863a.hashCode() * 31;
        String str = this.f16864b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return this.f16863a;
    }
}
