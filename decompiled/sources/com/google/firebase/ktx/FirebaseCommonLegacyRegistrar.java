package com.google.firebase.ktx;

import U6.C0994c;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p185n7.h;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class FirebaseCommonLegacyRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C0994c> getComponents() {
        return AbstractC2399p.e(h.b("fire-core-ktx", "21.0.0"));
    }
}
