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
import com.adyen.checkout.ui.core.internal.ui.LogoSize;
import com.adyen.threeds2.R;
import com.google.android.material.button.MaterialButton;
import com.modiface.mfecommon.utils.h;
import f70.o0;
import hk.QRCodeOutputData;
import hk.c;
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

/* JADX INFO: compiled from: FullQRCodeView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00020\f2\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b%\u0010#J\u0017\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J'\u0010/\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020.2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u00105R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lik/b;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "f", "(Landroid/content/Context;)V", "Lgk/b;", "delegate", "Lf70/o0;", "coroutineScope", "h", "(Lgk/b;Lf70/o0;)V", "Lhk/a;", "outputData", "j", "(Lhk/a;)V", "Lof/j;", "componentParams", "k", "(Lof/j;)V", "messageTextResource", "m", "(Ljava/lang/Integer;)V", "", Action.PAYMENT_METHOD_TYPE, "l", "(Ljava/lang/String;)V", "qrImageUrl", "n", "Lof/s;", "timerData", "i", "(Lof/s;)V", "Lhk/c;", "event", "e", "(Lhk/c;)V", "Lnf/b;", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "p", "()V", "Ldk/a;", "a", "Ldk/a;", "binding", "b", "Landroid/content/Context;", "c", "Lgk/b;", "qr-code_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final dk.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private gk.b delegate;

    /* JADX INFO: compiled from: FullQRCodeView.kt */
    @f(c = "com.adyen.checkout.qrcode.internal.ui.view.FullQRCodeView$observeDelegate$1", f = "FullQRCodeView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhk/a;", "it", "Ll30/j0;", "<anonymous>", "(Lhk/a;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<QRCodeOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38559b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QRCodeOutputData qRCodeOutputData, Continuation<? super j0> continuation) {
            return ((a) create(qRCodeOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = b.this.new a(continuation);
            aVar.f38559b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f38558a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b.this.j((QRCodeOutputData) this.f38559b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ik.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FullQRCodeView.kt */
    @f(c = "com.adyen.checkout.qrcode.internal.ui.view.FullQRCodeView$observeDelegate$2", f = "FullQRCodeView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lof/s;", "it", "Ll30/j0;", "<anonymous>", "(Lof/s;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0553b extends m implements p<TimerData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38562b;

        C0553b(Continuation<? super C0553b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TimerData timerData, Continuation<? super j0> continuation) {
            return ((C0553b) create(timerData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0553b c0553b = b.this.new C0553b(continuation);
            c0553b.f38562b = obj;
            return c0553b;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f38561a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b.this.i((TimerData) this.f38562b);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: FullQRCodeView.kt */
    @f(c = "com.adyen.checkout.qrcode.internal.ui.view.FullQRCodeView$observeDelegate$3", f = "FullQRCodeView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lhk/c;", "it", "Ll30/j0;", "<anonymous>", "(Lhk/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<hk.c, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f38565b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(hk.c cVar, Continuation<? super j0> continuation) {
            return ((c) create(cVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = b.this.new c(continuation);
            cVar.f38565b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f38564a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            b.this.e((hk.c) this.f38565b);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(hk.c event) {
        if (s.e(event, c.a.C0498c.f35321a)) {
            Context context = getContext();
            s.h(context, "getContext(...)");
            Context context2 = this.localizedContext;
            if (context2 == null) {
                s.y("localizedContext");
                context2 = null;
            }
            String string = context2.getString(ck.d.f13091c);
            s.h(string, "getString(...)");
            pf.f.d(context, string, 0, 2, null);
            return;
        }
        if (s.e(event, c.a.b.f35320a)) {
            Context context3 = getContext();
            s.h(context3, "getContext(...)");
            Context context4 = this.localizedContext;
            if (context4 == null) {
                s.y("localizedContext");
                context4 = null;
            }
            String string2 = context4.getString(ck.d.f13095g);
            s.h(string2, "getString(...)");
            pf.f.d(context3, string2, 0, 2, null);
            return;
        }
        if (event instanceof c.a.Failure) {
            Context context5 = getContext();
            s.h(context5, "getContext(...)");
            Context context6 = this.localizedContext;
            if (context6 == null) {
                s.y("localizedContext");
                context6 = null;
            }
            String string3 = context6.getString(ck.d.f13090b);
            s.h(string3, "getString(...)");
            pf.f.d(context5, string3, 0, 2, null);
            sf.a aVar = sf.a.ERROR;
            Throwable throwable = ((c.a.Failure) event).getThrowable();
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = b.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "download file failed", throwable);
            }
        }
    }

    private final void f(Context localizedContext) {
        MaterialButton buttonSaveImage = this.binding.f24349b;
        s.h(buttonSaveImage, "buttonSaveImage");
        rl.m.l(buttonSaveImage, ck.e.f13103b, localizedContext, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(nf.b delegate, b this$0, View view) {
        s.i(delegate, "$delegate");
        s.i(this$0, "this$0");
        Context context = this$0.getContext();
        s.h(context, "getContext(...)");
        ((gk.b) delegate).P(context);
    }

    private final void h(gk.b delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new a(null)), coroutineScope);
        i70.i.K(i70.i.P(delegate.o(), new C0553b(null)), coroutineScope);
        i70.i.K(i70.i.P(delegate.m(), new c(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(TimerData timerData) {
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
        TextView textView = this.binding.f24353f;
        Context context3 = this.localizedContext;
        if (context3 == null) {
            s.y("localizedContext");
        } else {
            context2 = context3;
        }
        textView.setText(context2.getString(ck.d.f13094f, string));
        this.binding.f24352e.setProgress(timerData.getProgress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(QRCodeOutputData outputData) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        gk.b bVar = null;
        if (companion.a().b(aVar)) {
            String name = b.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "outputDataChanged", null);
        }
        m(outputData.getMessageTextResource());
        l(outputData.getPaymentMethodType());
        n(outputData.getQrImageUrl());
        gk.b bVar2 = this.delegate;
        if (bVar2 == null) {
            s.y("delegate");
        } else {
            bVar = bVar2;
        }
        k(bVar.getComponentParams());
    }

    private final void k(j componentParams) {
        Amount amount = componentParams.getAmount();
        if (amount == null) {
            TextView textviewAmount = this.binding.f24355h;
            s.h(textviewAmount, "textviewAmount");
            textviewAmount.setVisibility(8);
        } else {
            String strB = pf.i.f61442a.b(amount, componentParams.getShopperLocale());
            TextView textviewAmount2 = this.binding.f24355h;
            s.h(textviewAmount2, "textviewAmount");
            textviewAmount2.setVisibility(0);
            this.binding.f24355h.setText(strB);
        }
    }

    private final void l(String paymentMethodType) {
        if (paymentMethodType == null || paymentMethodType.length() == 0) {
            return;
        }
        ImageView imageViewLogo = this.binding.f24350c;
        s.h(imageViewLogo, "imageViewLogo");
        gk.b bVar = this.delegate;
        if (bVar == null) {
            s.y("delegate");
            bVar = null;
        }
        ol.p.i(imageViewLogo, bVar.getComponentParams().getEnvironment(), paymentMethodType, null, LogoSize.LARGE, null, 0, 0, R.styleable.AppCompatTheme_viewInflaterClass, null);
    }

    private final void m(Integer messageTextResource) {
        if (messageTextResource == null) {
            return;
        }
        TextView textView = this.binding.f24354g;
        Context context = this.localizedContext;
        if (context == null) {
            s.y("localizedContext");
            context = null;
        }
        textView.setText(context.getString(messageTextResource.intValue()));
    }

    private final void n(String qrImageUrl) {
        if (qrImageUrl == null || qrImageUrl.length() == 0) {
            return;
        }
        ImageView imageViewQrcode = this.binding.f24351d;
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
        this.localizedContext = localizedContext;
        f(localizedContext);
        gk.b bVar = (gk.b) delegate;
        this.delegate = bVar;
        h(bVar, coroutineScope);
        this.binding.f24349b.setOnClickListener(new View.OnClickListener() { // from class: ik.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.g(delegate, this, view);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ b(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        dk.a aVarB = dk.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(kl.d.f44801b);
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
