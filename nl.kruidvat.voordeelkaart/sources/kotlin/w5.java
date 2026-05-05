package kotlin;

import androidx.compose.ui.platform.c1;
import b6.FontWeight;
import b6.a0;
import b6.m;
import b6.z;
import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.C2415l0;
import kotlin.C3804c0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import l30.j0;
import l6.c;
import l6.e;
import l6.u;
import o4.k;
import o4.m;
import x5.TextStyle;
import x5.c4;
import z30.l;
import z30.q;

/* JADX INFO: compiled from: TextFieldSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Lo4/m;", "Lx5/b4;", "style", "d", "(Lo4/m;Lx5/b4;)Lo4/m;", "", "typeface", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w5 {
    public static final m d(m mVar, final TextStyle textStyle) {
        return k.c(mVar, null, new q() { // from class: c3.t5
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return w5.e(textStyle, (m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m e(TextStyle textStyle, m mVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(1582736677);
        if (C3804c0.m()) {
            C3804c0.q(1582736677, i11, -1, "androidx.compose.foundation.text.textFieldMinSize.<anonymous> (TextFieldSize.kt:37)");
        }
        e eVar = (e) interfaceC3901q.Q(c1.h());
        m.b bVar = (m.b) interfaceC3901q.Q(c1.j());
        u uVar = (u) interfaceC3901q.Q(c1.n());
        boolean zX = interfaceC3901q.X(textStyle) | interfaceC3901q.d(uVar.ordinal());
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = c4.d(textStyle, uVar);
            interfaceC3901q.w(objE);
        }
        TextStyle textStyle2 = (TextStyle) objE;
        boolean zX2 = interfaceC3901q.X(bVar) | interfaceC3901q.X(textStyle2);
        Object objE2 = interfaceC3901q.E();
        if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            b6.m mVarJ = textStyle2.j();
            FontWeight fontWeightO = textStyle2.o();
            if (fontWeightO == null) {
                fontWeightO = FontWeight.INSTANCE.f();
            }
            z zVarM = textStyle2.m();
            int value = zVarM != null ? zVarM.getValue() : z.INSTANCE.b();
            a0 a0VarN = textStyle2.n();
            objE2 = bVar.a(mVarJ, fontWeightO, value, a0VarN != null ? a0VarN.getValue() : a0.INSTANCE.a());
            interfaceC3901q.w(objE2);
        }
        InterfaceC3928t5 interfaceC3928t5 = (InterfaceC3928t5) objE2;
        Object objE3 = interfaceC3901q.E();
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        if (objE3 == companion.a()) {
            objE3 = new s5(uVar, eVar, bVar, textStyle, f(interfaceC3928t5));
            interfaceC3901q.w(objE3);
        }
        final s5 s5Var = (s5) objE3;
        s5Var.c(uVar, eVar, bVar, textStyle2, f(interfaceC3928t5));
        m.Companion companion2 = o4.m.INSTANCE;
        boolean zG = interfaceC3901q.G(s5Var);
        Object objE4 = interfaceC3901q.E();
        if (zG || objE4 == companion.a()) {
            objE4 = new q() { // from class: c3.u5
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return w5.g(s5Var, (InterfaceC2461x0) obj, (InterfaceC2451u0) obj2, (c) obj3);
                }
            };
            interfaceC3901q.w(objE4);
        }
        o4.m mVarA = C2415l0.a(companion2, (q) objE4);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return mVarA;
    }

    private static final Object f(InterfaceC3928t5<? extends Object> interfaceC3928t5) {
        return interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2458w0 g(s5 s5Var, InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, c cVar) {
        long minSize = s5Var.getMinSize();
        final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(c.d(cVar.getValue(), f40.k.n((int) (minSize >> 32), c.n(cVar.getValue()), c.l(cVar.getValue())), 0, f40.k.n((int) (minSize & 4294967295L), c.m(cVar.getValue()), c.k(cVar.getValue())), 0, 10, null));
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new l() { // from class: c3.v5
            @Override // z30.l
            public final Object invoke(Object obj) {
                return w5.h(abstractC2444s1N0, (AbstractC2444s1.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.M(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return j0.f45804a;
    }
}
