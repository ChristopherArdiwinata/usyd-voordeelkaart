package lh;

import android.app.Application;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import df.k;
import kh.GooglePayComponentParams;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import sf.b;
import sr.j;
import tr.m;
import tr.v;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: GooglePayAvailabilityCheck.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Llh/e;", "", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lkh/a;", "componentParams", "Ldf/k;", "callback", "Ll30/j0;", "d", "(Lcom/adyen/checkout/components/core/PaymentMethod;Lkh/a;Ldf/k;)V", "a", "Landroid/app/Application;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: compiled from: GooglePayAvailabilityCheck.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "result", "Ll30/j0;", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<Boolean, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f48392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ PaymentMethod f48393c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, PaymentMethod paymentMethod) {
            super(1);
            this.f48392b = kVar;
            this.f48393c = paymentMethod;
        }

        public final void a(Boolean bool) {
            this.f48392b.g(s.e(bool, Boolean.TRUE), this.f48393c);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Boolean bool) {
            a(bool);
            return j0.f45804a;
        }
    }

    public e(Application application) {
        s.i(application, "application");
        this.application = application;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(l tmp0, Object obj) {
        s.i(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(e this$0, k callback, PaymentMethod paymentMethod) {
        s.i(this$0, "this$0");
        s.i(callback, "$callback");
        s.i(paymentMethod, "$paymentMethod");
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = this$0.getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "GooglePay readyToPay task is cancelled.", null);
        }
        callback.g(false, paymentMethod);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(e this$0, k callback, PaymentMethod paymentMethod, Exception it) {
        s.i(this$0, "this$0");
        s.i(callback, "$callback");
        s.i(paymentMethod, "$paymentMethod");
        s.i(it, "it");
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = this$0.getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "GooglePay readyToPay task is failed.", it);
        }
        callback.g(false, paymentMethod);
    }

    public final void d(final PaymentMethod paymentMethod, GooglePayComponentParams componentParams, final k callback) {
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(callback, "callback");
        if (com.google.android.gms.common.a.n().g(this.application) != 0) {
            callback.g(false, paymentMethod);
            return;
        }
        Application application = this.application;
        f fVar = f.f48394a;
        m mVarA = v.a(application, fVar.l(componentParams));
        s.h(mVarA, "getPaymentsClient(...)");
        j<Boolean> jVarX = mVarA.x(fVar.f(componentParams));
        s.h(jVarX, "isReadyToPay(...)");
        final a aVar = new a(callback, paymentMethod);
        jVarX.h(new sr.g() { // from class: lh.b
            @Override // sr.g
            public final void a(Object obj) {
                e.e(aVar, obj);
            }
        });
        jVarX.b(new sr.d() { // from class: lh.c
            @Override // sr.d
            public final void b() {
                e.f(this.f48385a, callback, paymentMethod);
            }
        });
        jVarX.f(new sr.f() { // from class: lh.d
            @Override // sr.f
            public final void d(Exception exc) {
                e.g(this.f48388a, callback, paymentMethod, exc);
            }
        });
    }
}
