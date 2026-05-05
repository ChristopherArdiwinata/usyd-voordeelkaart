package org.jsoup.nodes;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jsoup.nodes.t;

/* JADX INFO: compiled from: NodeIterator.java */
/* JADX INFO: loaded from: classes6.dex */
public class u<T extends t> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t f58781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f58782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t f58783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private t f58784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private t f58785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<T> f58786f;

    public u(t tVar, Class<T> cls) {
        zi0.b.i(tVar);
        zi0.b.i(cls);
        this.f58786f = cls;
        d(tVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private T a() {
        t tVarT = (T) this.f58783c;
        do {
            if (tVarT.n() > 0) {
                tVarT = (T) tVarT.m(0);
            } else if (this.f58781a.equals(tVarT)) {
                tVarT = (T) null;
            } else if (tVarT.H() != null) {
                tVarT = (T) tVarT.H();
            } else {
                do {
                    tVarT = tVarT.T();
                    if (tVarT == null || this.f58781a.equals(tVarT)) {
                        return null;
                    }
                } while (tVarT.H() == null);
                tVarT = (T) tVarT.H();
            }
            if (tVarT == null) {
                return null;
            }
        } while (!this.f58786f.isInstance(tVarT));
        return (T) tVarT;
    }

    private void b() {
        if (this.f58782b != null) {
            return;
        }
        if (this.f58785e != null && !this.f58783c.D()) {
            this.f58783c = this.f58784d;
        }
        this.f58782b = (T) a();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public T next() {
        b();
        T t11 = this.f58782b;
        if (t11 == null) {
            throw new NoSuchElementException();
        }
        this.f58784d = this.f58783c;
        this.f58783c = t11;
        this.f58785e = t11.T();
        this.f58782b = null;
        return t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(t tVar) {
        if (this.f58786f.isInstance(tVar)) {
            this.f58782b = tVar;
        }
        this.f58783c = tVar;
        this.f58784d = tVar;
        this.f58781a = tVar;
        this.f58785e = tVar.T();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        b();
        return this.f58782b != null;
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f58783c.Y();
    }
}
