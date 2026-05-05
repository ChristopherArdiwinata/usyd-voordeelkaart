package lp;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.Map;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: MutableMultiplePermissionsState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002 \b\u0002\u0010\u0007\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "", "permissions", "Lkotlin/Function1;", "", "", "Ll30/j0;", "onPermissionsResult", "Llp/a;", "f", "(Ljava/util/List;Lz30/l;Lz3/q;II)Llp/a;", "Llp/o;", "j", "(Ljava/util/List;Lz3/q;I)Ljava/util/List;", "permissions_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"lp/n$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f48784a;

        public a(h hVar) {
            this.f48784a = hVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f48784a.k(null);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"lp/n$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f48785a;

        public b(o oVar) {
            this.f48785a = oVar;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f48785a.f(null);
        }
    }

    public static final lp.a f(List<String> permissions, final z30.l<? super Map<String, Boolean>, j0> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        kotlin.jvm.internal.s.i(permissions, "permissions");
        interfaceC3901q.Y(-2044770427);
        if ((i12 & 2) != 0) {
            interfaceC3901q.Y(-1913580764);
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: lp.i
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return n.g((Map) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            lVar = (z30.l) objE;
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.q(-2044770427, i11, -1, "com.google.accompanist.permissions.rememberMutableMultiplePermissionsState (MutableMultiplePermissionsState.kt:45)");
        }
        List<o> listJ = j(permissions, interfaceC3901q, i11 & 14);
        e0.k(listJ, null, interfaceC3901q, 0, 2);
        interfaceC3901q.Y(-1913570181);
        boolean zX = interfaceC3901q.X(permissions);
        Object objE2 = interfaceC3901q.E();
        if (zX || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = new h(listJ);
            interfaceC3901q.w(objE2);
        }
        final h hVar = (h) objE2;
        interfaceC3901q.R();
        androidx.view.result.contract.a aVar = new androidx.view.result.contract.a();
        interfaceC3901q.Y(-1913560327);
        boolean zX2 = ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(lVar)) || (i11 & 48) == 32) | interfaceC3901q.X(hVar);
        Object objE3 = interfaceC3901q.E();
        if (zX2 || objE3 == InterfaceC3901q.INSTANCE.a()) {
            objE3 = new z30.l() { // from class: lp.j
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return n.h(hVar, lVar, (Map) obj);
                }
            };
            interfaceC3901q.w(objE3);
        }
        interfaceC3901q.R();
        final d0.i iVarA = d0.c.a(aVar, (z30.l) objE3, interfaceC3901q, 0);
        interfaceC3901q.Y(-1913553647);
        boolean zX3 = interfaceC3901q.X(hVar) | interfaceC3901q.G(iVarA);
        Object objE4 = interfaceC3901q.E();
        if (zX3 || objE4 == InterfaceC3901q.INSTANCE.a()) {
            objE4 = new z30.l() { // from class: lp.k
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return n.i(hVar, iVarA, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE4);
        }
        interfaceC3901q.R();
        C3833g1.b(hVar, iVarA, (z30.l) objE4, interfaceC3901q, d0.i.f22958c << 3);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(Map it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(h hVar, z30.l lVar, Map permissionsResult) {
        kotlin.jvm.internal.s.i(permissionsResult, "permissionsResult");
        hVar.m(permissionsResult);
        lVar.invoke(permissionsResult);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 i(h hVar, d0.i iVar, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        hVar.k(iVar);
        return new a(hVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final java.util.List<lp.o> j(java.util.List<java.lang.String> r4, kotlin.InterfaceC3901q r5, int r6) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lp.n.j(java.util.List, z3.q, int):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(o oVar, boolean z11) {
        oVar.e();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 l(o oVar, d0.i iVar, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        oVar.f(iVar);
        return new b(oVar);
    }
}
