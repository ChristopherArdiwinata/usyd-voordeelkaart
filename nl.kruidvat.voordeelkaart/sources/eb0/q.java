package eb0;

import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.eg;
import l30.j0;
import l30.v;
import t2.e3;

/* JADX INFO: compiled from: CameraScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u009f\u0001\u0010\u0014\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017²\u0006\u000e\u0010\u0016\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "manualActionText", "Lv4/r1;", "manualActionTextColor", "manualActionBackgroundColor", "manualActionBorderColor", "", "showManualActionOnCameraGranted", "error", "errorSubtext", "isTopErrorToast", "", "errorToastDurationMs", "Lkotlin/Function0;", "Ll30/j0;", "onManualInput", "onClearError", "cameraContent", "e", "(Lo4/m;Ljava/lang/String;JJJZLjava/lang/String;Ljava/lang/String;ZJLz30/a;Lz30/a;Lz30/p;Lz3/q;III)V", "showManualAction", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q {

    /* JADX INFO: compiled from: CameraScreen.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.camera.CameraScreenKt$CameraScreen$1$1$2$1$1", f = "CameraScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<Boolean> f25411c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, InterfaceC3848i2<Boolean> interfaceC3848i2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f25410b = z11;
            this.f25411c = interfaceC3848i2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25410b, this.f25411c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f25409a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            q.g(this.f25411c, this.f25410b);
            return j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(o4.m r122, final java.lang.String r123, long r124, long r126, long r128, boolean r130, java.lang.String r131, java.lang.String r132, boolean r133, long r134, final z30.a<l30.j0> r136, final z30.a<l30.j0> r137, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r138, kotlin.InterfaceC3901q r139, final int r140, final int r141, final int r142) {
        /*
            Method dump skipped, instruction units count: 1546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eb0.q.e(o4.m, java.lang.String, long, long, long, boolean, java.lang.String, java.lang.String, boolean, long, z30.a, z30.a, z30.p, z3.q, int, int, int):void");
    }

    private static final boolean f(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(InterfaceC3848i2 interfaceC3848i2) {
        g(interfaceC3848i2, true);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(boolean z11, z30.p pVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2017030667, i11, -1, "nl.kruidvat.customer.app.ui.camera.CameraScreen.<anonymous>.<anonymous>.<anonymous> (CameraScreen.kt:68)");
            }
            j0 j0Var = j0.f45804a;
            boolean zB = interfaceC3901q.b(z11);
            Object objE = interfaceC3901q.E();
            if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new a(z11, interfaceC3848i2, null);
                interfaceC3901q.w(objE);
            }
            C3833g1.f(j0Var, (z30.p) objE, interfaceC3901q, 6);
            pVar.invoke(interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(String str, String str2, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1546280390, i11, -1, "nl.kruidvat.customer.app.ui.camera.CameraScreen.<anonymous>.<anonymous> (CameraScreen.kt:134)");
            }
            if (str == null) {
                str = "";
            }
            String str3 = str;
            float f11 = 10;
            float fJ = l6.i.j(f11);
            float fJ2 = l6.i.j(f11);
            float f12 = 16;
            eg.t(e3.o(o4.m.INSTANCE, l6.i.j(f12), l6.i.j(32)), str3, str2, fJ, fJ2, l6.i.j(f12), l6.i.j(f12), l6.i.j(f12), aVar, interfaceC3901q, 14380038, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(o4.m mVar, String str, long j11, long j12, long j13, boolean z11, String str2, String str3, boolean z12, long j14, z30.a aVar, z30.a aVar2, z30.p pVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        e(mVar, str, j11, j12, j13, z11, str2, str3, z12, j14, aVar, aVar2, pVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }
}
