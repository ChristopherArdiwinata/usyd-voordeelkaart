package s20;

import android.graphics.ColorSpace;
import android.os.Build;

/* JADX INFO: compiled from: PDJPXColorSpace.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ColorSpace f67041a;

    public g(ColorSpace colorSpace) {
        this.f67041a = colorSpace;
    }

    @Override // s20.b
    public int b() {
        if (Build.VERSION.SDK_INT > 26) {
            return this.f67041a.getComponentCount();
        }
        return 0;
    }

    @Override // l20.c
    public g20.b d0() {
        throw new UnsupportedOperationException("JPX color spaces don't have COS objects");
    }
}
