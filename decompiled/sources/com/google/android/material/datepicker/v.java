package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class v extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f22438f = C.m().getMaximum(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f22439g = (C.m().getMaximum(5) + C.m().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final u f22440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final j f22441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Collection f22442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    C1735c f22443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final C1733a f22444e;

    v(u uVar, j jVar, C1733a c1733a, n nVar) {
        this.f22440a = uVar;
        this.f22441b = jVar;
        this.f22444e = c1733a;
        this.f22442c = jVar.r();
    }

    private String c(Context context, long j10) {
        return k.c(context, j10, l(j10), k(j10), g(j10));
    }

    private void f(Context context) {
        if (this.f22443d == null) {
            this.f22443d = new C1735c(context);
        }
    }

    private boolean j(long j10) {
        Iterator it = this.f22441b.r().iterator();
        while (it.hasNext()) {
            if (C.a(j10) == C.a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j10) {
        return C.k().getTimeInMillis() == j10;
    }

    private void o(TextView textView, long j10, int i10) {
        C1734b c1734b;
        if (textView == null) {
            return;
        }
        textView.setContentDescription(c(textView.getContext(), j10));
        if (this.f22444e.y().g(j10)) {
            textView.setEnabled(true);
            boolean zJ = j(j10);
            textView.setSelected(zJ);
            if (zJ) {
                c1734b = this.f22443d.f22303b;
            } else {
                c1734b = l(j10) ? this.f22443d.f22304c : this.f22443d.f22302a;
            }
        } else {
            textView.setEnabled(false);
            c1734b = this.f22443d.f22308g;
        }
        c1734b.d(textView);
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j10) {
        if (u.y(j10).equals(this.f22440a)) {
            int iC = this.f22440a.C(j10);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(iC) - materialCalendarGridView.getFirstVisiblePosition()), j10, iC);
        }
    }

    int a(int i10) {
        return b() + (i10 - 1);
    }

    int b() {
        return this.f22440a.A(this.f22444e.A());
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i10) {
        if (i10 < b() || i10 > m()) {
            return null;
        }
        return Long.valueOf(this.f22440a.B(n(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        f(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(p210p6.g.f34047l, viewGroup, false);
        }
        int iB = i10 - b();
        if (iB >= 0) {
            u uVar = this.f22440a;
            if (iB >= uVar.f22435e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i11 = -1;
            } else {
                i11 = iB + 1;
                textView.setTag(uVar);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i11)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i11 = -1;
        }
        Long item = getItem(i10);
        if (item == null) {
            return textView;
        }
        o(textView, item.longValue(), i11);
        return textView;
    }

    boolean g(long j10) {
        Iterator it = this.f22441b.k().iterator();
        while (it.hasNext()) {
            Object obj = ((L.d) it.next()).f4332b;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f22439g;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10 / this.f22440a.f22434d;
    }

    boolean h(int i10) {
        return i10 % this.f22440a.f22434d == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(int i10) {
        return (i10 + 1) % this.f22440a.f22434d == 0;
    }

    boolean k(long j10) {
        Iterator it = this.f22441b.k().iterator();
        while (it.hasNext()) {
            Object obj = ((L.d) it.next()).f4331a;
            if (obj != null && ((Long) obj).longValue() == j10) {
                return true;
            }
        }
        return false;
    }

    int m() {
        return (b() + this.f22440a.f22435e) - 1;
    }

    int n(int i10) {
        return (i10 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f22442c.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        j jVar = this.f22441b;
        if (jVar != null) {
            Iterator it2 = jVar.r().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f22442c = this.f22441b.r();
        }
    }

    boolean r(int i10) {
        return i10 >= b() && i10 <= m();
    }
}
