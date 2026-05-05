package mu;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RestrictedComponentContainer.java */
/* JADX INFO: loaded from: classes4.dex */
final class b0 implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<a0<?>> f50028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<a0<?>> f50029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<a0<?>> f50030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<a0<?>> f50031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<a0<?>> f50032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set<Class<?>> f50033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f50034g;

    /* JADX INFO: compiled from: RestrictedComponentContainer.java */
    private static class a implements kv.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<?>> f50035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kv.c f50036b;

        public a(Set<Class<?>> set, kv.c cVar) {
            this.f50035a = set;
            this.f50036b = cVar;
        }
    }

    b0(c<?> cVar, d dVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : cVar.g()) {
            if (qVar.e()) {
                if (qVar.g()) {
                    hashSet4.add(qVar.c());
                } else {
                    hashSet.add(qVar.c());
                }
            } else if (qVar.d()) {
                hashSet3.add(qVar.c());
            } else if (qVar.g()) {
                hashSet5.add(qVar.c());
            } else {
                hashSet2.add(qVar.c());
            }
        }
        if (!cVar.k().isEmpty()) {
            hashSet.add(a0.b(kv.c.class));
        }
        this.f50028a = Collections.unmodifiableSet(hashSet);
        this.f50029b = Collections.unmodifiableSet(hashSet2);
        this.f50030c = Collections.unmodifiableSet(hashSet3);
        this.f50031d = Collections.unmodifiableSet(hashSet4);
        this.f50032e = Collections.unmodifiableSet(hashSet5);
        this.f50033f = cVar.k();
        this.f50034g = dVar;
    }

    @Override // mu.d
    public <T> T a(Class<T> cls) {
        if (!this.f50028a.contains(a0.b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t11 = (T) this.f50034g.a(cls);
        return !cls.equals(kv.c.class) ? t11 : (T) new a(this.f50033f, (kv.c) t11);
    }

    @Override // mu.d
    public <T> yv.a<T> b(a0<T> a0Var) {
        if (this.f50030c.contains(a0Var)) {
            return this.f50034g.b(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", a0Var));
    }

    @Override // mu.d
    public <T> yv.b<T> d(Class<T> cls) {
        return e(a0.b(cls));
    }

    @Override // mu.d
    public <T> yv.b<T> e(a0<T> a0Var) {
        if (this.f50029b.contains(a0Var)) {
            return this.f50034g.e(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", a0Var));
    }

    @Override // mu.d
    public <T> Set<T> f(a0<T> a0Var) {
        if (this.f50031d.contains(a0Var)) {
            return this.f50034g.f(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", a0Var));
    }

    @Override // mu.d
    public <T> T g(a0<T> a0Var) {
        if (this.f50028a.contains(a0Var)) {
            return (T) this.f50034g.g(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", a0Var));
    }

    @Override // mu.d
    public <T> yv.b<Set<T>> h(a0<T> a0Var) {
        if (this.f50032e.contains(a0Var)) {
            return this.f50034g.h(a0Var);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", a0Var));
    }

    @Override // mu.d
    public <T> yv.a<T> i(Class<T> cls) {
        return b(a0.b(cls));
    }
}
