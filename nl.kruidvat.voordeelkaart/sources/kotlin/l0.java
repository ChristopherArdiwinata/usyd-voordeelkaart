package kotlin;

import b6.m;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k4.v;
import k4.y;
import k4.z;
import kotlin.AbstractC2444s1;
import kotlin.C3905q3;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import l30.s;
import l6.c;
import l6.o;
import n3.h;
import n3.q;
import n3.w;
import o3.q1;
import o3.s1;
import o4.m;
import u4.g;
import v4.u1;
import x5.Placeholder;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.e;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: BasicText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0083\u0001\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0099\u0001\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u00182\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b!\u0010\"\u001aG\u0010+\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020)\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010&0(\u0018\u00010#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0&H\u0002¢\u0006\u0004\b+\u0010,\u001aÉ\u0001\u00108\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\u0014\u00101\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/\u0018\u00010#2\u001c\u00103\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001020#\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u0001042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b8\u00109\u001a·\u0001\u0010;\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00172\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010:\u001a\u00020\f2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\b\u00105\u001a\u0004\u0018\u0001042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b;\u0010<¨\u0006>²\u0006\u000e\u0010=\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, d2 = {"", "text", "Lo4/m;", "modifier", "Lx5/b4;", "style", "Lkotlin/Function1;", "Lx5/s3;", "Ll30/j0;", "onTextLayout", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Lv4/u1;", "color", "Lc3/c4;", "autoSize", "q", "(Ljava/lang/String;Lo4/m;Lx5/b4;Lz30/l;IZIILv4/u1;Lc3/c4;Lz3/q;II)V", "Lx5/e;", "", "Lc3/y2;", "inlineContent", "p", "(Lx5/e;Lo4/m;Lx5/b4;Lz30/l;IZIILjava/util/Map;Lv4/u1;Lc3/c4;Lz3/q;III)V", "Lo3/q1;", "selectionRegistrar", "Lk4/v;", "", "J", "(Lo3/q1;)Lk4/v;", "", "Ll5/u0;", "measurables", "Lkotlin/Function0;", "shouldMeasureLinks", "Ll30/s;", "Ll5/s1;", "Ll6/o;", "I", "(Ljava/util/List;Lz30/a;)Ljava/util/List;", "Lb6/m$b;", "fontFamilyResolver", "Lx5/e$d;", "Lx5/f0;", "placeholders", "Lu4/g;", "onPlaceholderLayout", "Ln3/m;", "selectionController", "Ln3/w$a;", "onShowTranslation", "M", "(Lo4/m;Lx5/e;Lx5/b4;Lz30/l;IZIILb6/m$b;Ljava/util/List;Lz30/l;Ln3/m;Lv4/u1;Lz30/l;Lc3/c4;)Lo4/m;", "hasInlineContent", "y", "(Lo4/m;Lx5/e;Lz30/l;ZLjava/util/Map;Lx5/b4;IZIILb6/m$b;Ln3/m;Lv4/u1;Lz30/l;Lc3/c4;Lz3/q;III)V", "displayedText", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(m mVar, e eVar, l lVar, boolean z11, Map map, TextStyle textStyle, int i11, boolean z12, int i12, int i13, m.b bVar, n3.m mVar2, u1 u1Var, l lVar2, c4 c4Var, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        y(mVar, eVar, lVar, z11, map, textStyle, i11, z12, i12, i13, bVar, mVar2, u1Var, lVar2, c4Var, interfaceC3901q, C3905q3.a(i14 | 1), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(InterfaceC3848i2 interfaceC3848i2, List list) {
        if (interfaceC3848i2 != null) {
            interfaceC3848i2.setValue(list);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(n6 n6Var, l lVar, TextLayoutResult textLayoutResult) {
        if (n6Var != null) {
            n6Var.H(textLayoutResult);
        }
        if (lVar != null) {
            lVar.invoke(textLayoutResult);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E(n6 n6Var) {
        if (n6Var != null) {
            return n6Var.C().invoke().booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(n6 n6Var) {
        if (n6Var != null) {
            return n6Var.C().invoke().booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List G(InterfaceC3848i2 interfaceC3848i2) {
        if (interfaceC3848i2 != null) {
            return (List) interfaceC3848i2.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<s<AbstractC2444s1, a<o>>> I(List<? extends InterfaceC2451u0> list, a<Boolean> aVar) {
        if (!aVar.invoke().booleanValue()) {
            return null;
        }
        t6 t6Var = new t6();
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC2451u0 interfaceC2451u0 = list.get(i11);
            Object parentData = interfaceC2451u0.getParentData();
            kotlin.jvm.internal.s.g(parentData, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            s6 s6VarA = ((u6) parentData).getMeasurePolicy().a(t6Var);
            arrayList.add(new s(interfaceC2451u0.n0(c.INSTANCE.b(s6VarA.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), s6VarA.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), s6VarA.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), s6VarA.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())), s6VarA.b()));
        }
        return arrayList;
    }

    private static final v<Long, Long> J(final q1 q1Var) {
        return y.e(new p() { // from class: c3.g0
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return l0.K(q1Var, (z) obj, ((Long) obj2).longValue());
            }
        }, new l() { // from class: c3.h0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l0.L(((Long) obj).longValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long K(q1 q1Var, z zVar, long j11) {
        if (s1.d(q1Var, j11)) {
            return Long.valueOf(j11);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long L(long j11) {
        return Long.valueOf(j11);
    }

    private static final o4.m M(o4.m mVar, e eVar, TextStyle textStyle, l<? super TextLayoutResult, j0> lVar, int i11, boolean z11, int i12, int i13, m.b bVar, List<e.Range<Placeholder>> list, l<? super List<g>, j0> lVar2, n3.m mVar2, u1 u1Var, l<? super w.TextSubstitutionValue, j0> lVar3, c4 c4Var) {
        if (mVar2 == null) {
            return mVar.x(o4.m.INSTANCE).x(new q(eVar, textStyle, bVar, lVar, i11, z11, i12, i13, list, lVar2, null, u1Var, c4Var, lVar3, null));
        }
        return mVar.x(mVar2.getModifier()).x(new h(eVar, textStyle, bVar, lVar, i11, z11, i12, i13, list, lVar2, mVar2, u1Var, c4Var, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(x5.e r37, o4.m r38, x5.TextStyle r39, z30.l<? super x5.TextLayoutResult, l30.j0> r40, int r41, boolean r42, int r43, int r44, java.util.Map<java.lang.String, kotlin.y2> r45, v4.u1 r46, kotlin.c4 r47, kotlin.InterfaceC3901q r48, final int r49, final int r50, final int r51) {
        /*
            Method dump skipped, instruction units count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.l0.p(x5.e, o4.m, x5.b4, z30.l, int, boolean, int, int, java.util.Map, v4.u1, c3.c4, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114 A[PHI: r21
      0x0114: PHI (r21v15 int) = (r21v4 int), (r21v10 int), (r21v11 int) binds: [B:97:0x0112, B:107:0x012f, B:106:0x012c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(final java.lang.String r38, o4.m r39, x5.TextStyle r40, z30.l<? super x5.TextLayoutResult, l30.j0> r41, int r42, boolean r43, int r44, int r45, v4.u1 r46, kotlin.c4 r47, kotlin.InterfaceC3901q r48, final int r49, final int r50) {
        /*
            Method dump skipped, instruction units count: 861
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.l0.q(java.lang.String, o4.m, x5.b4, z30.l, int, boolean, int, int, v4.u1, c3.c4, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long r(q1 q1Var) {
        return q1Var.a();
    }

    private static final e s(InterfaceC3848i2<e> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void t(InterfaceC3848i2<e> interfaceC3848i2, e eVar) {
        interfaceC3848i2.setValue(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(InterfaceC3848i2 interfaceC3848i2, w.TextSubstitutionValue textSubstitutionValue) {
        t(interfaceC3848i2, textSubstitutionValue.getIsShowingSubstitution() ? textSubstitutionValue.getSubstitution() : textSubstitutionValue.getOriginal());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(e eVar, o4.m mVar, TextStyle textStyle, l lVar, int i11, boolean z11, int i12, int i13, Map map, u1 u1Var, c4 c4Var, int i14, int i15, int i16, InterfaceC3901q interfaceC3901q, int i17) {
        p(eVar, mVar, textStyle, lVar, i11, z11, i12, i13, map, u1Var, c4Var, interfaceC3901q, C3905q3.a(i14 | 1), C3905q3.a(i15), i16);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long w(q1 q1Var) {
        return q1Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(String str, o4.m mVar, TextStyle textStyle, l lVar, int i11, boolean z11, int i12, int i13, u1 u1Var, c4 c4Var, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        q(str, mVar, textStyle, lVar, i11, z11, i12, i13, u1Var, c4Var, interfaceC3901q, C3905q3.a(i14 | 1), i15);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void y(final o4.m r31, final x5.e r32, final z30.l<? super x5.TextLayoutResult, l30.j0> r33, final boolean r34, java.util.Map<java.lang.String, kotlin.y2> r35, final x5.TextStyle r36, final int r37, final boolean r38, final int r39, final int r40, final b6.m.b r41, final n3.m r42, final v4.u1 r43, final z30.l<? super n3.w.TextSubstitutionValue, l30.j0> r44, final kotlin.c4 r45, kotlin.InterfaceC3901q r46, final int r47, final int r48, final int r49) {
        /*
            Method dump skipped, instruction units count: 1136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.l0.y(o4.m, x5.e, z30.l, boolean, java.util.Map, x5.b4, int, boolean, int, int, b6.m$b, n3.m, v4.u1, z30.l, c3.c4, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e z(n6 n6Var, e eVar) {
        e eVarY;
        return (n6Var == null || (eVarY = n6Var.y()) == null) ? eVar : eVarY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e B(e eVar) {
        return eVar;
    }
}
