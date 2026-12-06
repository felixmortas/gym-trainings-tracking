package Gb;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class g extends IOException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f3285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f3286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3287c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(File file, File file2, String str) {
        super(d.b(file, file2, str));
        kotlin.jvm.internal.q.g(file, "file");
        this.f3285a = file;
        this.f3286b = file2;
        this.f3287c = str;
    }
}
