package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
class w extends RecyclerView.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1733a f22445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f22446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p.m f22447f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f22448g;

    class a implements AdapterView.OnItemClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f22449a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f22449a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            if (this.f22449a.getAdapter().r(i10)) {
                w.this.f22447f.a(this.f22449a.getAdapter().getItem(i10).longValue());
            }
        }
    }

    public static class b extends RecyclerView.F {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final TextView f22451u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final MaterialCalendarGridView f22452v;

        b(LinearLayout linearLayout, boolean z10) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(p210p6.e.f33985E);
            this.f22451u = textView;
            AbstractC1099b0.o0(textView, true);
            this.f22452v = (MaterialCalendarGridView) linearLayout.findViewById(p210p6.e.f33981A);
            if (z10) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    w(Context context, j jVar, C1733a c1733a, n nVar, p.m mVar) {
        u uVarD = c1733a.D();
        u uVarZ = c1733a.z();
        u uVarC = c1733a.C();
        if (uVarD.compareTo(uVarC) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (uVarC.compareTo(uVarZ) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f22448g = (v.f22438f * p.K(context)) + (r.O(context) ? p.K(context) : 0);
        this.f22445d = c1733a;
        this.f22446e = jVar;
        this.f22447f = mVar;
        x(true);
    }

    u A(int i10) {
        return this.f22445d.D().F(i10);
    }

    CharSequence B(int i10) {
        return A(i10).D();
    }

    int C(u uVar) {
        return this.f22445d.D().G(uVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void o(b bVar, int i10) {
        u uVarF = this.f22445d.D().F(i10);
        bVar.f22451u.setText(uVarF.D());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f22452v.findViewById(p210p6.e.f33981A);
        if (materialCalendarGridView.getAdapter() == null || !uVarF.equals(materialCalendarGridView.getAdapter().f22440a)) {
            v vVar = new v(uVarF, this.f22446e, this.f22445d, null);
            materialCalendarGridView.setNumColumns(uVarF.f22434d);
            materialCalendarGridView.setAdapter((ListAdapter) vVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public b q(ViewGroup viewGroup, int i10) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(p210p6.g.f34050o, viewGroup, false);
        if (!r.O(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.q(-1, this.f22448g));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f22445d.B();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long f(int i10) {
        return this.f22445d.D().F(i10).E();
    }
}
