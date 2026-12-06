package p166m1;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32012a;

    /* JADX INFO: renamed from: m1.a$a, reason: collision with other inner class name */
    static final class C0584a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f32013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f32014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f32015d;

        public C0584a(int i10, long j10) {
            super(i10);
            this.f32013b = j10;
            this.f32014c = new ArrayList();
            this.f32015d = new ArrayList();
        }

        public void d(C0584a c0584a) {
            this.f32015d.add(c0584a);
        }

        public void e(b bVar) {
            this.f32014c.add(bVar);
        }

        public C0584a f(int i10) {
            int size = this.f32015d.size();
            for (int i11 = 0; i11 < size; i11++) {
                C0584a c0584a = (C0584a) this.f32015d.get(i11);
                if (c0584a.f32012a == i10) {
                    return c0584a;
                }
            }
            return null;
        }

        public b g(int i10) {
            int size = this.f32014c.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = (b) this.f32014c.get(i11);
                if (bVar.f32012a == i10) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // p166m1.a
        public String toString() {
            return a.a(this.f32012a) + " leaves: " + Arrays.toString(this.f32014c.toArray()) + " containers: " + Arrays.toString(this.f32015d.toArray());
        }
    }

    static final class b extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final B f32016b;

        public b(int i10, B b10) {
            super(i10);
            this.f32016b = b10;
        }
    }

    public a(int i10) {
        this.f32012a = i10;
    }

    public static String a(int i10) {
        return "" + ((char) ((i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY)) + ((char) ((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY)) + ((char) ((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY)) + ((char) (i10 & SetSpanOperation.SPAN_MAX_PRIORITY));
    }

    public static int b(int i10) {
        return i10 & 16777215;
    }

    public static int c(int i10) {
        return (i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY;
    }

    public String toString() {
        return a(this.f32012a);
    }
}
