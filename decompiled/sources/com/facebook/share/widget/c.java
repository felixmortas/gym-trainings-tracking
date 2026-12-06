package com.facebook.share.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import p286v4.C2302e;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends d {
    public c(Context context) {
        super(context, null, 0, "fb_share_button_create", "fb_share_button_did_tap");
    }

    @Override // com.facebook.share.widget.d, com.facebook.AbstractC1507u
    protected void c(Context context, AttributeSet attributeSet, int i10, int i11) {
        super.c(context, attributeSet, i10, i11);
        setCompoundDrawablesWithIntrinsicBounds(p112i.a.b(getContext(), p233r3.b.f35092a), (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // com.facebook.AbstractC1507u
    protected int getDefaultRequestCode() {
        return C2302e.c.Share.b();
    }

    @Override // com.facebook.AbstractC1507u
    protected int getDefaultStyleResource() {
        return Q4.a.f6151b;
    }

    @Override // com.facebook.share.widget.d
    protected e getDialog() {
        e eVar;
        if (getFragment() != null) {
            eVar = new e(getFragment(), getRequestCode());
        } else {
            eVar = getNativeFragment() != null ? new e(getNativeFragment(), getRequestCode()) : new e(getActivity(), getRequestCode());
        }
        eVar.l(getCallbackManager());
        return eVar;
    }
}
