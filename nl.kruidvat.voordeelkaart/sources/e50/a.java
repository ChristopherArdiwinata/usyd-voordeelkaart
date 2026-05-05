package e50;

import g60.w;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import l30.j0;
import p40.b;
import p40.s1;

/* JADX INFO: compiled from: DescriptorResolverUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: e50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DescriptorResolverUtils.java */
    static class C0355a extends w50.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f24943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Set f24944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f24945c;

        /* JADX INFO: renamed from: e50.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorResolverUtils.java */
        class C0356a implements z30.l<p40.b, j0> {
            C0356a() {
            }

            private static /* synthetic */ void a(int i11) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1", "invoke"));
            }

            @Override // z30.l
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public j0 invoke(p40.b bVar) {
                if (bVar == null) {
                    a(0);
                }
                C0355a.this.f24943a.b(bVar);
                return j0.f45804a;
            }
        }

        C0355a(w wVar, Set set, boolean z11) {
            this.f24943a = wVar;
            this.f24944b = set;
            this.f24945c = z11;
        }

        private static /* synthetic */ void f(int i11) {
            Object[] objArr = new Object[3];
            if (i11 == 1) {
                objArr[0] = "fromSuper";
            } else if (i11 == 2) {
                objArr[0] = "fromCurrent";
            } else if (i11 == 3) {
                objArr[0] = "member";
            } else if (i11 != 4) {
                objArr[0] = "fakeOverride";
            } else {
                objArr[0] = "overridden";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
            if (i11 == 1 || i11 == 2) {
                objArr[2] = "conflict";
            } else if (i11 == 3 || i11 == 4) {
                objArr[2] = "setOverriddenDescriptors";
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
            w50.o.K(bVar, new C0356a());
            this.f24944b.add(bVar);
        }

        @Override // w50.n
        public void d(p40.b bVar, Collection<? extends p40.b> collection) {
            if (bVar == null) {
                f(3);
            }
            if (collection == null) {
                f(4);
            }
            if (!this.f24945c || bVar.getKind() == b.a.FAKE_OVERRIDE) {
                super.d(bVar, collection);
            }
        }

        @Override // w50.m
        public void e(p40.b bVar, p40.b bVar2) {
            if (bVar == null) {
                f(1);
            }
            if (bVar2 == null) {
                f(2);
            }
        }
    }

    private static /* synthetic */ void a(int i11) {
        String str = i11 != 18 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 18 ? 3 : 2];
        switch (i11) {
            case 1:
            case 7:
            case 13:
                objArr[0] = "membersFromSupertypes";
                break;
            case 2:
            case 8:
            case 14:
                objArr[0] = "membersFromCurrent";
                break;
            case 3:
            case 9:
            case 15:
                objArr[0] = "classDescriptor";
                break;
            case 4:
            case 10:
            case 16:
                objArr[0] = "errorReporter";
                break;
            case 5:
            case 11:
            case 17:
                objArr[0] = "overridingUtil";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "name";
                break;
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            case 20:
                objArr[0] = "annotationClass";
                break;
        }
        if (i11 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        } else {
            objArr[1] = "resolveOverrides";
        }
        switch (i11) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "resolveOverridesForStaticMembers";
                break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "resolveOverrides";
                break;
            case 18:
                break;
            case 19:
            case 20:
                objArr[2] = "getAnnotationParameterByName";
                break;
            default:
                objArr[2] = "resolveOverridesForNonStaticMembers";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 == 18) {
            throw new IllegalStateException(str2);
        }
    }

    public static s1 b(t50.f fVar, p40.e eVar) {
        if (fVar == null) {
            a(19);
        }
        if (eVar == null) {
            a(20);
        }
        Collection<p40.d> collectionL = eVar.l();
        if (collectionL.size() != 1) {
            return null;
        }
        for (s1 s1Var : collectionL.iterator().next().i()) {
            if (s1Var.getName().equals(fVar)) {
                return s1Var;
            }
        }
        return null;
    }

    private static <D extends p40.b> Collection<D> c(t50.f fVar, Collection<D> collection, Collection<D> collection2, p40.e eVar, w wVar, w50.o oVar, boolean z11) {
        if (fVar == null) {
            a(12);
        }
        if (collection == null) {
            a(13);
        }
        if (collection2 == null) {
            a(14);
        }
        if (eVar == null) {
            a(15);
        }
        if (wVar == null) {
            a(16);
        }
        if (oVar == null) {
            a(17);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        oVar.v(fVar, collection, collection2, eVar, new C0355a(wVar, linkedHashSet, z11));
        return linkedHashSet;
    }

    public static <D extends p40.b> Collection<D> d(t50.f fVar, Collection<D> collection, Collection<D> collection2, p40.e eVar, w wVar, w50.o oVar) {
        if (fVar == null) {
            a(0);
        }
        if (collection == null) {
            a(1);
        }
        if (collection2 == null) {
            a(2);
        }
        if (eVar == null) {
            a(3);
        }
        if (wVar == null) {
            a(4);
        }
        if (oVar == null) {
            a(5);
        }
        return c(fVar, collection, collection2, eVar, wVar, oVar, false);
    }

    public static <D extends p40.b> Collection<D> e(t50.f fVar, Collection<D> collection, Collection<D> collection2, p40.e eVar, w wVar, w50.o oVar) {
        if (fVar == null) {
            a(6);
        }
        if (collection == null) {
            a(7);
        }
        if (collection2 == null) {
            a(8);
        }
        if (eVar == null) {
            a(9);
        }
        if (wVar == null) {
            a(10);
        }
        if (oVar == null) {
            a(11);
        }
        return c(fVar, collection, collection2, eVar, wVar, oVar, true);
    }
}
