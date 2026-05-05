package b50;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: JvmMemberSignature.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9672b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String name, String descriptor) {
        super(null);
        s.i(name, "name");
        s.i(descriptor, "descriptor");
        this.f9671a = name;
        this.f9672b = descriptor;
    }

    public String a() {
        return this.f9672b;
    }

    public String b() {
        return this.f9671a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return s.e(this.f9671a, aVar.f9671a) && s.e(this.f9672b, aVar.f9672b);
    }

    public int hashCode() {
        return (this.f9671a.hashCode() * 31) + this.f9672b.hashCode();
    }

    public String toString() {
        return b() + ':' + a();
    }
}
