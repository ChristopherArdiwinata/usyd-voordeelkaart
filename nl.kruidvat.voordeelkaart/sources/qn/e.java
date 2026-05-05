package qn;

import androidx.annotation.NonNull;
import java.io.InputStream;
import java.net.URL;
import jn.g;
import pn.h;
import pn.o;
import pn.p;
import pn.s;

/* JADX INFO: compiled from: UrlLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements o<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o<h, InputStream> f63506a;

    public e(o<h, InputStream> oVar) {
        this.f63506a = oVar;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> b(@NonNull URL url, int i11, int i12, @NonNull g gVar) {
        return this.f63506a.b(new h(url), i11, i12, gVar);
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull URL url) {
        return true;
    }

    /* JADX INFO: compiled from: UrlLoader.java */
    public static class a implements p<URL, InputStream> {
        @Override // pn.p
        @NonNull
        public o<URL, InputStream> c(s sVar) {
            return new e(sVar.d(h.class, InputStream.class));
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
