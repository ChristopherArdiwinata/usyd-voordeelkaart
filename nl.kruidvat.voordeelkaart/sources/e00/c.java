package e00;

import com.adyen.threeds2.R;
import kotlin.C2375b0;
import kotlin.C2396g1;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import o4.m;
import u4.g;
import z30.l;

/* JADX INFO: compiled from: KVPagerIndicator.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000f²\u0006\f\u0010\u000b\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "", "threshold", "Le00/d;", "visibilityModifierType", "Lkotlin/Function1;", "", "Ll30/j0;", "onVisibilityChange", "c", "(Lo4/m;ILe00/d;Lz30/l;)Lo4/m;", "isTalkbackActive", "", "progress", "progressAnimation", "kv_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: KVPagerIndicator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24624a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.HEIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f24624a = iArr;
        }
    }

    public static final m c(m mVar, final int i11, d visibilityModifierType, final l<? super Boolean, j0> onVisibilityChange) {
        s.i(mVar, "<this>");
        s.i(visibilityModifierType, "visibilityModifierType");
        s.i(onVisibilityChange, "onVisibilityChange");
        return a.f24624a[visibilityModifierType.ordinal()] == 1 ? mVar.x(C2396g1.a(mVar, new l() { // from class: e00.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c.e(i11, onVisibilityChange, (InterfaceC2371a0) obj);
            }
        })) : mVar.x(C2396g1.a(mVar, new l() { // from class: e00.b
            @Override // z30.l
            public final Object invoke(Object obj) {
                return c.f(i11, onVisibilityChange, (InterfaceC2371a0) obj);
            }
        }));
    }

    public static /* synthetic */ m d(m mVar, int i11, d dVar, l lVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            dVar = d.HEIGHT;
        }
        return c(mVar, i11, dVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(int i11, l lVar, InterfaceC2371a0 layoutCoordinates) {
        g gVarB;
        s.i(layoutCoordinates, "layoutCoordinates");
        int iB = (int) (layoutCoordinates.b() & 4294967295L);
        int i12 = (i11 * iB) / 100;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (C2375b0.h(layoutCoordinates) & 4294967295L));
        float f11 = iB + fIntBitsToFloat;
        InterfaceC2371a0 interfaceC2371a0S0 = layoutCoordinates.s0();
        if (interfaceC2371a0S0 != null && (gVarB = C2375b0.b(interfaceC2371a0S0)) != null) {
            float top = gVarB.getTop();
            float f12 = i12;
            if (gVarB.getBottom() - fIntBitsToFloat <= f12 || top >= f11 - f12) {
                lVar.invoke(Boolean.FALSE);
            } else {
                lVar.invoke(Boolean.TRUE);
            }
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(int i11, l lVar, InterfaceC2371a0 layoutCoordinates) {
        g gVarB;
        s.i(layoutCoordinates, "layoutCoordinates");
        int iB = (int) (layoutCoordinates.b() >> 32);
        int i12 = (i11 * iB) / 100;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (C2375b0.h(layoutCoordinates) >> 32));
        float f11 = iB + fIntBitsToFloat;
        InterfaceC2371a0 interfaceC2371a0C = layoutCoordinates.C();
        if (interfaceC2371a0C != null && (gVarB = C2375b0.b(interfaceC2371a0C)) != null) {
            float left = gVarB.getLeft();
            float f12 = i12;
            if (gVarB.getRight() - fIntBitsToFloat <= f12 || left >= f11 - f12) {
                lVar.invoke(Boolean.FALSE);
            } else {
                lVar.invoke(Boolean.TRUE);
            }
        }
        return j0.f45804a;
    }
}
