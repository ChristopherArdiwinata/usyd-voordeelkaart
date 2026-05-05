package qn;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import jn.g;
import pn.o;
import pn.p;
import pn.s;

/* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements o<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f63485a;

    public b(Context context) {
        this.f63485a = context.getApplicationContext();
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> b(@NonNull Uri uri, int i11, int i12, @NonNull g gVar) {
        if (kn.b.f(i11, i12)) {
            return new o.a<>(new eo.b(uri), kn.c.d(this.f63485a, uri));
        }
        return null;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return kn.b.b(uri);
    }

    /* JADX INFO: compiled from: MediaStoreImageThumbLoader.java */
    public static class a implements p<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f63486a;

        public a(Context context) {
            this.f63486a = context;
        }

        @Override // pn.p
        @NonNull
        public o<Uri, InputStream> c(s sVar) {
            return new b(this.f63486a);
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
