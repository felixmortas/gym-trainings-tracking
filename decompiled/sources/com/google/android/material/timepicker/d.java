package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import com.google.android.material.button.MaterialButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends DialogInterfaceOnCancelListenerC1186o implements TimePickerView.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TimePickerView f22962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ViewStub f22963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i f22964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m f22965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j f22966i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f22967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f22968k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CharSequence f22970m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f22972o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f22974q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MaterialButton f22975r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Button f22976s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private h f22978u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f22958a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f22959b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f22960c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f22961d = new LinkedHashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f22969l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f22971n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f22973p = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22977t = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f22979v = 0;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = d.this.f22958a.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            d.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = d.this.f22959b.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            d.this.dismiss();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = d.this;
            dVar.f22977t = dVar.f22977t == 0 ? 1 : 0;
            d dVar2 = d.this;
            dVar2.P(dVar2.f22975r);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.d$d, reason: collision with other inner class name */
    public static final class C0374d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f22984b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CharSequence f22986d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f22988f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f22990h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h f22983a = new h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f22985c = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f22987e = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f22989g = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f22991i = 0;

        public d j() {
            return d.M(this);
        }

        public C0374d k(int i10) {
            this.f22983a.A(i10);
            return this;
        }

        public C0374d l(int i10) {
            this.f22984b = Integer.valueOf(i10);
            return this;
        }

        public C0374d m(int i10) {
            this.f22983a.B(i10);
            return this;
        }

        public C0374d n(CharSequence charSequence) {
            this.f22990h = charSequence;
            return this;
        }

        public C0374d o(CharSequence charSequence) {
            this.f22988f = charSequence;
            return this;
        }

        public C0374d p(int i10) {
            h hVar = this.f22983a;
            int i11 = hVar.f23000d;
            int i12 = hVar.f23001e;
            h hVar2 = new h(i10);
            this.f22983a = hVar2;
            hVar2.B(i12);
            this.f22983a.A(i11);
            return this;
        }

        public C0374d q(CharSequence charSequence) {
            this.f22986d = charSequence;
            return this;
        }
    }

    private Pair H(int i10) {
        if (i10 == 0) {
            return new Pair(Integer.valueOf(this.f22967j), Integer.valueOf(p210p6.h.f34089p));
        }
        if (i10 == 1) {
            return new Pair(Integer.valueOf(this.f22968k), Integer.valueOf(p210p6.h.f34086m));
        }
        throw new IllegalArgumentException("no icon for mode: " + i10);
    }

    private int K() {
        int i10 = this.f22979v;
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValueA = D6.b.a(requireContext(), p210p6.a.f33862A);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    private j L(int i10, TimePickerView timePickerView, ViewStub viewStub) {
        if (i10 != 0) {
            if (this.f22965h == null) {
                this.f22965h = new m((LinearLayout) viewStub.inflate(), this.f22978u);
            }
            this.f22965h.e();
            return this.f22965h;
        }
        i iVar = this.f22964g;
        if (iVar == null) {
            iVar = new i(timePickerView, this.f22978u);
        }
        this.f22964g = iVar;
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d M(C0374d c0374d) {
        d dVar = new d();
        Bundle bundle = new Bundle();
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", c0374d.f22983a);
        if (c0374d.f22984b != null) {
            bundle.putInt("TIME_PICKER_INPUT_MODE", c0374d.f22984b.intValue());
        }
        bundle.putInt("TIME_PICKER_TITLE_RES", c0374d.f22985c);
        if (c0374d.f22986d != null) {
            bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", c0374d.f22986d);
        }
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", c0374d.f22987e);
        if (c0374d.f22988f != null) {
            bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", c0374d.f22988f);
        }
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", c0374d.f22989g);
        if (c0374d.f22990h != null) {
            bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", c0374d.f22990h);
        }
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", c0374d.f22991i);
        dVar.setArguments(bundle);
        return dVar;
    }

    private void N(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        h hVar = (h) bundle.getParcelable("TIME_PICKER_TIME_MODEL");
        this.f22978u = hVar;
        if (hVar == null) {
            this.f22978u = new h();
        }
        this.f22977t = bundle.getInt("TIME_PICKER_INPUT_MODE", this.f22978u.f22999c != 1 ? 0 : 1);
        this.f22969l = bundle.getInt("TIME_PICKER_TITLE_RES", 0);
        this.f22970m = bundle.getCharSequence("TIME_PICKER_TITLE_TEXT");
        this.f22971n = bundle.getInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", 0);
        this.f22972o = bundle.getCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT");
        this.f22973p = bundle.getInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", 0);
        this.f22974q = bundle.getCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT");
        this.f22979v = bundle.getInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", 0);
    }

    private void O() {
        Button button = this.f22976s;
        if (button != null) {
            button.setVisibility(isCancelable() ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P(MaterialButton materialButton) {
        if (materialButton == null || this.f22962e == null || this.f22963f == null) {
            return;
        }
        j jVar = this.f22966i;
        if (jVar != null) {
            jVar.hide();
        }
        j jVarL = L(this.f22977t, this.f22962e, this.f22963f);
        this.f22966i = jVarL;
        jVarL.show();
        this.f22966i.invalidate();
        Pair pairH = H(this.f22977t);
        materialButton.setIconResource(((Integer) pairH.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) pairH.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }

    public static /* synthetic */ void x(d dVar) {
        j jVar = dVar.f22966i;
        if (jVar instanceof m) {
            ((m) jVar).h();
        }
    }

    public boolean F(DialogInterface.OnDismissListener onDismissListener) {
        return this.f22961d.add(onDismissListener);
    }

    public boolean G(View.OnClickListener onClickListener) {
        return this.f22958a.add(onClickListener);
    }

    public int I() {
        return this.f22978u.f23000d % 24;
    }

    public int J() {
        return this.f22978u.f23001e;
    }

    @Override // com.google.android.material.timepicker.TimePickerView.d
    public void e() {
        this.f22977t = 1;
        P(this.f22975r);
        this.f22965h.h();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f22960c.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        N(bundle);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), K());
        Context context = dialog.getContext();
        G6.g gVar = new G6.g(context, null, p210p6.a.f33912z, p210p6.i.f34115p);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p210p6.j.f34202K3, p210p6.a.f33912z, p210p6.i.f34115p);
        this.f22968k = typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34218M3, 0);
        this.f22967j = typedArrayObtainStyledAttributes.getResourceId(p210p6.j.f34226N3, 0);
        int color = typedArrayObtainStyledAttributes.getColor(p210p6.j.f34210L3, 0);
        typedArrayObtainStyledAttributes.recycle();
        gVar.L(context);
        gVar.V(ColorStateList.valueOf(color));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(gVar);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        gVar.U(AbstractC1099b0.u(window.getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(p210p6.g.f34045j, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(p210p6.e.f34032y);
        this.f22962e = timePickerView;
        timePickerView.F(this);
        this.f22963f = (ViewStub) viewGroup2.findViewById(p210p6.e.f34028u);
        this.f22975r = (MaterialButton) viewGroup2.findViewById(p210p6.e.f34030w);
        TextView textView = (TextView) viewGroup2.findViewById(p210p6.e.f34015h);
        int i10 = this.f22969l;
        if (i10 != 0) {
            textView.setText(i10);
        } else if (!TextUtils.isEmpty(this.f22970m)) {
            textView.setText(this.f22970m);
        }
        P(this.f22975r);
        Button button = (Button) viewGroup2.findViewById(p210p6.e.f34031x);
        button.setOnClickListener(new a());
        int i11 = this.f22971n;
        if (i11 != 0) {
            button.setText(i11);
        } else if (!TextUtils.isEmpty(this.f22972o)) {
            button.setText(this.f22972o);
        }
        Button button2 = (Button) viewGroup2.findViewById(p210p6.e.f34029v);
        this.f22976s = button2;
        button2.setOnClickListener(new b());
        int i12 = this.f22973p;
        if (i12 != 0) {
            this.f22976s.setText(i12);
        } else if (!TextUtils.isEmpty(this.f22974q)) {
            this.f22976s.setText(this.f22974q);
        }
        O();
        this.f22975r.setOnClickListener(new c());
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f22966i = null;
        this.f22964g = null;
        this.f22965h = null;
        TimePickerView timePickerView = this.f22962e;
        if (timePickerView != null) {
            timePickerView.F(null);
            this.f22962e = null;
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f22961d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("TIME_PICKER_TIME_MODEL", this.f22978u);
        bundle.putInt("TIME_PICKER_INPUT_MODE", this.f22977t);
        bundle.putInt("TIME_PICKER_TITLE_RES", this.f22969l);
        bundle.putCharSequence("TIME_PICKER_TITLE_TEXT", this.f22970m);
        bundle.putInt("TIME_PICKER_POSITIVE_BUTTON_TEXT_RES", this.f22971n);
        bundle.putCharSequence("TIME_PICKER_POSITIVE_BUTTON_TEXT", this.f22972o);
        bundle.putInt("TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES", this.f22973p);
        bundle.putCharSequence("TIME_PICKER_NEGATIVE_BUTTON_TEXT", this.f22974q);
        bundle.putInt("TIME_PICKER_OVERRIDE_THEME_RES_ID", this.f22979v);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f22966i instanceof m) {
            view.postDelayed(new Runnable() { // from class: com.google.android.material.timepicker.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.x(this.f22957a);
                }
            }, 100L);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        O();
    }
}
