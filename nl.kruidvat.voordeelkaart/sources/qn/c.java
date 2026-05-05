package qn;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.i0;
import java.io.InputStream;
import jn.g;
import pn.o;
import pn.p;
import pn.s;

/* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements o<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f63487a;

    public c(Context context) {
        this.f63487a = context.getApplicationContext();
    }

    private boolean e(g gVar) {
        Long l11 = (Long) gVar.c(i0.f14332d);
        return l11 != null && l11.longValue() == -1;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> b(@NonNull Uri uri, int i11, int i12, @NonNull g gVar) {
        if (kn.b.f(i11, i12) && e(gVar)) {
            return new o.a<>(new eo.b(uri), kn.c.g(this.f63487a, uri));
        }
        return null;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return kn.b.e(uri);
    }

    /* JADX INFO: compiled from: MediaStoreVideoThumbLoader.java */
    public static class a implements p<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f63488a;

        public a(Context context) {
            this.f63488a = context;
        }

        @Override // pn.p
        @NonNull
        public o<Uri, InputStream> c(s sVar) {
            return new c(this.f63488a);
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
