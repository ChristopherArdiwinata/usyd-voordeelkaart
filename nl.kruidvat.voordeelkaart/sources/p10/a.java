package p10;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Set;
import p10.f;

/* JADX INFO: compiled from: ArrayJsonAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
final class a extends f<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f.a f59243c = new C0916a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f59244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f<Object> f59245b;

    /* JADX INFO: renamed from: p10.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArrayJsonAdapter.java */
    class C0916a implements f.a {
        C0916a() {
        }

        @Override // p10.f.a
        public f<?> a(Type type, Set<? extends Annotation> set, q qVar) {
            Type typeA = t.a(type);
            if (typeA != null && set.isEmpty()) {
                return new a(t.g(typeA), qVar.d(typeA)).e();
            }
            return null;
        }
    }

    a(Class<?> cls, f<Object> fVar) {
        this.f59244a = cls;
        this.f59245b = fVar;
    }

    @Override // p10.f
    public Object b(i iVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        iVar.e();
        while (iVar.s()) {
            arrayList.add(this.f59245b.b(iVar));
        }
        iVar.g();
        Object objNewInstance = Array.newInstance(this.f59244a, arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Array.set(objNewInstance, i11, arrayList.get(i11));
        }
        return objNewInstance;
    }

    @Override // p10.f
    public void h(n nVar, Object obj) throws IOException {
        nVar.e();
        int length = Array.getLength(obj);
        for (int i11 = 0; i11 < length; i11++) {
            this.f59245b.h(nVar, Array.get(obj, i11));
        }
        nVar.k();
    }

    public String toString() {
        return this.f59245b + ".array()";
    }
}
