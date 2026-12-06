package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f11242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f11243b;

    private static final class a {
        static TextClassifier a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    A(TextView textView) {
        this.f11242a = (TextView) L.g.g(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f11243b;
        return textClassifier == null ? a.a(this.f11242a) : textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f11243b = textClassifier;
    }
}
