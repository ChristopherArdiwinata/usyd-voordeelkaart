package androidx.camera.core;

import android.graphics.Rect;
import android.media.Image;
import b1.r0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public interface o extends AutoCloseable {

    /* JADX INFO: compiled from: ImageProxy.java */
    public interface a {
        ByteBuffer j();

        int k();

        int l();
    }

    a[] O0();

    int b();

    int c();

    @Override // java.lang.AutoCloseable
    void close();

    int getFormat();

    void m0(Rect rect);

    r0 v1();

    Image y();
}
