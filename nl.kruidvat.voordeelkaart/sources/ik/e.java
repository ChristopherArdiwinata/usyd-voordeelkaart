package ik;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import com.modiface.mfecommon.utils.h;
import f70.o0;
import hk.QRCodeOutputData;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import of.TimerData;
import of.j;
import ol.i;
import sf.b;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: SimpleQRCodeView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u00018B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u0019\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b!\u0010\u001cJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010'\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b'\u0010\u001cJ\u0017\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b-\u0010\u001cJ\u0017\u0010.\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u0019H\u0002¢\u0006\u0004\b.\u0010\u001cJ'\u00100\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020/2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\fH\u0016¢\u0006\u0004\b5\u00106R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lik/e;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "g", "(Landroid/content/Context;)V", "Lgk/b;", "delegate", "Lf70/o0;", "coroutineScope", "i", "(Lgk/b;Lf70/o0;)V", "Lhk/a;", "outputData", "l", "(Lhk/a;)V", "", Action.PAYMENT_METHOD_TYPE, "s", "(Ljava/lang/String;)V", "f", "(Ljava/lang/String;)Ljava/lang/Integer;", "r", "qrImageUrl", "t", "Lof/j;", "componentParams", "n", "(Lof/j;)V", "code", "o", "Lof/s;", "timerData", "k", "(Lof/s;)V", "qrCodeData", "j", "e", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "p", "()V", "Ldk/b;", "a", "Ldk/b;", "binding", "b", "Landroid/content/Context;", "c", "Lgk/b;", "Ljava/lang/Runnable;", "d", "Ljava/lang/Runnable;", "resetCopyButtonTextRunnable", "qr-code_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final dk.b binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private gk.b delegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Runnable resetCopyButtonTextRunnable;

    /* JADX INFO: compiled from: SimpleQRCodeView.kt */
    @f(c = "com.adyen.checkout.qrcode.internal.ui.view.SimpleQRCodeView$observeDelegate$1", f = "SimpleQRCodeView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhk/a;", "it", "Ll30/j0;", "<anonymous>", "(Lhk/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<QRCodeOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38576b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QRCodeOutputData qRCodeOutputData, Continuation<? super j0> continuation) {
            return ((b) create(qRCodeOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = e.this.new b(continuation);
            bVar.f38576b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f38575a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            e.this.l((QRCodeOutputData) this.f38576b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: SimpleQRCodeView.kt */
    @f(c = "com.adyen.checkout.qrcode.internal.ui.view.SimpleQRCodeView$observeDelegate$2", f = "SimpleQRCodeView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lof/s;", "it", "Ll30/j0;", "<anonymous>", "(Lof/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<TimerData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38579b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TimerData timerData, Continuation<? super j0> continuation) {
            return ((c) create(timerData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = e.this.new c(continuation);
            cVar.f38579b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f38578a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            e.this.k((TimerData) this.f38579b);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void e(String qrCodeData) {
        Context context = getContext();
        s.h(context, "getContext(...)");
        pf.f.a(context, "Pix Code", qrCodeData);
    }

    private final Integer f(String paymentMethodType) {
        if (s.e(paymentMethodType, "pix")) {
            return Integer.valueOf(ck.d.f13096h);
        }
        return null;
    }

    private final void g(Context localizedContext) {
        MaterialButton copyButton = this.binding.f24357b;
        s.h(copyButton, "copyButton");
        rl.m.l(copyButton, ck.e.f13102a, localizedContext, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(e this$0, nf.b delegate, View view) {
        s.i(this$0, "this$0");
        s.i(delegate, "$delegate");
        this$0.j(((gk.b) delegate).b().getQrCodeData());
    }

    private final void i(gk.b delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new b(null)), coroutineScope);
        i70.i.K(i70.i.P(delegate.o(), new c(null)), coroutineScope);
    }

    private final void j(String qrCodeData) {
        if (qrCodeData == null) {
            return;
        }
        MaterialButton materialButton = this.binding.f24357b;
        Context context = this.localizedContext;
        if (context == null) {
            s.y("localizedContext");
            context = null;
        }
        materialButton.setText(context.getString(ck.d.f13097i));
        e(qrCodeData);
        this.binding.f24357b.removeCallbacks(this.resetCopyButtonTextRunnable);
        this.binding.f24357b.postDelayed(this.resetCopyButtonTextRunnable, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(TimerData timerData) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long minutes = timeUnit.toMinutes(timerData.getMillisUntilFinished());
        long seconds = timeUnit.toSeconds(timerData.getMillisUntilFinished()) % TimeUnit.MINUTES.toSeconds(1L);
        Context context = this.localizedContext;
        Context context2 = null;
        if (context == null) {
            s.y("localizedContext");
            context = null;
        }
        String string = context.getString(ck.d.f13099k, Long.valueOf(minutes), Long.valueOf(seconds));
        s.h(string, "getString(...)");
        TextView textView = this.binding.f24361f;
        Context context3 = this.localizedContext;
        if (context3 == null) {
            s.y("localizedContext");
        } else {
            context2 = context3;
        }
        textView.setText(context2.getString(ck.d.f13100l, string));
        this.binding.f24360e.setProgress(timerData.getProgress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(QRCodeOutputData outputData) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        gk.b bVar = null;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "outputDataChanged", null);
        }
        s(outputData.getPaymentMethodType());
        r(outputData.getPaymentMethodType());
        t(outputData.getQrImageUrl());
        gk.b bVar2 = this.delegate;
        if (bVar2 == null) {
            s.y("delegate");
        } else {
            bVar = bVar2;
        }
        n(bVar.getComponentParams());
        o(outputData.getQrCodeData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(e this$0) {
        s.i(this$0, "this$0");
        MaterialButton materialButton = this$0.binding.f24357b;
        Context context = this$0.localizedContext;
        if (context == null) {
            s.y("localizedContext");
            context = null;
        }
        materialButton.setText(context.getString(ck.d.f13089a));
    }

    private final void n(j componentParams) {
        Amount amount = componentParams.getAmount();
        if (amount == null) {
            TextView textviewAmount = this.binding.f24363h;
            s.h(textviewAmount, "textviewAmount");
            textviewAmount.setVisibility(8);
        } else {
            String strB = pf.i.f61442a.b(amount, componentParams.getShopperLocale());
            TextView textviewAmount2 = this.binding.f24363h;
            s.h(textviewAmount2, "textviewAmount");
            textviewAmount2.setVisibility(0);
            this.binding.f24363h.setText(strB);
        }
    }

    private final void o(String code) {
        TextView textviewCode = this.binding.f24364i;
        s.h(textviewCode, "textviewCode");
        textviewCode.setVisibility(code == null || code.length() == 0 ? 8 : 0);
        this.binding.f24364i.setText(code);
    }

    private final void r(String paymentMethodType) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        gk.b bVar = null;
        if (companion.a().b(aVar)) {
            String name = e.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "updateLogo - " + paymentMethodType, null);
        }
        if (paymentMethodType == null || paymentMethodType.length() == 0) {
            return;
        }
        ImageView imageViewLogo = this.binding.f24358c;
        s.h(imageViewLogo, "imageViewLogo");
        gk.b bVar2 = this.delegate;
        if (bVar2 == null) {
            s.y("delegate");
        } else {
            bVar = bVar2;
        }
        ol.p.i(imageViewLogo, bVar.getComponentParams().getEnvironment(), paymentMethodType, null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
    }

    private final void s(String paymentMethodType) {
        Integer numF = f(paymentMethodType);
        if (numF != null) {
            int iIntValue = numF.intValue();
            TextView textView = this.binding.f24362g;
            Context context = this.localizedContext;
            if (context == null) {
                s.y("localizedContext");
                context = null;
            }
            textView.setText(context.getString(iIntValue));
        }
    }

    private final void t(String qrImageUrl) {
        if (qrImageUrl == null || qrImageUrl.length() == 0) {
            return;
        }
        ImageView imageViewQrcode = this.binding.f24359d;
        s.h(imageViewQrcode, "imageViewQrcode");
        ol.p.f(imageViewQrcode, qrImageUrl, null, 0, 0, 14, null);
    }

    @Override // ol.i
    public void q(final nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof gk.b)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        gk.b bVar = (gk.b) delegate;
        this.delegate = bVar;
        this.localizedContext = localizedContext;
        g(localizedContext);
        i(bVar, coroutineScope);
        this.binding.f24357b.setOnClickListener(new View.OnClickListener() { // from class: ik.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.h(this.f38567a, delegate, view);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ e(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        dk.b bVarB = dk.b.b(LayoutInflater.from(context), this);
        s.h(bVarB, "inflate(...)");
        this.binding = bVarB;
        this.resetCopyButtonTextRunnable = new Runnable() { // from class: ik.d
            @Override // java.lang.Runnable
            public final void run() {
                e.m(this.f38569a);
            }
        };
        setOrientation(1);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }
}
