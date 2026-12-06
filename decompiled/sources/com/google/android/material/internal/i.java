package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f22591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f22592d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private D6.d f22595g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f22589a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D6.f f22590b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22593e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f22594f = new WeakReference(null);

    class a extends D6.f {
        a() {
        }

        @Override // D6.f
        public void a(int i10) {
            i.this.f22593e = true;
            b bVar = (b) i.this.f22594f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // D6.f
        public void b(Typeface typeface, boolean z10) {
            if (z10) {
                return;
            }
            i.this.f22593e = true;
            b bVar = (b) i.this.f22594f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public i(b bVar) {
        i(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f22589a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f22589a.measureText(charSequence, 0, charSequence.length());
    }

    private void h(String str) {
        this.f22591c = d(str);
        this.f22592d = c(str);
        this.f22593e = false;
    }

    public D6.d e() {
        return this.f22595g;
    }

    public TextPaint f() {
        return this.f22589a;
    }

    public float g(String str) {
        if (!this.f22593e) {
            return this.f22591c;
        }
        h(str);
        return this.f22591c;
    }

    public void i(b bVar) {
        this.f22594f = new WeakReference(bVar);
    }

    public void j(D6.d dVar, Context context) {
        if (this.f22595g != dVar) {
            this.f22595g = dVar;
            if (dVar != null) {
                dVar.o(context, this.f22589a, this.f22590b);
                b bVar = (b) this.f22594f.get();
                if (bVar != null) {
                    this.f22589a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f22589a, this.f22590b);
                this.f22593e = true;
            }
            b bVar2 = (b) this.f22594f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void k(boolean z10) {
        this.f22593e = z10;
    }

    public void l(Context context) {
        this.f22595g.n(context, this.f22589a, this.f22590b);
    }
}
