package s40;

import d60.k;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k60.e1;
import k60.x1;
import p40.f1;
import p40.g1;
import p40.l1;
import p40.q1;
import p40.y0;

/* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public class q extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x1 f67207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d60.k f67208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final j60.i<Set<t50.f>> f67209k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final q40.h f67210l;

    /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
    private class a extends d60.l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j60.g<t50.f, Collection<? extends f1>> f67211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final j60.g<t50.f, Collection<? extends y0>> f67212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final j60.i<Collection<p40.m>> f67213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ q f67214e;

        /* JADX INFO: renamed from: s40.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        class C1041a implements z30.l<t50.f, Collection<? extends f1>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q f67215a;

            C1041a(q qVar) {
                this.f67215a = qVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends f1> invoke(t50.f fVar) {
                return a.this.m(fVar);
            }
        }

        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        class b implements z30.l<t50.f, Collection<? extends y0>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q f67217a;

            b(q qVar) {
                this.f67217a = qVar;
            }

            @Override // z30.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<? extends y0> invoke(t50.f fVar) {
                return a.this.n(fVar);
            }
        }

        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        class c implements z30.a<Collection<p40.m>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ q f67219a;

            c(q qVar) {
                this.f67219a = qVar;
            }

            @Override // z30.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Collection<p40.m> invoke() {
                return a.this.l();
            }
        }

        /* JADX INFO: compiled from: EnumEntrySyntheticClassDescriptor.java */
        class d extends w50.m {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Set f67221a;

            d(Set set) {
                this.f67221a = set;
            }

            private static /* synthetic */ void f(int i11) {
                Object[] objArr = new Object[3];
                if (i11 == 1) {
                    objArr[0] = "fromSuper";
                } else if (i11 != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i11 == 1 || i11 == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // w50.n
            public void a(p40.b bVar) {
                if (bVar == null) {
                    f(0);
                }
                w50.o.K(bVar, null);
                this.f67221a.add(bVar);
            }

            @Override // w50.m
            protected void e(p40.b bVar, p40.b bVar2) {
                if (bVar == null) {
                    f(1);
                }
                if (bVar2 == null) {
                    f(2);
                }
            }
        }

        public a(q qVar, j60.n nVar) {
            if (nVar == null) {
                h(0);
            }
            this.f67214e = qVar;
            this.f67211b = nVar.c(new C1041a(qVar));
            this.f67212c = nVar.c(new b(qVar));
            this.f67213d = nVar.f(new c(qVar));
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static /* synthetic */ void h(int r13) {
            /*
                Method dump skipped, instruction units count: 346
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: s40.q.a.h(int):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection<p40.m> l() {
            HashSet hashSet = new HashSet();
            for (t50.f fVar : (Set) this.f67214e.f67209k.invoke()) {
                x40.d dVar = x40.d.FOR_NON_TRACKED_SCOPE;
                hashSet.addAll(b(fVar, dVar));
                hashSet.addAll(c(fVar, dVar));
            }
            return hashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection<? extends f1> m(t50.f fVar) {
            if (fVar == null) {
                h(8);
            }
            return p(fVar, o().b(fVar, x40.d.FOR_NON_TRACKED_SCOPE));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Collection<? extends y0> n(t50.f fVar) {
            if (fVar == null) {
                h(4);
            }
            return p(fVar, o().c(fVar, x40.d.FOR_NON_TRACKED_SCOPE));
        }

        private d60.k o() {
            d60.k kVarM = this.f67214e.j().m().iterator().next().m();
            if (kVarM == null) {
                h(9);
            }
            return kVarM;
        }

        private <D extends p40.b> Collection<? extends D> p(t50.f fVar, Collection<? extends D> collection) {
            if (fVar == null) {
                h(10);
            }
            if (collection == null) {
                h(11);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            w50.o.f83018f.v(fVar, collection, Collections.EMPTY_SET, this.f67214e, new d(linkedHashSet));
            return linkedHashSet;
        }

        @Override // d60.l, d60.k
        public Set<t50.f> a() {
            Set<t50.f> set = (Set) this.f67214e.f67209k.invoke();
            if (set == null) {
                h(17);
            }
            return set;
        }

        @Override // d60.l, d60.k
        public Collection<? extends f1> b(t50.f fVar, x40.b bVar) {
            if (fVar == null) {
                h(5);
            }
            if (bVar == null) {
                h(6);
            }
            Collection<? extends f1> collectionInvoke = this.f67211b.invoke(fVar);
            if (collectionInvoke == null) {
                h(7);
            }
            return collectionInvoke;
        }

        @Override // d60.l, d60.k
        public Collection<? extends y0> c(t50.f fVar, x40.b bVar) {
            if (fVar == null) {
                h(1);
            }
            if (bVar == null) {
                h(2);
            }
            Collection<? extends y0> collectionInvoke = this.f67212c.invoke(fVar);
            if (collectionInvoke == null) {
                h(3);
            }
            return collectionInvoke;
        }

        @Override // d60.l, d60.k
        public Set<t50.f> d() {
            Set<t50.f> set = (Set) this.f67214e.f67209k.invoke();
            if (set == null) {
                h(19);
            }
            return set;
        }

        @Override // d60.l, d60.n
        public Collection<p40.m> e(d60.d dVar, z30.l<? super t50.f, Boolean> lVar) {
            if (dVar == null) {
                h(13);
            }
            if (lVar == null) {
                h(14);
            }
            Collection<p40.m> collectionInvoke = this.f67213d.invoke();
            if (collectionInvoke == null) {
                h(15);
            }
            return collectionInvoke;
        }

        @Override // d60.l, d60.k
        public Set<t50.f> f() {
            Set<t50.f> set = Collections.EMPTY_SET;
            if (set == null) {
                h(18);
            }
            return set;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private q(j60.n nVar, p40.e eVar, k60.t0 t0Var, t50.f fVar, j60.i<Set<t50.f>> iVar, q40.h hVar, g1 g1Var) {
        super(nVar, eVar, fVar, g1Var, false);
        if (nVar == null) {
            D0(6);
        }
        if (eVar == null) {
            D0(7);
        }
        if (t0Var == null) {
            D0(8);
        }
        if (fVar == null) {
            D0(9);
        }
        if (iVar == null) {
            D0(10);
        }
        if (hVar == null) {
            D0(11);
        }
        if (g1Var == null) {
            D0(12);
        }
        this.f67210l = hVar;
        this.f67207i = new k60.v(this, Collections.EMPTY_LIST, Collections.singleton(t0Var), nVar);
        this.f67208j = new a(this, nVar);
        this.f67209k = iVar;
    }

    private static /* synthetic */ void D0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = "source";
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i11) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i11) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static q K0(j60.n nVar, p40.e eVar, t50.f fVar, j60.i<Set<t50.f>> iVar, q40.h hVar, g1 g1Var) {
        if (nVar == null) {
            D0(0);
        }
        if (eVar == null) {
            D0(1);
        }
        if (fVar == null) {
            D0(2);
        }
        if (iVar == null) {
            D0(3);
        }
        if (hVar == null) {
            D0(4);
        }
        if (g1Var == null) {
            D0(5);
        }
        return new q(nVar, eVar, eVar.o(), fVar, iVar, hVar, g1Var);
    }

    @Override // p40.e
    public boolean H0() {
        return false;
    }

    @Override // p40.e
    public q1<e1> S() {
        return null;
    }

    @Override // p40.d0
    public boolean V() {
        return false;
    }

    @Override // p40.e
    public boolean Y() {
        return false;
    }

    @Override // p40.e
    public boolean b0() {
        return false;
    }

    @Override // p40.d0
    public boolean g0() {
        return false;
    }

    @Override // q40.a
    public q40.h getAnnotations() {
        q40.h hVar = this.f67210l;
        if (hVar == null) {
            D0(21);
        }
        return hVar;
    }

    @Override // p40.e
    public p40.f getKind() {
        p40.f fVar = p40.f.ENUM_ENTRY;
        if (fVar == null) {
            D0(18);
        }
        return fVar;
    }

    @Override // p40.e, p40.d0, p40.q
    public p40.u getVisibility() {
        p40.u uVar = p40.t.f60943e;
        if (uVar == null) {
            D0(20);
        }
        return uVar;
    }

    @Override // p40.e
    public boolean h() {
        return false;
    }

    @Override // p40.e
    public d60.k i0() {
        k.b bVar = k.b.f23280b;
        if (bVar == null) {
            D0(15);
        }
        return bVar;
    }

    @Override // p40.h
    public x1 j() {
        x1 x1Var = this.f67207i;
        if (x1Var == null) {
            D0(17);
        }
        return x1Var;
    }

    @Override // p40.e
    public p40.e j0() {
        return null;
    }

    @Override // p40.e
    public Collection<p40.d> l() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            D0(16);
        }
        return list;
    }

    @Override // p40.e, p40.i
    public List<l1> p() {
        List<l1> list = Collections.EMPTY_LIST;
        if (list == null) {
            D0(22);
        }
        return list;
    }

    @Override // p40.e, p40.d0
    public p40.e0 q() {
        p40.e0 e0Var = p40.e0.FINAL;
        if (e0Var == null) {
            D0(19);
        }
        return e0Var;
    }

    @Override // p40.e
    public boolean r() {
        return false;
    }

    public String toString() {
        return "enum entry " + getName();
    }

    @Override // p40.i
    public boolean w() {
        return false;
    }

    @Override // p40.e
    public p40.d z() {
        return null;
    }

    @Override // s40.z
    public d60.k z0(l60.g gVar) {
        if (gVar == null) {
            D0(13);
        }
        d60.k kVar = this.f67208j;
        if (kVar == null) {
            D0(14);
        }
        return kVar;
    }
}
