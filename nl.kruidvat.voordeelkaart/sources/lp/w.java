package lp;

import androidx.compose.ui.platform.z1;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import lp.x;

/* JADX INFO: compiled from: PermissionState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "permission", "Lkotlin/Function1;", "", "Ll30/j0;", "onPermissionResult", "Llp/t;", "d", "(Ljava/lang/String;Lz30/l;Lz3/q;II)Llp/t;", "Llp/x;", "previewPermissionStatus", "c", "(Ljava/lang/String;Lz30/l;Llp/x;Lz3/q;II)Llp/t;", "permissions_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w {
    public static final t c(String permission, z30.l<? super Boolean, j0> lVar, x xVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        kotlin.jvm.internal.s.i(permission, "permission");
        interfaceC3901q.Y(-1732095526);
        if ((i12 & 2) != 0) {
            interfaceC3901q.Y(1537068707);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: lp.v
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return w.f(((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (z30.l) objE;
            interfaceC3901q.R();
        }
        if ((i12 & 4) != 0) {
            xVar = x.b.f48797a;
        }
        if (C3804c0.m()) {
            C3804c0.q(-1732095526, i11, -1, "com.google.accompanist.permissions.rememberPermissionState (PermissionState.kt:59)");
        }
        t g0Var = ((Boolean) interfaceC3901q.Q(z1.a())).booleanValue() ? new g0(permission, xVar) : s.d(permission, lVar, interfaceC3901q, i11 & R.styleable.AppCompatTheme_windowNoTitle, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return g0Var;
    }

    public static final t d(String permission, z30.l<? super Boolean, j0> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        kotlin.jvm.internal.s.i(permission, "permission");
        interfaceC3901q.Y(923020361);
        if ((i12 & 2) != 0) {
            interfaceC3901q.Y(1537041123);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: lp.u
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return w.e(((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (z30.l) objE;
            interfaceC3901q.R();
        }
        z30.l<? super Boolean, j0> lVar2 = lVar;
        if (C3804c0.m()) {
            C3804c0.q(923020361, i11, -1, "com.google.accompanist.permissions.rememberPermissionState (PermissionState.kt:38)");
        }
        t tVarC = c(permission, lVar2, x.b.f48797a, interfaceC3901q, (i11 & 14) | 384 | (i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return tVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(boolean z11) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(boolean z11) {
        return j0.f45804a;
    }
}
