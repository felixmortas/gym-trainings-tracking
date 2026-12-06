package p182n4;

import android.util.SparseIntArray;
import com.facebook.react.uimanager.ViewDefaults;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseIntArray f32501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32505g;

    public F(int i10, int i11, SparseIntArray sparseIntArray) {
        this(i10, i11, sparseIntArray, 0, ViewDefaults.NUMBER_OF_LINES, -1);
    }

    public F(int i10, int i11, SparseIntArray sparseIntArray, int i12, int i13, int i14) {
        k.i(i10 >= 0 && i11 >= i10);
        this.f32500b = i10;
        this.f32499a = i11;
        this.f32501c = sparseIntArray;
        this.f32502d = i12;
        this.f32503e = i13;
        this.f32505g = i14;
    }
}
