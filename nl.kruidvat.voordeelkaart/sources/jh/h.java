package jh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.adyen.checkout.googlepay.internal.ui.GooglePayFragment;
import com.adyen.checkout.ui.core.internal.ui.view.ProcessingPaymentView;
import com.adyen.threeds2.R;
import f70.o0;
import kh.GooglePayOutputData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import z30.p;

/* JADX INFO: compiled from: GooglePayView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(¨\u0006)"}, d2 = {"Ljh/h;", "Landroid/widget/FrameLayout;", "Lol/i;", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/view/LayoutInflater;Landroid/util/AttributeSet;I)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljh/f;", "delegate", "Ll30/j0;", "b", "(Ljh/f;)V", "Lf70/o0;", "coroutineScope", "c", "(Ljh/f;Lf70/o0;)V", "Lkh/c;", "outputData", "d", "(Lkh/c;)V", "Lnf/b;", "localizedContext", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lhh/b;", "a", "Lhh/b;", "binding", "Ljh/f;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h extends FrameLayout implements ol.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private hh.b binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private f delegate;

    /* JADX INFO: compiled from: GooglePayView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.googlepay.internal.ui.GooglePayView$observeDelegate$1", f = "GooglePayView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkh/c;", "it", "Ll30/j0;", "<anonymous>", "(Lkh/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<GooglePayOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f42197b;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(GooglePayOutputData googlePayOutputData, Continuation<? super j0> continuation) {
            return ((a) create(googlePayOutputData, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = h.this.new a(continuation);
            aVar.f42197b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f42196a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            h.this.d((GooglePayOutputData) this.f42197b);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        s.i(context, "context");
    }

    private final void b(f delegate) {
        GooglePayFragment googlePayFragment = (GooglePayFragment) this.binding.f35233b.getFragment();
        if (googlePayFragment != null) {
            googlePayFragment.x(delegate);
        }
    }

    private final void c(f delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new a(null)), coroutineScope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(GooglePayOutputData outputData) {
        ProcessingPaymentView processingPaymentView = this.binding.f35234c;
        s.h(processingPaymentView, "processingPaymentView");
        processingPaymentView.setVisibility(outputData.getIsLoading() ? 0 : 8);
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof f)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        f fVar = (f) delegate;
        this.delegate = fVar;
        b(fVar);
        c(fVar, coroutineScope);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
        s.i(context, "context");
    }

    public /* synthetic */ h(LayoutInflater layoutInflater, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutInflater, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LayoutInflater layoutInflater, AttributeSet attributeSet, int i11) {
        super(layoutInflater.getContext(), attributeSet, i11);
        s.i(layoutInflater, "layoutInflater");
        hh.b bVarB = hh.b.b(layoutInflater, this);
        s.h(bVarB, "inflate(...)");
        this.binding = bVarB;
    }

    public /* synthetic */ h(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context context, AttributeSet attributeSet, int i11) {
        s.i(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        s.h(layoutInflaterFrom, "from(...)");
        this(layoutInflaterFrom, attributeSet, i11);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }
}
