package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class e implements m, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f11111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LayoutInflater f11112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    g f11113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ExpandedMenuView f11114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f11115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f11116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f11117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private m.a f11118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f11119i;

    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11120a = -1;

        public a() {
            a();
        }

        void a() {
            i iVarV = e.this.f11113c.v();
            if (iVarV != null) {
                ArrayList arrayListZ = e.this.f11113c.z();
                int size = arrayListZ.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (((i) arrayListZ.get(i10)) == iVarV) {
                        this.f11120a = i10;
                        return;
                    }
                }
            }
            this.f11120a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public i getItem(int i10) {
            ArrayList arrayListZ = e.this.f11113c.z();
            int i11 = i10 + e.this.f11115e;
            int i12 = this.f11120a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return (i) arrayListZ.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = e.this.f11113c.z().size() - e.this.f11115e;
            return this.f11120a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                e eVar = e.this;
                view = eVar.f11112b.inflate(eVar.f11117g, viewGroup, false);
            }
            ((n.a) view).c(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public e(Context context, int i10) {
        this(i10, 0);
        this.f11111a = context;
        this.f11112b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(g gVar, boolean z10) {
        m.a aVar = this.f11118h;
        if (aVar != null) {
            aVar.a(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(m.a aVar) {
        this.f11118h = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new h(rVar).d(null);
        m.a aVar = this.f11118h;
        if (aVar == null) {
            return true;
        }
        aVar.b(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(boolean z10) {
        a aVar = this.f11119i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(g gVar, i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(Context context, g gVar) {
        if (this.f11116f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f11116f);
            this.f11111a = contextThemeWrapper;
            this.f11112b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f11111a != null) {
            this.f11111a = context;
            if (this.f11112b == null) {
                this.f11112b = LayoutInflater.from(context);
            }
        }
        this.f11113c = gVar;
        a aVar = this.f11119i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public ListAdapter i() {
        if (this.f11119i == null) {
            this.f11119i = new a();
        }
        return this.f11119i;
    }

    public n j(ViewGroup viewGroup) {
        if (this.f11114d == null) {
            this.f11114d = (ExpandedMenuView) this.f11112b.inflate(p098h.g.f28994g, viewGroup, false);
            if (this.f11119i == null) {
                this.f11119i = new a();
            }
            this.f11114d.setAdapter((ListAdapter) this.f11119i);
            this.f11114d.setOnItemClickListener(this);
        }
        return this.f11114d;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f11113c.M(this.f11119i.getItem(i10), this, 0);
    }

    public e(int i10, int i11) {
        this.f11117g = i10;
        this.f11116f = i11;
    }
}
