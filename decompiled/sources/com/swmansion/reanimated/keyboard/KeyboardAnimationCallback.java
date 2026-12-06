package com.swmansion.reanimated.keyboard;

import androidx.core.view.C1129q0;
import androidx.core.view.L0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class KeyboardAnimationCallback extends C1129q0.b {
    private static final int CONTENT_TYPE_MASK = L0.n.b();
    private final boolean mIsNavigationBarTranslucent;
    private final Keyboard mKeyboard;
    private final NotifyAboutKeyboardChangeFunction mNotifyAboutKeyboardChange;

    public KeyboardAnimationCallback(Keyboard keyboard, NotifyAboutKeyboardChangeFunction notifyAboutKeyboardChangeFunction, boolean z10) {
        super(1);
        this.mNotifyAboutKeyboardChange = notifyAboutKeyboardChangeFunction;
        this.mIsNavigationBarTranslucent = z10;
        this.mKeyboard = keyboard;
    }

    private static boolean isKeyboardAnimation(C1129q0 c1129q0) {
        return (c1129q0.c() & CONTENT_TYPE_MASK) != 0;
    }

    @Override // androidx.core.view.C1129q0.b
    public void onEnd(C1129q0 c1129q0) {
        if (isKeyboardAnimation(c1129q0)) {
            this.mKeyboard.onAnimationEnd();
            this.mNotifyAboutKeyboardChange.call();
        }
    }

    @Override // androidx.core.view.C1129q0.b
    public L0 onProgress(L0 l10, List<C1129q0> list) {
        Iterator<C1129q0> it = list.iterator();
        while (it.hasNext()) {
            if (isKeyboardAnimation(it.next())) {
                this.mKeyboard.updateHeight(l10, this.mIsNavigationBarTranslucent);
                this.mNotifyAboutKeyboardChange.call();
                break;
            }
        }
        return l10;
    }

    @Override // androidx.core.view.C1129q0.b
    public C1129q0.a onStart(C1129q0 c1129q0, C1129q0.a aVar) {
        if (!isKeyboardAnimation(c1129q0)) {
            return aVar;
        }
        this.mKeyboard.onAnimationStart();
        this.mNotifyAboutKeyboardChange.call();
        return super.onStart(c1129q0, aVar);
    }
}
