package d50;

import p40.b;
import p40.y0;

/* JADX INFO: compiled from: DescriptorsJvmAbiUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o {
    private static /* synthetic */ void a(int i11) {
        Object[] objArr = new Object[3];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "companionObject";
        } else if (i11 != 3) {
            objArr[0] = "propertyDescriptor";
        } else {
            objArr[0] = "memberDescriptor";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil";
        if (i11 == 1) {
            objArr[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
        } else if (i11 == 2) {
            objArr[2] = "isMappedIntrinsicCompanionObject";
        } else if (i11 != 3) {
            objArr[2] = "isPropertyWithBackingFieldInOuterClass";
        } else {
            objArr[2] = "hasJvmFieldAnnotation";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static boolean b(p40.b bVar) {
        p40.w wVarT0;
        if (bVar == null) {
            a(3);
        }
        if ((bVar instanceof y0) && (wVarT0 = ((y0) bVar).t0()) != null && wVarT0.getAnnotations().v0(i0.f23120b)) {
            return true;
        }
        return bVar.getAnnotations().v0(i0.f23120b);
    }

    public static boolean c(p40.m mVar) {
        if (mVar == null) {
            a(1);
        }
        return w50.i.x(mVar) && w50.i.w(mVar.b()) && !d((p40.e) mVar);
    }

    public static boolean d(p40.e eVar) {
        if (eVar == null) {
            a(2);
        }
        return m40.e.a(m40.d.f49197a, eVar);
    }

    public static boolean e(y0 y0Var) {
        if (y0Var == null) {
            a(0);
        }
        if (y0Var.getKind() == b.a.FAKE_OVERRIDE) {
            return false;
        }
        if (c(y0Var.b())) {
            return true;
        }
        return w50.i.x(y0Var.b()) && b(y0Var);
    }
}
