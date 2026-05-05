package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.h;
import java.util.List;

/* JADX INFO: compiled from: ListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n<T, VH extends RecyclerView.g0> extends RecyclerView.h<VH> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final d<T> f8408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b<T> f8409e;

    /* JADX INFO: compiled from: ListAdapter.java */
    class a implements d.b<T> {
        a() {
        }

        @Override // androidx.recyclerview.widget.d.b
        public void a(@NonNull List<T> list, @NonNull List<T> list2) {
            n.this.D(list, list2);
        }
    }

    protected n(@NonNull h.f<T> fVar) {
        a aVar = new a();
        this.f8409e = aVar;
        d<T> dVar = new d<>(new b(this), new c.a(fVar).a());
        this.f8408d = dVar;
        dVar.a(aVar);
    }

    @NonNull
    public List<T> B() {
        return this.f8408d.b();
    }

    protected T C(int i11) {
        return this.f8408d.b().get(i11);
    }

    public void E(List<T> list) {
        this.f8408d.e(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return this.f8408d.b().size();
    }

    public void D(@NonNull List<T> list, @NonNull List<T> list2) {
    }
}
