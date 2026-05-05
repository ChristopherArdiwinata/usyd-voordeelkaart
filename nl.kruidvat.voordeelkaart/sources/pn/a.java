package pn;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import pn.o;

/* JADX INFO: compiled from: AssetUriLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<Data> implements o<Uri, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f61662c = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AssetManager f61663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0955a<Data> f61664b;

    /* JADX INFO: renamed from: pn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AssetUriLoader.java */
    public interface InterfaceC0955a<Data> {
        com.bumptech.glide.load.data.d<Data> a(AssetManager assetManager, String str);
    }

    public a(AssetManager assetManager, InterfaceC0955a<Data> interfaceC0955a) {
        this.f61663a = assetManager;
        this.f61664b = interfaceC0955a;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(@NonNull Uri uri, int i11, int i12, @NonNull jn.g gVar) {
        return new o.a<>(new eo.b(uri), this.f61664b.a(this.f61663a, uri.toString().substring(f61662c)));
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class b implements p<Uri, AssetFileDescriptor>, InterfaceC0955a<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f61665a;

        public b(AssetManager assetManager) {
            this.f61665a = assetManager;
        }

        @Override // pn.a.InterfaceC0955a
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.h(assetManager, str);
        }

        @Override // pn.p
        @NonNull
        public o<Uri, AssetFileDescriptor> c(s sVar) {
            return new a(this.f61665a, this);
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: AssetUriLoader.java */
    public static class c implements p<Uri, InputStream>, InterfaceC0955a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AssetManager f61666a;

        public c(AssetManager assetManager) {
            this.f61666a = assetManager;
        }

        @Override // pn.a.InterfaceC0955a
        public com.bumptech.glide.load.data.d<InputStream> a(AssetManager assetManager, String str) {
            return new com.bumptech.glide.load.data.m(assetManager, str);
        }

        @Override // pn.p
        @NonNull
        public o<Uri, InputStream> c(s sVar) {
            return new a(this.f61666a, this);
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
