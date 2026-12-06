package Z2;

import Rb.AbstractC0864a;
import Rb.j;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10074a = new d();

    private d() {
    }

    private final boolean a(TextView textView) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            String strE = new j("\\s").e(f.k(textView), "");
            int length = strE.length();
            if (length >= 12 && length <= 19) {
                int i10 = 0;
                boolean z10 = false;
                for (int i11 = length - 1; -1 < i11; i11--) {
                    char cCharAt = strE.charAt(i11);
                    if (!Character.isDigit(cCharAt)) {
                        return false;
                    }
                    int iD = AbstractC0864a.d(cCharAt);
                    if (z10 && (iD = iD * 2) > 9) {
                        iD = (iD % 10) + 1;
                    }
                    i10 += iD;
                    z10 = !z10;
                }
                if (i10 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final boolean b(TextView textView) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 32) {
                return true;
            }
            String strK = f.k(textView);
            if (strK != null && strK.length() != 0) {
                return Patterns.EMAIL_ADDRESS.matcher(strK).matches();
            }
            return false;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final boolean c(TextView textView) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 128) {
                return true;
            }
            return textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final boolean d(TextView textView) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 96;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final boolean e(TextView textView) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 3;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final boolean f(TextView textView) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 112;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    public static final boolean g(View view) {
        if (A4.a.c(d.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            d dVar = f10074a;
            return dVar.c((TextView) view) || dVar.a((TextView) view) || dVar.d((TextView) view) || dVar.f((TextView) view) || dVar.e((TextView) view) || dVar.b((TextView) view);
        } catch (Throwable th) {
            A4.a.b(th, d.class);
            return false;
        }
    }
}
