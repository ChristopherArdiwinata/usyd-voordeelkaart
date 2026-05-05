package b60;

import g50.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.f1;
import s40.k0;

/* JADX INFO: compiled from: SyntheticJavaPartsProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<f> f9815b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(List<? extends f> inner) {
        s.i(inner, "inner");
        this.f9815b = inner;
    }

    @Override // b60.f
    public void a(p40.e thisDescriptor, t50.f name, List<p40.e> result, k c11) {
        s.i(thisDescriptor, "thisDescriptor");
        s.i(name, "name");
        s.i(result, "result");
        s.i(c11, "c");
        Iterator<T> it = this.f9815b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(thisDescriptor, name, result, c11);
        }
    }

    @Override // b60.f
    public void b(p40.e thisDescriptor, t50.f name, Collection<f1> result, k c11) {
        s.i(thisDescriptor, "thisDescriptor");
        s.i(name, "name");
        s.i(result, "result");
        s.i(c11, "c");
        Iterator<T> it = this.f9815b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).b(thisDescriptor, name, result, c11);
        }
    }

    @Override // b60.f
    public List<t50.f> c(p40.e thisDescriptor, k c11) {
        s.i(thisDescriptor, "thisDescriptor");
        s.i(c11, "c");
        List<f> list = this.f9815b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            u.D(arrayList, ((f) it.next()).c(thisDescriptor, c11));
        }
        return arrayList;
    }

    @Override // b60.f
    public List<t50.f> d(p40.e thisDescriptor, k c11) {
        s.i(thisDescriptor, "thisDescriptor");
        s.i(c11, "c");
        List<f> list = this.f9815b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            u.D(arrayList, ((f) it.next()).d(thisDescriptor, c11));
        }
        return arrayList;
    }

    @Override // b60.f
    public void e(p40.e thisDescriptor, t50.f name, Collection<f1> result, k c11) {
        s.i(thisDescriptor, "thisDescriptor");
        s.i(name, "name");
        s.i(result, "result");
        s.i(c11, "c");
        Iterator<T> it = this.f9815b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).e(thisDescriptor, name, result, c11);
        }
    }

    @Override // b60.f
    public List<t50.f> f(p40.e thisDescriptor, k c11) {
        s.i(thisDescriptor, "thisDescriptor");
        s.i(c11, "c");
        List<f> list = this.f9815b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            u.D(arrayList, ((f) it.next()).f(thisDescriptor, c11));
        }
        return arrayList;
    }

    @Override // b60.f
    public k0 g(p40.e thisDescriptor, k0 propertyDescriptor, k c11) {
        s.i(thisDescriptor, "thisDescriptor");
        s.i(propertyDescriptor, "propertyDescriptor");
        s.i(c11, "c");
        Iterator<T> it = this.f9815b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((f) it.next()).g(thisDescriptor, propertyDescriptor, c11);
        }
        return propertyDescriptor;
    }

    @Override // b60.f
    public void h(p40.e thisDescriptor, List<p40.d> result, k c11) {
        s.i(thisDescriptor, "thisDescriptor");
        s.i(result, "result");
        s.i(c11, "c");
        Iterator<T> it = this.f9815b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).h(thisDescriptor, result, c11);
        }
    }
}
