package pn;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import pn.o;

/* JADX INFO: compiled from: UrlUriLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class z<Data> implements o<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f61769b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", Constants.SCHEME)));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<h, Data> f61770a;

    public z(o<h, Data> oVar) {
        this.f61770a = oVar;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<Data> b(@NonNull Uri uri, int i11, int i12, @NonNull jn.g gVar) {
        return this.f61770a.b(new h(uri.toString()), i11, i12, gVar);
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return f61769b.contains(uri.getScheme());
    }

    /* JADX INFO: compiled from: UrlUriLoader.java */
    public static class a implements p<Uri, InputStream> {
        @Override // pn.p
        @NonNull
        public o<Uri, InputStream> c(s sVar) {
            return new z(sVar.d(h.class, InputStream.class));
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
