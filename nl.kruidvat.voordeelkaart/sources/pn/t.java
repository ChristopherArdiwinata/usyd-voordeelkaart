package pn;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.InputStream;
import pn.o;

/* JADX INFO: compiled from: ResourceLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class t<Data> implements o<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<Uri, Data> f61747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f61748b;

    public t(Resources resources, o<Uri, Data> oVar) {
        this.f61748b = resources;
        this.f61747a = oVar;
    }

    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f61748b.getResourcePackageName(num.intValue()) + '/' + num);
        } catch (Resources.NotFoundException e11) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e11);
            return null;
        }
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(@NonNull Integer num, int i11, int i12, @NonNull jn.g gVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f61747a.b(uriD, i11, i12, gVar);
    }

    @Override // pn.o
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Integer num) {
        return true;
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static final class a implements p<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f61749a;

        public a(Resources resources) {
            this.f61749a = resources;
        }

        @Override // pn.p
        public o<Integer, AssetFileDescriptor> c(s sVar) {
            return new t(this.f61749a, sVar.d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class b implements p<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f61750a;

        public b(Resources resources) {
            this.f61750a = resources;
        }

        @Override // pn.p
        @NonNull
        public o<Integer, InputStream> c(s sVar) {
            return new t(this.f61750a, sVar.d(Uri.class, InputStream.class));
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class c implements p<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f61751a;

        public c(Resources resources) {
            this.f61751a = resources;
        }

        @Override // pn.p
        @NonNull
        public o<Integer, Uri> c(s sVar) {
            return new t(this.f61751a, x.c());
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
