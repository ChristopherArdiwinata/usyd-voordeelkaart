package v8;

import androidx.view.LifecycleOwner;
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

/* JADX INFO: compiled from: LocalLifecycleOwner.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\"#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lz3/l3;", "Landroidx/lifecycle/LifecycleOwner;", "a", "Lz3/l3;", "c", "()Lz3/l3;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<LifecycleOwner> f80300a;

    static {
        Object objB;
        AbstractC3870l3 abstractC3870l3;
        try {
            u.Companion companion = u.INSTANCE;
            ClassLoader classLoader = LifecycleOwner.class.getClassLoader();
            s.f(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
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
        AbstractC3870l3<LifecycleOwner> abstractC3870l3J = (AbstractC3870l3) (u.g(objB) ? null : objB);
        if (abstractC3870l3J == null) {
            abstractC3870l3J = C3881n0.j(new z30.a() { // from class: v8.b
                @Override // z30.a
                public final Object invoke() {
                    return c.b();
                }
            });
        }
        f80300a = abstractC3870l3J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleOwner b() {
        throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
    }

    public static final AbstractC3870l3<LifecycleOwner> c() {
        return f80300a;
    }
}
