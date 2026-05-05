package ef;

import com.adyen.checkout.components.core.paymentmethod.PaymentMethodDetails;
import com.adyen.threeds2.R;
import ef.b;
import ef.s;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: ActionComponentEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00050\u0003\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000*\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "T", "Lkotlin/Function1;", "Lef/s;", "Ll30/j0;", "Lef/b;", "a", "(Lz30/l;)Lz30/l;", "components-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: ActionComponentEvent.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0010\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ldf/o;", "Lcom/adyen/checkout/components/core/paymentmethod/PaymentMethodDetails;", "T", "Lef/b;", "actionComponentEvent", "Ll30/j0;", "a", "(Lef/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<b, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<s<T>, j0> f26322b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z30.l<? super s<T>, j0> lVar) {
            super(1);
            this.f26322b = lVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void a(b actionComponentEvent) {
            kotlin.jvm.internal.s.i(actionComponentEvent, "actionComponentEvent");
            if (actionComponentEvent instanceof b.a) {
                this.f26322b.invoke(new s.a(((b.a) actionComponentEvent).getData()));
                return;
            }
            if (actionComponentEvent instanceof b.C0375b) {
                this.f26322b.invoke(new s.b(((b.C0375b) actionComponentEvent).getError()));
            } else if (actionComponentEvent instanceof b.c) {
                b.c cVar = (b.c) actionComponentEvent;
                this.f26322b.invoke(new s.c(cVar.getRequiredPermission(), cVar.getPermissionCallback()));
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(b bVar) {
            a(bVar);
            return j0.f45804a;
        }
    }

    public static final <T extends df.o<? extends PaymentMethodDetails>> z30.l<b, j0> a(z30.l<? super s<T>, j0> lVar) {
        kotlin.jvm.internal.s.i(lVar, "<this>");
        return new a(lVar);
    }
}
