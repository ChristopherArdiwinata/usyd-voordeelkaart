package lp;

import androidx.compose.ui.platform.z1;
import com.adyen.threeds2.R;
import java.util.List;
import java.util.Map;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.r0;
import l30.j0;

/* JADX INFO: compiled from: MultiplePermissionsState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003H\u0007¢\u0006\u0004\b\t\u0010\n\u001aU\u0010\r\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00032\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "", "permissions", "Lkotlin/Function1;", "", "", "Ll30/j0;", "onPermissionsResult", "Llp/a;", "d", "(Ljava/util/List;Lz30/l;Lz3/q;II)Llp/a;", "Llp/x;", "previewPermissionStatuses", "c", "(Ljava/util/List;Lz30/l;Ljava/util/Map;Lz3/q;II)Llp/a;", "permissions_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final a c(List<String> permissions, z30.l<? super Map<String, Boolean>, j0> lVar, Map<String, ? extends x> map, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        kotlin.jvm.internal.s.i(permissions, "permissions");
        interfaceC3901q.Y(-2117184311);
        if ((i12 & 2) != 0) {
            interfaceC3901q.Y(1644454528);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: lp.c
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return d.f((Map) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (z30.l) objE;
            interfaceC3901q.R();
        }
        if ((i12 & 4) != 0) {
            map = r0.i();
        }
        if (C3804c0.m()) {
            C3804c0.q(-2117184311, i11, -1, "com.google.accompanist.permissions.rememberMultiplePermissionsState (MultiplePermissionsState.kt:61)");
        }
        a f0Var = ((Boolean) interfaceC3901q.Q(z1.a())).booleanValue() ? new f0(permissions, map) : n.f(permissions, lVar, interfaceC3901q, i11 & R.styleable.AppCompatTheme_windowNoTitle, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return f0Var;
    }

    public static final a d(List<String> permissions, z30.l<? super Map<String, Boolean>, j0> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        kotlin.jvm.internal.s.i(permissions, "permissions");
        interfaceC3901q.Y(-57132327);
        if ((i12 & 2) != 0) {
            interfaceC3901q.Y(1644423904);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: lp.b
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return d.e((Map) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (z30.l) objE;
            interfaceC3901q.R();
        }
        z30.l<? super Map<String, Boolean>, j0> lVar2 = lVar;
        if (C3804c0.m()) {
            C3804c0.q(-57132327, i11, -1, "com.google.accompanist.permissions.rememberMultiplePermissionsState (MultiplePermissionsState.kt:39)");
        }
        a aVarC = c(permissions, lVar2, r0.i(), interfaceC3901q, (i11 & 14) | 384 | (i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return aVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(Map it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(Map it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }
}
