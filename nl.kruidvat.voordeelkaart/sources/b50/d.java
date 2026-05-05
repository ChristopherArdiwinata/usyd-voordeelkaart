package b50;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: JvmMemberSignature.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9674b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String name, String descriptor) {
        super(null);
        s.i(name, "name");
        s.i(descriptor, "descriptor");
        this.f9673a = name;
        this.f9674b = descriptor;
    }

    public String a() {
        return this.f9674b;
    }

    public String b() {
        return this.f9673a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return s.e(this.f9673a, dVar.f9673a) && s.e(this.f9674b, dVar.f9674b);
    }

    public int hashCode() {
        return (this.f9673a.hashCode() * 31) + this.f9674b.hashCode();
    }

    public String toString() {
        return b() + a();
    }
}
