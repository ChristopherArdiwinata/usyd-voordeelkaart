package bp;

import com.fasterxml.jackson.core.i;
import io.e0;
import java.io.IOException;
import ro.k;

/* JADX INFO: compiled from: TypeDeserializer.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: compiled from: TypeDeserializer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10632a;

        static {
            int[] iArr = new int[i.values().length];
            f10632a = iArr;
            try {
                iArr[i.VALUE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10632a[i.VALUE_NUMBER_INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10632a[i.VALUE_NUMBER_FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10632a[i.VALUE_TRUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10632a[i.VALUE_FALSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static Object a(com.fasterxml.jackson.core.g gVar, ro.g gVar2, Class<?> cls) throws IOException {
        i iVarZ = gVar.z();
        if (iVarZ == null) {
            return null;
        }
        int i11 = a.f10632a[iVarZ.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 == 5 && cls.isAssignableFrom(Boolean.class)) {
                            return Boolean.FALSE;
                        }
                    } else if (cls.isAssignableFrom(Boolean.class)) {
                        return Boolean.TRUE;
                    }
                } else if (cls.isAssignableFrom(Double.class)) {
                    return Double.valueOf(gVar.r0());
                }
            } else if (cls.isAssignableFrom(Integer.class)) {
                return Integer.valueOf(gVar.C0());
            }
        } else if (cls.isAssignableFrom(String.class)) {
            return gVar.R1();
        }
        return null;
    }

    public static Object b(com.fasterxml.jackson.core.g gVar, ro.g gVar2, k kVar) throws IOException {
        return a(gVar, gVar2, kVar.q());
    }

    public abstract Object c(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException;

    public abstract Object d(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException;

    public abstract Object e(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException;

    public abstract Object f(com.fasterxml.jackson.core.g gVar, ro.g gVar2) throws IOException;

    public abstract e g(ro.d dVar);

    public abstract Class<?> h();

    public abstract String i();

    public abstract f j();

    public abstract e0.a k();

    public boolean l() {
        return h() != null;
    }
}
