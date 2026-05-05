package u40;

import kotlin.jvm.internal.s;
import p40.h1;
import v40.u;

/* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements j50.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f75097a = new l();

    /* JADX INFO: compiled from: RuntimeSourceElementFactory.kt */
    public static final class a implements j50.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f75098b;

        public a(u javaElement) {
            s.i(javaElement, "javaElement");
            this.f75098b = javaElement;
        }

        @Override // p40.g1
        public h1 b() {
            h1 NO_SOURCE_FILE = h1.f60916a;
            s.h(NO_SOURCE_FILE, "NO_SOURCE_FILE");
            return NO_SOURCE_FILE;
        }

        @Override // j50.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public u c() {
            return this.f75098b;
        }

        public String toString() {
            return a.class.getName() + ": " + c();
        }
    }

    private l() {
    }

    @Override // j50.b
    public j50.a a(k50.l javaElement) {
        s.i(javaElement, "javaElement");
        return new a((u) javaElement);
    }
}
