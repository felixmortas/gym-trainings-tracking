package p161l9;

import Jb.q;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.views.scroll.ReactScrollView;
import com.facebook.react.views.textinput.ReactEditText;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.J;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final Function0 b(EditText editText, q action) {
        kotlin.jvm.internal.q.g(editText, "<this>");
        kotlin.jvm.internal.q.g(action, "action");
        final g gVar = new g(editText, action);
        gVar.j();
        return new Function0() { // from class: l9.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return e.c(gVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H c(g gVar) {
        gVar.i();
        return H.f36859a;
    }

    public static final TextWatcher d(EditText editText, Function1 action) throws IllegalAccessException {
        kotlin.jvm.internal.q.g(editText, "<this>");
        kotlin.jvm.internal.q.g(action, "action");
        a aVar = new a(new J(), action);
        try {
            Field declaredField = ReactEditText.class.getDeclaredField("mListeners");
            kotlin.jvm.internal.q.f(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(editText);
            ArrayList arrayList = obj instanceof ArrayList ? (ArrayList) obj : null;
            if (arrayList != null) {
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!(it.next() instanceof TextWatcher)) {
                        }
                    }
                }
                arrayList.add(0, aVar);
                return aVar;
            }
            p213p9.a.d(p213p9.a.f34551a, editText.getClass().getSimpleName(), "Can not attach listener because `fieldValue` does not belong to `ArrayList<TextWatcher>`", null, 4, null);
            return aVar;
        } catch (ClassCastException e10) {
            p213p9.a.d(p213p9.a.f34551a, editText.getClass().getSimpleName(), "Can not attach listener because casting failed: " + e10.getMessage(), null, 4, null);
            return aVar;
        } catch (IllegalArgumentException e11) {
            p213p9.a.d(p213p9.a.f34551a, editText.getClass().getSimpleName(), "Can not attach listener to be the first in the list: " + e11.getMessage() + ". Attaching to the end...", null, 4, null);
            editText.addTextChangedListener(aVar);
            return aVar;
        } catch (NoSuchFieldException e12) {
            p213p9.a.d(p213p9.a.f34551a, editText.getClass().getSimpleName(), "Can not attach listener because field `mListeners` not found: " + e12.getMessage() + ". Attaching to the end...", null, 4, null);
            editText.addTextChangedListener(aVar);
            return aVar;
        }
    }

    public static final void e(EditText editText) {
        if (editText instanceof ReactEditText) {
            ((ReactEditText) editText).requestFocusFromJS();
        } else if (editText != null) {
            editText.requestFocus();
        }
    }

    public static final String f(EditText editText) {
        if (editText == null) {
            return Constants.COLLATION_DEFAULT;
        }
        int inputType = editText.getInputType() & 15;
        int inputType2 = editText.getInputType() & 4080;
        if (inputType2 == 32) {
            return "email-address";
        }
        if (inputType2 == 16) {
            return "url";
        }
        if (inputType2 == 144) {
            return "visible-password";
        }
        if (inputType != 2) {
            return inputType == 3 ? "phone-pad" : Constants.COLLATION_DEFAULT;
        }
        if ((editText.getInputType() & 8192) == 0 || (editText.getInputType() & 4096) != 0) {
            return (editText.getInputType() & 4096) != 0 ? Constants.COLLATION_OPTION_NUMERIC : "number-pad";
        }
        return "decimal-pad";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.widget.EditText, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final int g(EditText editText) {
        kotlin.jvm.internal.q.g(editText, "<this>");
        while (editText != 0) {
            Object parent = editText.getParent();
            editText = parent instanceof View ? (View) parent : 0;
            if (editText instanceof ReactScrollView) {
                ReactScrollView reactScrollView = (ReactScrollView) editText;
                if (reactScrollView.getScrollEnabled()) {
                    return reactScrollView.getId();
                }
            }
        }
        return -1;
    }

    public static final class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ J f31889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1 f31890b;

        a(J j10, Function1 function1) {
            this.f31889a = j10;
            this.f31890b = function1;
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            String strValueOf = String.valueOf(charSequence);
            if (kotlin.jvm.internal.q.b(strValueOf, this.f31889a.f30994a)) {
                return;
            }
            this.f31889a.f30994a = strValueOf;
            this.f31890b.invoke(strValueOf);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
