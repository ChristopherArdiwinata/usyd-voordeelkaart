package pn;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import pn.o;

/* JADX INFO: compiled from: UnitModelLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class x<Model> implements o<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x<?> f61758a = new x<>();

    @Deprecated
    public x() {
    }

    public static <T> x<T> c() {
        return (x<T>) f61758a;
    }

    @Override // pn.o
    public boolean a(@NonNull Model model) {
        return true;
    }

    @Override // pn.o
    public o.a<Model> b(@NonNull Model model, int i11, int i12, @NonNull jn.g gVar) {
        return new o.a<>(new eo.b(model), new b(model));
    }

    /* JADX INFO: compiled from: UnitModelLoader.java */
    public static class a<Model> implements p<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a<?> f61759a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) f61759a;
        }

        @Override // pn.p
        @NonNull
        public o<Model, Model> c(s sVar) {
            return x.c();
        }

        @Override // pn.p
        public void teardown() {
        }
    }

    /* JADX INFO: compiled from: UnitModelLoader.java */
    private static class b<Model> implements com.bumptech.glide.load.data.d<Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Model f61760a;

        b(Model model) {
            this.f61760a = model;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Model> a() {
            return (Class<Model>) this.f61760a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public jn.a e() {
            return jn.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super Model> aVar) {
            aVar.d(this.f61760a);
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
