package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import p182n4.F;
import p182n4.G;
import p182n4.w;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f19647k;

    e(p324y3.d dVar, F f10, G g10) {
        super(dVar, f10, g10);
        SparseIntArray sparseIntArray = (SparseIntArray) k.g(f10.f32501c);
        this.f19647k = new int[sparseIntArray.size()];
        int i10 = 0;
        while (true) {
            int[] iArr = this.f19647k;
            if (i10 >= iArr.length) {
                q();
                return;
            } else {
                iArr[i10] = sparseIntArray.keyAt(i10);
                i10++;
            }
        }
    }

    int A() {
        return this.f19647k[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean s(w wVar) {
        k.g(wVar);
        return !wVar.isClosed();
    }

    @Override // com.facebook.imagepipeline.memory.a
    protected int l(int i10) {
        if (i10 <= 0) {
            throw new a.b(Integer.valueOf(i10));
        }
        for (int i11 : this.f19647k) {
            if (i11 >= i10) {
                return i11;
            }
        }
        return i10;
    }

    @Override // com.facebook.imagepipeline.memory.a
    protected int n(int i10) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(w wVar) {
        k.g(wVar);
        wVar.close();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public int m(w wVar) {
        k.g(wVar);
        return wVar.a();
    }
}
