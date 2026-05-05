package d50;

import java.util.Arrays;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: JavaClassFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface u {
    k50.u a(t50.c cVar, boolean z11);

    k50.g b(a aVar);

    Set<String> c(t50.c cVar);

    /* JADX INFO: compiled from: JavaClassFinder.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final t50.b f23196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f23197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k50.g f23198c;

        public a(t50.b classId, byte[] bArr, k50.g gVar) {
            kotlin.jvm.internal.s.i(classId, "classId");
            this.f23196a = classId;
            this.f23197b = bArr;
            this.f23198c = gVar;
        }

        public final t50.b a() {
            return this.f23196a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.s.e(this.f23196a, aVar.f23196a) && kotlin.jvm.internal.s.e(this.f23197b, aVar.f23197b) && kotlin.jvm.internal.s.e(this.f23198c, aVar.f23198c);
        }

        public int hashCode() {
            int iHashCode = this.f23196a.hashCode() * 31;
            byte[] bArr = this.f23197b;
            int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
            k50.g gVar = this.f23198c;
            return iHashCode2 + (gVar != null ? gVar.hashCode() : 0);
        }

        public String toString() {
            return "Request(classId=" + this.f23196a + ", previouslyFoundClassFileContent=" + Arrays.toString(this.f23197b) + ", outerClass=" + this.f23198c + ')';
        }

        public /* synthetic */ a(t50.b bVar, byte[] bArr, k50.g gVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(bVar, (i11 & 2) != 0 ? null : bArr, (i11 & 4) != 0 ? null : gVar);
        }
    }
}
