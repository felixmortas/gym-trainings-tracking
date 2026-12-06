package com.google.android.material.internal;

import M.A;
import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.appcompat.widget.C1086p;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1096a;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;

/* JADX INFO: loaded from: classes2.dex */
public class CheckableImageButton extends C1086p implements Checkable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f22471g = {R.attr.state_checked};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f22473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f22474f;

    class a extends C1096a {
        a() {
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.p0(CheckableImageButton.this.a());
            a10.q0(CheckableImageButton.this.isChecked());
        }
    }

    static class b extends R.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f22476c;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }

        private void j(Parcel parcel) {
            this.f22476c = parcel.readInt() == 1;
        }

        @Override // R.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f22476c ? 1 : 0);
        }

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            j(parcel);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p098h.a.f28877z);
    }

    public boolean a() {
        return this.f22473e;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f22472d;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        if (!this.f22472d) {
            return super.onCreateDrawableState(i10);
        }
        int[] iArr = f22471g;
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + iArr.length), iArr);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.d());
        setChecked(bVar.f22476c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f22476c = this.f22472d;
        return bVar;
    }

    public void setCheckable(boolean z10) {
        if (this.f22473e != z10) {
            this.f22473e = z10;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (!this.f22473e || this.f22472d == z10) {
            return;
        }
        this.f22472d = z10;
        refreshDrawableState();
        sendAccessibilityEvent(CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE);
    }

    public void setPressable(boolean z10) {
        this.f22474f = z10;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        if (this.f22474f) {
            super.setPressed(z10);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f22472d);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22473e = true;
        this.f22474f = true;
        AbstractC1099b0.n0(this, new a());
    }
}
