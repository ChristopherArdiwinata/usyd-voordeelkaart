package tn;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import fo.l;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import jn.i;

/* JADX INFO: compiled from: AnimatedImageDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f73962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mn.b f73963b;

    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class a implements ln.c<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f73964a;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f73964a = animatedImageDrawable;
        }

        @Override // ln.c
        public int a() {
            return this.f73964a.getIntrinsicWidth() * this.f73964a.getIntrinsicHeight() * l.j(Bitmap.Config.ARGB_8888) * 2;
        }

        @Override // ln.c
        public void b() {
            this.f73964a.stop();
            this.f73964a.clearAnimationCallbacks();
        }

        @Override // ln.c
        @NonNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f73964a;
        }

        @Override // ln.c
        @NonNull
        public Class<Drawable> d() {
            return Drawable.class;
        }
    }

    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class b implements i<ByteBuffer, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f73965a;

        b(c cVar) {
            this.f73965a = cVar;
        }

        @Override // jn.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ln.c<Drawable> b(@NonNull ByteBuffer byteBuffer, int i11, int i12, @NonNull jn.g gVar) throws IOException {
            return this.f73965a.b(ImageDecoder.createSource(byteBuffer), i11, i12, gVar);
        }

        @Override // jn.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull jn.g gVar) throws IOException {
            return this.f73965a.d(byteBuffer);
        }
    }

    /* JADX INFO: renamed from: tn.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnimatedImageDecoder.java */
    private static final class C1114c implements i<InputStream, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f73966a;

        C1114c(c cVar) {
            this.f73966a = cVar;
        }

        @Override // jn.i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ln.c<Drawable> b(@NonNull InputStream inputStream, int i11, int i12, @NonNull jn.g gVar) throws IOException {
            return this.f73966a.b(ImageDecoder.createSource(fo.a.b(inputStream)), i11, i12, gVar);
        }

        @Override // jn.i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(@NonNull InputStream inputStream, @NonNull jn.g gVar) throws IOException {
            return this.f73966a.c(inputStream);
        }
    }

    private c(List<ImageHeaderParser> list, mn.b bVar) {
        this.f73962a = list;
        this.f73963b = bVar;
    }

    public static i<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, mn.b bVar) {
        return new b(new c(list, bVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        if (imageType != ImageHeaderParser.ImageType.ANIMATED_WEBP) {
            return Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        return true;
    }

    public static i<InputStream, Drawable> f(List<ImageHeaderParser> list, mn.b bVar) {
        return new C1114c(new c(list, bVar));
    }

    ln.c<Drawable> b(@NonNull ImageDecoder.Source source, int i11, int i12, @NonNull jn.g gVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new rn.a(i11, i12, gVar));
        if (tn.a.a(drawableDecodeDrawable)) {
            return new a(tn.b.a(drawableDecodeDrawable));
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) throws IOException {
        return e(com.bumptech.glide.load.a.f(this.f73962a, inputStream, this.f73963b));
    }

    boolean d(ByteBuffer byteBuffer) throws IOException {
        return e(com.bumptech.glide.load.a.g(this.f73962a, byteBuffer));
    }
}
