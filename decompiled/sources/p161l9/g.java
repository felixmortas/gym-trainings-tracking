package p161l9;

import Jb.q;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.view.ViewTreeObserver;
import android.widget.EditText;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f31891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f31892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ViewTreeObserver.OnPreDrawListener f31896f;

    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            int paddingTop;
            int paddingTop2;
            Drawable textCursorDrawable;
            int selectionStart = g.this.f31891a.getSelectionStart();
            int selectionEnd = g.this.f31891a.getSelectionEnd();
            int height = g.this.f31891a.getHeight();
            EditText editText = g.this.f31891a;
            Layout layout = editText.getLayout();
            if (layout == null) {
                return true;
            }
            if (g.this.f31893c != selectionStart || g.this.f31894d != selectionEnd || g.this.f31895e != height) {
                g.this.f31893c = selectionStart;
                g.this.f31894d = selectionEnd;
                g.this.f31895e = height;
                int iMin = Math.min(selectionStart, selectionEnd);
                int iMax = Math.max(selectionStart, selectionEnd);
                int lineTop = layout.getLineTop(layout.getLineForOffset(iMin));
                int height2 = layout.getHeight();
                int intrinsicWidth = 0;
                if (Build.VERSION.SDK_INT >= 29 && (textCursorDrawable = editText.getTextCursorDrawable()) != null) {
                    intrinsicWidth = textCursorDrawable.getIntrinsicWidth();
                }
                int gravity = g.this.f31891a.getGravity() & 112;
                int paddingTop3 = g.this.f31891a.getPaddingTop() + g.this.f31891a.getPaddingBottom();
                int lineHeight = g.this.f31891a.getLineHeight() / 2;
                int i10 = height - paddingTop3;
                if (height2 > i10) {
                    paddingTop = g.this.f31891a.getPaddingTop();
                } else if (gravity != 16) {
                    if (gravity != 80) {
                        paddingTop = g.this.f31891a.getPaddingTop();
                    } else {
                        paddingTop2 = g.this.f31891a.getPaddingTop() + (i10 - height2) + lineHeight;
                    }
                    g.this.f31892b.g(Integer.valueOf(selectionStart), Integer.valueOf(selectionEnd), Double.valueOf(f.a(layout.getPrimaryHorizontal(iMin))), Double.valueOf(f.a((lineTop + paddingTop2) - editText.getScrollY())), Double.valueOf(f.a(layout.getPrimaryHorizontal(iMax) + intrinsicWidth)), Double.valueOf(f.a((layout.getLineBottom(layout.getLineForOffset(iMax)) + paddingTop2) - editText.getScrollY())));
                } else {
                    paddingTop = ((i10 - height2) / 2) + g.this.f31891a.getPaddingTop();
                }
                paddingTop2 = paddingTop + lineHeight;
                g.this.f31892b.g(Integer.valueOf(selectionStart), Integer.valueOf(selectionEnd), Double.valueOf(f.a(layout.getPrimaryHorizontal(iMin))), Double.valueOf(f.a((lineTop + paddingTop2) - editText.getScrollY())), Double.valueOf(f.a(layout.getPrimaryHorizontal(iMax) + intrinsicWidth)), Double.valueOf(f.a((layout.getLineBottom(layout.getLineForOffset(iMax)) + paddingTop2) - editText.getScrollY())));
            }
            return true;
        }
    }

    public g(EditText editText, q action) {
        kotlin.jvm.internal.q.g(editText, "editText");
        kotlin.jvm.internal.q.g(action, "action");
        this.f31891a = editText;
        this.f31892b = action;
        this.f31893c = -1;
        this.f31894d = -1;
        this.f31895e = -1;
        this.f31896f = new a();
    }

    public final void i() {
        this.f31891a.getViewTreeObserver().removeOnPreDrawListener(this.f31896f);
    }

    public final void j() {
        this.f31891a.getViewTreeObserver().addOnPreDrawListener(this.f31896f);
    }
}
