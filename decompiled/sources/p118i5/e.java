package p118i5;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: loaded from: classes2.dex */
public class e implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f29535c = new e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f29536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29537b;

    public e(int i10) {
        this.f29536a = i10;
    }

    public static e c(GifReader gifReader) {
        int iPeek = gifReader.peek() & 255;
        if (iPeek == 0) {
            return f29535c;
        }
        e eVar = new e(iPeek);
        eVar.f29537b = gifReader.position();
        eVar.a(gifReader);
        return eVar;
    }

    @Override // p118i5.b
    public void a(GifReader gifReader) {
        gifReader.skip(this.f29536a);
    }

    public boolean b() {
        return this == f29535c;
    }
}
