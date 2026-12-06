package com.facebook.share.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.AbstractC1507u;
import com.facebook.M;
import com.facebook.r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends AbstractC1507u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private S4.e f20467j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20468k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f20469l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private r f20470m;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (A4.a.c(this)) {
                return;
            }
            try {
                d.this.b(view);
                d.this.getDialog().m(d.this.getShareContent());
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        }
    }

    protected d(Context context, AttributeSet attributeSet, int i10, String str, String str2) {
        super(context, attributeSet, i10, 0, str, str2);
        this.f20468k = 0;
        this.f20469l = false;
        this.f20468k = isInEditMode() ? 0 : getDefaultRequestCode();
        o(false);
    }

    private void o(boolean z10) {
        setEnabled(z10);
        this.f20469l = false;
    }

    @Override // com.facebook.AbstractC1507u
    protected void c(Context context, AttributeSet attributeSet, int i10, int i11) {
        super.c(context, attributeSet, i10, i11);
        setInternalOnClickListener(getShareOnClickListener());
    }

    protected r getCallbackManager() {
        return this.f20470m;
    }

    protected abstract e getDialog();

    @Override // com.facebook.AbstractC1507u
    public int getRequestCode() {
        return this.f20468k;
    }

    public S4.e getShareContent() {
        return this.f20467j;
    }

    protected View.OnClickListener getShareOnClickListener() {
        return new a();
    }

    protected boolean n() {
        return getDialog().b(getShareContent());
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f20469l = true;
    }

    protected void setRequestCode(int i10) {
        if (!M.H(i10)) {
            this.f20468k = i10;
            return;
        }
        throw new IllegalArgumentException("Request code " + i10 + " cannot be within the range reserved by the Facebook SDK.");
    }

    public void setShareContent(S4.e eVar) {
        this.f20467j = eVar;
        if (this.f20469l) {
            return;
        }
        o(n());
    }
}
