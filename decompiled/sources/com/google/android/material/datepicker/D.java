package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class D extends RecyclerView.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p f22275d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22276a;

        a(int i10) {
            this.f22276a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            D.this.f22275d.P(D.this.f22275d.G().x(u.x(this.f22276a, D.this.f22275d.I().f22432b)));
            D.this.f22275d.Q(p.l.DAY);
        }
    }

    public static class b extends RecyclerView.F {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f22278u;

        b(TextView textView) {
            super(textView);
            this.f22278u = textView;
        }
    }

    D(p pVar) {
        this.f22275d = pVar;
    }

    private View.OnClickListener A(int i10) {
        return new a(i10);
    }

    int B(int i10) {
        return i10 - this.f22275d.G().D().f22433c;
    }

    int C(int i10) {
        return this.f22275d.G().D().f22433c + i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void o(b bVar, int i10) {
        int iC = C(i10);
        bVar.f22278u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iC)));
        TextView textView = bVar.f22278u;
        textView.setContentDescription(k.i(textView.getContext(), iC));
        C1735c c1735cH = this.f22275d.H();
        Calendar calendarK = C.k();
        C1734b c1734b = calendarK.get(1) == iC ? c1735cH.f22307f : c1735cH.f22305d;
        Iterator it = this.f22275d.J().r().iterator();
        while (it.hasNext()) {
            calendarK.setTimeInMillis(((Long) it.next()).longValue());
            if (calendarK.get(1) == iC) {
                c1734b = c1735cH.f22306e;
            }
        }
        c1734b.d(bVar.f22278u);
        bVar.f22278u.setOnClickListener(A(iC));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public b q(ViewGroup viewGroup, int i10) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p210p6.g.f34052q, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f22275d.G().E();
    }
}
