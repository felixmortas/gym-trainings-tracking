package Ob;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2398o;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends AbstractC2398o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5590d;

    public b(char c10, char c11, int i10) {
        this.f5587a = i10;
        this.f5588b = c11;
        boolean z10 = false;
        if (i10 <= 0 ? q.i(c10, c11) >= 0 : q.i(c10, c11) <= 0) {
            z10 = true;
        }
        this.f5589c = z10;
        this.f5590d = z10 ? c10 : c11;
    }

    @Override // p306wb.AbstractC2398o
    public char b() {
        int i10 = this.f5590d;
        if (i10 != this.f5588b) {
            this.f5590d = this.f5587a + i10;
        } else {
            if (!this.f5589c) {
                throw new NoSuchElementException();
            }
            this.f5589c = false;
        }
        return (char) i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f5589c;
    }
}
