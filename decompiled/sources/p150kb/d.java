package p150kb;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* JADX INFO: loaded from: classes2.dex */
final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StackTraceElement[] f30869a;

    d(StackTraceElement[] stackTraceElementArr) {
        this.f30869a = stackTraceElementArr;
    }

    private static boolean d(StackTraceElement stackTraceElement) {
        return (stackTraceElement.getClassName().startsWith("io.opentelemetry.sdk.metrics") || stackTraceElement.getClassName().startsWith("java.lang")) ? false : true;
    }

    @Override // p150kb.c
    public String c() {
        if (this.f30869a.length <= 0) {
            return "\tat unknown source";
        }
        StringBuilder sb2 = new StringBuilder();
        for (StackTraceElement stackTraceElement : this.f30869a) {
            if (d(stackTraceElement)) {
                sb2.append("\tat ");
                sb2.append(stackTraceElement);
                sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
        }
        return sb2.toString();
    }
}
