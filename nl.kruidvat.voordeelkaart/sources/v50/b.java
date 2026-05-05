package v50;

import java.util.ArrayList;
import p40.l1;
import p40.n0;

/* JADX INFO: compiled from: ClassifierNamePolicy.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface b {

    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f80147a = new a();

        private a() {
        }

        @Override // v50.b
        public String a(p40.h classifier, n renderer) {
            kotlin.jvm.internal.s.i(classifier, "classifier");
            kotlin.jvm.internal.s.i(renderer, "renderer");
            if (classifier instanceof l1) {
                t50.f name = ((l1) classifier).getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                return renderer.R(name, false);
            }
            t50.d dVarM = w50.i.m(classifier);
            kotlin.jvm.internal.s.h(dVarM, "getFqName(...)");
            return renderer.Q(dVarM);
        }
    }

    /* JADX INFO: renamed from: v50.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class C1175b implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1175b f80148a = new C1175b();

        private C1175b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, p40.h] */
        /* JADX WARN: Type inference failed for: r2v1, types: [p40.j0, p40.m] */
        /* JADX WARN: Type inference failed for: r2v2, types: [p40.m] */
        @Override // v50.b
        public String a(p40.h classifier, n renderer) {
            kotlin.jvm.internal.s.i(classifier, "classifier");
            kotlin.jvm.internal.s.i(renderer, "renderer");
            if (classifier instanceof l1) {
                t50.f name = ((l1) classifier).getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                return renderer.R(name, false);
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(classifier.getName());
                classifier = classifier.b();
            } while (classifier instanceof p40.e);
            return j0.g(kotlin.collections.u.U(arrayList));
        }
    }

    /* JADX INFO: compiled from: ClassifierNamePolicy.kt */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f80149a = new c();

        private c() {
        }

        private final String b(p40.h hVar) {
            t50.f name = hVar.getName();
            kotlin.jvm.internal.s.h(name, "getName(...)");
            String strC = j0.c(name);
            if (hVar instanceof l1) {
                return strC;
            }
            p40.m mVarB = hVar.b();
            kotlin.jvm.internal.s.h(mVarB, "getContainingDeclaration(...)");
            String strC2 = c(mVarB);
            if (strC2 == null || kotlin.jvm.internal.s.e(strC2, "")) {
                return strC;
            }
            return strC2 + com.modiface.mfecommon.utils.h.f20778d + strC;
        }

        private final String c(p40.m mVar) {
            if (mVar instanceof p40.e) {
                return b((p40.h) mVar);
            }
            if (mVar instanceof n0) {
                return j0.b(((n0) mVar).e().i());
            }
            return null;
        }

        @Override // v50.b
        public String a(p40.h classifier, n renderer) {
            kotlin.jvm.internal.s.i(classifier, "classifier");
            kotlin.jvm.internal.s.i(renderer, "renderer");
            return b(classifier);
        }
    }

    String a(p40.h hVar, n nVar);
}
