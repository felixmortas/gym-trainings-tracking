package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.i f13579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f13580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f.d f13581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f13582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f13583e;

    private static final class a {
        static int a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        static int b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13584a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n.a f13585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private n.a f13586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private n.a f13587d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f13588e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f13589f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f13590g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f13591h;

        b(n.a aVar, boolean z10, int[] iArr) {
            this.f13585b = aVar;
            this.f13586c = aVar;
            this.f13590g = z10;
            this.f13591h = iArr;
        }

        private static boolean d(int i10) {
            return i10 == 65039;
        }

        private static boolean f(int i10) {
            return i10 == 65038;
        }

        private int g() {
            this.f13584a = 1;
            this.f13586c = this.f13585b;
            this.f13589f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f13586c.b().j() || d(this.f13588e)) {
                return true;
            }
            if (this.f13590g) {
                if (this.f13591h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f13591h, this.f13586c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i10) {
            n.a aVarA = this.f13586c.a(i10);
            int iG = 2;
            if (this.f13584a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f13584a = 2;
                    this.f13586c = aVarA;
                    this.f13589f = 1;
                }
            } else if (aVarA != null) {
                this.f13586c = aVarA;
                this.f13589f++;
            } else if (f(i10)) {
                iG = g();
            } else if (!d(i10)) {
                if (this.f13586c.b() != null) {
                    iG = 3;
                    if (this.f13589f != 1 || h()) {
                        this.f13587d = this.f13586c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f13588e = i10;
            return iG;
        }

        h b() {
            return this.f13586c.b();
        }

        h c() {
            return this.f13587d.b();
        }

        boolean e() {
            if (this.f13584a != 2 || this.f13586c.b() == null) {
                return false;
            }
            return this.f13589f > 1 || h();
        }
    }

    i(n nVar, f.i iVar, f.d dVar, boolean z10, int[] iArr) {
        this.f13579a = iVar;
        this.f13580b = nVar;
        this.f13581c = dVar;
        this.f13582d = z10;
        this.f13583e = iArr;
    }

    private void a(Spannable spannable, h hVar, int i10, int i11) {
        spannable.setSpan(this.f13579a.a(hVar), i10, i11, 33);
    }

    private static boolean b(Editable editable, KeyEvent keyEvent, boolean z10) {
        j[] jVarArr;
        if (g(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!f(selectionStart, selectionEnd) && (jVarArr = (j[]) editable.getSpans(selectionStart, selectionEnd, j.class)) != null && jVarArr.length > 0) {
            for (j jVar : jVarArr) {
                int spanStart = editable.getSpanStart(jVar);
                int spanEnd = editable.getSpanEnd(jVar);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean c(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (f(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                iMax = a.a(editable, selectionStart, Math.max(i10, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i11, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i10, 0);
                iMin = Math.min(selectionEnd + i11, editable.length());
            }
            j[] jVarArr = (j[]) editable.getSpans(iMax, iMin, j.class);
            if (jVarArr != null && jVarArr.length > 0) {
                for (j jVar : jVarArr) {
                    int spanStart = editable.getSpanStart(jVar);
                    int spanEnd = editable.getSpanEnd(jVar);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean d(Editable editable, int i10, KeyEvent keyEvent) {
        boolean zB;
        if (i10 != 67) {
            zB = i10 != 112 ? false : b(editable, keyEvent, true);
        } else {
            zB = b(editable, keyEvent, false);
        }
        if (!zB) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean e(CharSequence charSequence, int i10, int i11, h hVar) {
        if (hVar.d() == 0) {
            hVar.k(this.f13581c.a(charSequence, i10, i11, hVar.h()));
        }
        return hVar.d() == 2;
    }

    private static boolean f(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    private static boolean g(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    CharSequence h(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
        q qVar;
        int iCharCount;
        j[] jVarArr;
        boolean z11 = charSequence instanceof o;
        if (z11) {
            ((o) charSequence).a();
        }
        if (!z11) {
            try {
                qVar = charSequence instanceof Spannable ? new q((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, j.class) > i11) ? null : new q(charSequence);
            } finally {
                if (z11) {
                    ((o) charSequence).d();
                }
            }
        }
        if (qVar != null && (jVarArr = (j[]) qVar.getSpans(i10, i11, j.class)) != null && jVarArr.length > 0) {
            for (j jVar : jVarArr) {
                int spanStart = qVar.getSpanStart(jVar);
                int spanEnd = qVar.getSpanEnd(jVar);
                if (spanStart != i11) {
                    qVar.removeSpan(jVar);
                }
                i10 = Math.min(spanStart, i10);
                i11 = Math.max(spanEnd, i11);
            }
        }
        if (i10 != i11 && i10 < charSequence.length()) {
            if (i12 != Integer.MAX_VALUE && qVar != null) {
                i12 -= ((j[]) qVar.getSpans(0, qVar.length(), j.class)).length;
            }
            b bVar = new b(this.f13580b.f(), this.f13582d, this.f13583e);
            int iCodePointAt = Character.codePointAt(charSequence, i10);
            int i13 = 0;
            q qVar2 = qVar;
            loop1: while (true) {
                iCharCount = i10;
                while (true) {
                    if (i10 >= i11 || i13 >= i12) {
                        break loop1;
                    }
                    int iA = bVar.a(iCodePointAt);
                    if (iA == 1) {
                        iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                        if (iCharCount < i11) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        }
                        i10 = iCharCount;
                    } else if (iA == 2) {
                        i10 += Character.charCount(iCodePointAt);
                        if (i10 < i11) {
                            iCodePointAt = Character.codePointAt(charSequence, i10);
                        }
                    } else if (iA != 3) {
                    }
                }
                if (z10 || !e(charSequence, iCharCount, i10, bVar.c())) {
                    if (qVar2 == null) {
                        qVar2 = new q((Spannable) new SpannableString(charSequence));
                    }
                    a(qVar2, bVar.c(), iCharCount, i10);
                    i13++;
                }
            }
            if (bVar.e() && i13 < i12 && (z10 || !e(charSequence, iCharCount, i10, bVar.b()))) {
                if (qVar2 == null) {
                    qVar2 = new q(charSequence);
                }
                a(qVar2, bVar.b(), iCharCount, i10);
            }
            return qVar2 != null ? qVar2.b() : charSequence;
        }
        if (!z11) {
            return charSequence;
        }
    }
}
