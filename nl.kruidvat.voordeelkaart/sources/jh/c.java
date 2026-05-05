package jh;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.adyen.threeds2.R;
import com.google.android.gms.wallet.button.ButtonOptions;
import com.google.android.gms.wallet.button.PayButton;
import f70.o0;
import gh.GooglePayButtonStyling;
import gh.n;
import kh.GooglePayOutputData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ql.y;
import z30.p;

/* JADX INFO: compiled from: GooglePayButtonView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010)R\u0016\u0010-\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u0016\u00101\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00100¨\u00062"}, d2 = {"Ljh/c;", "Lql/y;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljh/f;", "delegate", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "f", "(Ljh/f;Lf70/o0;)V", "Lgh/f;", "d", "(I)Lgh/f;", "Lgh/e;", "c", "(I)Lgh/e;", "e", "(I)Ljava/lang/Integer;", "Lol/g;", "a", "(Lol/g;Lf70/o0;)V", "", "enabled", "setEnabled", "(Z)V", "Landroid/view/View$OnClickListener;", "listener", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "text", "setText", "(Ljava/lang/String;)V", "Lhh/c;", "Lhh/c;", "binding", "b", "Lgh/f;", "styledButtonType", "Lgh/e;", "styledButtonTheme", "Ljava/lang/Integer;", "styledCornerRadius", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final hh.c binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final gh.f styledButtonType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final gh.e styledButtonTheme;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Integer styledCornerRadius;

    /* JADX INFO: compiled from: GooglePayButtonView.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.googlepay.internal.ui.GooglePayButtonView$observeDelegate$1", f = "GooglePayButtonView.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkh/c;", "it", "Ll30/j0;", "<anonymous>", "(Lkh/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends m implements p<GooglePayOutputData, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f42188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f42189b;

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
            a aVar = c.this.new a(continuation);
            aVar.f42189b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f42188a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            GooglePayOutputData googlePayOutputData = (GooglePayOutputData) this.f42189b;
            PayButton payButton = c.this.binding.f35236b;
            s.h(payButton, "payButton");
            payButton.setVisibility(googlePayOutputData.getIsButtonVisible() ? 0 : 8);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final gh.e c(int i11) {
        if (i11 == 0) {
            return gh.e.LIGHT;
        }
        if (i11 != 1) {
            return null;
        }
        return gh.e.DARK;
    }

    private final gh.f d(int i11) {
        switch (i11) {
            case 0:
                return gh.f.BUY;
            case 1:
                return gh.f.BOOK;
            case 2:
                return gh.f.CHECKOUT;
            case 3:
                return gh.f.DONATE;
            case 4:
                return gh.f.ORDER;
            case 5:
                return gh.f.PAY;
            case 6:
                return gh.f.SUBSCRIBE;
            case 7:
                return gh.f.PLAIN;
            default:
                return null;
        }
    }

    private final Integer e(int i11) {
        if (i11 == -1) {
            return null;
        }
        return Integer.valueOf(i11);
    }

    private final void f(f delegate, o0 coroutineScope) {
        i70.i.K(i70.i.P(delegate.c(), new a(null)), coroutineScope);
    }

    @Override // ql.y
    public void a(ol.g delegate, o0 coroutineScope) {
        gh.f buttonType;
        gh.e buttonTheme;
        Integer cornerRadius;
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        if (!(delegate instanceof f)) {
            throw new IllegalStateException("Check failed.");
        }
        f fVar = (f) delegate;
        f(fVar, coroutineScope);
        GooglePayButtonStyling googlePayButtonStylingO = fVar.getComponentParams().getGooglePayButtonStyling();
        if (googlePayButtonStylingO == null || (buttonType = googlePayButtonStylingO.getButtonType()) == null) {
            buttonType = this.styledButtonType;
        }
        if (googlePayButtonStylingO == null || (buttonTheme = googlePayButtonStylingO.getButtonTheme()) == null) {
            buttonTheme = this.styledButtonTheme;
        }
        Integer numValueOf = (googlePayButtonStylingO == null || (cornerRadius = googlePayButtonStylingO.getCornerRadius()) == null) ? this.styledCornerRadius : Integer.valueOf((int) (cornerRadius.intValue() * Resources.getSystem().getDisplayMetrics().density));
        PayButton payButton = this.binding.f35236b;
        ButtonOptions.a aVarY = ButtonOptions.y();
        if (buttonType != null) {
            aVarY.d(buttonType.getValue());
        }
        if (buttonTheme != null) {
            aVarY.c(buttonTheme.getValue());
        }
        if (numValueOf != null) {
            aVarY.e(numValueOf.intValue());
        }
        aVarY.b(fVar.O().getAllowedPaymentMethods());
        payButton.a(aVarY.a());
    }

    @Override // ql.y, android.view.View
    public void setEnabled(boolean enabled) {
        this.binding.f35236b.setEnabled(enabled);
    }

    @Override // ql.y, android.view.View
    public void setOnClickListener(View.OnClickListener listener) {
        this.binding.f35236b.setOnClickListener(listener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ c(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        hh.c cVarB = hh.c.b(LayoutInflater.from(context), this);
        s.h(cVarB, "inflate(...)");
        this.binding = cVarB;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, n.f32433a, i11, gh.m.f32432a);
        s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.styledButtonType = d(typedArrayObtainStyledAttributes.getInt(n.f32436d, -1));
        this.styledButtonTheme = c(typedArrayObtainStyledAttributes.getInt(n.f32435c, -1));
        this.styledCornerRadius = e(typedArrayObtainStyledAttributes.getDimensionPixelSize(n.f32434b, -1));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // ql.y
    public void setText(String text) {
    }
}
