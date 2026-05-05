package fd0;

import com.adyen.threeds2.R;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: GiftCardManualAddComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u001am\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0011\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0012\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "modifier", "", "default", "errorMsg", "", "barcodeLength", "Lkotlin/Function1;", "Ll30/j0;", "onInputDone", "Lkotlin/Function0;", "onGoToScan", "onClearErrors", "g", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;ILz30/l;Lz30/a;Lz30/a;Lz3/q;II)V", "", "isKeyboardOpened", "text", "isBarcodeValidLength", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {

    /* JADX INFO: compiled from: GiftCardManualAddComposable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.payment.GiftCardManualAddComposableKt$GiftCardManualAddComposable$2$1", f = "GiftCardManualAddComposable.kt", l = {R.styleable.AppCompatTheme_controlBackground}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f29863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f29864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ t4.d0 f29865d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, t4.d0 d0Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29863b = str;
            this.f29864c = str2;
            this.f29865d = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29863b, this.f29864c, this.f29865d, continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f29862a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (this.f29863b == null && this.f29864c == null) {
                    this.f29862a = 1;
                    if (f70.y0.b(100L, this) == objF) {
                        return objF;
                    }
                }
                return l30.j0.f45804a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            t4.d0.g(this.f29865d, 0, 1, null);
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:179:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(o4.m r83, java.lang.String r84, java.lang.String r85, int r86, z30.l<? super java.lang.String, l30.j0> r87, final z30.a<l30.j0> r88, final z30.a<l30.j0> r89, kotlin.InterfaceC3901q r90, final int r91, final int r92) {
        /*
            Method dump skipped, instruction units count: 1345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd0.d0.g(o4.m, java.lang.String, java.lang.String, int, z30.l, z30.a, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(String str) {
        kotlin.jvm.internal.s.i(str, "<unused var>");
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(o4.m mVar, String str, String str2, int i11, z30.l lVar, z30.a aVar, z30.a aVar2, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        g(mVar, str, str2, i11, lVar, aVar, aVar2, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return l30.j0.f45804a;
    }

    private static final boolean j(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    private static final String k(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void l(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(int i11, InterfaceC3848i2 interfaceC3848i2) {
        return k(interfaceC3848i2).length() == i11;
    }

    private static final boolean n(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 o(z30.a aVar, t4.k0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (it.a()) {
            aVar.invoke();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 p(z30.a aVar, InterfaceC3848i2 interfaceC3848i2, String string, Object obj) {
        kotlin.jvm.internal.s.i(string, "string");
        kotlin.jvm.internal.s.i(obj, "<unused var>");
        l(interfaceC3848i2, string);
        aVar.invoke();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 q(z30.l lVar, InterfaceC3848i2 interfaceC3848i2) {
        lVar.invoke(k(interfaceC3848i2));
        return l30.j0.f45804a;
    }
}
