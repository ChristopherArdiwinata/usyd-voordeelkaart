package rn;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.load.resource.bitmap.x;
import jn.f;
import jn.g;
import jn.h;

/* JADX INFO: compiled from: DefaultOnHeaderDecodedListener.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f66078a = x.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f66079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f66080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final jn.b f66081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f66082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f66083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h f66084g;

    /* JADX INFO: renamed from: rn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultOnHeaderDecodedListener.java */
    class C1032a implements ImageDecoder$OnPartialImageListener {
        C1032a() {
        }

        public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public a(int i11, int i12, @NonNull g gVar) {
        this.f66079b = i11;
        this.f66080c = i12;
        this.f66081d = (jn.b) gVar.c(p.f14354f);
        this.f66082e = (l) gVar.c(l.f14352h);
        f<Boolean> fVar = p.f14358j;
        this.f66083f = gVar.c(fVar) != null && ((Boolean) gVar.c(fVar)).booleanValue();
        this.f66084g = (h) gVar.c(p.f14355g);
    }

    public void onHeaderDecoded(@NonNull ImageDecoder imageDecoder, @NonNull ImageDecoder.ImageInfo imageInfo, @NonNull ImageDecoder.Source source) {
        if (this.f66078a.f(this.f66079b, this.f66080c, this.f66083f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f66081d == jn.b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new C1032a());
        Size size = imageInfo.getSize();
        int width = this.f66079b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f66080c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f66082e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(size.getHeight() * fB);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fB);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        h hVar = this.f66084g;
        if (hVar != null) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((hVar == h.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i11 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
