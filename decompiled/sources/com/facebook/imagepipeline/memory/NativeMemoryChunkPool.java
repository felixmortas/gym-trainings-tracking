package com.facebook.imagepipeline.memory;

import p182n4.F;
import p182n4.G;

/* JADX INFO: loaded from: classes.dex */
@p285v3.d
public class NativeMemoryChunkPool extends e {
    @p285v3.d
    public NativeMemoryChunkPool(p324y3.d dVar, F f10, G g10) {
        super(dVar, f10, g10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.a
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public NativeMemoryChunk e(int i10) {
        return new NativeMemoryChunk(i10);
    }
}
