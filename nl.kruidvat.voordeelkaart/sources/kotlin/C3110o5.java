package kotlin;

import android.app.Activity;
import android.view.WindowManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: tb0.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVFullBrightnessEffect.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "show", "keepScreenOn", "Ll30/j0;", "d", "(ZZLz3/q;II)V", "Landroid/app/Activity;", "isFull", "h", "(Landroid/app/Activity;Z)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3110o5 {

    /* JADX INFO: renamed from: tb0.o5$a */
    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"tb0/o5$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f72547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f72548b;

        public a(Activity activity, boolean z11) {
            this.f72547a = activity;
            this.f72548b = z11;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            C3110o5.h(this.f72547a, false);
            if (this.f72548b) {
                this.f72547a.getWindow().clearFlags(128);
            }
        }
    }

    public static final void d(final boolean z11, final boolean z12, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3878m4 interfaceC3878m4M;
        p<? super InterfaceC3901q, ? super Integer, j0> pVar;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(231011658);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.b(z11) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i15 = i12 & 2;
        if (i15 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.b(z12) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                z11 = true;
            }
            if (i15 != 0) {
                z12 = true;
            }
            if (C3804c0.m()) {
                C3804c0.q(231011658, i13, -1, "nl.kruidvat.customer.app.ui.common.KVFullBrightnessEffect (KVFullBrightnessEffect.kt:12)");
            }
            if (z11) {
                interfaceC3901qJ.Y(1530817335);
                Object objQ = interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
                final Activity activity = objQ instanceof Activity ? (Activity) objQ : null;
                if (activity == null) {
                    interfaceC3901qJ.R();
                    if (C3804c0.m()) {
                        C3804c0.p();
                    }
                    interfaceC3878m4M = interfaceC3901qJ.m();
                    if (interfaceC3878m4M != null) {
                        pVar = new p() { // from class: tb0.l5
                            @Override // z30.p
                            public final Object invoke(Object obj, Object obj2) {
                                return C3110o5.e(z11, z12, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                            }
                        };
                        interfaceC3878m4M.a(pVar);
                    }
                    return;
                }
                Boolean boolValueOf = Boolean.valueOf(z11);
                boolean zG = interfaceC3901qJ.G(activity) | ((i13 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32);
                Object objE = interfaceC3901qJ.E();
                if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new l() { // from class: tb0.m5
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return C3110o5.f(activity, z12, (C3812d1) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                C3833g1.c(boolValueOf, (l) objE, interfaceC3901qJ, i13 & 14);
            } else {
                interfaceC3901qJ.Y(1530436376);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            pVar = new p() { // from class: tb0.n5
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3110o5.g(z11, z12, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(boolean z11, boolean z12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(z11, z12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 f(Activity activity, boolean z11, C3812d1 DisposableEffect) {
        s.i(DisposableEffect, "$this$DisposableEffect");
        h(activity, true);
        if (z11) {
            activity.getWindow().addFlags(128);
        }
        return new a(activity, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(boolean z11, boolean z12, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(z11, z12, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void h(Activity activity, boolean z11) {
        s.i(activity, "<this>");
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        s.h(attributes, "getAttributes(...)");
        attributes.screenBrightness = z11 ? 1.0f : -1.0f;
        activity.getWindow().setAttributes(attributes);
    }
}
