package p029c0;

import L.g;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f17069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17070b = ViewDefaults.NUMBER_OF_LINES;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17071c = 0;

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    private static class C0312a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f17072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f17073b;

        C0312a(EditText editText, boolean z10) {
            this.f17072a = editText;
            g gVar = new g(editText, z10);
            this.f17073b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(p029c0.b.getInstance());
        }

        @Override // c0.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // c0.a.b
        boolean b() {
            return this.f17073b.b();
        }

        @Override // c0.a.b
        InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f17072a, inputConnection, editorInfo);
        }

        @Override // c0.a.b
        void d(boolean z10) {
            this.f17073b.d(z10);
        }
    }

    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract boolean b();

        abstract InputConnection c(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void d(boolean z10);
    }

    public a(EditText editText, boolean z10) {
        g.h(editText, "editText cannot be null");
        this.f17069a = new C0312a(editText, z10);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f17069a.a(keyListener);
    }

    public boolean b() {
        return this.f17069a.b();
    }

    public InputConnection c(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f17069a.c(inputConnection, editorInfo);
    }

    public void d(boolean z10) {
        this.f17069a.d(z10);
    }
}
