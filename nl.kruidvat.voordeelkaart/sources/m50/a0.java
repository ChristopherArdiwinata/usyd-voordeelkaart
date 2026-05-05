package m50;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r50.a;
import s50.d;

/* JADX INFO: compiled from: MemberSignature.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f49332b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f49333a;

    /* JADX INFO: compiled from: MemberSignature.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a0 a(String name, String desc) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(desc, "desc");
            return new a0(name + '#' + desc, null);
        }

        public final a0 b(s50.d signature) {
            kotlin.jvm.internal.s.i(signature, "signature");
            if (signature instanceof d.b) {
                d.b bVar = (d.b) signature;
                return d(bVar.e(), bVar.d());
            }
            if (!(signature instanceof d.a)) {
                throw new NoWhenBranchMatchedException();
            }
            d.a aVar = (d.a) signature;
            return a(aVar.e(), aVar.d());
        }

        public final a0 c(q50.d nameResolver, a.c signature) {
            kotlin.jvm.internal.s.i(nameResolver, "nameResolver");
            kotlin.jvm.internal.s.i(signature, "signature");
            return d(nameResolver.getString(signature.r()), nameResolver.getString(signature.q()));
        }

        public final a0 d(String name, String desc) {
            kotlin.jvm.internal.s.i(name, "name");
            kotlin.jvm.internal.s.i(desc, "desc");
            return new a0(name + desc, null);
        }

        public final a0 e(a0 signature, int i11) {
            kotlin.jvm.internal.s.i(signature, "signature");
            return new a0(signature.a() + '@' + i11, null);
        }

        private a() {
        }
    }

    public /* synthetic */ a0(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public final String a() {
        return this.f49333a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && kotlin.jvm.internal.s.e(this.f49333a, ((a0) obj).f49333a);
    }

    public int hashCode() {
        return this.f49333a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f49333a + ')';
    }

    private a0(String str) {
        this.f49333a = str;
    }
}
