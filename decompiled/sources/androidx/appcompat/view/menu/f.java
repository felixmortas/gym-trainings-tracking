package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    g f11122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11123b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f11125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayoutInflater f11126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f11127f;

    public f(g gVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f11125d = z10;
        this.f11126e = layoutInflater;
        this.f11122a = gVar;
        this.f11127f = i10;
        a();
    }

    void a() {
        i iVarV = this.f11122a.v();
        if (iVarV != null) {
            ArrayList arrayListZ = this.f11122a.z();
            int size = arrayListZ.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((i) arrayListZ.get(i10)) == iVarV) {
                    this.f11123b = i10;
                    return;
                }
            }
        }
        this.f11123b = -1;
    }

    public g b() {
        return this.f11122a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i getItem(int i10) {
        ArrayList arrayListZ = this.f11125d ? this.f11122a.z() : this.f11122a.E();
        int i11 = this.f11123b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return (i) arrayListZ.get(i10);
    }

    public void d(boolean z10) {
        this.f11124c = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListZ = this.f11125d ? this.f11122a.z() : this.f11122a.E();
        return this.f11123b < 0 ? arrayListZ.size() : arrayListZ.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f11126e.inflate(this.f11127f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f11122a.F() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f11124c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.c(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
