package ee0;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3886n5;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyboardUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz3/t5;", "", "c", "(Lz3/q;I)Lz3/t5;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class z {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ee0/z$a", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver f26316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f26317b;

        public a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            this.f26316a = viewTreeObserver;
            this.f26317b = onGlobalLayoutListener;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f26316a.removeOnGlobalLayoutListener(this.f26317b);
        }
    }

    public static final InterfaceC3928t5<Boolean> c(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-2008474213, i11, -1, "nl.kruidvat.customer.app.ui.utils.keyboardAsState (KeyboardUtils.kt:13)");
        }
        Object objE = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE == companion.a()) {
            objE = C3886n5.e(Boolean.FALSE, null, 2, null);
            interfaceC3901q.w(objE);
        }
        final InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objE;
        final View view = (View) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.h());
        final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        boolean zG = interfaceC3901q.G(view) | interfaceC3901q.G(viewTreeObserver);
        Object objE2 = interfaceC3901q.E();
        if (zG || objE2 == companion.a()) {
            objE2 = new z30.l() { // from class: ee0.x
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return z.d(viewTreeObserver, interfaceC3848i2, view, (C3812d1) obj);
                }
            };
            interfaceC3901q.w(objE2);
        }
        C3833g1.c(viewTreeObserver, (z30.l) objE2, interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3848i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 d(ViewTreeObserver viewTreeObserver, final InterfaceC3848i2 interfaceC3848i2, final View view, C3812d1 DisposableEffect) {
        kotlin.jvm.internal.s.i(DisposableEffect, "$this$DisposableEffect");
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ee0.y
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                z.e(interfaceC3848i2, view);
            }
        };
        viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
        return new a(viewTreeObserver, onGlobalLayoutListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(InterfaceC3848i2 interfaceC3848i2, View view) {
        WindowInsetsCompat windowInsetsCompatE = ViewCompat.E(view);
        interfaceC3848i2.setValue(Boolean.valueOf(windowInsetsCompatE != null ? windowInsetsCompatE.q(WindowInsetsCompat.p.d()) : true));
    }
}
