package T;

import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: loaded from: classes.dex */
public final class l extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f7486b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Throwable finalException) {
        super(ViewDefaults.NUMBER_OF_LINES, null);
        kotlin.jvm.internal.q.g(finalException, "finalException");
        this.f7486b = finalException;
    }

    public final Throwable b() {
        return this.f7486b;
    }
}
