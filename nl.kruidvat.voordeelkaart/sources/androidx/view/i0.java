package androidx.view;

import java.util.Iterator;
import java.util.Map;
import o0.b;

/* JADX INFO: compiled from: MediatorLiveData.java */
/* JADX INFO: loaded from: classes3.dex */
public class i0<T> extends k0<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b<AbstractC1396f0<?>, a<?>> f7672l = new b<>();

    /* JADX INFO: compiled from: MediatorLiveData.java */
    private static class a<V> implements l0<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractC1396f0<V> f7673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final l0<? super V> f7674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7675c = -1;

        a(AbstractC1396f0<V> abstractC1396f0, l0<? super V> l0Var) {
            this.f7673a = abstractC1396f0;
            this.f7674b = l0Var;
        }

        @Override // androidx.view.l0
        public void a(V v11) {
            if (this.f7675c != this.f7673a.f()) {
                this.f7675c = this.f7673a.f();
                this.f7674b.a(v11);
            }
        }

        void b() {
            this.f7673a.i(this);
        }

        void c() {
            this.f7673a.m(this);
        }
    }

    @Override // androidx.view.AbstractC1396f0
    protected void j() {
        Iterator<Map.Entry<AbstractC1396f0<?>, a<?>>> it = this.f7672l.iterator();
        while (it.hasNext()) {
            it.next().getValue().b();
        }
    }

    @Override // androidx.view.AbstractC1396f0
    protected void k() {
        Iterator<Map.Entry<AbstractC1396f0<?>, a<?>>> it = this.f7672l.iterator();
        while (it.hasNext()) {
            it.next().getValue().c();
        }
    }

    public <S> void o(AbstractC1396f0<S> abstractC1396f0, l0<? super S> l0Var) {
        if (abstractC1396f0 == null) {
            throw new NullPointerException("source cannot be null");
        }
        a<?> aVar = new a<>(abstractC1396f0, l0Var);
        a<?> aVarG = this.f7672l.g(abstractC1396f0, aVar);
        if (aVarG != null && aVarG.f7674b != l0Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVarG == null && g()) {
            aVar.b();
        }
    }

    public <S> void p(AbstractC1396f0<S> abstractC1396f0) {
        a<?> aVarH = this.f7672l.h(abstractC1396f0);
        if (aVarH != null) {
            aVarH.c();
        }
    }
}
