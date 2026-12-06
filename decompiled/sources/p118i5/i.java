package p118i5;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: loaded from: classes2.dex */
public class i extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f29544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f29545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29547d;

    @Override // p118i5.b
    public void a(GifReader gifReader) throws h.a {
        this.f29544a = gifReader.peek() & 255;
        this.f29545b = gifReader.peek();
        this.f29546c = gifReader.readUInt16();
        this.f29547d = gifReader.peek() & 255;
        if (gifReader.peek() != 0) {
            throw new h.a();
        }
    }

    public int c() {
        return (this.f29545b >> 2) & 7;
    }

    public boolean d() {
        return (this.f29545b & 1) == 1;
    }
}
