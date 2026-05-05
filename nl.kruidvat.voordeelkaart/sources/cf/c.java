package cf;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SwitchCompat;
import bf.CashAppPayComponentParams;
import bf.CashAppPayInputData;
import com.adyen.threeds2.R;
import f70.o0;
import kl.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import of.j;
import ol.i;
import rl.m;
import xe.h;
import z30.l;

/* JADX INFO: compiled from: CashAppPayView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0012\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010 ¨\u0006!"}, d2 = {"Lcf/c;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "b", "(Landroid/content/Context;)V", "c", "()V", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Lye/b;", "a", "Lye/b;", "binding", "Laf/c;", "Laf/c;", "cashapppay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ye.b binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private af.c delegate;

    /* JADX INFO: compiled from: CashAppPayView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbf/d;", "Ll30/j0;", "a", "(Lbf/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<CashAppPayInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12946b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11) {
            super(1);
            this.f12946b = z11;
        }

        public final void a(CashAppPayInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.d(this.f12946b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(CashAppPayInputData cashAppPayInputData) {
            a(cashAppPayInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void b(Context localizedContext) {
        SwitchCompat switchStorePaymentMethod = this.binding.f90747b;
        s.h(switchStorePaymentMethod, "switchStorePaymentMethod");
        m.l(switchStorePaymentMethod, h.f87343a, localizedContext, false, 4, null);
    }

    private final void c() {
        SwitchCompat switchStorePaymentMethod = this.binding.f90747b;
        s.h(switchStorePaymentMethod, "switchStorePaymentMethod");
        af.c cVar = this.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        j jVarE = cVar.e();
        s.g(jVarE, "null cannot be cast to non-null type com.adyen.checkout.cashapppay.internal.ui.model.CashAppPayComponentParams");
        switchStorePaymentMethod.setVisibility(((CashAppPayComponentParams) jVarE).getShowStorePaymentField() ? 0 : 8);
        this.binding.f90747b.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: cf.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                c.d(this.f12943a, compoundButton, z11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c this$0, CompoundButton compoundButton, boolean z11) {
        s.i(this$0, "this$0");
        af.c cVar = this$0.delegate;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        cVar.a(new a(z11));
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof af.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        this.delegate = (af.c) delegate;
        b(localizedContext);
        c();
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
        ye.b bVarB = ye.b.b(LayoutInflater.from(context), this);
        s.h(bVarB, "inflate(...)");
        this.binding = bVarB;
        setOrientation(1);
        int dimension = (int) getResources().getDimension(d.f44801b);
        setPadding(dimension, dimension, dimension, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }
}
