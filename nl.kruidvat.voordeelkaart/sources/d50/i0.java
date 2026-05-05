package d50;

import com.adyen.threeds2.R;
import t50.b;

/* JADX INFO: compiled from: JvmAbi.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f23119a = new i0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t50.c f23120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t50.b f23121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t50.b f23122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final t50.b f23123e;

    static {
        t50.c cVar = new t50.c("kotlin.jvm.JvmField");
        f23120b = cVar;
        b.a aVar = t50.b.f71088d;
        f23121c = aVar.c(cVar);
        f23122d = aVar.c(new t50.c("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        f23123e = b.a.b(aVar, "kotlin/jvm/internal/RepeatableContainer", false, 2, null);
    }

    private i0() {
    }

    public static final String b(String propertyName) {
        kotlin.jvm.internal.s.i(propertyName, "propertyName");
        if (f(propertyName)) {
            return propertyName;
        }
        return "get" + s60.a.a(propertyName);
    }

    public static final boolean c(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        return x60.r.V(name, "get", false, 2, null) || x60.r.V(name, "is", false, 2, null);
    }

    public static final boolean d(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        return x60.r.V(name, "set", false, 2, null);
    }

    public static final String e(String propertyName) {
        String strA;
        kotlin.jvm.internal.s.i(propertyName, "propertyName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("set");
        if (f(propertyName)) {
            strA = propertyName.substring(2);
            kotlin.jvm.internal.s.h(strA, "substring(...)");
        } else {
            strA = s60.a.a(propertyName);
        }
        sb2.append(strA);
        return sb2.toString();
    }

    public static final boolean f(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        if (!x60.r.V(name, "is", false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return kotlin.jvm.internal.s.k(97, cCharAt) > 0 || kotlin.jvm.internal.s.k(cCharAt, R.styleable.AppCompatTheme_windowFixedWidthMajor) > 0;
    }

    public final t50.b a() {
        return f23123e;
    }
}
