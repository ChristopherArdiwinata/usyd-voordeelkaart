package y40;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g {

    /* JADX INFO: compiled from: Nodes.kt */
    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89832a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String name) {
            super(null);
            kotlin.jvm.internal.s.i(name, "name");
            this.f89832a = name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.jvm.internal.s.e(this.f89832a, ((a) obj).f89832a);
        }

        public int hashCode() {
            return this.f89832a.hashCode();
        }

        public String toString() {
            return "Class(name=" + this.f89832a + ')';
        }
    }

    /* JADX INFO: compiled from: Nodes.kt */
    public static final class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89833a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String name) {
            super(null);
            kotlin.jvm.internal.s.i(name, "name");
            this.f89833a = name;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.s.e(this.f89833a, ((b) obj).f89833a);
        }

        public int hashCode() {
            return this.f89833a.hashCode();
        }

        public String toString() {
            return "TypeAlias(name=" + this.f89833a + ')';
        }
    }

    /* JADX INFO: compiled from: Nodes.kt */
    public static final class c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f89834a;

        public c(int i11) {
            super(null);
            this.f89834a = i11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f89834a == ((c) obj).f89834a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f89834a);
        }

        public String toString() {
            return "TypeParameter(id=" + this.f89834a + ')';
        }
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private g() {
    }
}
