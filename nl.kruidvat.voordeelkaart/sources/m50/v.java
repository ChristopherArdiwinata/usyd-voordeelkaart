package m50;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface v extends g60.a0 {

    /* JADX INFO: compiled from: KotlinClassFinder.kt */
    public static abstract class a {

        /* JADX INFO: renamed from: m50.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KotlinClassFinder.kt */
        public static final class C0732a extends a {
            public final byte[] b() {
                throw null;
            }
        }

        /* JADX INFO: compiled from: KotlinClassFinder.kt */
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final x f49445a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final byte[] f49446b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(x kotlinJvmBinaryClass, byte[] bArr) {
                super(null);
                kotlin.jvm.internal.s.i(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                this.f49445a = kotlinJvmBinaryClass;
                this.f49446b = bArr;
            }

            public final x b() {
                return this.f49445a;
            }

            public /* synthetic */ b(x xVar, byte[] bArr, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this(xVar, (i11 & 2) != 0 ? null : bArr);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final x a() {
            b bVar = this instanceof b ? (b) this : null;
            if (bVar != null) {
                return bVar.b();
            }
            return null;
        }

        private a() {
        }
    }

    a a(t50.b bVar, q50.c cVar);

    a b(k50.g gVar, q50.c cVar);
}
