package p071f0;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class j extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Fragment f27820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27821c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Fragment fragment, Fragment targetFragment, int i10) {
        super(fragment, "Attempting to set target fragment " + targetFragment + " with request code " + i10 + " for fragment " + fragment);
        q.g(fragment, "fragment");
        q.g(targetFragment, "targetFragment");
        this.f27820b = targetFragment;
        this.f27821c = i10;
    }
}
