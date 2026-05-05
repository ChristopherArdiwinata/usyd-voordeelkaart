package androidx.compose.ui.tooling;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.ui.tooling.PreviewActivity;
import androidx.view.ComponentActivity;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import d0.e;
import h4.m;
import j6.a;
import j6.c;
import j6.k;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.C2729o2;
import kotlin.C2751r3;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3941v4;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n5.g;
import t2.e3;
import t2.h3;
import t2.s;
import t2.y;
import x60.r;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: PreviewActivity.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "", "composableFqn", "Ll30/j0;", "F", "(Ljava/lang/String;)V", "className", "methodName", "parameterProvider", i.f21753n, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "a", "Ljava/lang/String;", "TAG", "ui-tooling"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class PreviewActivity extends ComponentActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String TAG = "PreviewActivity";

    private final void F(String composableFqn) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Log.d(this.TAG, "PreviewActivity has composable " + composableFqn);
        final String strK1 = r.k1(composableFqn, h.f20778d, null, 2, null);
        final String strC1 = r.c1(composableFqn, h.f20778d, null, 2, null);
        String stringExtra = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra != null) {
            H(strK1, strC1, stringExtra);
            return;
        }
        Log.d(this.TAG, "Previewing '" + strC1 + "' without a parameter provider.");
        e.b(this, null, m.c(-840626948, true, new p() { // from class: j6.d
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return PreviewActivity.G(strK1, strC1, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(String str, String str2, InterfaceC3901q interfaceC3901q, int i11) throws Exception {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-840626948, i11, -1, "androidx.compose.ui.tooling.PreviewActivity.setComposableContent.<anonymous> (PreviewActivity.android.kt:74)");
            }
            a.f41407a.g(str, str2, interfaceC3901q, new Object[0]);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    private final void H(final String className, final String methodName, String parameterProvider) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Log.d(this.TAG, "Previewing '" + methodName + "' with parameter provider: '" + parameterProvider + '\'');
        final Object[] objArrB = k.b(k.a(parameterProvider), getIntent().getIntExtra("parameterProviderIndex", -1));
        if (objArrB.length > 1) {
            e.b(this, null, m.c(-861939235, true, new p() { // from class: j6.e
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return PreviewActivity.I(objArrB, className, methodName, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }), 1, null);
        } else {
            e.b(this, null, m.c(-1901447514, true, new p() { // from class: j6.f
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return PreviewActivity.M(className, methodName, objArrB, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }), 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(final Object[] objArr, final String str, final String str2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-861939235, i11, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:103)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = C3941v4.a(0);
                interfaceC3901q.w(objE);
            }
            final InterfaceC3834g2 interfaceC3834g2 = (InterfaceC3834g2) objE;
            C2751r3.o(null, null, null, null, null, m.e(958604965, true, new p() { // from class: j6.g
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return PreviewActivity.J(objArr, interfaceC3834g2, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, interfaceC3901q, 54), 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, m.e(57310875, true, new q() { // from class: j6.h
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PreviewActivity.L(str, str2, objArr, interfaceC3834g2, (h3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, 196608, 12582912, 131039);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(final Object[] objArr, final InterfaceC3834g2 interfaceC3834g2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(958604965, i11, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:117)");
            }
            p<InterfaceC3901q, Integer, j0> pVarB = c.f41408a.b();
            boolean zG = interfaceC3901q.G(objArr);
            Object objE = interfaceC3901q.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: j6.i
                    @Override // z30.a
                    public final Object invoke() {
                        return PreviewActivity.K(interfaceC3834g2, objArr);
                    }
                };
                interfaceC3901q.w(objE);
            }
            C2729o2.h(pVarB, (z30.a) objE, null, null, null, null, 0L, 0L, null, interfaceC3901q, 6, 508);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 K(InterfaceC3834g2 interfaceC3834g2, Object[] objArr) {
        interfaceC3834g2.k((interfaceC3834g2.g() + 1) % objArr.length);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 L(String str, String str2, Object[] objArr, InterfaceC3834g2 interfaceC3834g2, h3 h3Var, InterfaceC3901q interfaceC3901q, int i11) throws Exception {
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(h3Var) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(57310875, i11, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:107)");
            }
            o4.m mVarL = e3.l(o4.m.INSTANCE, h3Var);
            InterfaceC2455v0 interfaceC2455v0I = s.i(o4.e.INSTANCE.o(), false);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarL);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            y yVar = y.f70889a;
            a.f41407a.g(str, str2, interfaceC3901q, objArr[interfaceC3834g2.g()]);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 M(String str, String str2, Object[] objArr, InterfaceC3901q interfaceC3901q, int i11) throws Exception {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1901447514, i11, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:128)");
            }
            a.f41407a.g(str, str2, interfaceC3901q, Arrays.copyOf(objArr, objArr.length));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String stringExtra;
        super.onCreate(savedInstanceState);
        if ((getApplicationInfo().flags & 2) == 0) {
            Log.d(this.TAG, "Application is not debuggable. Compose Preview not allowed.");
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("composable")) == null) {
            return;
        }
        F(stringExtra);
    }
}
