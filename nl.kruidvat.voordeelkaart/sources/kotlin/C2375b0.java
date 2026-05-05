package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import n5.f1;
import u4.e;
import u4.g;

/* JADX INFO: renamed from: l5.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutCoordinates.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u001b\u0010\f\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u0003\u001a\u0011\u0010\u000f\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\b\u001a\u0011\u0010\u0010\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ll5/a0;", "Lu4/e;", "h", "(Ll5/a0;)J", "i", "j", "Lu4/g;", "b", "(Ll5/a0;)Lu4/g;", "c", "", "clipBounds", "d", "(Ll5/a0;Z)Lu4/g;", "g", "a", "f", "(Ll5/a0;)Ll5/a0;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2375b0 {
    public static final g a(InterfaceC2371a0 interfaceC2371a0) {
        g gVarU;
        InterfaceC2371a0 interfaceC2371a0S0 = interfaceC2371a0.s0();
        return (interfaceC2371a0S0 == null || (gVarU = InterfaceC2371a0.U(interfaceC2371a0S0, interfaceC2371a0, false, 2, null)) == null) ? new g(0.0f, 0.0f, (int) (interfaceC2371a0.b() >> 32), (int) (interfaceC2371a0.b() & 4294967295L)) : gVarU;
    }

    public static final g b(InterfaceC2371a0 interfaceC2371a0) {
        return InterfaceC2371a0.U(f(interfaceC2371a0), interfaceC2371a0, false, 2, null);
    }

    public static final g d(InterfaceC2371a0 interfaceC2371a0, boolean z11) {
        InterfaceC2371a0 interfaceC2371a0F = f(interfaceC2371a0);
        float fB = (int) (interfaceC2371a0F.b() >> 32);
        float fB2 = (int) (interfaceC2371a0F.b() & 4294967295L);
        g gVarT = interfaceC2371a0F.T(interfaceC2371a0, z11);
        float left = gVarT.getLeft();
        if (z11) {
            if (left < 0.0f) {
                left = 0.0f;
            }
            if (left > fB) {
                left = fB;
            }
        }
        float top = gVarT.getTop();
        if (z11) {
            if (top < 0.0f) {
                top = 0.0f;
            }
            if (top > fB2) {
                top = fB2;
            }
        }
        if (z11) {
            float right = gVarT.getRight();
            if (right < 0.0f) {
                right = 0.0f;
            }
            if (right <= fB) {
                fB = right;
            }
        } else {
            fB = gVarT.getRight();
        }
        if (z11) {
            float bottom = gVarT.getBottom();
            float f11 = bottom >= 0.0f ? bottom : 0.0f;
            if (f11 <= fB2) {
                fB2 = f11;
            }
        } else {
            fB2 = gVarT.getBottom();
        }
        if (left == fB || top == fB2) {
            return g.INSTANCE.a();
        }
        long jY = interfaceC2371a0F.Y(e.e((((long) Float.floatToRawIntBits(left)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L)));
        long jY2 = interfaceC2371a0F.Y(e.e((((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(top)) & 4294967295L)));
        long jY3 = interfaceC2371a0F.Y(e.e((((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fB2)) & 4294967295L)));
        long jY4 = interfaceC2371a0F.Y(e.e((((long) Float.floatToRawIntBits(fB2)) & 4294967295L) | (((long) Float.floatToRawIntBits(left)) << 32)));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jY >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jY2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jY4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jY3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jY & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jY2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jY4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jY3 & 4294967295L));
        return new g(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static /* synthetic */ g e(InterfaceC2371a0 interfaceC2371a0, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return d(interfaceC2371a0, z11);
    }

    public static final InterfaceC2371a0 f(InterfaceC2371a0 interfaceC2371a0) {
        InterfaceC2371a0 interfaceC2371a02;
        InterfaceC2371a0 interfaceC2371a0S0 = interfaceC2371a0.s0();
        while (true) {
            InterfaceC2371a0 interfaceC2371a03 = interfaceC2371a0S0;
            interfaceC2371a02 = interfaceC2371a0;
            interfaceC2371a0 = interfaceC2371a03;
            if (interfaceC2371a0 == null) {
                break;
            }
            interfaceC2371a0S0 = interfaceC2371a0.s0();
        }
        f1 f1Var = interfaceC2371a02 instanceof f1 ? (f1) interfaceC2371a02 : null;
        if (f1Var == null) {
            return interfaceC2371a02;
        }
        f1 wrappedBy = f1Var.getWrappedBy();
        while (true) {
            f1 f1Var2 = wrappedBy;
            f1 f1Var3 = f1Var;
            f1Var = f1Var2;
            if (f1Var == null) {
                return f1Var3;
            }
            wrappedBy = f1Var.getWrappedBy();
        }
    }

    public static final long g(InterfaceC2371a0 interfaceC2371a0) {
        InterfaceC2371a0 interfaceC2371a0S0 = interfaceC2371a0.s0();
        return interfaceC2371a0S0 != null ? interfaceC2371a0S0.Z(interfaceC2371a0, e.INSTANCE.c()) : e.INSTANCE.c();
    }

    public static final long h(InterfaceC2371a0 interfaceC2371a0) {
        return interfaceC2371a0.u0(e.INSTANCE.c());
    }

    public static final long i(InterfaceC2371a0 interfaceC2371a0) {
        return interfaceC2371a0.Y(e.INSTANCE.c());
    }

    public static final long j(InterfaceC2371a0 interfaceC2371a0) {
        return interfaceC2371a0.o(e.INSTANCE.c());
    }
}
