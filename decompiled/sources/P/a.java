package P;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, P.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f5613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f5614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Cursor f5615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f5616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f5617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected C0117a f5618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DataSetObserver f5619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected P.b f5620h;

    /* JADX INFO: renamed from: P.a$a, reason: collision with other inner class name */
    private class C0117a extends ContentObserver {
        C0117a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            a.this.i();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f5613a = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f5613a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z10) {
        f(context, cursor, z10 ? 1 : 2);
    }

    @Override // P.b.a
    public void a(Cursor cursor) {
        Cursor cursorJ = j(cursor);
        if (cursorJ != null) {
            cursorJ.close();
        }
    }

    @Override // P.b.a
    public abstract CharSequence b(Cursor cursor);

    @Override // P.b.a
    public Cursor d() {
        return this.f5615c;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i10) {
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f5614b = true;
        } else {
            this.f5614b = false;
        }
        boolean z10 = cursor != null;
        this.f5615c = cursor;
        this.f5613a = z10;
        this.f5616d = context;
        this.f5617e = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f5618f = new C0117a();
            this.f5619g = new b();
        } else {
            this.f5618f = null;
            this.f5619g = null;
        }
        if (z10) {
            C0117a c0117a = this.f5618f;
            if (c0117a != null) {
                cursor.registerContentObserver(c0117a);
            }
            DataSetObserver dataSetObserver = this.f5619g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f5613a || (cursor = this.f5615c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f5613a) {
            return null;
        }
        this.f5615c.moveToPosition(i10);
        if (view == null) {
            view = g(this.f5616d, this.f5615c, viewGroup);
        }
        e(view, this.f5616d, this.f5615c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f5620h == null) {
            this.f5620h = new P.b(this);
        }
        return this.f5620h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f5613a || (cursor = this.f5615c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f5615c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        Cursor cursor;
        if (this.f5613a && (cursor = this.f5615c) != null && cursor.moveToPosition(i10)) {
            return this.f5615c.getLong(this.f5617e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f5613a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f5615c.moveToPosition(i10)) {
            if (view == null) {
                view = h(this.f5616d, this.f5615c, viewGroup);
            }
            e(view, this.f5616d, this.f5615c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i10);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f5614b || (cursor = this.f5615c) == null || cursor.isClosed()) {
            return;
        }
        this.f5613a = this.f5615c.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f5615c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0117a c0117a = this.f5618f;
            if (c0117a != null) {
                cursor2.unregisterContentObserver(c0117a);
            }
            DataSetObserver dataSetObserver = this.f5619g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f5615c = cursor;
        if (cursor == null) {
            this.f5617e = -1;
            this.f5613a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        C0117a c0117a2 = this.f5618f;
        if (c0117a2 != null) {
            cursor.registerContentObserver(c0117a2);
        }
        DataSetObserver dataSetObserver2 = this.f5619g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f5617e = cursor.getColumnIndexOrThrow("_id");
        this.f5613a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
