package pn;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.InputStream;
import pn.o;

/* JADX INFO: compiled from: StringLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class w<Data> implements o<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<Uri, Data> f61757a;

    public w(o<Uri, Data> oVar) {
        this.f61757a = oVar;
    }

    private static Uri e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? f(str) : uri;
    }

    private static Uri f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(@NonNull String str, int i11, int i12, @NonNull jn.g gVar) {
        Uri uriE = e(str);
        if (uriE == null || !this.f61757a.a(uriE)) {
            return null;
        }
        return this.f61757a.b(uriE, i11, i12, gVar);
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull String str) {
        return true;
    }

    /* JADX INFO: compiled from: StringLoader.java */
    public static final class a implements p<String, AssetFileDescriptor> {
        @Override // pn.p
        public o<String, AssetFileDescriptor> c(@NonNull s sVar) {
            return new w(sVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: StringLoader.java */
    public static class b implements p<String, ParcelFileDescriptor> {
        @Override // pn.p
        @NonNull
        public o<String, ParcelFileDescriptor> c(@NonNull s sVar) {
            return new w(sVar.d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: StringLoader.java */
    public static class c implements p<String, InputStream> {
        @Override // pn.p
        @NonNull
        public o<String, InputStream> c(@NonNull s sVar) {
            return new w(sVar.d(Uri.class, InputStream.class));
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
