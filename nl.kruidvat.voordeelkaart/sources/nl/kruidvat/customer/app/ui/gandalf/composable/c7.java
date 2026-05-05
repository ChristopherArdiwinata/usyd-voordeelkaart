package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfTitleComponent;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: TitleComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aS\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfTitleComponent;", "component", "Ll30/j0;", "d", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfTitleComponent;Lz3/q;II)V", "", OTUXParamsKeys.OT_UX_TITLE, "subtitle", "Lv4/r1;", "titleColor", "subtitleColor", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "f", "(Lo4/m;Ljava/lang/String;Ljava/lang/String;Lv4/r1;Lv4/r1;Lv4/r1;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c7 {
    public static final void d(final o4.m mVar, final GandalfTitleComponent component, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        kotlin.jvm.internal.s.i(component, "component");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1502457106);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i13 & 19) != 18, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1502457106, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.TitleComposable (TitleComposable.kt:25)");
            }
            int i15 = i13 & 14;
            o4.m mVar2 = mVar;
            f(mVar2, component.getTitle(), component.getParagraph(), null, null, null, interfaceC3901qJ, i15, 56);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar = mVar2;
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.z6
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return c7.e(mVar, component, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, GandalfTitleComponent gandalfTitleComponent, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, gandalfTitleComponent, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(o4.m r64, final java.lang.String r65, java.lang.String r66, v4.r1 r67, v4.r1 r68, v4.r1 r69, kotlin.InterfaceC3901q r70, final int r71, final int r72) {
        /*
            Method dump skipped, instruction units count: 743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.c7.f(o4.m, java.lang.String, java.lang.String, v4.r1, v4.r1, v4.r1, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(u5.i0 semantics) {
        kotlin.jvm.internal.s.i(semantics, "$this$semantics");
        u5.g0.r(semantics);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(o4.m mVar, String str, String str2, v4.r1 r1Var, v4.r1 r1Var2, v4.r1 r1Var3, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, str, str2, r1Var, r1Var2, r1Var3, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
