package m60;

import java.util.Collection;
import java.util.List;
import k60.g2;
import k60.t0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.a;
import p40.b;
import p40.b1;
import p40.e0;
import p40.f1;
import p40.g1;
import p40.l1;
import p40.s1;
import p40.t;
import p40.z;
import s40.o0;

/* JADX INFO: compiled from: ErrorFunctionDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends o0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p40.e containingDeclaration) {
        super(containingDeclaration, null, q40.h.f62446x0.b(), t50.f.l(b.ERROR_FUNCTION.b()), b.a.DECLARATION, g1.f60915a);
        s.i(containingDeclaration, "containingDeclaration");
        Q0(null, null, u.n(), u.n(), u.n(), l.d(k.RETURN_TYPE_FOR_FUNCTION, new String[0]), e0.OPEN, t.f60943e);
    }

    @Override // s40.s, p40.b
    public void C0(Collection<? extends p40.b> overriddenDescriptors) {
        s.i(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // s40.s, p40.a
    public <V> V H(a.InterfaceC0933a<V> key) {
        s.i(key, "key");
        return null;
    }

    @Override // s40.o0, s40.s
    /* JADX INFO: renamed from: K0 */
    protected s40.s n1(p40.m newOwner, z zVar, b.a kind, t50.f fVar, q40.h annotations, g1 source) {
        s.i(newOwner, "newOwner");
        s.i(kind, "kind");
        s.i(annotations, "annotations");
        s.i(source, "source");
        return this;
    }

    @Override // s40.s, p40.z
    public boolean isSuspend() {
        return false;
    }

    @Override // s40.o0, s40.s, p40.b
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public f1 Q(p40.m newOwner, e0 modality, p40.u visibility, b.a kind, boolean z11) {
        s.i(newOwner, "newOwner");
        s.i(modality, "modality");
        s.i(visibility, "visibility");
        s.i(kind, "kind");
        return this;
    }

    @Override // s40.o0, s40.s, p40.z, p40.f1
    public z.a<f1> t() {
        return new a();
    }

    /* JADX INFO: compiled from: ErrorFunctionDescriptor.kt */
    public static final class a implements z.a<f1> {
        a() {
        }

        @Override // p40.z.a
        public z.a<f1> b(List<? extends s1> parameters) {
            s.i(parameters, "parameters");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> c(b.a kind) {
            s.i(kind, "kind");
            return this;
        }

        @Override // p40.z.a
        public <V> z.a<f1> d(a.InterfaceC0933a<V> userDataKey, V v11) {
            s.i(userDataKey, "userDataKey");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> e(q40.h additionalAnnotations) {
            s.i(additionalAnnotations, "additionalAnnotations");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> f(g2 substitution) {
            s.i(substitution, "substitution");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> i(t50.f name) {
            s.i(name, "name");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> k(t0 type) {
            s.i(type, "type");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> l(p40.m owner) {
            s.i(owner, "owner");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> n(p40.u visibility) {
            s.i(visibility, "visibility");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> p(List<? extends l1> parameters) {
            s.i(parameters, "parameters");
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> r(e0 modality) {
            s.i(modality, "modality");
            return this;
        }

        @Override // p40.z.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public f1 build() {
            return c.this;
        }

        @Override // p40.z.a
        public z.a<f1> a() {
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> g() {
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> h() {
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> m() {
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> t() {
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> j(p40.b bVar) {
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> o(boolean z11) {
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> q(b1 b1Var) {
            return this;
        }

        @Override // p40.z.a
        public z.a<f1> s(b1 b1Var) {
            return this;
        }
    }
}
