package v40;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends y implements k50.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f80062a;

    public d0(Object recordComponent) {
        kotlin.jvm.internal.s.i(recordComponent, "recordComponent");
        this.f80062a = recordComponent;
    }

    @Override // v40.y
    public Member P() throws IllegalAccessException, InvocationTargetException {
        Method methodC = a.f80043a.c(this.f80062a);
        if (methodC != null) {
            return methodC;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // k50.w
    public boolean b() {
        return false;
    }

    @Override // k50.w
    public k50.x getType() throws IllegalAccessException, InvocationTargetException {
        Class<?> clsD = a.f80043a.d(this.f80062a);
        if (clsD != null) {
            return new s(clsD);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
}
