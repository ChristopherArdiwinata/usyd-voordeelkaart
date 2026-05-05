package qo;

import qo.h;

/* JADX INFO: compiled from: JacksonFeatureSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class i<F extends h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f63536a;

    protected i(int i11) {
        this.f63536a = i11;
    }

    public static <F extends h> i<F> a(F[] fArr) {
        if (fArr.length > 31) {
            throw new IllegalArgumentException(String.format("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", fArr[0].getClass().getName(), Integer.valueOf(fArr.length)));
        }
        int iB = 0;
        for (F f11 : fArr) {
            if (f11.a()) {
                iB |= f11.b();
            }
        }
        return new i<>(iB);
    }

    public boolean b(F f11) {
        return (f11.b() & this.f63536a) != 0;
    }

    public i<F> c(F f11) {
        int iB = f11.b() | this.f63536a;
        return iB == this.f63536a ? this : new i<>(iB);
    }
}
