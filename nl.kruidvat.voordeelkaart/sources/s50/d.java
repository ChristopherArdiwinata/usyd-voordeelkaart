package s50;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: JvmMemberSignature.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f67321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f67322b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String name, String desc) {
            super(null);
            s.i(name, "name");
            s.i(desc, "desc");
            this.f67321a = name;
            this.f67322b = desc;
        }

        @Override // s50.d
        public String a() {
            return e() + ':' + d();
        }

        public final String b() {
            return this.f67321a;
        }

        public final String c() {
            return this.f67322b;
        }

        public String d() {
            return this.f67322b;
        }

        public String e() {
            return this.f67321a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return s.e(this.f67321a, aVar.f67321a) && s.e(this.f67322b, aVar.f67322b);
        }

        public int hashCode() {
            return (this.f67321a.hashCode() * 31) + this.f67322b.hashCode();
        }
    }

    /* JADX INFO: compiled from: JvmMemberSignature.kt */
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f67323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f67324b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String name, String desc) {
            super(null);
            s.i(name, "name");
            s.i(desc, "desc");
            this.f67323a = name;
            this.f67324b = desc;
        }

        public static /* synthetic */ b c(b bVar, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = bVar.f67323a;
            }
            if ((i11 & 2) != 0) {
                str2 = bVar.f67324b;
            }
            return bVar.b(str, str2);
        }

        @Override // s50.d
        public String a() {
            return e() + d();
        }

        public final b b(String name, String desc) {
            s.i(name, "name");
            s.i(desc, "desc");
            return new b(name, desc);
        }

        public String d() {
            return this.f67324b;
        }

        public String e() {
            return this.f67323a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return s.e(this.f67323a, bVar.f67323a) && s.e(this.f67324b, bVar.f67324b);
        }

        public int hashCode() {
            return (this.f67323a.hashCode() * 31) + this.f67324b.hashCode();
        }
    }

    public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract String a();

    public final String toString() {
        return a();
    }

    private d() {
    }
}
