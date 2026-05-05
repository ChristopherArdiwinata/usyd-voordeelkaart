package i40;

import com.adyen.threeds2.R;
import g40.g;
import g40.h;
import g40.l;
import j40.c0;
import j40.y3;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import k40.h;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KCallablesJvm.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\",\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lg40/c;", "", "value", "a", "(Lg40/c;)Z", "setAccessible", "(Lg40/c;Z)V", "isAccessible", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final boolean a(g40.c<?> cVar) {
        h<?> hVarY;
        s.i(cVar, "<this>");
        if (cVar instanceof g40.h) {
            l lVar = (l) cVar;
            Field fieldB = d.b(lVar);
            if (fieldB != null ? fieldB.isAccessible() : true) {
                Method methodC = d.c(lVar);
                if (methodC != null ? methodC.isAccessible() : true) {
                    Method methodE = d.e((g40.h) cVar);
                    if (methodE != null ? methodE.isAccessible() : true) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (cVar instanceof l) {
            l lVar2 = (l) cVar;
            Field fieldB2 = d.b(lVar2);
            if (fieldB2 != null ? fieldB2.isAccessible() : true) {
                Method methodC2 = d.c(lVar2);
                if (methodC2 != null ? methodC2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (cVar instanceof l.b) {
            Field fieldB3 = d.b(((l.b) cVar).g0());
            if (fieldB3 != null ? fieldB3.isAccessible() : true) {
                Method methodD = d.d((g) cVar);
                if (methodD != null ? methodD.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (cVar instanceof h.a) {
            Field fieldB4 = d.b(((h.a) cVar).g0());
            if (fieldB4 != null ? fieldB4.isAccessible() : true) {
                Method methodD2 = d.d((g) cVar);
                if (methodD2 != null ? methodD2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (!(cVar instanceof g)) {
            throw new UnsupportedOperationException("Unknown callable: " + cVar + " (" + cVar.getClass() + ')');
        }
        g gVar = (g) cVar;
        Method methodD3 = d.d(gVar);
        if (methodD3 != null ? methodD3.isAccessible() : true) {
            c0<?> c0VarB = y3.b(cVar);
            Member memberA = (c0VarB == null || (hVarY = c0VarB.Y()) == null) ? null : hVarY.a();
            AccessibleObject accessibleObject = memberA instanceof AccessibleObject ? (AccessibleObject) memberA : null;
            if (accessibleObject != null ? accessibleObject.isAccessible() : true) {
                Constructor constructorA = d.a(gVar);
                if (constructorA != null ? constructorA.isAccessible() : true) {
                    return true;
                }
            }
        }
        return false;
    }
}
