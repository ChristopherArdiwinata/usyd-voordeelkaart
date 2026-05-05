package l60;

import java.util.Collection;
import k60.t0;
import k60.x1;
import p40.h0;

/* JADX INFO: compiled from: KotlinTypeRefiner.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g extends k60.s {

    /* JADX INFO: compiled from: KotlinTypeRefiner.kt */
    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f46346a = new a();

        private a() {
        }

        @Override // l60.g
        public p40.e b(t50.b classId) {
            kotlin.jvm.internal.s.i(classId, "classId");
            return null;
        }

        @Override // l60.g
        public <S extends d60.k> S c(p40.e classDescriptor, z30.a<? extends S> compute) {
            kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
            kotlin.jvm.internal.s.i(compute, "compute");
            return compute.invoke();
        }

        @Override // l60.g
        public boolean d(h0 moduleDescriptor) {
            kotlin.jvm.internal.s.i(moduleDescriptor, "moduleDescriptor");
            return false;
        }

        @Override // l60.g
        public boolean e(x1 typeConstructor) {
            kotlin.jvm.internal.s.i(typeConstructor, "typeConstructor");
            return false;
        }

        @Override // l60.g
        public Collection<t0> g(p40.e classDescriptor) {
            kotlin.jvm.internal.s.i(classDescriptor, "classDescriptor");
            Collection<t0> collectionM = classDescriptor.j().m();
            kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
            return collectionM;
        }

        @Override // k60.s
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public t0 a(o60.i type) {
            kotlin.jvm.internal.s.i(type, "type");
            return (t0) type;
        }

        @Override // l60.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public p40.e f(p40.m descriptor) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            return null;
        }
    }

    public abstract p40.e b(t50.b bVar);

    public abstract <S extends d60.k> S c(p40.e eVar, z30.a<? extends S> aVar);

    public abstract boolean d(h0 h0Var);

    public abstract boolean e(x1 x1Var);

    public abstract p40.h f(p40.m mVar);

    public abstract Collection<t0> g(p40.e eVar);

    /* JADX INFO: renamed from: h */
    public abstract t0 a(o60.i iVar);
}
