package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p261t5.h;
import p261t5.m;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CctBackendFactory implements p261t5.d {
    @Override // p261t5.d
    public m create(h hVar) {
        return new d(hVar.b(), hVar.e(), hVar.d());
    }
}
