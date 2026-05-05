package ca;

import ba.h;
import com.adyen.threeds2.R;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.e;
import l30.u;
import l30.v;

/* JADX INFO: compiled from: LocalSavedStateRegistryOwner.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lz3/l3;", "Lba/h;", "a", "Lz3/l3;", "c", "()Lz3/l3;", "LocalSavedStateRegistryOwner", "savedstate-compose"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<h> f12557a;

    static {
        Object objB;
        AbstractC3870l3 abstractC3870l3;
        try {
            u.Companion companion = u.INSTANCE;
            ClassLoader classLoader = h.class.getClassLoader();
            s.f(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            s.h(annotations, "getAnnotations(...)");
            int length = annotations.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC3870l3) {
                        abstractC3870l3 = (AbstractC3870l3) objInvoke;
                    }
                } else if (annotations[i11] instanceof e) {
                    break;
                } else {
                    i11++;
                }
            }
            abstractC3870l3 = null;
            objB = u.b(abstractC3870l3);
        } catch (Throwable th2) {
            u.Companion companion2 = u.INSTANCE;
            objB = u.b(v.a(th2));
        }
        AbstractC3870l3<h> abstractC3870l3J = (AbstractC3870l3) (u.g(objB) ? null : objB);
        if (abstractC3870l3J == null) {
            abstractC3870l3J = C3881n0.j(new z30.a() { // from class: ca.a
                @Override // z30.a
                public final Object invoke() {
                    return b.b();
                }
            });
        }
        f12557a = abstractC3870l3J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h b() {
        throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
    }

    public static final AbstractC3870l3<h> c() {
        return f12557a;
    }
}
