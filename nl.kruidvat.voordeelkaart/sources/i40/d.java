package i40;

import com.adyen.threeds2.R;
import g40.g;
import g40.l;
import g40.p;
import g40.w;
import j40.c0;
import j40.q2;
import j40.y3;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import k40.h;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ReflectJvmMapping.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0006\u0012\u0002\b\u00030\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001b\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\f\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0005*\u0006\u0012\u0002\b\u00030\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"/\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012\"\u0004\b\u0000\u0010\u0011*\b\u0012\u0004\u0012\u00028\u00000\r8F¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lg40/l;", "Ljava/lang/reflect/Field;", "b", "(Lg40/l;)Ljava/lang/reflect/Field;", "javaField", "Ljava/lang/reflect/Method;", "c", "(Lg40/l;)Ljava/lang/reflect/Method;", "javaGetter", "Lg40/h;", "e", "(Lg40/h;)Ljava/lang/reflect/Method;", "javaSetter", "Lg40/g;", "d", "(Lg40/g;)Ljava/lang/reflect/Method;", "javaMethod", "T", "Ljava/lang/reflect/Constructor;", "a", "(Lg40/g;)Ljava/lang/reflect/Constructor;", "getJavaConstructor$annotations", "(Lg40/g;)V", "javaConstructor", "Lg40/p;", "Ljava/lang/reflect/Type;", "f", "(Lg40/p;)Ljava/lang/reflect/Type;", "javaType", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final <T> Constructor<T> a(g<? extends T> gVar) {
        h<?> hVarW;
        s.i(gVar, "<this>");
        c0<?> c0VarB = y3.b(gVar);
        Member memberA = (c0VarB == null || (hVarW = c0VarB.W()) == null) ? null : hVarW.a();
        if (memberA instanceof Constructor) {
            return (Constructor) memberA;
        }
        return null;
    }

    public static final Field b(l<?> lVar) {
        s.i(lVar, "<this>");
        q2<?> q2VarD = y3.d(lVar);
        if (q2VarD != null) {
            return q2VarD.o0();
        }
        return null;
    }

    public static final Method c(l<?> lVar) {
        s.i(lVar, "<this>");
        return d(lVar.n0());
    }

    public static final Method d(g<?> gVar) {
        h<?> hVarW;
        s.i(gVar, "<this>");
        c0<?> c0VarB = y3.b(gVar);
        Member memberA = (c0VarB == null || (hVarW = c0VarB.W()) == null) ? null : hVarW.a();
        if (memberA instanceof Method) {
            return (Method) memberA;
        }
        return null;
    }

    public static final Method e(g40.h<?> hVar) {
        s.i(hVar, "<this>");
        return d(hVar.getSetter());
    }

    public static final Type f(p pVar) {
        s.i(pVar, "<this>");
        return w.f(pVar);
    }
}
