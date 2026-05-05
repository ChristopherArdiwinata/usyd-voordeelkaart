package lp;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: MutablePermissionState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "permission", "Lkotlin/Function1;", "", "Ll30/j0;", "onPermissionResult", "Llp/o;", "d", "(Ljava/lang/String;Lz30/l;Lz3/q;II)Llp/o;", "permissions_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"lp/s$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f48795a;

        public a(o oVar) {
            this.f48795a = oVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f48795a.f(null);
        }
    }

    public static final o d(String permission, final z30.l<? super Boolean, j0> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        kotlin.jvm.internal.s.i(permission, "permission");
        interfaceC3901q.Y(1424240517);
        if ((i12 & 2) != 0) {
            interfaceC3901q.Y(1134370879);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: lp.p
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return s.e(((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (z30.l) objE;
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.q(1424240517, i11, -1, "com.google.accompanist.permissions.rememberMutablePermissionState (MutablePermissionState.kt:47)");
        }
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        interfaceC3901q.Y(1134374053);
        boolean z11 = true;
        boolean z12 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(permission)) || (i11 & 6) == 4;
        Object objE2 = interfaceC3901q.E();
        if (z12 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new o(permission, context, e0.p(context));
            interfaceC3901q.w(objE2);
        }
        final o oVar = (o) objE2;
        interfaceC3901q.R();
        e0.g(oVar, null, interfaceC3901q, 0, 2);
        androidx.view.result.contract.b bVar = new androidx.view.result.contract.b();
        interfaceC3901q.Y(1134386901);
        boolean zX = interfaceC3901q.X(oVar);
        if ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) <= 32 || !interfaceC3901q.X(lVar)) && (i11 & 48) != 32) {
            z11 = false;
        }
        boolean z13 = zX | z11;
        Object objE3 = interfaceC3901q.E();
        if (z13 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.l() { // from class: lp.q
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return s.f(oVar, lVar, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3901q.w(objE3);
        }
        interfaceC3901q.R();
        final d0.i iVarA = d0.c.a(bVar, (z30.l) objE3, interfaceC3901q, 0);
        interfaceC3901q.Y(1134391322);
        boolean zX2 = interfaceC3901q.X(oVar) | interfaceC3901q.G(iVarA);
        Object objE4 = interfaceC3901q.E();
        if (zX2 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.l() { // from class: lp.r
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return s.g(oVar, iVarA, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE4);
        }
        interfaceC3901q.R();
        C3833g1.b(oVar, iVarA, (z30.l) objE4, interfaceC3901q, d0.i.f22958c << 3);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(boolean z11) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(o oVar, z30.l lVar, boolean z11) {
        oVar.e();
        lVar.invoke(Boolean.valueOf(z11));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 g(o oVar, d0.i iVar, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        oVar.f(iVar);
        return new a(oVar);
    }
}
