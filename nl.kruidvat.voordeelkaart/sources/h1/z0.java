package h1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.o;
import i1.p2;
import j1.h;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: RgbaImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements androidx.camera.core.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f33577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f33580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    o.a[] f33581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b1.r0 f33582f;

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class a implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f33583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f33584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f33585c;

        a(int i11, int i12, ByteBuffer byteBuffer) {
            this.f33583a = i11;
            this.f33584b = i12;
            this.f33585c = byteBuffer;
        }

        @Override // androidx.camera.core.o.a
        public ByteBuffer j() {
            return this.f33585c;
        }

        @Override // androidx.camera.core.o.a
        public int k() {
            return this.f33583a;
        }

        @Override // androidx.camera.core.o.a
        public int l() {
            return this.f33584b;
        }
    }

    /* JADX INFO: compiled from: RgbaImageProxy.java */
    class b implements b1.r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f33586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f33587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f33588c;

        b(long j11, int i11, Matrix matrix) {
            this.f33586a = j11;
            this.f33587b = i11;
            this.f33588c = matrix;
        }

        @Override // b1.r0
        public void b(h.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // b1.r0
        public p2 c() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // b1.r0
        public long d() {
            return this.f33586a;
        }

        @Override // b1.r0
        public int e() {
            return this.f33587b;
        }
    }

    public z0(r1.b0<Bitmap> b0Var) {
        this(b0Var.c(), b0Var.b(), b0Var.f(), b0Var.g(), b0Var.a().d());
    }

    private void e() {
        synchronized (this.f33577a) {
            n7.g.j(this.f33581e != null, "The image is closed.");
        }
    }

    private static b1.r0 f(long j11, int i11, Matrix matrix) {
        return new b(j11, i11, matrix);
    }

    private static o.a g(ByteBuffer byteBuffer, int i11, int i12) {
        return new a(i11, i12, byteBuffer);
    }

    @Override // androidx.camera.core.o
    public o.a[] O0() {
        o.a[] aVarArr;
        synchronized (this.f33577a) {
            e();
            o.a[] aVarArr2 = this.f33581e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    @Override // androidx.camera.core.o
    public int b() {
        int i11;
        synchronized (this.f33577a) {
            e();
            i11 = this.f33579c;
        }
        return i11;
    }

    @Override // androidx.camera.core.o
    public int c() {
        int i11;
        synchronized (this.f33577a) {
            e();
            i11 = this.f33578b;
        }
        return i11;
    }

    @Override // androidx.camera.core.o, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f33577a) {
            e();
            this.f33581e = null;
        }
    }

    @Override // androidx.camera.core.o
    public int getFormat() {
        synchronized (this.f33577a) {
            e();
        }
        return 1;
    }

    @Override // androidx.camera.core.o
    public void m0(Rect rect) {
        synchronized (this.f33577a) {
            try {
                e();
                if (rect != null) {
                    this.f33580d.set(rect);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.o
    public b1.r0 v1() {
        b1.r0 r0Var;
        synchronized (this.f33577a) {
            e();
            r0Var = this.f33582f;
        }
        return r0Var;
    }

    @Override // androidx.camera.core.o
    public Image y() {
        synchronized (this.f33577a) {
            e();
        }
        return null;
    }

    public z0(Bitmap bitmap, Rect rect, int i11, Matrix matrix, long j11) {
        this(ImageUtil.e(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i11, matrix, j11);
    }

    public z0(ByteBuffer byteBuffer, int i11, int i12, int i13, Rect rect, int i14, Matrix matrix, long j11) {
        this.f33577a = new Object();
        this.f33578b = i12;
        this.f33579c = i13;
        this.f33580d = rect;
        this.f33582f = f(j11, i14, matrix);
        byteBuffer.rewind();
        this.f33581e = new o.a[]{g(byteBuffer, i12 * i11, i11)};
    }
}
