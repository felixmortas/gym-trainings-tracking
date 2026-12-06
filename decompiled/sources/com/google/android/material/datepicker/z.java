package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class z implements j {
    public static final Parcelable.Creator<z> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f22454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f22455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SimpleDateFormat f22456c;

    class a extends g {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ x f22457i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f22458j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, C1733a c1733a, x xVar, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, c1733a);
            this.f22457i = xVar;
            this.f22458j = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.g
        void d() {
            z.this.f22454a = this.f22458j.getError();
            this.f22457i.a();
        }

        @Override // com.google.android.material.datepicker.g
        void e(Long l10) {
            if (l10 == null) {
                z.this.v();
            } else {
                z.this.u(l10.longValue());
            }
            z.this.f22454a = null;
            this.f22457i.b(z.this.s());
        }
    }

    class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public z createFromParcel(Parcel parcel) {
            z zVar = new z();
            zVar.f22455b = (Long) parcel.readValue(Long.class.getClassLoader());
            return zVar;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public z[] newArray(int i10) {
            return new z[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        this.f22455b = null;
    }

    @Override // com.google.android.material.datepicker.j
    public int b() {
        return p210p6.h.f34097x;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.j
    public String e(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f22455b;
        return resources.getString(p210p6.h.f34094u, l10 == null ? resources.getString(p210p6.h.f34095v) : k.k(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.j
    public int f(Context context) {
        return D6.b.d(context, p210p6.a.f33909w, r.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.j
    public String i(Context context) {
        Resources resources = context.getResources();
        Long l10 = this.f22455b;
        if (l10 == null) {
            return resources.getString(p210p6.h.f34098y);
        }
        return resources.getString(p210p6.h.f34096w, k.k(l10.longValue()));
    }

    @Override // com.google.android.material.datepicker.j
    public Collection k() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.j
    public View n(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, C1733a c1733a, x xVar) {
        View viewInflate = layoutInflater.inflate(p210p6.g.f34055t, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(p210p6.e.f33994N);
        EditText editText = textInputLayout.getEditText();
        if (com.google.android.material.internal.e.b()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatF = this.f22456c;
        boolean z10 = simpleDateFormatF != null;
        if (!z10) {
            simpleDateFormatF = C.f();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatF;
        String pattern = z10 ? simpleDateFormat.toPattern() : C.g(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l10 = this.f22455b;
        if (l10 != null) {
            editText.setText(simpleDateFormat.format(l10));
        }
        editText.addTextChangedListener(new a(pattern, simpleDateFormat, textInputLayout, c1733a, xVar, textInputLayout));
        j.m(editText);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.j
    public boolean q() {
        return this.f22455b != null;
    }

    @Override // com.google.android.material.datepicker.j
    public Collection r() {
        ArrayList arrayList = new ArrayList();
        Long l10 = this.f22455b;
        if (l10 != null) {
            arrayList.add(l10);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.j
    public void u(long j10) {
        this.f22455b = Long.valueOf(j10);
    }

    @Override // com.google.android.material.datepicker.j
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Long s() {
        return this.f22455b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeValue(this.f22455b);
    }

    @Override // com.google.android.material.datepicker.j
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void l(Long l10) {
        this.f22455b = l10 == null ? null : Long.valueOf(C.a(l10.longValue()));
    }
}
