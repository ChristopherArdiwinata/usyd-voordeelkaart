package qd;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.paymentmethod.BlikPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.MBWayPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayToPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import f70.o0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ld.d;
import ld.e;
import od.b;
import ol.i;
import pd.AwaitOutputData;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: AwaitView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010!\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010-¨\u0006."}, d2 = {"Lqd/a;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "c", "(Landroid/content/Context;)V", "Lod/b;", "delegate", "Lf70/o0;", "coroutineScope", "d", "(Lod/b;Lf70/o0;)V", "Lpd/a;", "outputData", "e", "(Lpd/a;)V", "", Action.PAYMENT_METHOD_TYPE, "g", "(Ljava/lang/String;)V", "f", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lmd/a;", "a", "Lmd/a;", "binding", "Landroid/content/Context;", "Lod/b;", "await_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final md.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b delegate;

    /* JADX INFO: renamed from: qd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AwaitView.kt */
    @f(c = "com.adyen.checkout.await.internal.ui.view.AwaitView$observeDelegate$1", f = "AwaitView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpd/a;", "it", "Ll30/j0;", "<anonymous>", "(Lpd/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0976a extends m implements p<AwaitOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f62749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f62750b;

        C0976a(Continuation<? super C0976a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AwaitOutputData awaitOutputData, Continuation<? super j0> continuation) {
            return ((C0976a) create(awaitOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0976a c0976a = a.this.new C0976a(continuation);
            c0976a.f62750b = obj;
            return c0976a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f62749a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            a.this.e((AwaitOutputData) this.f62750b);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Integer b(String paymentMethodType) {
        if (paymentMethodType == null) {
            return null;
        }
        switch (paymentMethodType.hashCode()) {
            case -2116042983:
                if (paymentMethodType.equals("upi_collect")) {
                    return Integer.valueOf(d.f48037d);
                }
                return null;
            case 3026668:
                if (paymentMethodType.equals(BlikPaymentMethod.PAYMENT_METHOD_TYPE)) {
                    return Integer.valueOf(d.f48034a);
                }
                return null;
            case 103700794:
                if (paymentMethodType.equals(MBWayPaymentMethod.PAYMENT_METHOD_TYPE)) {
                    return Integer.valueOf(d.f48035b);
                }
                return null;
            case 106444067:
                if (paymentMethodType.equals(PayToPaymentMethod.PAYMENT_METHOD_TYPE)) {
                    return Integer.valueOf(d.f48036c);
                }
                return null;
            default:
                return null;
        }
    }

    private final void c(Context localizedContext) {
        TextView textViewWaitingConfirmation = this.binding.f49720d;
        s.h(textViewWaitingConfirmation, "textViewWaitingConfirmation");
        rl.m.l(textViewWaitingConfirmation, e.f48038a, localizedContext, false, 4, null);
    }

    private final void d(b delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new C0976a(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(AwaitOutputData outputData) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "outputDataChanged", null);
        }
        g(outputData.getPaymentMethodType());
        f(outputData.getPaymentMethodType());
    }

    private final void f(String paymentMethodType) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        od.b bVar = null;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "updateLogo - " + paymentMethodType, null);
        }
        if (paymentMethodType != null) {
            ImageView imageViewLogo = this.binding.f49718b;
            s.h(imageViewLogo, "imageViewLogo");
            od.b bVar2 = this.delegate;
            if (bVar2 == null) {
                s.y("delegate");
            } else {
                bVar = bVar2;
            }
            ol.p.i(imageViewLogo, bVar.getComponentParams().getEnvironment(), paymentMethodType, null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
        }
    }

    private final void g(String paymentMethodType) {
        Integer numB = b(paymentMethodType);
        if (numB != null) {
            int iIntValue = numB.intValue();
            TextView textView = this.binding.f49719c;
            Context context = this.localizedContext;
            if (context == null) {
                s.y("localizedContext");
                context = null;
            }
            textView.setText(context.getString(iIntValue));
        }
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof od.b)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        od.b bVar = (od.b) delegate;
        this.delegate = bVar;
        this.localizedContext = localizedContext;
        c(localizedContext);
        d(bVar, coroutineScope);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ a(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        md.a aVarB = md.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44800a);
        setPadding(dimension, dimension, dimension, dimension);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }
}
