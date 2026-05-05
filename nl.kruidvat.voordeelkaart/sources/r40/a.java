package r40;

import java.util.Collection;
import k60.t0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.e;
import p40.f1;
import t50.f;

/* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface a {

    /* JADX INFO: renamed from: r40.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdditionalClassPartsProvider.kt */
    public static final class C1004a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1004a f64496a = new C1004a();

        private C1004a() {
        }

        @Override // r40.a
        public Collection<f1> a(f name, e classDescriptor) {
            s.i(name, "name");
            s.i(classDescriptor, "classDescriptor");
            return u.n();
        }

        @Override // r40.a
        public Collection<t0> b(e classDescriptor) {
            s.i(classDescriptor, "classDescriptor");
            return u.n();
        }

        @Override // r40.a
        public Collection<p40.d> c(e classDescriptor) {
            s.i(classDescriptor, "classDescriptor");
            return u.n();
        }

        @Override // r40.a
        public Collection<f> d(e classDescriptor) {
            s.i(classDescriptor, "classDescriptor");
            return u.n();
        }
    }

    Collection<f1> a(f fVar, e eVar);

    Collection<t0> b(e eVar);

    Collection<p40.d> c(e eVar);

    Collection<f> d(e eVar);
}
