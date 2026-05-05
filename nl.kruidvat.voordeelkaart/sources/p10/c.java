package p10;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p10.f;
import p10.i;

/* JADX INFO: compiled from: ClassJsonAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
final class c<T> extends f<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f.a f59256d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p10.b<T> f59257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<?>[] f59258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i.a f59259c;

    /* JADX INFO: compiled from: ClassJsonAdapter.java */
    class a implements f.a {
        a() {
        }

        private void b(q qVar, Type type, Map<String, b<?>> map) {
            e eVar;
            Class<?> clsG = t.g(type);
            boolean zI = q10.c.i(clsG);
            for (Field field : clsG.getDeclaredFields()) {
                if (c(zI, field.getModifiers()) && ((eVar = (e) field.getAnnotation(e.class)) == null || !eVar.ignore())) {
                    Type typeP = q10.c.p(type, clsG, field.getGenericType());
                    Set<? extends Annotation> setJ = q10.c.j(field);
                    String name = field.getName();
                    f<T> fVarF = qVar.f(typeP, setJ, name);
                    field.setAccessible(true);
                    String strM = q10.c.m(name, eVar);
                    b<?> bVar = new b<>(strM, field, fVarF);
                    b<?> bVarPut = map.put(strM, bVar);
                    if (bVarPut != null) {
                        throw new IllegalArgumentException("Conflicting fields:\n    " + bVarPut.f59261b + "\n    " + bVar.f59261b);
                    }
                }
            }
        }

        private boolean c(boolean z11, int i11) {
            if (Modifier.isStatic(i11) || Modifier.isTransient(i11)) {
                return false;
            }
            return Modifier.isPublic(i11) || Modifier.isProtected(i11) || !z11;
        }

        private void d(Type type, Class<?> cls) {
            Class<?> clsG = t.g(type);
            if (cls.isAssignableFrom(clsG)) {
                throw new IllegalArgumentException("No JsonAdapter for " + type + ", you should probably use " + cls.getSimpleName() + " instead of " + clsG.getSimpleName() + " (Moshi only supports the collection interfaces by default) or else register a custom JsonAdapter.");
            }
        }

        @Override // p10.f.a
        public f<?> a(Type type, Set<? extends Annotation> set, q qVar) {
            if (!(type instanceof Class) && !(type instanceof ParameterizedType)) {
                return null;
            }
            Class<?> clsG = t.g(type);
            if (clsG.isInterface() || clsG.isEnum() || !set.isEmpty()) {
                return null;
            }
            if (q10.c.i(clsG)) {
                d(type, List.class);
                d(type, Set.class);
                d(type, Map.class);
                d(type, Collection.class);
                String str = "Platform " + clsG;
                if (type instanceof ParameterizedType) {
                    str = str + " in " + type;
                }
                throw new IllegalArgumentException(str + " requires explicit JsonAdapter to be registered");
            }
            if (clsG.isAnonymousClass()) {
                throw new IllegalArgumentException("Cannot serialize anonymous class " + clsG.getName());
            }
            if (clsG.isLocalClass()) {
                throw new IllegalArgumentException("Cannot serialize local class " + clsG.getName());
            }
            if (clsG.getEnclosingClass() != null && !Modifier.isStatic(clsG.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize non-static nested class " + clsG.getName());
            }
            if (Modifier.isAbstract(clsG.getModifiers())) {
                throw new IllegalArgumentException("Cannot serialize abstract class " + clsG.getName());
            }
            if (q10.c.h(clsG)) {
                throw new IllegalArgumentException("Cannot serialize Kotlin type " + clsG.getName() + ". Reflective serialization of Kotlin classes without using kotlin-reflect has undefined and unexpected behavior. Please use KotlinJsonAdapterFactory from the moshi-kotlin artifact or use code gen from the moshi-kotlin-codegen artifact.");
            }
            p10.b bVarA = p10.b.a(clsG);
            TreeMap treeMap = new TreeMap();
            while (type != Object.class) {
                b(qVar, type, treeMap);
                type = t.f(type);
            }
            return new c(bVarA, treeMap).e();
        }
    }

    /* JADX INFO: compiled from: ClassJsonAdapter.java */
    static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f59260a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Field f59261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final f<T> f59262c;

        b(String str, Field field, f<T> fVar) {
            this.f59260a = str;
            this.f59261b = field;
            this.f59262c = fVar;
        }

        void a(i iVar, Object obj) throws IllegalAccessException, IOException {
            this.f59261b.set(obj, this.f59262c.b(iVar));
        }

        void b(n nVar, Object obj) throws IllegalAccessException, IOException {
            this.f59262c.h(nVar, (T) this.f59261b.get(obj));
        }
    }

    c(p10.b<T> bVar, Map<String, b<?>> map) {
        this.f59257a = bVar;
        this.f59258b = (b[]) map.values().toArray(new b[map.size()]);
        this.f59259c = i.a.a((String[]) map.keySet().toArray(new String[map.size()]));
    }

    @Override // p10.f
    public T b(i iVar) throws IOException {
        try {
            T tB = this.f59257a.b();
            try {
                iVar.f();
                while (iVar.s()) {
                    int iN0 = iVar.n0(this.f59259c);
                    if (iN0 == -1) {
                        iVar.p0();
                        iVar.r0();
                    } else {
                        this.f59258b[iN0].a(iVar, tB);
                    }
                }
                iVar.k();
                return tB;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw q10.c.s(e12);
        }
    }

    @Override // p10.f
    public void h(n nVar, T t11) throws IOException {
        try {
            nVar.f();
            for (b<?> bVar : this.f59258b) {
                nVar.u(bVar.f59260a);
                bVar.b(nVar, t11);
            }
            nVar.s();
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        }
    }

    public String toString() {
        return "JsonAdapter(" + this.f59257a + ")";
    }
}
