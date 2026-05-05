package eb0;

import android.content.Context;
import android.util.Log;
import androidx.camera.core.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.view.LifecycleOwner;
import b1.g1;
import b1.s;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import l30.v;

/* JADX INFO: compiled from: CameraPreviewComposable.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lo4/m;", "modifier", "Landroidx/camera/core/g$a;", "analyzer", "Ll30/j0;", "c", "(Lo4/m;Landroidx/camera/core/g$a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {
    public static final void c(final o4.m mVar, final g.a analyzer, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        s.i(analyzer, "analyzer");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1209435999);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(analyzer) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            o4.m mVar2 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(-1209435999, i13, -1, "nl.kruidvat.customer.app.ui.camera.CameraPreviewComposable (CameraPreviewComposable.kt:19)");
            }
            Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = a2.k.INSTANCE.c(context);
                interfaceC3901qJ.w(objE);
            }
            final com.google.common.util.concurrent.f fVar = (com.google.common.util.concurrent.f) objE;
            boolean zG = interfaceC3901qJ.G(analyzer) | interfaceC3901qJ.G(fVar) | interfaceC3901qJ.G(lifecycleOwner);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                objE2 = new z30.l() { // from class: eb0.j
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l.d(analyzer, fVar, lifecycleOwner, (Context) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            androidx.compose.ui.viewinterop.e.a((z30.l) objE2, mVar2, null, interfaceC3901qJ, (i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar = mVar2;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: eb0.k
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l.e(mVar, analyzer, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final androidx.camera.view.m d(g.a aVar, com.google.common.util.concurrent.f fVar, LifecycleOwner lifecycleOwner, Context context) {
        Object objB;
        s.i(context, "context");
        b1.s sVarA = new s.a().b(1).a();
        kotlin.jvm.internal.s.h(sVarA, "build(...)");
        androidx.camera.view.m mVar = new androidx.camera.view.m(context);
        g1 g1VarC = new g1.a().c();
        g1VarC.n0(mVar.getSurfaceProvider());
        kotlin.jvm.internal.s.h(g1VarC, "apply(...)");
        androidx.camera.core.g gVarC = new g.c().c();
        gVarC.q0(b7.a.i(context), aVar);
        kotlin.jvm.internal.s.h(gVarC, "apply(...)");
        try {
            u.Companion companion = u.INSTANCE;
            V v11 = fVar.get();
            a2.k kVar = (a2.k) v11;
            kVar.f();
            kVar.d(lifecycleOwner, sVarA, g1VarC, gVarC);
            objB = u.b((a2.k) v11);
        } catch (Throwable th2) {
            u.Companion companion2 = u.INSTANCE;
            objB = u.b(v.a(th2));
        }
        Throwable thE = u.e(objB);
        if (thE != null) {
            Log.e("CAMERA", "Camera bind error " + thE.getLocalizedMessage(), thE);
        }
        return mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(o4.m mVar, g.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
