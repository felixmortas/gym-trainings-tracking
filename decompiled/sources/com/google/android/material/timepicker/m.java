package com.google.android.material.timepicker;

import M.A;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class m implements TimePickerView.f, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayout f23019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f23020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextWatcher f23021c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextWatcher f23022d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ChipTextInputComboView f23023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ChipTextInputComboView f23024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k f23025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final EditText f23026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final EditText f23027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MaterialButtonToggleGroup f23028j;

    class a extends com.google.android.material.internal.j {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    m.this.f23020b.B(0);
                } else {
                    m.this.f23020b.B(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    class b extends com.google.android.material.internal.j {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    m.this.f23020b.z(0);
                } else {
                    m.this.f23020b.z(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m.this.c(((Integer) view.getTag(p210p6.e.f33996P)).intValue());
        }
    }

    class d extends com.google.android.material.timepicker.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f23032b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, h hVar) {
            super(context, i10);
            this.f23032b = hVar;
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.v0(view.getResources().getString(this.f23032b.o(), String.valueOf(this.f23032b.v())));
        }
    }

    class e extends com.google.android.material.timepicker.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f23034b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Context context, int i10, h hVar) {
            super(context, i10);
            this.f23034b = hVar;
        }

        @Override // com.google.android.material.timepicker.a, androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.v0(view.getResources().getString(p210p6.h.f34085l, String.valueOf(this.f23034b.f23001e)));
        }
    }

    public m(LinearLayout linearLayout, h hVar) {
        this.f23019a = linearLayout;
        this.f23020b = hVar;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(p210p6.e.f34026s);
        this.f23023e = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(p210p6.e.f34023p);
        this.f23024f = chipTextInputComboView2;
        TextView textView = (TextView) chipTextInputComboView.findViewById(p210p6.e.f34025r);
        TextView textView2 = (TextView) chipTextInputComboView2.findViewById(p210p6.e.f34025r);
        textView.setText(resources.getString(p210p6.h.f34088o));
        textView2.setText(resources.getString(p210p6.h.f34087n));
        chipTextInputComboView.setTag(p210p6.e.f33996P, 12);
        chipTextInputComboView2.setTag(p210p6.e.f33996P, 10);
        if (hVar.f22999c == 0) {
            j();
        }
        c cVar = new c();
        chipTextInputComboView2.setOnClickListener(cVar);
        chipTextInputComboView.setOnClickListener(cVar);
        chipTextInputComboView2.c(hVar.w());
        chipTextInputComboView.c(hVar.x());
        this.f23026h = chipTextInputComboView2.e().getEditText();
        this.f23027i = chipTextInputComboView.e().getEditText();
        this.f23025g = new k(chipTextInputComboView2, chipTextInputComboView, hVar);
        chipTextInputComboView2.f(new d(linearLayout.getContext(), p210p6.h.f34082i, hVar));
        chipTextInputComboView.f(new e(linearLayout.getContext(), p210p6.h.f34084k, hVar));
        f();
    }

    public static /* synthetic */ void a(m mVar, MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        mVar.getClass();
        if (z10) {
            mVar.f23020b.C(i10 == p210p6.e.f34021n ? 1 : 0);
        }
    }

    private void d() {
        this.f23026h.addTextChangedListener(this.f23022d);
        this.f23027i.addTextChangedListener(this.f23021c);
    }

    private void g() {
        this.f23026h.removeTextChangedListener(this.f23022d);
        this.f23027i.removeTextChangedListener(this.f23021c);
    }

    private void i(h hVar) {
        g();
        Locale locale = this.f23019a.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(hVar.f23001e));
        String str2 = String.format(locale, "%02d", Integer.valueOf(hVar.v()));
        this.f23023e.g(str);
        this.f23024f.g(str2);
        d();
        k();
    }

    private void j() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f23019a.findViewById(p210p6.e.f34022o);
        this.f23028j = materialButtonToggleGroup;
        materialButtonToggleGroup.b(new MaterialButtonToggleGroup.d() { // from class: com.google.android.material.timepicker.l
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
            public final void a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i10, boolean z10) {
                m.a(this.f23018a, materialButtonToggleGroup2, i10, z10);
            }
        });
        this.f23028j.setVisibility(0);
        k();
    }

    private void k() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f23028j;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.e(this.f23020b.f23003g == 0 ? p210p6.e.f34020m : p210p6.e.f34021n);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void c(int i10) {
        this.f23020b.f23002f = i10;
        this.f23023e.setChecked(i10 == 12);
        this.f23024f.setChecked(i10 == 10);
        k();
    }

    public void e() {
        this.f23023e.setChecked(false);
        this.f23024f.setChecked(false);
    }

    public void f() {
        d();
        i(this.f23020b);
        this.f23025g.a();
    }

    public void h() {
        this.f23023e.setChecked(this.f23020b.f23002f == 12);
        this.f23024f.setChecked(this.f23020b.f23002f == 10);
    }

    @Override // com.google.android.material.timepicker.j
    public void hide() {
        View focusedChild = this.f23019a.getFocusedChild();
        if (focusedChild != null) {
            com.google.android.material.internal.n.g(focusedChild, false);
        }
        this.f23019a.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.j
    public void invalidate() {
        i(this.f23020b);
    }

    @Override // com.google.android.material.timepicker.j
    public void show() {
        this.f23019a.setVisibility(0);
        c(this.f23020b.f23002f);
    }
}
