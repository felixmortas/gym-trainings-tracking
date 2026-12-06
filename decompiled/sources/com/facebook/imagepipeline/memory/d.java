package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;
import kotlin.jvm.internal.q;
import p182n4.F;
import p182n4.G;

/* JADX INFO: loaded from: classes.dex */
public class d extends a implements p324y3.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f19646k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p324y3.d memoryTrimmableRegistry, F poolParams, G poolStatsTracker) {
        super(memoryTrimmableRegistry, poolParams, poolStatsTracker);
        q.g(memoryTrimmableRegistry, "memoryTrimmableRegistry");
        q.g(poolParams, "poolParams");
        q.g(poolStatsTracker, "poolStatsTracker");
        SparseIntArray sparseIntArray = poolParams.f32501c;
        if (sparseIntArray != null) {
            this.f19646k = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f19646k[i10] = sparseIntArray.keyAt(i10);
            }
        } else {
            this.f19646k = new int[0];
        }
        q();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public int m(byte[] value) {
        q.g(value, "value");
        return value.length;
    }

    @Override // com.facebook.imagepipeline.memory.a
    protected int l(int i10) {
        if (i10 <= 0) {
            throw new a.b(Integer.valueOf(i10));
        }
        for (int i11 : this.f19646k) {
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
    public byte[] e(int i10) {
        return new byte[i10];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void i(byte[] value) {
        q.g(value, "value");
    }
}
