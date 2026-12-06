package B6;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeInterpolator f730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final View f731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final int f733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final int f734e;

    public a(View view) {
        this.f731b = view;
        Context context = view.getContext();
        this.f730a = d.g(context, p210p6.a.f33872K, N.a.a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f732c = d.f(context, p210p6.a.f33864C, 300);
        this.f733d = d.f(context, p210p6.a.f33867F, 150);
        this.f734e = d.f(context, p210p6.a.f33866E, 100);
    }
}
