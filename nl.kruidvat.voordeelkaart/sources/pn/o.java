package pn;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ModelLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public interface o<Model, Data> {

    /* JADX INFO: compiled from: ModelLoader.java */
    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jn.e f61722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<jn.e> f61723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d<Data> f61724c;

        public a(@NonNull jn.e eVar, @NonNull com.bumptech.glide.load.data.d<Data> dVar) {
            this(eVar, Collections.EMPTY_LIST, dVar);
        }

        public a(@NonNull jn.e eVar, @NonNull List<jn.e> list, @NonNull com.bumptech.glide.load.data.d<Data> dVar) {
            this.f61722a = (jn.e) fo.k.e(eVar);
            this.f61723b = (List) fo.k.e(list);
            this.f61724c = (com.bumptech.glide.load.data.d) fo.k.e(dVar);
        }
    }

    boolean a(@NonNull Model model);

    a<Data> b(@NonNull Model model, int i11, int i12, @NonNull jn.g gVar);
}
