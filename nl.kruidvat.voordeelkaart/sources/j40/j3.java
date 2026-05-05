package j40;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetadataUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u0000*\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t*\u00020\u00072\n\u0010\b\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "Lkotlin/reflect/jvm/internal/impl/km/ClassName;", "Lt50/b;", "b", "(Ljava/lang/String;)Lt50/b;", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/ClassLoader;", "name", "Lg40/d;", "a", "(Ljava/lang/ClassLoader;Ljava/lang/String;)Lg40/d;", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j3 {
    public static final g40.d<?> a(ClassLoader classLoader, String name) {
        kotlin.jvm.internal.s.i(classLoader, "<this>");
        kotlin.jvm.internal.s.i(name, "name");
        Class clsO = y3.o(classLoader, b(name), 0, 2, null);
        if (clsO != null) {
            return y30.a.e(clsO);
        }
        return null;
    }

    public static final t50.b b(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        boolean zV = x60.r.V(str, ".", false, 2, null);
        if (zV) {
            str = str.substring(1);
            kotlin.jvm.internal.s.h(str, "substring(...)");
        }
        return new t50.b(new t50.c(x60.r.O(x60.r.i1(str, '/', ""), '/', com.modiface.mfecommon.utils.h.f20778d, false, 4, null)), new t50.c(x60.r.c1(str, '/', null, 2, null)), zV);
    }

    public static final String c(String str) {
        kotlin.jvm.internal.s.i(str, "<this>");
        if (!x60.r.V(str, ".", false, 2, null)) {
            return x60.r.c1(x60.r.c1(str, '/', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
        }
        throw new IllegalArgumentException(("Local class is not supported: " + str).toString());
    }
}
