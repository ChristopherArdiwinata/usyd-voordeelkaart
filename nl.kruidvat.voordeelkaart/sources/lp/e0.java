package lp;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.view.InterfaceC1415v;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l30.j0;
import lp.x;

/* JADX INFO: compiled from: PermissionsUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\"\u001e\u0010\u001b\u001a\u00020\u0011*\u00020\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018\"\u001e\u0010\u001e\u001a\u00020\u0011*\u00020\u00168FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Llp/o;", "permissionState", "Landroidx/lifecycle/Lifecycle$a;", "lifecycleEvent", "Ll30/j0;", "g", "(Llp/o;Landroidx/lifecycle/Lifecycle$a;Lz3/q;II)V", "", "permissions", "k", "(Ljava/util/List;Landroidx/lifecycle/Lifecycle$a;Lz3/q;II)V", "Landroid/content/Context;", "Landroid/app/Activity;", "p", "(Landroid/content/Context;)Landroid/app/Activity;", "", "permission", "", "o", "(Landroid/content/Context;Ljava/lang/String;)Z", "s", "(Landroid/app/Activity;Ljava/lang/String;)Z", "Llp/x;", "r", "(Llp/x;)Z", "isGranted$annotations", "(Llp/x;)V", "isGranted", "q", "getShouldShowRationale$annotations", "shouldShowRationale", "permissions_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e0 {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"lp/e0$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f48759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1415v f48760b;

        public a(Lifecycle lifecycle, InterfaceC1415v interfaceC1415v) {
            this.f48759a = lifecycle;
            this.f48760b = interfaceC1415v;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f48759a.d(this.f48760b);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"lp/e0$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f48761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1415v f48762b;

        public b(Lifecycle lifecycle, InterfaceC1415v interfaceC1415v) {
            this.f48761a = lifecycle;
            this.f48762b = interfaceC1415v;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f48761a.d(this.f48762b);
        }
    }

    public static final void g(final o permissionState, final Lifecycle.a aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        kotlin.jvm.internal.s.i(permissionState, "permissionState");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1770945943);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(permissionState) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(aVar) ? 32 : 16;
        }
        if ((i13 & 19) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (i14 != 0) {
                aVar = Lifecycle.a.ON_RESUME;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1770945943, i13, -1, "com.google.accompanist.permissions.PermissionLifecycleCheckerEffect (PermissionsUtil.kt:74)");
            }
            interfaceC3901qJ.Y(-2101357749);
            boolean z11 = (i13 & 14) == 4;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new InterfaceC1415v() { // from class: lp.y
                    @Override // androidx.view.InterfaceC1415v
                    public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar2) {
                        e0.h(aVar, permissionState, lifecycleOwner, aVar2);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC1415v interfaceC1415v = (InterfaceC1415v) objE;
            interfaceC3901qJ.R();
            final Lifecycle lifecycle = ((LifecycleOwner) interfaceC3901qJ.Q(v8.c.c())).getLifecycle();
            interfaceC3901qJ.Y(-2101338711);
            boolean zG = interfaceC3901qJ.G(lifecycle) | interfaceC3901qJ.G(interfaceC1415v);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: lp.z
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return e0.i(lifecycle, interfaceC1415v, (C3812d1) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            interfaceC3901qJ.R();
            C3833g1.b(lifecycle, interfaceC1415v, (z30.l) objE2, interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: lp.a0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e0.j(permissionState, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Lifecycle.a aVar, o oVar, LifecycleOwner lifecycleOwner, Lifecycle.a event) {
        kotlin.jvm.internal.s.i(lifecycleOwner, "<unused var>");
        kotlin.jvm.internal.s.i(event, "event");
        if (event != aVar || kotlin.jvm.internal.s.e(oVar.getStatus(), x.b.f48797a)) {
            return;
        }
        oVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 i(Lifecycle lifecycle, InterfaceC1415v interfaceC1415v, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        lifecycle.a(interfaceC1415v);
        return new a(lifecycle, interfaceC1415v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(o oVar, Lifecycle.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(oVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void k(final List<o> permissions, final Lifecycle.a aVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        kotlin.jvm.internal.s.i(permissions, "permissions");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1533427666);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.G(permissions) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i14 = i12 & 2;
        if (i14 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(aVar) ? 32 : 16;
        }
        if ((i13 & 19) == 18 && interfaceC3901qJ.k()) {
            interfaceC3901qJ.N();
        } else {
            if (i14 != 0) {
                aVar = Lifecycle.a.ON_RESUME;
            }
            if (C3804c0.m()) {
                C3804c0.q(1533427666, i13, -1, "com.google.accompanist.permissions.PermissionsLifecycleCheckerEffect (PermissionsUtil.kt:104)");
            }
            interfaceC3901qJ.Y(-67706430);
            boolean zX = interfaceC3901qJ.X(permissions);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new InterfaceC1415v() { // from class: lp.b0
                    @Override // androidx.view.InterfaceC1415v
                    public final void g(LifecycleOwner lifecycleOwner, Lifecycle.a aVar2) {
                        e0.n(aVar, permissions, lifecycleOwner, aVar2);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            final InterfaceC1415v interfaceC1415v = (InterfaceC1415v) objE;
            interfaceC3901qJ.R();
            final Lifecycle lifecycle = ((LifecycleOwner) interfaceC3901qJ.Q(v8.c.c())).getLifecycle();
            interfaceC3901qJ.Y(-67685064);
            boolean zG = interfaceC3901qJ.G(lifecycle) | interfaceC3901qJ.G(interfaceC1415v);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: lp.c0
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return e0.l(lifecycle, interfaceC1415v, (C3812d1) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            interfaceC3901qJ.R();
            C3833g1.b(lifecycle, interfaceC1415v, (z30.l) objE2, interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: lp.d0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e0.m(permissions, aVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 l(Lifecycle lifecycle, InterfaceC1415v interfaceC1415v, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        lifecycle.a(interfaceC1415v);
        return new b(lifecycle, interfaceC1415v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(List list, Lifecycle.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(list, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(Lifecycle.a aVar, List list, LifecycleOwner lifecycleOwner, Lifecycle.a event) {
        kotlin.jvm.internal.s.i(lifecycleOwner, "<unused var>");
        kotlin.jvm.internal.s.i(event, "event");
        if (event == aVar) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                o oVar = (o) it.next();
                if (!kotlin.jvm.internal.s.e(oVar.getStatus(), x.b.f48797a)) {
                    oVar.e();
                }
            }
        }
    }

    public static final boolean o(Context context, String permission) {
        kotlin.jvm.internal.s.i(context, "<this>");
        kotlin.jvm.internal.s.i(permission, "permission");
        return b7.a.a(context, permission) == 0;
    }

    public static final Activity p(Context context) {
        kotlin.jvm.internal.s.i(context, "<this>");
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        throw new IllegalStateException("Permissions should be called in the context of an Activity");
    }

    public static final boolean q(x xVar) {
        kotlin.jvm.internal.s.i(xVar, "<this>");
        if (kotlin.jvm.internal.s.e(xVar, x.b.f48797a)) {
            return false;
        }
        if (xVar instanceof x.Denied) {
            return ((x.Denied) xVar).getShouldShowRationale();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean r(x xVar) {
        kotlin.jvm.internal.s.i(xVar, "<this>");
        return kotlin.jvm.internal.s.e(xVar, x.b.f48797a);
    }

    public static final boolean s(Activity activity, String permission) {
        kotlin.jvm.internal.s.i(activity, "<this>");
        kotlin.jvm.internal.s.i(permission, "permission");
        return androidx.core.app.b.z(activity, permission);
    }
}
