package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.o;
import b1.r0;
import b1.w0;
import i1.p2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AndroidImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
final class a implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Image f3831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0034a[] f3832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r0 f3833c;

    /* JADX INFO: renamed from: androidx.camera.core.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidImageProxy.java */
    private static final class C0034a implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Image.Plane f3834a;

        C0034a(Image.Plane plane) {
            this.f3834a = plane;
        }

        @Override // androidx.camera.core.o.a
        public ByteBuffer j() {
            return this.f3834a.getBuffer();
        }

        @Override // androidx.camera.core.o.a
        public int k() {
            return this.f3834a.getRowStride();
        }

        @Override // androidx.camera.core.o.a
        public int l() {
            return this.f3834a.getPixelStride();
        }
    }

    a(Image image) {
        this.f3831a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f3832b = new C0034a[planes.length];
            for (int i11 = 0; i11 < planes.length; i11++) {
                this.f3832b[i11] = new C0034a(planes[i11]);
            }
        } else {
            this.f3832b = new C0034a[0];
        }
        this.f3833c = w0.f(p2.b(), image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // androidx.camera.core.o
    public o.a[] O0() {
        return this.f3832b;
    }

    @Override // androidx.camera.core.o
    public int b() {
        return this.f3831a.getHeight();
    }

    @Override // androidx.camera.core.o
    public int c() {
        return this.f3831a.getWidth();
    }

    @Override // androidx.camera.core.o, java.lang.AutoCloseable
    public void close() {
        this.f3831a.close();
    }

    @Override // androidx.camera.core.o
    public int getFormat() {
        return this.f3831a.getFormat();
    }

    @Override // androidx.camera.core.o
    public void m0(Rect rect) {
        this.f3831a.setCropRect(rect);
    }

    @Override // androidx.camera.core.o
    public r0 v1() {
        return this.f3833c;
    }

    @Override // androidx.camera.core.o
    public Image y() {
        return this.f3831a;
    }
}
