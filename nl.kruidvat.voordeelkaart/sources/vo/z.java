package vo;

import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import io.k0;
import io.o0;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: ReadableObjectId.java */
/* JADX INFO: loaded from: classes4.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f81493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final k0.a f81494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected LinkedList<a> f81495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected o0 f81496d;

    public z(k0.a aVar) {
        this.f81494b = aVar;
    }

    public void a(a aVar) {
        if (this.f81495c == null) {
            this.f81495c = new LinkedList<>();
        }
        this.f81495c.add(aVar);
    }

    public void b(Object obj) throws IOException {
        this.f81496d.b(this.f81494b, obj);
        this.f81493a = obj;
        Object obj2 = this.f81494b.f39833c;
        LinkedList<a> linkedList = this.f81495c;
        if (linkedList != null) {
            Iterator<a> it = linkedList.iterator();
            this.f81495c = null;
            while (it.hasNext()) {
                it.next().c(obj2, obj);
            }
        }
    }

    public k0.a c() {
        return this.f81494b;
    }

    public boolean d() {
        LinkedList<a> linkedList = this.f81495c;
        return (linkedList == null || linkedList.isEmpty()) ? false : true;
    }

    public Iterator<a> e() {
        LinkedList<a> linkedList = this.f81495c;
        return linkedList == null ? Collections.EMPTY_LIST.iterator() : linkedList.iterator();
    }

    public Object f() {
        Object objD = this.f81496d.d(this.f81494b);
        this.f81493a = objD;
        return objD;
    }

    public void g(o0 o0Var) {
        this.f81496d = o0Var;
    }

    public boolean h(ro.g gVar) {
        return false;
    }

    public String toString() {
        return String.valueOf(this.f81494b);
    }

    /* JADX INFO: compiled from: ReadableObjectId.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final UnresolvedForwardReference f81497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?> f81498b;

        public a(UnresolvedForwardReference unresolvedForwardReference, Class<?> cls) {
            this.f81497a = unresolvedForwardReference;
            this.f81498b = cls;
        }

        public Class<?> a() {
            return this.f81498b;
        }

        public com.fasterxml.jackson.core.f b() {
            return this.f81497a.a();
        }

        public abstract void c(Object obj, Object obj2) throws IOException;

        public boolean d(Object obj) {
            return obj.equals(this.f81497a.y());
        }

        public a(UnresolvedForwardReference unresolvedForwardReference, ro.k kVar) {
            this.f81497a = unresolvedForwardReference;
            this.f81498b = kVar.q();
        }
    }
}
