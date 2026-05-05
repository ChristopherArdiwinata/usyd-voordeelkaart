package p40;

import java.util.Collection;
import k60.x1;

/* JADX INFO: compiled from: SupertypeLoopChecker.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface j1 {

    /* JADX INFO: compiled from: SupertypeLoopChecker.kt */
    public static final class a implements j1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f60920a = new a();

        private a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p40.j1
        public Collection<k60.t0> a(x1 currentTypeConstructor, Collection<? extends k60.t0> superTypes, z30.l<? super x1, ? extends Iterable<? extends k60.t0>> neighbors, z30.l<? super k60.t0, l30.j0> reportLoop) {
            kotlin.jvm.internal.s.i(currentTypeConstructor, "currentTypeConstructor");
            kotlin.jvm.internal.s.i(superTypes, "superTypes");
            kotlin.jvm.internal.s.i(neighbors, "neighbors");
            kotlin.jvm.internal.s.i(reportLoop, "reportLoop");
            return superTypes;
        }
    }

    Collection<k60.t0> a(x1 x1Var, Collection<? extends k60.t0> collection, z30.l<? super x1, ? extends Iterable<? extends k60.t0>> lVar, z30.l<? super k60.t0, l30.j0> lVar2);
}
