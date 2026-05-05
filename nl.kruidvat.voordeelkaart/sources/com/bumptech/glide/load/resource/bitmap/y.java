package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: ImageReader.java */
/* JADX INFO: loaded from: classes3.dex */
interface y {

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class b implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.data.k f14385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final mn.b f14386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<ImageHeaderParser> f14387c;

        b(InputStream inputStream, List<ImageHeaderParser> list, mn.b bVar) {
            this.f14386b = (mn.b) fo.k.e(bVar);
            this.f14387c = (List) fo.k.e(list);
            this.f14385a = new com.bumptech.glide.load.data.k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return v.b(this.f14385a.a(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public boolean b() throws IOException {
            return com.bumptech.glide.load.a.j(this.f14387c, this.f14385a.a(), this.f14386b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public void c() {
            this.f14385a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public int d() throws IOException {
            return com.bumptech.glide.load.a.b(this.f14387c, this.f14385a.a(), this.f14386b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public ImageHeaderParser.ImageType e() throws IOException {
            return com.bumptech.glide.load.a.f(this.f14387c, this.f14385a.a(), this.f14386b);
        }
    }

    Bitmap a(BitmapFactory.Options options) throws IOException;

    boolean b() throws IOException;

    void c();

    int d() throws IOException;

    ImageHeaderParser.ImageType e() throws IOException;

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class a implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f14382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f14383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final mn.b f14384c;

        a(ByteBuffer byteBuffer, List<ImageHeaderParser> list, mn.b bVar) {
            this.f14382a = byteBuffer;
            this.f14383b = list;
            this.f14384c = bVar;
        }

        private InputStream f() {
            return fo.a.g(fo.a.d(this.f14382a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public Bitmap a(BitmapFactory.Options options) {
            return v.b(f(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public boolean b() throws IOException {
            return com.bumptech.glide.load.a.k(this.f14383b, fo.a.d(this.f14382a), this.f14384c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public int d() throws IOException {
            return com.bumptech.glide.load.a.c(this.f14383b, fo.a.d(this.f14382a), this.f14384c);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public ImageHeaderParser.ImageType e() throws IOException {
            return com.bumptech.glide.load.a.g(this.f14383b, fo.a.d(this.f14382a));
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public void c() {
        }
    }

    /* JADX INFO: compiled from: ImageReader.java */
    public static final class c implements y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final mn.b f14388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<ImageHeaderParser> f14389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ParcelFileDescriptorRewinder f14390c;

        c(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, mn.b bVar) {
            this.f14388a = (mn.b) fo.k.e(bVar);
            this.f14389b = (List) fo.k.e(list);
            this.f14390c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return v.a(this.f14390c.a().getFileDescriptor(), options, this);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public boolean b() throws IOException {
            return com.bumptech.glide.load.a.i(this.f14389b, this.f14390c, this.f14388a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public int d() throws IOException {
            return com.bumptech.glide.load.a.a(this.f14389b, this.f14390c, this.f14388a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public ImageHeaderParser.ImageType e() throws IOException {
            return com.bumptech.glide.load.a.e(this.f14389b, this.f14390c, this.f14388a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.y
        public void c() {
        }
    }
}
