package androidx.biometric;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC1070c;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import androidx.lifecycle.L;
import androidx.lifecycle.v;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;

/* JADX INFO: loaded from: classes.dex */
public class k extends DialogInterfaceOnCancelListenerC1186o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Handler f11957a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Runnable f11958b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    androidx.biometric.f f11959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f11962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    TextView f11963g;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.B();
        }
    }

    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            k.this.f11959c.a0(true);
        }
    }

    class c implements v {
        c() {
        }

        @Override // androidx.lifecycle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Integer num) {
            k kVar = k.this;
            kVar.f11957a.removeCallbacks(kVar.f11958b);
            k.this.D(num.intValue());
            k.this.E(num.intValue());
            k kVar2 = k.this;
            kVar2.f11957a.postDelayed(kVar2.f11958b, HTTPTimeoutManager.REDUCED_TIMEOUT_MS);
        }
    }

    class d implements v {
        d() {
        }

        @Override // androidx.lifecycle.v
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CharSequence charSequence) {
            k kVar = k.this;
            kVar.f11957a.removeCallbacks(kVar.f11958b);
            k.this.F(charSequence);
            k kVar2 = k.this;
            kVar2.f11957a.postDelayed(kVar2.f11958b, HTTPTimeoutManager.REDUCED_TIMEOUT_MS);
        }
    }

    private static class e {
        static void a(Drawable drawable) {
            if (drawable instanceof AnimatedVectorDrawable) {
                ((AnimatedVectorDrawable) drawable).start();
            }
        }
    }

    private static class f {
        static int a() {
            return o.f11973a;
        }
    }

    static k A() {
        return new k();
    }

    private boolean C(int i10, int i11) {
        if (i10 == 0 && i11 == 1) {
            return false;
        }
        if (i10 == 1 && i11 == 2) {
            return true;
        }
        return i10 == 2 && i11 == 1;
    }

    private void x() {
        AbstractActivityC1191u activity = getActivity();
        if (activity == null) {
            return;
        }
        androidx.biometric.f fVar = (androidx.biometric.f) new L(activity).a(androidx.biometric.f.class);
        this.f11959c = fVar;
        fVar.s().h(this, new c());
        this.f11959c.q().h(this, new d());
    }

    private Drawable y(int i10, int i11) {
        int i12;
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
            return null;
        }
        if (i10 == 0 && i11 == 1) {
            i12 = q.f11976b;
        } else if (i10 == 1 && i11 == 2) {
            i12 = q.f11975a;
        } else if (i10 == 2 && i11 == 1) {
            i12 = q.f11976b;
        } else {
            if (i10 != 1 || i11 != 3) {
                return null;
            }
            i12 = q.f11976b;
        }
        return androidx.core.content.c.e(context, i12);
    }

    private int z(int i10) {
        Context context = getContext();
        AbstractActivityC1191u activity = getActivity();
        if (context == null || activity == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes(typedValue.data, new int[]{i10});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    void B() {
        Context context = getContext();
        if (context == null) {
            Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
        } else {
            this.f11959c.Y(1);
            this.f11959c.W(context.getString(t.f11984c));
        }
    }

    void D(int i10) {
        int iR;
        Drawable drawableY;
        if (this.f11962f == null || (drawableY = y((iR = this.f11959c.r()), i10)) == null) {
            return;
        }
        this.f11962f.setImageDrawable(drawableY);
        if (C(iR, i10)) {
            e.a(drawableY);
        }
        this.f11959c.X(i10);
    }

    void E(int i10) {
        TextView textView = this.f11963g;
        if (textView != null) {
            textView.setTextColor(i10 == 2 ? this.f11960d : this.f11961e);
        }
    }

    void F(CharSequence charSequence) {
        TextView textView = this.f11963g;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        this.f11959c.U(true);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        x();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f11960d = z(f.a());
        } else {
            Context context = getContext();
            this.f11960d = context != null ? androidx.core.content.c.c(context, p.f11974a) : 0;
        }
        this.f11961e = z(R.attr.textColorSecondary);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public Dialog onCreateDialog(Bundle bundle) {
        DialogInterfaceC1070c.a aVar = new DialogInterfaceC1070c.a(requireContext());
        aVar.setTitle(this.f11959c.x());
        View viewInflate = LayoutInflater.from(aVar.getContext()).inflate(s.f11981a, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(r.f11980d);
        if (textView != null) {
            CharSequence charSequenceW = this.f11959c.w();
            if (TextUtils.isEmpty(charSequenceW)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequenceW);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(r.f11977a);
        if (textView2 != null) {
            CharSequence charSequenceP = this.f11959c.p();
            if (TextUtils.isEmpty(charSequenceP)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(charSequenceP);
            }
        }
        this.f11962f = (ImageView) viewInflate.findViewById(r.f11979c);
        this.f11963g = (TextView) viewInflate.findViewById(r.f11978b);
        aVar.f(androidx.biometric.b.c(this.f11959c.f()) ? getString(t.f11982a) : this.f11959c.v(), new b());
        aVar.setView(viewInflate);
        DialogInterfaceC1070c dialogInterfaceC1070cCreate = aVar.create();
        dialogInterfaceC1070cCreate.setCanceledOnTouchOutside(false);
        return dialogInterfaceC1070cCreate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f11957a.removeCallbacksAndMessages(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f11959c.X(0);
        this.f11959c.Y(1);
        this.f11959c.W(getString(t.f11984c));
    }
}
