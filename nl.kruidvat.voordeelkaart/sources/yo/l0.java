package yo;

import io.f;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import yo.l0;

/* JADX INFO: compiled from: VisibilityChecker.java */
/* JADX INFO: loaded from: classes4.dex */
public interface l0<T extends l0<T>> {
    T a(io.f fVar);

    boolean b(i iVar);

    T c(f.c cVar);

    boolean d(k kVar);

    T e(f.c cVar);

    boolean f(l lVar);

    T g(f.b bVar);

    T h(f.c cVar);

    boolean i(l lVar);

    T j(f.c cVar);

    T k(f.c cVar);

    boolean l(l lVar);

    /* JADX INFO: compiled from: VisibilityChecker.java */
    public static class a implements l0<a>, Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected static final a f91022f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected static final a f91023g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final f.c f91024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final f.c f91025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final f.c f91026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final f.c f91027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected final f.c f91028e;

        static {
            f.c cVar = f.c.PUBLIC_ONLY;
            f.c cVar2 = f.c.ANY;
            f91022f = new a(cVar, cVar, cVar2, cVar2, cVar);
            f91023g = new a(cVar, cVar, cVar, cVar, cVar);
        }

        public a(f.c cVar, f.c cVar2, f.c cVar3, f.c cVar4, f.c cVar5) {
            this.f91024a = cVar;
            this.f91025b = cVar2;
            this.f91026c = cVar3;
            this.f91027d = cVar4;
            this.f91028e = cVar5;
        }

        private f.c m(f.c cVar, f.c cVar2) {
            return cVar2 == f.c.DEFAULT ? cVar : cVar2;
        }

        public static a o() {
            return f91023g;
        }

        public static a p() {
            return f91022f;
        }

        @Override // yo.l0
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public a c(f.c cVar) {
            if (cVar == f.c.DEFAULT) {
                cVar = f91022f.f91025b;
            }
            f.c cVar2 = cVar;
            return this.f91025b == cVar2 ? this : new a(this.f91024a, cVar2, this.f91026c, this.f91027d, this.f91028e);
        }

        @Override // yo.l0
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public a h(f.c cVar) {
            if (cVar == f.c.DEFAULT) {
                cVar = f91022f.f91026c;
            }
            f.c cVar2 = cVar;
            return this.f91026c == cVar2 ? this : new a(this.f91024a, this.f91025b, cVar2, this.f91027d, this.f91028e);
        }

        @Override // yo.l0
        public boolean b(i iVar) {
            return r(iVar.b());
        }

        @Override // yo.l0
        public boolean d(k kVar) {
            return q(kVar.m());
        }

        @Override // yo.l0
        public boolean f(l lVar) {
            return t(lVar.b());
        }

        @Override // yo.l0
        public boolean i(l lVar) {
            return u(lVar.b());
        }

        @Override // yo.l0
        public boolean l(l lVar) {
            return s(lVar.b());
        }

        protected a n(f.c cVar, f.c cVar2, f.c cVar3, f.c cVar4, f.c cVar5) {
            return (cVar == this.f91024a && cVar2 == this.f91025b && cVar3 == this.f91026c && cVar4 == this.f91027d && cVar5 == this.f91028e) ? this : new a(cVar, cVar2, cVar3, cVar4, cVar5);
        }

        public boolean q(Member member) {
            return this.f91027d.a(member);
        }

        public boolean r(Field field) {
            return this.f91028e.a(field);
        }

        public boolean s(Method method) {
            return this.f91024a.a(method);
        }

        public boolean t(Method method) {
            return this.f91025b.a(method);
        }

        public String toString() {
            return String.format("[Visibility: getter=%s,isGetter=%s,setter=%s,creator=%s,field=%s]", this.f91024a, this.f91025b, this.f91026c, this.f91027d, this.f91028e);
        }

        public boolean u(Method method) {
            return this.f91026c.a(method);
        }

        @Override // yo.l0
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public a a(io.f fVar) {
            return fVar != null ? n(m(this.f91024a, fVar.getterVisibility()), m(this.f91025b, fVar.isGetterVisibility()), m(this.f91026c, fVar.setterVisibility()), m(this.f91027d, fVar.creatorVisibility()), m(this.f91028e, fVar.fieldVisibility())) : this;
        }

        @Override // yo.l0
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public a j(f.c cVar) {
            if (cVar == f.c.DEFAULT) {
                cVar = f91022f.f91027d;
            }
            f.c cVar2 = cVar;
            return this.f91027d == cVar2 ? this : new a(this.f91024a, this.f91025b, this.f91026c, cVar2, this.f91028e);
        }

        @Override // yo.l0
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public a k(f.c cVar) {
            if (cVar == f.c.DEFAULT) {
                cVar = f91022f.f91028e;
            }
            f.c cVar2 = cVar;
            return this.f91028e == cVar2 ? this : new a(this.f91024a, this.f91025b, this.f91026c, this.f91027d, cVar2);
        }

        @Override // yo.l0
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public a e(f.c cVar) {
            if (cVar == f.c.DEFAULT) {
                cVar = f91022f.f91024a;
            }
            f.c cVar2 = cVar;
            return this.f91024a == cVar2 ? this : new a(cVar2, this.f91025b, this.f91026c, this.f91027d, this.f91028e);
        }

        @Override // yo.l0
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public a g(f.b bVar) {
            return this;
        }
    }
}
