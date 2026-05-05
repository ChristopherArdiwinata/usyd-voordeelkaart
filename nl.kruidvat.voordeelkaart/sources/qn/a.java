package qn;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.j;
import java.io.InputStream;
import jn.f;
import jn.g;
import pn.h;
import pn.n;
import pn.o;
import pn.p;
import pn.s;

/* JADX INFO: compiled from: HttpGlideUrlLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements o<h, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f<Integer> f63482b = f.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<h, h> f63483a;

    public a(n<h, h> nVar) {
        this.f63483a = nVar;
    }

    @Override // pn.o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public o.a<InputStream> b(@NonNull h hVar, int i11, int i12, @NonNull g gVar) {
        n<h, h> nVar = this.f63483a;
        if (nVar != null) {
            h hVarA = nVar.a(hVar, 0, 0);
            if (hVarA == null) {
                this.f63483a.b(hVar, 0, 0, hVar);
            } else {
                hVar = hVarA;
            }
        }
        return new o.a<>(hVar, new j(hVar, ((Integer) gVar.c(f63482b)).intValue()));
    }

    @Override // pn.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull h hVar) {
        return true;
    }

    /* JADX INFO: renamed from: qn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpGlideUrlLoader.java */
    public static class C0985a implements p<h, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n<h, h> f63484a = new n<>(500);

        @Override // pn.p
        @NonNull
        public o<h, InputStream> c(s sVar) {
            return new a(this.f63484a);
        }

        @Override // pn.p
        public void teardown() {
        }
    }
}
