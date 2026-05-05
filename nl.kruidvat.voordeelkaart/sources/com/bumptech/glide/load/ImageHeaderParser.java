package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import mn.b;

/* JADX INFO: loaded from: classes3.dex */
public interface ImageHeaderParser {

    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);

        private final boolean hasAlpha;

        ImageType(boolean z11) {
            this.hasAlpha = z11;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }

        public boolean isWebp() {
            int i11 = a.f14042a[ordinal()];
            return i11 == 1 || i11 == 2 || i11 == 3;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14042a;

        static {
            int[] iArr = new int[ImageType.values().length];
            f14042a = iArr;
            try {
                iArr[ImageType.WEBP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14042a[ImageType.WEBP_A.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14042a[ImageType.ANIMATED_WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    boolean a(@NonNull ByteBuffer byteBuffer, @NonNull b bVar) throws IOException;

    int b(@NonNull InputStream inputStream, @NonNull b bVar) throws IOException;

    int c(@NonNull ByteBuffer byteBuffer, @NonNull b bVar) throws IOException;

    @NonNull
    ImageType d(@NonNull ByteBuffer byteBuffer) throws IOException;

    @NonNull
    ImageType e(@NonNull InputStream inputStream) throws IOException;

    boolean f(@NonNull InputStream inputStream, @NonNull b bVar) throws IOException;
}
