package y40;

import java.util.Map;
import kotlin.collections.r0;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, e> f89791b;

    /* JADX WARN: Multi-variable type inference failed */
    public d(String className, Map<String, ? extends e> arguments) {
        kotlin.jvm.internal.s.i(className, "className");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        this.f89790a = className;
        this.f89791b = arguments;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence b(l30.s sVar) {
        kotlin.jvm.internal.s.i(sVar, "<destruct>");
        return ((String) sVar.a()) + " = " + ((e) sVar.b());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.s.e(this.f89790a, dVar.f89790a) && kotlin.jvm.internal.s.e(this.f89791b, dVar.f89791b);
    }

    public int hashCode() {
        return (this.f89790a.hashCode() * 31) + this.f89791b.hashCode();
    }

    public String toString() {
        return '@' + this.f89790a + '(' + kotlin.collections.u.C0(r0.y(this.f89791b), null, null, null, 0, null, c.f89789a, 31, null) + ')';
    }
}
