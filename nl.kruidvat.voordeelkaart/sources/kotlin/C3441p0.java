package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import o4.m;
import v4.c3;
import v4.d3;
import v4.n4;
import z30.l;

/* JADX INFO: renamed from: v3.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a9\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\u000b\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\r\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lv3/u7;", "initialValue", "Lkotlin/Function1;", "", "confirmValueChange", "skipHiddenState", "Lv3/s7;", "d", "(Lv3/u7;Lz30/l;ZLz3/q;II)Lv3/s7;", "Lo4/m;", "state", "h", "(Lo4/m;Lv3/s7;)Lo4/m;", "f", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3441p0 {
    public static final C3493s7 d(EnumC3523u7 enumC3523u7, l<? super EnumC3523u7, Boolean> lVar, boolean z11, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            enumC3523u7 = EnumC3523u7.PartiallyExpanded;
        }
        EnumC3523u7 enumC3523u72 = enumC3523u7;
        if ((i12 & 2) != 0) {
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: v3.m0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C3441p0.e((EnumC3523u7) obj));
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (l) objE;
        }
        l<? super EnumC3523u7, Boolean> lVar2 = lVar;
        if ((i12 & 4) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if (C3804c0.m()) {
            C3804c0.q(678511581, i11, -1, "androidx.compose.material3.rememberStandardBottomSheetState (BottomSheetScaffold.kt:215)");
        }
        C3493s7 c3493s7K = C3418n7.k(false, lVar2, enumC3523u72, z12, 0.0f, 0.0f, interfaceC3901q, (i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | ((i11 << 6) & 896) | ((i11 << 3) & 7168), 49);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3493s7K;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(EnumC3523u7 enumC3523u7) {
        return true;
    }

    public static final m f(m mVar, final C3493s7 c3493s7) {
        return c3.c(mVar, new l() { // from class: v3.o0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3441p0.g(c3493s7, (d3) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(C3493s7 c3493s7, d3 d3Var) {
        float fX = c3493s7.h().x();
        float fE = c3493s7.h().p().e();
        float f11 = fX < fE ? fE - fX : 0.0f;
        d3Var.E(f11 > 0.0f ? 1 / ((Float.intBitsToFloat((int) (d3Var.getSize() & 4294967295L)) + f11) / Float.intBitsToFloat((int) (d3Var.getSize() & 4294967295L))) : 1.0f);
        d3Var.Q0(n4.a(0.5f, 0.0f));
        return j0.f45804a;
    }

    public static final m h(m mVar, final C3493s7 c3493s7) {
        return c3.c(mVar, new l() { // from class: v3.n0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3441p0.i(c3493s7, (d3) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(C3493s7 c3493s7, d3 d3Var) {
        float fX = c3493s7.h().x();
        float fE = c3493s7.h().p().e();
        float f11 = fX < fE ? fE - fX : 0.0f;
        d3Var.E(f11 > 0.0f ? (Float.intBitsToFloat((int) (d3Var.getSize() & 4294967295L)) + f11) / Float.intBitsToFloat((int) (4294967295L & d3Var.getSize())) : 1.0f);
        d3Var.Q0(n4.a(0.5f, 0.0f));
        return j0.f45804a;
    }
}
