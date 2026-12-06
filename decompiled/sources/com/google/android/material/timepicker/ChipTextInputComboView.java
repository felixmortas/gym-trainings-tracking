package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1096a;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Chip f22897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextInputLayout f22898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EditText f22899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextWatcher f22900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f22901e;

    private class b extends com.google.android.material.internal.j {
        private b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f22897a.setText(ChipTextInputComboView.this.d("00"));
                return;
            }
            String strD = ChipTextInputComboView.this.d(editable);
            Chip chip = ChipTextInputComboView.this.f22897a;
            if (TextUtils.isEmpty(strD)) {
                strD = ChipTextInputComboView.this.d("00");
            }
            chip.setText(strD);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(CharSequence charSequence) {
        return h.d(getResources(), charSequence);
    }

    private void h() {
        this.f22899c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    public void c(InputFilter inputFilter) {
        InputFilter[] filters = this.f22899c.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f22899c.setFilters(inputFilterArr);
    }

    public TextInputLayout e() {
        return this.f22898b;
    }

    public void f(C1096a c1096a) {
        AbstractC1099b0.n0(this.f22897a, c1096a);
    }

    public void g(CharSequence charSequence) {
        String strD = d(charSequence);
        this.f22897a.setText(strD);
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        this.f22899c.removeTextChangedListener(this.f22900d);
        this.f22899c.setText(strD);
        this.f22899c.addTextChangedListener(this.f22900d);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f22897a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f22897a.setChecked(z10);
        this.f22899c.setVisibility(z10 ? 0 : 4);
        this.f22897a.setVisibility(z10 ? 8 : 0);
        if (isChecked()) {
            com.google.android.material.internal.n.k(this.f22899c, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f22897a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f22897a.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f22897a.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(p210p6.g.f34042g, (ViewGroup) this, false);
        this.f22897a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(p210p6.g.f34043h, (ViewGroup) this, false);
        this.f22898b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f22899c = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f22900d = bVar;
        editText.addTextChangedListener(bVar);
        h();
        addView(chip);
        addView(textInputLayout);
        this.f22901e = (TextView) findViewById(p210p6.e.f34025r);
        editText.setId(AbstractC1099b0.k());
        AbstractC1099b0.z0(this.f22901e, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
