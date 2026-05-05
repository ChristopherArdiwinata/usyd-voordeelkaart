package kc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.models.Label;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.ue;

/* JADX INFO: compiled from: KVFormSelect.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ae\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo4/m;", "modifier", "", "Lcom/ovolab/asw/consumer2/forms/models/Label;", "options", "", "selected", "placeholder", "sheetTitle", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "Lkotlin/Function0;", "onTooltip", "c", "(Lo4/m;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz30/l;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x2 {
    public static final void c(o4.m mVar, final List<Label> options, final String str, final String placeholder, final String str2, final z30.l<? super Label, l30.j0> onValueChange, final z30.a<l30.j0> onTooltip, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        Object next;
        kotlin.jvm.internal.s.i(options, "options");
        kotlin.jvm.internal.s.i(placeholder, "placeholder");
        kotlin.jvm.internal.s.i(onValueChange, "onValueChange");
        kotlin.jvm.internal.s.i(onTooltip, "onTooltip");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1968616790);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(options) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.X(placeholder) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.X(str2) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onValueChange) ? 131072 : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i13 |= interfaceC3901qJ.G(onTooltip) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599187 & i13) != 599186, i13 & 1)) {
            if (i14 != 0) {
                mVar2 = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(1968616790, i13, -1, "nl.kruidvat.customer.app.ui.form.KVFormSelect (KVFormSelect.kt:17)");
            }
            boolean z11 = (i13 & 896) == 256;
            Object objE = interfaceC3901qJ.E();
            if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                Iterator<T> it = options.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (kotlin.jvm.internal.s.e(((Label) next).getName(), str)) {
                            break;
                        }
                    }
                }
                objE = (Label) next;
                interfaceC3901qJ.w(objE);
            }
            Label label = (Label) objE;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.y(options, 10));
            Iterator<T> it2 = options.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Label) it2.next()).getLabel());
            }
            String label2 = label != null ? label.getLabel() : null;
            boolean zG = interfaceC3901qJ.G(options) | ((458752 & i13) == 131072);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == InterfaceC3901q.INSTANCE.a()) {
                objE2 = new z30.l() { // from class: kc0.v2
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return x2.d(options, onValueChange, (String) obj);
                    }
                };
                interfaceC3901qJ.w(objE2);
            }
            o4.m mVar3 = mVar2;
            ue.o(mVar3, arrayList, label2, placeholder, str2, (z30.l) objE2, onTooltip, interfaceC3901qJ, 3734542 & i13, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final o4.m mVar4 = mVar2;
            interfaceC3878m4M.a(new z30.p() { // from class: kc0.w2
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return x2.e(mVar4, options, str, placeholder, str2, onValueChange, onTooltip, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(List list, z30.l lVar, String label) {
        Object next;
        kotlin.jvm.internal.s.i(label, "label");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.s.e(((Label) next).getLabel(), label)) {
                break;
            }
        }
        Label label2 = (Label) next;
        if (label2 != null) {
            lVar.invoke(label2);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, List list, String str, String str2, String str3, z30.l lVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(mVar, list, str, str2, str3, lVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
