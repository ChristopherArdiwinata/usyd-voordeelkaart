package com.adyen.checkout.dropin.internal.ui;

import androidx.view.d1;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.dropin.internal.ui.d;
import com.adyen.checkout.dropin.internal.ui.y;
import com.adyen.threeds2.R;
import df.l;
import i70.b0;
import i70.r0;
import jg.PreselectedStoredState;
import kg.DropInParams;
import kotlin.Metadata;

/* JADX INFO: compiled from: PreselectedStoredPaymentViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u00020\u00112\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u0013J\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020.0'8\u0006¢\u0006\f\n\u0004\b2\u0010)\u001a\u0004\b3\u0010+R\u001c\u00107\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/a0;", "Landroidx/lifecycle/d1;", "Ldf/l;", "Ldf/o;", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "Lkg/d;", "dropInParams", "<init>", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;Lkg/d;)V", "Ljg/p0;", "v", "()Ljg/p0;", "state", "Lcom/adyen/checkout/dropin/internal/ui/d;", "t", "(Ldf/o;)Lcom/adyen/checkout/dropin/internal/ui/d;", "Ll30/j0;", "p", "(Ldf/o;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "a", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "Ldf/m;", "componentError", "b", "(Ldf/m;)V", "j", "y", "()V", "z", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "c", "Lkg/d;", "Li70/b0;", "d", "Li70/b0;", "_uiStateFlow", "Li70/g;", "e", "Li70/g;", "w", "()Li70/g;", "uiStateFlow", "Lh70/g;", "Lcom/adyen/checkout/dropin/internal/ui/y;", "f", "Lh70/g;", "eventsChannel", "g", "u", "eventsFlow", "h", "Ldf/o;", "componentState", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 extends d1 implements df.l<df.o<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final StoredPaymentMethod storedPaymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final DropInParams dropInParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final b0<PreselectedStoredState> _uiStateFlow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.g<PreselectedStoredState> uiStateFlow;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final h70.g<y> eventsChannel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i70.g<y> eventsFlow;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private df.o<?> componentState;

    public a0(StoredPaymentMethod storedPaymentMethod, DropInParams dropInParams) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        kotlin.jvm.internal.s.i(dropInParams, "dropInParams");
        this.storedPaymentMethod = storedPaymentMethod;
        this.dropInParams = dropInParams;
        b0<PreselectedStoredState> b0VarA = r0.a(v());
        this._uiStateFlow = b0VarA;
        this.uiStateFlow = b0VarA;
        h70.g<y> gVarA = pf.c.a();
        this.eventsChannel = gVarA;
        this.eventsFlow = i70.i.S(gVarA);
    }

    private final d t(df.o<?> state) {
        return !state.getIsInputValid() ? new d.ContinueButton(0, 1, null) : new d.PayButton(this.dropInParams.getAmount(), this.dropInParams.getShopperLocale());
    }

    private final PreselectedStoredState v() {
        return new PreselectedStoredState(lg.c.b(this.storedPaymentMethod, this.dropInParams.getIsRemovingStoredPaymentMethodsEnabled(), this.dropInParams.getEnvironment()), new d.ContinueButton(0, 1, null));
    }

    @Override // df.l
    public void a(ActionComponentData actionComponentData) {
        kotlin.jvm.internal.s.i(actionComponentData, "actionComponentData");
        throw new IllegalStateException("This event should not be used in drop-in");
    }

    @Override // df.l
    public void b(df.m componentError) {
        kotlin.jvm.internal.s.i(componentError, "componentError");
        this.eventsChannel.a(new y.ShowError(componentError));
    }

    @Override // df.l
    public void c(String str, sf.f fVar) {
        l.a.a(this, str, fVar);
    }

    @Override // df.l
    public void j(df.o<?> state) {
        kotlin.jvm.internal.s.i(state, "state");
        this.componentState = state;
        this._uiStateFlow.a(PreselectedStoredState.b(this._uiStateFlow.getValue(), null, t(state), 1, null));
    }

    @Override // df.l
    public void p(df.o<?> state) {
        kotlin.jvm.internal.s.i(state, "state");
    }

    public final i70.g<y> u() {
        return this.eventsFlow;
    }

    public final i70.g<PreselectedStoredState> w() {
        return this.uiStateFlow;
    }

    public final void y() {
        df.o<?> oVar = this.componentState;
        if (oVar == null) {
            return;
        }
        if (!oVar.getIsInputValid()) {
            this.eventsChannel.a(y.d.f13775a);
            return;
        }
        if (!oVar.isValid()) {
            this._uiStateFlow.a(PreselectedStoredState.b(this._uiStateFlow.getValue(), null, d.b.f13609a, 1, null));
            return;
        }
        h70.g<y> gVar = this.eventsChannel;
        String name = this.storedPaymentMethod.getName();
        if (name == null) {
            name = "";
        }
        gVar.a(new y.ShowConfirmationPopup(name, this._uiStateFlow.getValue().getStoredPaymentMethodModel()));
    }

    public final void z() {
        df.o<?> oVar = this.componentState;
        if (oVar == null) {
            return;
        }
        this.eventsChannel.a(new y.RequestPaymentsCall(oVar));
    }
}
