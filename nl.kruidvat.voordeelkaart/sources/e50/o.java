package e50;

import java.util.Collections;
import java.util.List;
import k50.r;
import k60.t0;
import p40.l1;
import p40.s1;

/* JADX INFO: compiled from: SignaturePropagator.java */
/* JADX INFO: loaded from: classes5.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f24975a = new a();

    /* JADX INFO: compiled from: SignaturePropagator.java */
    static class a implements o {
        a() {
        }

        private static /* synthetic */ void c(int i11) {
            Object[] objArr = new Object[3];
            switch (i11) {
                case 1:
                    objArr[0] = "owner";
                    break;
                case 2:
                    objArr[0] = "returnType";
                    break;
                case 3:
                    objArr[0] = "valueParameters";
                    break;
                case 4:
                    objArr[0] = "typeParameters";
                    break;
                case 5:
                    objArr[0] = "descriptor";
                    break;
                case 6:
                    objArr[0] = "signatureErrors";
                    break;
                default:
                    objArr[0] = "method";
                    break;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            if (i11 == 5 || i11 == 6) {
                objArr[2] = "reportSignatureErrors";
            } else {
                objArr[2] = "resolvePropagatedSignature";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // e50.o
        public b a(r rVar, p40.e eVar, t0 t0Var, t0 t0Var2, List<s1> list, List<l1> list2) {
            if (rVar == null) {
                c(0);
            }
            if (eVar == null) {
                c(1);
            }
            if (t0Var == null) {
                c(2);
            }
            if (list == null) {
                c(3);
            }
            if (list2 == null) {
                c(4);
            }
            return new b(t0Var, t0Var2, list, list2, Collections.EMPTY_LIST, false);
        }

        @Override // e50.o
        public void b(p40.b bVar, List<String> list) {
            if (bVar == null) {
                c(5);
            }
            if (list == null) {
                c(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }
    }

    /* JADX INFO: compiled from: SignaturePropagator.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t0 f24976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final t0 f24977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<s1> f24978c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<l1> f24979d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<String> f24980e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f24981f;

        public b(t0 t0Var, t0 t0Var2, List<s1> list, List<l1> list2, List<String> list3, boolean z11) {
            if (t0Var == null) {
                a(0);
            }
            if (list == null) {
                a(1);
            }
            if (list2 == null) {
                a(2);
            }
            if (list3 == null) {
                a(3);
            }
            this.f24976a = t0Var;
            this.f24977b = t0Var2;
            this.f24978c = list;
            this.f24979d = list2;
            this.f24980e = list3;
            this.f24981f = z11;
        }

        private static /* synthetic */ void a(int i11) {
            String str = (i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? 2 : 3];
            switch (i11) {
                case 1:
                    objArr[0] = "valueParameters";
                    break;
                case 2:
                    objArr[0] = "typeParameters";
                    break;
                case 3:
                    objArr[0] = "signatureErrors";
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                default:
                    objArr[0] = "returnType";
                    break;
            }
            if (i11 == 4) {
                objArr[1] = "getReturnType";
            } else if (i11 == 5) {
                objArr[1] = "getValueParameters";
            } else if (i11 == 6) {
                objArr[1] = "getTypeParameters";
            } else if (i11 != 7) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
            } else {
                objArr[1] = "getErrors";
            }
            if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 != 4 && i11 != 5 && i11 != 6 && i11 != 7) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public List<String> b() {
            List<String> list = this.f24980e;
            if (list == null) {
                a(7);
            }
            return list;
        }

        public t0 c() {
            return this.f24977b;
        }

        public t0 d() {
            t0 t0Var = this.f24976a;
            if (t0Var == null) {
                a(4);
            }
            return t0Var;
        }

        public List<l1> e() {
            List<l1> list = this.f24979d;
            if (list == null) {
                a(6);
            }
            return list;
        }

        public List<s1> f() {
            List<s1> list = this.f24978c;
            if (list == null) {
                a(5);
            }
            return list;
        }

        public boolean g() {
            return this.f24981f;
        }
    }

    b a(r rVar, p40.e eVar, t0 t0Var, t0 t0Var2, List<s1> list, List<l1> list2);

    void b(p40.b bVar, List<String> list);
}
