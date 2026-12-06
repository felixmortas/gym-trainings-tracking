package com.facebook.drawee.view;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends c {
    public d(Context context, S3.a aVar) {
        super(context);
        setHierarchy(aVar);
    }

    protected void inflateHierarchy(Context context, AttributeSet attributeSet) throws Throwable {
        if (p221q4.b.d()) {
            p221q4.b.a("GenericDraweeView#inflateHierarchy");
        }
        S3.b bVarD = S3.c.d(context, attributeSet);
        setAspectRatio(bVarD.f());
        setHierarchy(bVarD.a());
        if (p221q4.b.d()) {
            p221q4.b.b();
        }
    }
}
