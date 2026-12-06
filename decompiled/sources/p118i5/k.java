package p118i5;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: loaded from: classes2.dex */
public class k implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte f29558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f29559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte f29560e;

    @Override // p118i5.b
    public void a(GifReader gifReader) {
        this.f29556a = gifReader.readUInt16();
        this.f29557b = gifReader.readUInt16();
        this.f29558c = gifReader.peek();
        this.f29559d = gifReader.peek();
        this.f29560e = gifReader.peek();
    }

    public boolean b() {
        return (this.f29558c & 128) == 128;
    }

    public int c() {
        return 2 << (this.f29558c & 7);
    }
}
