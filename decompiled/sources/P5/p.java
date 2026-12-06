package P5;

import S5.C0913z;
import S5.Z;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f5772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f5773d;

    public p(Context context) {
        this(context, null);
    }

    private final void b(Context context) {
        View view = this.f5772c;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f5772c = Z.c(context, this.f5770a, this.f5771b);
        } catch (a6.c.a unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i10 = this.f5770a;
            int i11 = this.f5771b;
            C0913z c0913z = new C0913z(context, null);
            c0913z.a(context.getResources(), i10, i11);
            this.f5772c = c0913z;
        }
        addView(this.f5772c);
        this.f5772c.setEnabled(isEnabled());
        this.f5772c.setOnClickListener(this);
    }

    public void a(int i10, int i11) {
        this.f5770a = i10;
        this.f5771b = i11;
        b(getContext());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f5773d;
        if (onClickListener == null || view != this.f5772c) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i10) {
        a(this.f5770a, i10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f5772c.setEnabled(z10);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f5773d = onClickListener;
        View view = this.f5772c;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(Scope[] scopeArr) {
        a(this.f5770a, this.f5771b);
    }

    public void setSize(int i10) {
        a(i10, this.f5771b);
    }

    public p(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public p(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f5773d = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, N5.d.f5171b, 0, 0);
        try {
            this.f5770a = typedArrayObtainStyledAttributes.getInt(N5.d.f5172c, 0);
            this.f5771b = typedArrayObtainStyledAttributes.getInt(N5.d.f5173d, 2);
            typedArrayObtainStyledAttributes.recycle();
            a(this.f5770a, this.f5771b);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
