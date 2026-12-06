package Cc;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
public final class S {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f1397h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public S f1403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public S f1404g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public S() {
        this.f1398a = new byte[8192];
        this.f1402e = true;
        this.f1401d = false;
    }

    public final void a() {
        int i10;
        S s10 = this.f1404g;
        if (s10 == this) {
            throw new IllegalStateException("cannot compact");
        }
        kotlin.jvm.internal.q.d(s10);
        if (s10.f1402e) {
            int i11 = this.f1400c - this.f1399b;
            S s11 = this.f1404g;
            kotlin.jvm.internal.q.d(s11);
            int i12 = 8192 - s11.f1400c;
            S s12 = this.f1404g;
            kotlin.jvm.internal.q.d(s12);
            if (s12.f1401d) {
                i10 = 0;
            } else {
                S s13 = this.f1404g;
                kotlin.jvm.internal.q.d(s13);
                i10 = s13.f1399b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            S s14 = this.f1404g;
            kotlin.jvm.internal.q.d(s14);
            g(s14, i11);
            b();
            T.b(this);
        }
    }

    public final S b() {
        S s10 = this.f1403f;
        if (s10 == this) {
            s10 = null;
        }
        S s11 = this.f1404g;
        kotlin.jvm.internal.q.d(s11);
        s11.f1403f = this.f1403f;
        S s12 = this.f1403f;
        kotlin.jvm.internal.q.d(s12);
        s12.f1404g = this.f1404g;
        this.f1403f = null;
        this.f1404g = null;
        return s10;
    }

    public final S c(S segment) {
        kotlin.jvm.internal.q.g(segment, "segment");
        segment.f1404g = this;
        segment.f1403f = this.f1403f;
        S s10 = this.f1403f;
        kotlin.jvm.internal.q.d(s10);
        s10.f1404g = segment;
        this.f1403f = segment;
        return segment;
    }

    public final S d() {
        this.f1401d = true;
        return new S(this.f1398a, this.f1399b, this.f1400c, true, false);
    }

    public final S e(int i10) {
        S sC;
        if (i10 <= 0 || i10 > this.f1400c - this.f1399b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            sC = d();
        } else {
            sC = T.c();
            byte[] bArr = this.f1398a;
            byte[] bArr2 = sC.f1398a;
            int i11 = this.f1399b;
            AbstractC2392i.i(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        sC.f1400c = sC.f1399b + i10;
        this.f1399b += i10;
        S s10 = this.f1404g;
        kotlin.jvm.internal.q.d(s10);
        s10.c(sC);
        return sC;
    }

    public final S f() {
        byte[] bArr = this.f1398a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.q.f(bArrCopyOf, "copyOf(...)");
        return new S(bArrCopyOf, this.f1399b, this.f1400c, false, true);
    }

    public final void g(S sink, int i10) {
        kotlin.jvm.internal.q.g(sink, "sink");
        if (!sink.f1402e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f1400c;
        if (i11 + i10 > 8192) {
            if (sink.f1401d) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.f1399b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f1398a;
            AbstractC2392i.i(bArr, bArr, 0, i12, i11, 2, null);
            sink.f1400c -= sink.f1399b;
            sink.f1399b = 0;
        }
        byte[] bArr2 = this.f1398a;
        byte[] bArr3 = sink.f1398a;
        int i13 = sink.f1400c;
        int i14 = this.f1399b;
        AbstractC2392i.e(bArr2, bArr3, i13, i14, i14 + i10);
        sink.f1400c += i10;
        this.f1399b += i10;
    }

    public S(byte[] data, int i10, int i11, boolean z10, boolean z11) {
        kotlin.jvm.internal.q.g(data, "data");
        this.f1398a = data;
        this.f1399b = i10;
        this.f1400c = i11;
        this.f1401d = z10;
        this.f1402e = z11;
    }
}
