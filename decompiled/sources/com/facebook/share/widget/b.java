package com.facebook.share.widget;

import android.content.Context;
import p286v4.C2302e;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends d {
    public b(Context context) {
        super(context, null, 0, "fb_send_button_create", "fb_send_button_did_tap");
    }

    @Override // com.facebook.AbstractC1507u
    protected int getDefaultRequestCode() {
        return C2302e.c.Message.b();
    }

    @Override // com.facebook.AbstractC1507u
    protected int getDefaultStyleResource() {
        return Q4.a.f6150a;
    }

    @Override // com.facebook.share.widget.d
    protected e getDialog() {
        a aVar;
        if (getFragment() != null) {
            aVar = new a(getFragment(), getRequestCode());
        } else {
            aVar = getNativeFragment() != null ? new a(getNativeFragment(), getRequestCode()) : new a(getActivity(), getRequestCode());
        }
        aVar.l(getCallbackManager());
        return aVar;
    }
}
