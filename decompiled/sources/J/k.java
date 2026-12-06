package J;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f3694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f3697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3698e;

        public b(Uri uri, int i10, int i11, boolean z10, int i12) {
            this.f3694a = (Uri) L.g.g(uri);
            this.f3695b = i10;
            this.f3696c = i11;
            this.f3697d = z10;
            this.f3698e = i12;
        }

        static b a(Uri uri, int i10, int i11, boolean z10, int i12) {
            return new b(uri, i10, i11, z10, i12);
        }

        public int b() {
            return this.f3698e;
        }

        public int c() {
            return this.f3695b;
        }

        public Uri d() {
            return this.f3694a;
        }

        public int e() {
            return this.f3696c;
        }

        public boolean f() {
            return this.f3697d;
        }
    }

    public static class c {
        public abstract void a(int i10);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return C.j.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, e eVar) {
        return d.e(context, C.i.a(new Object[]{eVar}), cancellationSignal);
    }

    public static Typeface c(Context context, List list, int i10, boolean z10, int i11, Handler handler, c cVar) {
        J.a aVar = new J.a(cVar, l.b(handler));
        if (!z10) {
            return i.d(context, list, i10, null, aVar);
        }
        if (list.size() <= 1) {
            return i.e(context, (e) list.get(0), aVar, i10, i11);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f3693b;

        public a(int i10, b[] bVarArr) {
            this.f3692a = i10;
            this.f3693b = Collections.singletonList(bVarArr);
        }

        static a a(int i10, List list) {
            return new a(i10, list);
        }

        static a b(int i10, b[] bVarArr) {
            return new a(i10, bVarArr);
        }

        public b[] c() {
            return (b[]) this.f3693b.get(0);
        }

        public List d() {
            return this.f3693b;
        }

        public int e() {
            return this.f3692a;
        }

        boolean f() {
            return this.f3693b.size() > 1;
        }

        a(int i10, List list) {
            this.f3692a = i10;
            this.f3693b = list;
        }
    }
}
