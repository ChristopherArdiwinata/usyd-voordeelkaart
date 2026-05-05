package cb0;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Step;
import java.util.ArrayList;
import java.util.List;
import kc0.FormStepUIState;
import kc0.a1;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.Tooltip;
import l30.j0;

/* JADX INFO: compiled from: BabyClubJoinChildInfoScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aO\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u0013²\u0006\u0012\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", OTUXParamsKeys.OT_UX_TITLE, "Lkc0/a1;", "formStepUseCase", "Lkotlin/Function1;", "Ltb0/kh;", "Ll30/j0;", "onTooltip", "Lkotlin/Function0;", "onSubmitted", "h", "(Lo4/m;Ljava/lang/String;Lkc0/a1;Lz30/l;Lz30/a;Lz3/q;II)V", "", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "fields", "", "showLoading", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    /* JADX WARN: Removed duplicated region for block: B:122:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(o4.m r100, final java.lang.String r101, final kc0.a1 r102, z30.l<? super kotlin.Tooltip, l30.j0> r103, final z30.a<l30.j0> r104, kotlin.InterfaceC3901q r105, final int r106, final int r107) {
        /*
            Method dump skipped, instruction units count: 1178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cb0.r.h(o4.m, java.lang.String, kc0.a1, z30.l, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(Tooltip it) {
        kotlin.jvm.internal.s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(o4.m mVar, String str, a1 a1Var, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, str, a1Var, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List k(InterfaceC3928t5 interfaceC3928t5) {
        ArrayList arrayList;
        List<Field> fields;
        Step stepC = ((FormStepUIState) interfaceC3928t5.getValue()).c();
        if (stepC == null || (fields = stepC.getFields()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : fields) {
                Field field = (Field) obj;
                if (kotlin.jvm.internal.s.e(field.getName(), "gender") || kotlin.jvm.internal.s.e(field.getName(), EContextPaymentMethod.FIRST_NAME)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList == null ? kotlin.collections.u.n() : arrayList;
    }

    private static final List<Field> l(InterfaceC3928t5<? extends List<Field>> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    private static final boolean m(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    private static final void n(InterfaceC3848i2<Boolean> interfaceC3848i2, boolean z11) {
        interfaceC3848i2.setValue(Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(a1 a1Var, Field key, Object value) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(value, "value");
        a1Var.y(key, value);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(a1 a1Var, final InterfaceC3848i2 interfaceC3848i2, final z30.a aVar) {
        n(interfaceC3848i2, true);
        a1Var.B(true, new z30.l() { // from class: cb0.q
            @Override // z30.l
            public final Object invoke(Object obj) {
                return r.q(aVar, interfaceC3848i2, ((Boolean) obj).booleanValue());
            }
        });
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(z30.a aVar, InterfaceC3848i2 interfaceC3848i2, boolean z11) {
        if (z11) {
            aVar.invoke();
        } else {
            n(interfaceC3848i2, false);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(o4.m mVar, String str, a1 a1Var, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        h(mVar, str, a1Var, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
