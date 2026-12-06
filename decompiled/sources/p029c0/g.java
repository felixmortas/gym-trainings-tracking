package p029c0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.f;
import com.facebook.react.uimanager.ViewDefaults;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f17090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f17091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f.e f17092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f17093d = ViewDefaults.NUMBER_OF_LINES;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f17094e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17095f = true;

    private static class a extends f.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Reference f17096a;

        a(EditText editText) {
            this.f17096a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.e
        public void b() {
            super.b();
            g.c((EditText) this.f17096a.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f17090a = editText;
        this.f17091b = z10;
    }

    private f.e a() {
        if (this.f17092c == null) {
            this.f17092c = new a(this.f17090a);
        }
        return this.f17092c;
    }

    static void c(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            f.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean e() {
        if (this.f17095f) {
            return (this.f17091b || f.h()) ? false : true;
        }
        return true;
    }

    public boolean b() {
        return this.f17095f;
    }

    public void d(boolean z10) {
        if (this.f17095f != z10) {
            if (this.f17092c != null) {
                f.b().t(this.f17092c);
            }
            this.f17095f = z10;
            if (z10) {
                c(this.f17090a, f.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f17090a.isInEditMode() || e() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iD = f.b().d();
        if (iD != 0) {
            if (iD == 1) {
                f.b().r((Spannable) charSequence, i10, i10 + i12, this.f17093d, this.f17094e);
                return;
            } else if (iD != 3) {
                return;
            }
        }
        f.b().s(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
