package y50;

import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l extends g<j0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f90026b = new a(null);

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final l a(String message) {
            kotlin.jvm.internal.s.i(message, "message");
            return new b(message);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class b extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f90027c;

        public b(String message) {
            kotlin.jvm.internal.s.i(message, "message");
            this.f90027c = message;
        }

        @Override // y50.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public m60.i a(h0 module) {
            kotlin.jvm.internal.s.i(module, "module");
            return m60.l.d(m60.k.ERROR_CONSTANT_VALUE, this.f90027c);
        }

        @Override // y50.g
        public String toString() {
            return this.f90027c;
        }
    }

    public l() {
        super(j0.f45804a);
    }

    @Override // y50.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public j0 b() {
        throw new UnsupportedOperationException();
    }
}
