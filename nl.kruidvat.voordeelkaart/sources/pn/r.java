package pn;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import pn.o;

/* JADX INFO: compiled from: MultiModelLoader.java */
/* JADX INFO: loaded from: classes3.dex */
class r<Model, Data> implements o<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<o<Model, Data>> f61729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n7.d<List<Throwable>> f61730b;

    /* JADX INFO: compiled from: MultiModelLoader.java */
    static class a<Data> implements com.bumptech.glide.load.data.d<Data>, d.a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<com.bumptech.glide.load.data.d<Data>> f61731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n7.d<List<Throwable>> f61732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f61733c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.bumptech.glide.g f61734d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.a<? super Data> f61735e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<Throwable> f61736f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f61737g;

        a(@NonNull List<com.bumptech.glide.load.data.d<Data>> list, @NonNull n7.d<List<Throwable>> dVar) {
            this.f61732b = dVar;
            fo.k.d(list);
            this.f61731a = list;
            this.f61733c = 0;
        }

        private void g() {
            if (this.f61737g) {
                return;
            }
            if (this.f61733c < this.f61731a.size() - 1) {
                this.f61733c++;
                f(this.f61734d, this.f61735e);
            } else {
                fo.k.e(this.f61736f);
                this.f61735e.c(new GlideException("Fetch failed", new ArrayList(this.f61736f)));
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Data> a() {
            return this.f61731a.get(0).a();
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            List<Throwable> list = this.f61736f;
            if (list != null) {
                this.f61732b.a(list);
            }
            this.f61736f = null;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f61731a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void c(@NonNull Exception exc) {
            ((List) fo.k.e(this.f61736f)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f61737g = true;
            Iterator<com.bumptech.glide.load.data.d<Data>> it = this.f61731a.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d.a
        public void d(Data data) {
            if (data != null) {
                this.f61735e.d(data);
            } else {
                g();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public jn.a e() {
            return this.f61731a.get(0).e();
        }

        @Override // com.bumptech.glide.load.data.d
        public void f(@NonNull com.bumptech.glide.g gVar, @NonNull d.a<? super Data> aVar) {
            this.f61734d = gVar;
            this.f61735e = aVar;
            this.f61736f = this.f61732b.b();
            this.f61731a.get(this.f61733c).f(gVar, this);
            if (this.f61737g) {
                cancel();
            }
        }
    }

    r(@NonNull List<o<Model, Data>> list, @NonNull n7.d<List<Throwable>> dVar) {
        this.f61729a = list;
        this.f61730b = dVar;
    }

    @Override // pn.o
    public boolean a(@NonNull Model model) {
        Iterator<o<Model, Data>> it = this.f61729a.iterator();
        while (it.hasNext()) {
            if (it.next().a(model)) {
                return true;
            }
        }
        return false;
    }

    @Override // pn.o
    public o.a<Data> b(@NonNull Model model, int i11, int i12, @NonNull jn.g gVar) {
        o.a<Data> aVarB;
        int size = this.f61729a.size();
        ArrayList arrayList = new ArrayList(size);
        jn.e eVar = null;
        for (int i13 = 0; i13 < size; i13++) {
            o<Model, Data> oVar = this.f61729a.get(i13);
            if (oVar.a(model) && (aVarB = oVar.b(model, i11, i12, gVar)) != null) {
                eVar = aVarB.f61722a;
                arrayList.add(aVarB.f61724c);
            }
        }
        if (arrayList.isEmpty() || eVar == null) {
            return null;
        }
        return new o.a<>(eVar, new a(arrayList, this.f61730b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f61729a.toArray()) + '}';
    }
}
