package i1;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: OutputSurface.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {
    public static x1 a(Surface surface, Size size, int i11) {
        return new h(surface, size, i11);
    }

    public abstract int b();

    public abstract Size c();

    public abstract Surface d();
}
