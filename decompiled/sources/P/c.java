package P;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5625j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private LayoutInflater f5626k;

    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f5625j = i10;
        this.f5624i = i10;
        this.f5626k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // P.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5626k.inflate(this.f5625j, viewGroup, false);
    }

    @Override // P.a
    public View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f5626k.inflate(this.f5624i, viewGroup, false);
    }
}
