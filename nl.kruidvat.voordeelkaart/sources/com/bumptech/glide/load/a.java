package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.resource.bitmap.c0;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: ImageHeaderParserUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class C0229a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f14043a;

        C0229a(InputStream inputStream) {
            this.f14043a = inputStream;
        }

        @Override // com.bumptech.glide.load.a.l
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.e(this.f14043a);
            } finally {
                this.f14043a.reset();
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class b implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f14044a;

        b(ByteBuffer byteBuffer) {
            this.f14044a = byteBuffer;
        }

        @Override // com.bumptech.glide.load.a.l
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.d(this.f14044a);
            } finally {
                fo.a.d(this.f14044a);
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class c implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f14045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mn.b f14046b;

        c(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, mn.b bVar) {
            this.f14045a = parcelFileDescriptorRewinder;
            this.f14046b = bVar;
        }

        @Override // com.bumptech.glide.load.a.l
        public ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws Throwable {
            c0 c0Var = null;
            try {
                c0 c0Var2 = new c0(new FileInputStream(this.f14045a.a().getFileDescriptor()), this.f14046b);
                try {
                    ImageHeaderParser.ImageType imageTypeE = imageHeaderParser.e(c0Var2);
                    c0Var2.g();
                    this.f14045a.a();
                    return imageTypeE;
                } catch (Throwable th2) {
                    th = th2;
                    c0Var = c0Var2;
                    if (c0Var != null) {
                        c0Var.g();
                    }
                    this.f14045a.a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class d implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f14047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mn.b f14048b;

        d(ByteBuffer byteBuffer, mn.b bVar) {
            this.f14047a = byteBuffer;
            this.f14048b = bVar;
        }

        @Override // com.bumptech.glide.load.a.k
        public int a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.c(this.f14047a, this.f14048b);
            } finally {
                fo.a.d(this.f14047a);
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class e implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f14049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mn.b f14050b;

        e(InputStream inputStream, mn.b bVar) {
            this.f14049a = inputStream;
            this.f14050b = bVar;
        }

        @Override // com.bumptech.glide.load.a.k
        public int a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.b(this.f14049a, this.f14050b);
            } finally {
                this.f14049a.reset();
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class f implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f14051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mn.b f14052b;

        f(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, mn.b bVar) {
            this.f14051a = parcelFileDescriptorRewinder;
            this.f14052b = bVar;
        }

        @Override // com.bumptech.glide.load.a.k
        public int a(ImageHeaderParser imageHeaderParser) throws Throwable {
            c0 c0Var = null;
            try {
                c0 c0Var2 = new c0(new FileInputStream(this.f14051a.a().getFileDescriptor()), this.f14052b);
                try {
                    int iB = imageHeaderParser.b(c0Var2, this.f14052b);
                    c0Var2.g();
                    this.f14051a.a();
                    return iB;
                } catch (Throwable th2) {
                    th = th2;
                    c0Var = c0Var2;
                    if (c0Var != null) {
                        c0Var.g();
                    }
                    this.f14051a.a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class g implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f14053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mn.b f14054b;

        g(ByteBuffer byteBuffer, mn.b bVar) {
            this.f14053a = byteBuffer;
            this.f14054b = bVar;
        }

        @Override // com.bumptech.glide.load.a.j
        public boolean a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.a(this.f14053a, this.f14054b);
            } finally {
                fo.a.d(this.f14053a);
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class h implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InputStream f14055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mn.b f14056b;

        h(InputStream inputStream, mn.b bVar) {
            this.f14055a = inputStream;
            this.f14056b = bVar;
        }

        @Override // com.bumptech.glide.load.a.j
        public boolean a(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.f(this.f14055a, this.f14056b);
            } finally {
                this.f14055a.reset();
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    class i implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptorRewinder f14057a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ mn.b f14058b;

        i(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, mn.b bVar) {
            this.f14057a = parcelFileDescriptorRewinder;
            this.f14058b = bVar;
        }

        @Override // com.bumptech.glide.load.a.j
        public boolean a(ImageHeaderParser imageHeaderParser) throws Throwable {
            c0 c0Var = null;
            try {
                c0 c0Var2 = new c0(new FileInputStream(this.f14057a.a().getFileDescriptor()), this.f14058b);
                try {
                    boolean zF = imageHeaderParser.f(c0Var2, this.f14058b);
                    c0Var2.g();
                    this.f14057a.a();
                    return zF;
                } catch (Throwable th2) {
                    th = th2;
                    c0Var = c0Var2;
                    if (c0Var != null) {
                        c0Var.g();
                    }
                    this.f14057a.a();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    private interface j {
        boolean a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    private interface k {
        int a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    /* JADX INFO: compiled from: ImageHeaderParserUtils.java */
    private interface l {
        ImageHeaderParser.ImageType a(ImageHeaderParser imageHeaderParser) throws IOException;
    }

    public static int a(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull mn.b bVar) throws IOException {
        return d(list, new f(parcelFileDescriptorRewinder, bVar));
    }

    public static int b(@NonNull List<ImageHeaderParser> list, InputStream inputStream, @NonNull mn.b bVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new c0(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return d(list, new e(inputStream, bVar));
    }

    public static int c(@NonNull List<ImageHeaderParser> list, ByteBuffer byteBuffer, @NonNull mn.b bVar) throws IOException {
        if (byteBuffer == null) {
            return -1;
        }
        return d(list, new d(byteBuffer, bVar));
    }

    private static int d(@NonNull List<ImageHeaderParser> list, k kVar) throws IOException {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iA = kVar.a(list.get(i11));
            if (iA != -1) {
                return iA;
            }
        }
        return -1;
    }

    @NonNull
    public static ImageHeaderParser.ImageType e(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull mn.b bVar) throws IOException {
        return h(list, new c(parcelFileDescriptorRewinder, bVar));
    }

    @NonNull
    public static ImageHeaderParser.ImageType f(@NonNull List<ImageHeaderParser> list, InputStream inputStream, @NonNull mn.b bVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new c0(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return h(list, new C0229a(inputStream));
    }

    @NonNull
    public static ImageHeaderParser.ImageType g(@NonNull List<ImageHeaderParser> list, ByteBuffer byteBuffer) throws IOException {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : h(list, new b(byteBuffer));
    }

    @NonNull
    private static ImageHeaderParser.ImageType h(@NonNull List<ImageHeaderParser> list, l lVar) throws IOException {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ImageHeaderParser.ImageType imageTypeA = lVar.a(list.get(i11));
            if (imageTypeA != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeA;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    public static boolean i(@NonNull List<ImageHeaderParser> list, @NonNull ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, @NonNull mn.b bVar) throws IOException {
        return l(list, new i(parcelFileDescriptorRewinder, bVar));
    }

    public static boolean j(@NonNull List<ImageHeaderParser> list, InputStream inputStream, @NonNull mn.b bVar) throws IOException {
        if (inputStream == null) {
            return false;
        }
        if (!inputStream.markSupported()) {
            inputStream = new c0(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return l(list, new h(inputStream, bVar));
    }

    public static boolean k(@NonNull List<ImageHeaderParser> list, ByteBuffer byteBuffer, @NonNull mn.b bVar) throws IOException {
        if (byteBuffer == null) {
            return false;
        }
        return l(list, new g(byteBuffer, bVar));
    }

    private static boolean l(@NonNull List<ImageHeaderParser> list, j jVar) throws IOException {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (jVar.a(list.get(i11))) {
                return true;
            }
        }
        return false;
    }
}
