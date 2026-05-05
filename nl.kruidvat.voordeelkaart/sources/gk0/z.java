package gk0;

import gk0.b;
import gk0.e;
import gk0.h;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import ve0.e;
import ve0.e0;

/* JADX INFO: compiled from: Retrofit.java */
/* JADX INFO: loaded from: classes6.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<Method, Object> f32727a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final e.a f32728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ve0.v f32729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<h.a> f32730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f32731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<e.a> f32732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f32733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Executor f32734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f32735i;

    /* JADX INFO: compiled from: Retrofit.java */
    class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object[] f32736a = new Object[0];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f32737b;

        a(Class cls) {
            this.f32737b = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            if (method.getDeclaringClass() == Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f32736a;
            }
            v vVar = u.f32669b;
            return vVar.c(method) ? vVar.b(method, this.f32737b, obj, objArr) : z.this.c(this.f32737b, method).a(obj, objArr);
        }
    }

    /* JADX INFO: compiled from: Retrofit.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e.a f32739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ve0.v f32740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<h.a> f32741c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<e.a> f32742d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Executor f32743e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f32744f;

        public b a(h.a aVar) {
            List<h.a> list = this.f32741c;
            Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public b b(String str) {
            Objects.requireNonNull(str, "baseUrl == null");
            return c(ve0.v.h(str));
        }

        public b c(ve0.v vVar) {
            Objects.requireNonNull(vVar, "baseUrl == null");
            if ("".equals(vVar.n().get(r0.size() - 1))) {
                this.f32740b = vVar;
                return this;
            }
            throw new IllegalArgumentException("baseUrl must end in /: " + vVar);
        }

        public z d() {
            if (this.f32740b == null) {
                throw new IllegalStateException("Base URL required.");
            }
            e.a zVar = this.f32739a;
            if (zVar == null) {
                zVar = new ve0.z();
            }
            e.a aVar = zVar;
            Executor executor = this.f32743e;
            if (executor == null) {
                executor = u.f32668a;
            }
            Executor executor2 = executor;
            c cVar = u.f32670c;
            ArrayList arrayList = new ArrayList(this.f32742d);
            List<? extends e.a> listA = cVar.a(executor2);
            arrayList.addAll(listA);
            List<? extends h.a> listB = cVar.b();
            int size = listB.size();
            ArrayList arrayList2 = new ArrayList(this.f32741c.size() + 1 + size);
            arrayList2.add(new gk0.b());
            arrayList2.addAll(this.f32741c);
            arrayList2.addAll(listB);
            return new z(aVar, this.f32740b, Collections.unmodifiableList(arrayList2), size, Collections.unmodifiableList(arrayList), listA.size(), executor2, this.f32744f);
        }

        public b e(e.a aVar) {
            Objects.requireNonNull(aVar, "factory == null");
            this.f32739a = aVar;
            return this;
        }

        public b f(ve0.z zVar) {
            Objects.requireNonNull(zVar, "client == null");
            return e(zVar);
        }
    }

    z(e.a aVar, ve0.v vVar, List<h.a> list, int i11, List<e.a> list2, int i12, Executor executor, boolean z11) {
        this.f32728b = aVar;
        this.f32729c = vVar;
        this.f32730d = list;
        this.f32731e = i11;
        this.f32732f = list2;
        this.f32733g = i12;
        this.f32734h = executor;
        this.f32735i = z11;
    }

    private void j(Class<?> cls) {
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("API declarations must be interfaces.");
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            Class<?> cls2 = (Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls2.getName());
                if (cls2 != cls) {
                    sb2.append(" which is an interface of ");
                    sb2.append(cls.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f32735i) {
            v vVar = u.f32669b;
            for (Method method : cls.getDeclaredMethods()) {
                if (!vVar.c(method) && !Modifier.isStatic(method.getModifiers()) && !method.isSynthetic()) {
                    c(cls, method);
                }
            }
        }
    }

    public e<?, ?> a(Type type, Annotation[] annotationArr) {
        return d(null, type, annotationArr);
    }

    public <T> T b(Class<T> cls) {
        j(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new a(cls));
    }

    a0<?> c(Class<?> cls, Method method) {
        while (true) {
            Object objPutIfAbsent = this.f32727a.get(method);
            if (objPutIfAbsent instanceof a0) {
                return (a0) objPutIfAbsent;
            }
            if (objPutIfAbsent == null) {
                Object obj = new Object();
                synchronized (obj) {
                    try {
                        objPutIfAbsent = this.f32727a.putIfAbsent(method, obj);
                        if (objPutIfAbsent == null) {
                            try {
                                a0<?> a0VarB = a0.b(this, cls, method);
                                this.f32727a.put(method, a0VarB);
                                return a0VarB;
                            } catch (Throwable th2) {
                                this.f32727a.remove(method);
                                throw th2;
                            }
                        }
                    } finally {
                    }
                }
            }
            synchronized (objPutIfAbsent) {
                try {
                    Object obj2 = this.f32727a.get(method);
                    if (obj2 != null) {
                        return (a0) obj2;
                    }
                } finally {
                }
            }
        }
    }

    public e<?, ?> d(e.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "returnType == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f32732f.indexOf(aVar) + 1;
        int size = this.f32732f.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            e<?, ?> eVarA = this.f32732f.get(i11).a(type, annotationArr, this);
            if (eVarA != null) {
                return eVarA;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate call adapter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f32732f.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f32732f.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f32732f.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> h<T, ve0.c0> e(h.a aVar, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int iIndexOf = this.f32730d.indexOf(aVar) + 1;
        int size = this.f32730d.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            h<T, ve0.c0> hVar = (h<T, ve0.c0>) this.f32730d.get(i11).c(type, annotationArr, annotationArr2, this);
            if (hVar != null) {
                return hVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate RequestBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f32730d.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f32730d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f32730d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> h<e0, T> f(h.a aVar, Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int iIndexOf = this.f32730d.indexOf(aVar) + 1;
        int size = this.f32730d.size();
        for (int i11 = iIndexOf; i11 < size; i11++) {
            h<e0, T> hVar = (h<e0, T>) this.f32730d.get(i11).d(type, annotationArr, this);
            if (hVar != null) {
                return hVar;
            }
        }
        StringBuilder sb2 = new StringBuilder("Could not locate ResponseBody converter for ");
        sb2.append(type);
        sb2.append(".\n");
        if (aVar != null) {
            sb2.append("  Skipped:");
            for (int i12 = 0; i12 < iIndexOf; i12++) {
                sb2.append("\n   * ");
                sb2.append(this.f32730d.get(i12).getClass().getName());
            }
            sb2.append('\n');
        }
        sb2.append("  Tried:");
        int size2 = this.f32730d.size();
        while (iIndexOf < size2) {
            sb2.append("\n   * ");
            sb2.append(this.f32730d.get(iIndexOf).getClass().getName());
            iIndexOf++;
        }
        throw new IllegalArgumentException(sb2.toString());
    }

    public <T> h<T, ve0.c0> g(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return e(null, type, annotationArr, annotationArr2);
    }

    public <T> h<e0, T> h(Type type, Annotation[] annotationArr) {
        return f(null, type, annotationArr);
    }

    public <T> h<T, String> i(Type type, Annotation[] annotationArr) {
        Objects.requireNonNull(type, "type == null");
        Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f32730d.size();
        for (int i11 = 0; i11 < size; i11++) {
            h<T, String> hVar = (h<T, String>) this.f32730d.get(i11).e(type, annotationArr, this);
            if (hVar != null) {
                return hVar;
            }
        }
        return b.d.f32546a;
    }
}
