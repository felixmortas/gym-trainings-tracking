package C0;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements G0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f1027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1028c;

    protected h(String str, List list, boolean z10) {
        this.f1026a = str;
        this.f1027b = Collections.unmodifiableList(list);
        this.f1028c = z10;
    }
}
