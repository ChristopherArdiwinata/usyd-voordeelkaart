package pn;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import pn.o;

/* JADX INFO: compiled from: UriLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class y<Data> implements o<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f61761b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c<Data> f61762a;

    /* JADX INFO: compiled from: UriLoader.java */
    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> a(Uri uri);
    }

    public y(c<Data> cVar) {
        this.f61762a = cVar;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(@NonNull Uri uri, int i11, int i12, @NonNull jn.g gVar) {
        return new o.a<>(new eo.b(uri), this.f61762a.a(uri));
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return f61761b.contains(uri.getScheme());
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public static final class a implements p<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f61763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f61764b;

        public a(ContentResolver contentResolver, boolean z11) {
            this.f61763a = contentResolver;
            this.f61764b = z11;
        }

        @Override // pn.y.c
        public com.bumptech.glide.load.data.d<AssetFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.a(this.f61763a, uri, this.f61764b);
        }

        @Override // pn.p
        public o<Uri, AssetFileDescriptor> c(s sVar) {
            return new y(this);
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public static class b implements p<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f61765a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f61766b;

        public b(ContentResolver contentResolver, boolean z11) {
            this.f61765a = contentResolver;
            this.f61766b = z11;
        }

        @Override // pn.y.c
        public com.bumptech.glide.load.data.d<ParcelFileDescriptor> a(Uri uri) {
            return new com.bumptech.glide.load.data.i(this.f61765a, uri, this.f61766b);
        }

        @Override // pn.p
        @NonNull
        public o<Uri, ParcelFileDescriptor> c(s sVar) {
            return new y(this);
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: UriLoader.java */
    public static class d implements p<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f61767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f61768b;

        public d(ContentResolver contentResolver, boolean z11) {
            this.f61767a = contentResolver;
            this.f61768b = z11;
        }

        @Override // pn.y.c
        public com.bumptech.glide.load.data.d<InputStream> a(Uri uri) {
            return new com.bumptech.glide.load.data.n(this.f61767a, uri, this.f61768b);
        }

        @Override // pn.p
        @NonNull
        public o<Uri, InputStream> c(s sVar) {
            return new y(this);
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
