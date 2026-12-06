package Ob;

import java.util.NoSuchElementException;
import p306wb.I;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5600d;

    public f(int i10, int i11, int i12) {
        this.f5597a = i12;
        this.f5598b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f5599c = z10;
        this.f5600d = z10 ? i10 : i11;
    }

    @Override // p306wb.I
    public int b() {
        int i10 = this.f5600d;
        if (i10 != this.f5598b) {
            this.f5600d = this.f5597a + i10;
            return i10;
        }
        if (!this.f5599c) {
            throw new NoSuchElementException();
        }
        this.f5599c = false;
        return i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f5599c;
    }
}
