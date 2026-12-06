package W4;

import com.amazon.a.a.o.b.f;
import com.facebook.systrace.TraceListener;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9027a = new a();

    /* JADX INFO: renamed from: W4.a$a, reason: collision with other inner class name */
    public enum EnumC0182a {
        THREAD('t'),
        PROCESS('p'),
        GLOBAL('g');


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f9032f = Cb.a.a(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f9033a;

        EnumC0182a(char c10) {
            this.f9033a = c10;
        }
    }

    private a() {
    }

    public static final void a(long j10, String sectionName, int i10) {
        q.g(sectionName, "sectionName");
        O1.a.a(sectionName, i10);
    }

    public static final void b(long j10, String sectionName, int i10, long j11) {
        q.g(sectionName, "sectionName");
        a(j10, sectionName, i10);
    }

    public static final void c(long j10, String sectionName) {
        q.g(sectionName, "sectionName");
        O1.a.c(sectionName);
    }

    public static final void d(long j10, String sectionName, String[] args, int i10) {
        q.g(sectionName, "sectionName");
        q.g(args, "args");
        O1.a.c(sectionName + f.f17906c + f9027a.e(args, i10));
    }

    private final String e(String[] strArr, int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 1; i11 < i10; i11 += 2) {
            String str = strArr[i11 - 1];
            String str2 = strArr[i11];
            sb2.append(str);
            sb2.append('=');
            sb2.append(str2);
            if (i11 < i10 - 1) {
                sb2.append(';');
            }
        }
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    public static final void f(long j10, String sectionName, int i10) {
        q.g(sectionName, "sectionName");
        g(j10, sectionName, i10);
    }

    public static final void g(long j10, String sectionName, int i10) {
        q.g(sectionName, "sectionName");
        O1.a.d(sectionName, i10);
    }

    public static final void h(long j10, String sectionName, int i10, long j11) {
        q.g(sectionName, "sectionName");
        g(j10, sectionName, i10);
    }

    public static final void i(long j10) {
        O1.a.f();
    }

    public static final boolean j(long j10) {
        return false;
    }

    public static final void l(long j10, String sectionName, int i10) {
        q.g(sectionName, "sectionName");
        a(j10, sectionName, i10);
    }

    public static final void m(long j10, String counterName, int i10) {
        q.g(counterName, "counterName");
        O1.a.j(counterName, i10);
    }

    public static final void o(long j10, String sectionName, Runnable block) {
        q.g(sectionName, "sectionName");
        q.g(block, "block");
        c(j10, sectionName);
        try {
            block.run();
        } finally {
            i(j10);
        }
    }

    public static final void k(TraceListener traceListener) {
    }

    public static final void p(TraceListener traceListener) {
    }

    public static final void n(long j10, String str, EnumC0182a enumC0182a) {
    }
}
