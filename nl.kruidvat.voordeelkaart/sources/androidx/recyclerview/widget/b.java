package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: AdapterListUpdateCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final RecyclerView.h f8227a;

    public b(@NonNull RecyclerView.h hVar) {
        this.f8227a = hVar;
    }

    @Override // androidx.recyclerview.widget.o
    public void a(int i11, int i12) {
        this.f8227a.n(i11, i12);
    }

    @Override // androidx.recyclerview.widget.o
    public void b(int i11, int i12) {
        this.f8227a.o(i11, i12);
    }

    @Override // androidx.recyclerview.widget.o
    public void c(int i11, int i12, Object obj) {
        this.f8227a.l(i11, i12, obj);
    }

    @Override // androidx.recyclerview.widget.o
    public void d(int i11, int i12) {
        this.f8227a.k(i11, i12);
    }
}
