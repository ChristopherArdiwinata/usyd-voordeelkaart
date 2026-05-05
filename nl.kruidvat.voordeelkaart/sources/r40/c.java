package r40;

import kotlin.jvm.internal.s;
import p40.e;
import p40.f1;

/* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface c {

    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f64497a = new a();

        private a() {
        }

        @Override // r40.c
        public boolean e(e classDescriptor, f1 functionDescriptor) {
            s.i(classDescriptor, "classDescriptor");
            s.i(functionDescriptor, "functionDescriptor");
            return true;
        }
    }

    /* JADX INFO: compiled from: PlatformDependentDeclarationFilter.kt */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f64498a = new b();

        private b() {
        }

        @Override // r40.c
        public boolean e(e classDescriptor, f1 functionDescriptor) {
            s.i(classDescriptor, "classDescriptor");
            s.i(functionDescriptor, "functionDescriptor");
            return !functionDescriptor.getAnnotations().v0(d.a());
        }
    }

    boolean e(e eVar, f1 f1Var);
}
