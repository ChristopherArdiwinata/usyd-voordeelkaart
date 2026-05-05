package kotlin;

import aa0.f;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import java.util.Map;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.Tooltip;
import kotlin.collections.r0;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.z;
import l6.i;
import o4.m;
import t2.e3;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: wa0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AccountPersonalInfoSection.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0085\u0001\u0010\u0012\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u00072\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "fields", "", OTUXParamsKeys.OT_UX_TITLE, "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "errors", "", "", "updatedData", "Lkotlin/Function2;", "Ll30/j0;", "onValueChange", "Lkotlin/Function0;", "onSuggestAddress", "Lkotlin/Function1;", "Ltb0/kh;", "onTooltip", "c", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Lz30/p;Lz30/a;Lz30/l;Lz3/q;I)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3611n {
    public static final void c(final List<Field> fields, final String str, final List<FormError> errors, final Map<String, Object> updatedData, final p<? super Field, Object, j0> onValueChange, final a<j0> onSuggestAddress, final l<? super Tooltip, j0> onTooltip, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        s.i(fields, "fields");
        s.i(errors, "errors");
        s.i(updatedData, "updatedData");
        s.i(onValueChange, "onValueChange");
        s.i(onSuggestAddress, "onSuggestAddress");
        s.i(onTooltip, "onTooltip");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-2024705806);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(fields) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(errors) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(updatedData) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onValueChange) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onSuggestAddress) ? 131072 : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onTooltip) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i12) != 599186, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2024705806, i12, -1, "nl.kruidvat.customer.app.ui.account.details.personal.AccountPersonalInfoSection (AccountPersonalInfoSection.kt:22)");
            }
            Map mapL = r0.l(z.a("line2", Float.valueOf(0.6f)), z.a("pobox", Float.valueOf(0.35f)));
            m mVarN = e3.n(m.INSTANCE, i.j(16));
            boolean z11 = (i12 & 458752) == 131072;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: wa0.l
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3611n.d(onSuggestAddress, (Field) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            int i13 = i12 << 9;
            interfaceC3901q2 = interfaceC3901qJ;
            kc0.j0.y(fields, mVarN, str, null, null, errors, updatedData, mapL, null, null, null, null, null, onTooltip, onValueChange, null, (l) objE, interfaceC3901q2, (458752 & i13) | (i12 & 14) | 12582960 | ((i12 << 3) & 896) | (3670016 & i13), ((i12 >> 9) & 7168) | (i12 & 57344), 40728);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: wa0.m
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3611n.e(fields, str, errors, updatedData, onValueChange, onSuggestAddress, onTooltip, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(a aVar, Field field) {
        s.i(field, "field");
        if (f.f1293a.d() && (s.e(field.getName(), "postalCode") || s.e(field.getName(), "line2"))) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(List list, String str, List list2, Map map, p pVar, a aVar, l lVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        c(list, str, list2, map, pVar, aVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }
}
