package ip;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EnumValues.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Enum<?>> f39941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Enum<?>[] f39942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.fasterxml.jackson.core.l[] f39943c;

    private l(Class<Enum<?>> cls, com.fasterxml.jackson.core.l[] lVarArr) {
        this.f39941a = cls;
        this.f39942b = cls.getEnumConstants();
        this.f39943c = lVarArr;
    }

    public static l a(Class<Enum<?>> cls, com.fasterxml.jackson.core.l[] lVarArr) {
        return new l(cls, lVarArr);
    }

    public static l b(to.q<?> qVar, Class<Enum<?>> cls, List<String> list) {
        int size = list.size();
        com.fasterxml.jackson.core.l[] lVarArr = new com.fasterxml.jackson.core.l[size];
        for (int i11 = 0; i11 < size; i11++) {
            lVarArr[i11] = qVar.d(list.get(i11));
        }
        return a(cls, lVarArr);
    }

    public static l c(to.q<?> qVar, Class<Enum<?>> cls) {
        Class<? extends Enum<?>> clsR = h.r(cls);
        Enum<?>[] enumArr = (Enum[]) clsR.getEnumConstants();
        if (enumArr == null) {
            throw new IllegalArgumentException("Cannot determine enum constants for Class " + cls.getName());
        }
        String[] strArrP = qVar.g().p(clsR, enumArr, new String[enumArr.length]);
        com.fasterxml.jackson.core.l[] lVarArr = new com.fasterxml.jackson.core.l[enumArr.length];
        int length = enumArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            Enum<?> r52 = enumArr[i11];
            String lowerCase = strArrP[i11];
            if (lowerCase == null) {
                lowerCase = r52.name();
            }
            if (qVar.F(to.n.WRITE_ENUMS_TO_LOWERCASE)) {
                lowerCase = lowerCase.toLowerCase();
            }
            lVarArr[r52.ordinal()] = qVar.d(lowerCase);
        }
        return a(cls, lVarArr);
    }

    public static l d(to.q<?> qVar, Class<Enum<?>> cls, ro.i iVar) {
        Enum[] enumArr = (Enum[]) h.r(cls).getEnumConstants();
        if (enumArr == null) {
            throw new IllegalArgumentException("Cannot determine enum constants for Class " + cls.getName());
        }
        ArrayList arrayList = new ArrayList(enumArr.length);
        for (Enum r02 : enumArr) {
            arrayList.add(iVar.a(r02.name()));
        }
        return b(qVar, cls, arrayList);
    }

    public Class<Enum<?>> e() {
        return this.f39941a;
    }

    public com.fasterxml.jackson.core.l f(Enum<?> r22) {
        return this.f39943c[r22.ordinal()];
    }
}
