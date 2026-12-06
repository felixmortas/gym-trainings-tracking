package p118i5;

import com.github.penfeizhou.animation.gif.io.GifReader;

/* JADX INFO: loaded from: classes2.dex */
public class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f29552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f29553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29555h;

    @Override // p118i5.b
    public void a(GifReader gifReader) {
        this.f29548a = gifReader.readUInt16();
        this.f29549b = gifReader.readUInt16();
        this.f29550c = gifReader.readUInt16();
        this.f29551d = gifReader.readUInt16();
        this.f29552e = gifReader.peek();
        if (c()) {
            c cVar = new c(d());
            this.f29553f = cVar;
            cVar.a(gifReader);
        }
        this.f29554g = gifReader.peek() & 255;
        this.f29555h = gifReader.position();
        while (true) {
            byte bPeek = gifReader.peek();
            if (bPeek == 0) {
                return;
            } else {
                gifReader.skip(bPeek & 255);
            }
        }
    }

    public boolean b() {
        return (this.f29552e & 64) == 64;
    }

    public boolean c() {
        return (this.f29552e & 128) == 128;
    }

    public int d() {
        return 2 << (this.f29552e & 15);
    }
}
