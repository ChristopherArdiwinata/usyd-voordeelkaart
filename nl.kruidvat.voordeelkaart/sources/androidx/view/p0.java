package androidx.view;

import androidx.view.C1393e;
import androidx.view.Lifecycle;

/* JADX INFO: compiled from: ReflectiveGenericLifecycleObserver.java */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
class p0 implements InterfaceC1415v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1393e.a f7717b;

    p0(Object obj) {
        this.f7716a = obj;
        this.f7717b = C1393e.f7626c.c(obj.getClass());
    }

    @Override // androidx.view.InterfaceC1415v
    public void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar) {
        this.f7717b.a(lifecycleOwner, aVar, this.f7716a);
    }
}
