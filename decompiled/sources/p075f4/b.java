package p075f4;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import p293vb.k;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f28024c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Lazy f28025d = k.a(new Function0() { // from class: f4.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return b.e();
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28027b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Pattern d() {
            Object value = b.f28025d.getValue();
            q.f(value, "getValue(...)");
            return (Pattern) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(int i10) {
            return i10 == Integer.MAX_VALUE ? "" : String.valueOf(i10);
        }

        public final b b(int i10) {
            p285v3.k.b(Boolean.valueOf(i10 >= 0));
            return new b(i10, ViewDefaults.NUMBER_OF_LINES);
        }

        public final b c(String str) {
            if (str == null) {
                return null;
            }
            try {
                String[] strArrSplit = d().split(str);
                p285v3.k.b(Boolean.valueOf(strArrSplit.length == 4));
                p285v3.k.b(Boolean.valueOf(q.b(strArrSplit[0], "bytes")));
                String str2 = strArrSplit[1];
                q.f(str2, "get(...)");
                int i10 = Integer.parseInt(str2);
                String str3 = strArrSplit[2];
                q.f(str3, "get(...)");
                int i11 = Integer.parseInt(str3);
                String str4 = strArrSplit[3];
                q.f(str4, "get(...)");
                int i12 = Integer.parseInt(str4);
                p285v3.k.b(Boolean.valueOf(i11 > i10));
                p285v3.k.b(Boolean.valueOf(i12 > i11));
                return i11 < i12 - 1 ? new b(i10, i11) : new b(i10, ViewDefaults.NUMBER_OF_LINES);
            } catch (IllegalArgumentException e10) {
                N n10 = N.f30998a;
                String str5 = String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1));
                q.f(str5, "format(...)");
                throw new IllegalArgumentException(str5, e10);
            }
        }

        public final b e(int i10) {
            p285v3.k.b(Boolean.valueOf(i10 > 0));
            return new b(0, i10);
        }

        private a() {
        }
    }

    public b(int i10, int i11) {
        this.f28026a = i10;
        this.f28027b = i11;
    }

    public static final b d(int i10) {
        return f28024c.b(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pattern e() {
        return Pattern.compile("[-/ ]");
    }

    public static final b g(int i10) {
        return f28024c.e(i10);
    }

    public final boolean c(b bVar) {
        return bVar != null && this.f28026a <= bVar.f28026a && bVar.f28027b <= this.f28027b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!q.b(b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        q.e(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
        b bVar = (b) obj;
        return this.f28026a == bVar.f28026a && this.f28027b == bVar.f28027b;
    }

    public final String f() {
        N n10 = N.f30998a;
        a aVar = f28024c;
        String str = String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{aVar.f(this.f28026a), aVar.f(this.f28027b)}, 2));
        q.f(str, "format(...)");
        return str;
    }

    public int hashCode() {
        return (this.f28026a * 31) + this.f28027b;
    }

    public String toString() {
        N n10 = N.f30998a;
        a aVar = f28024c;
        String str = String.format(null, "%s-%s", Arrays.copyOf(new Object[]{aVar.f(this.f28026a), aVar.f(this.f28027b)}, 2));
        q.f(str, "format(...)");
        return str;
    }
}
