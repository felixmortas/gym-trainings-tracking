package p118i5;

import com.github.penfeizhou.animation.gif.io.GifReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f29534a = new ArrayList();

    @Override // p118i5.b
    public void a(GifReader gifReader) {
        while (true) {
            e eVarC = e.c(gifReader);
            if (eVarC.b()) {
                return;
            } else {
                this.f29534a.add(eVarC);
            }
        }
    }
}
