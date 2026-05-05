package kotlin;

import com.adyen.threeds2.R;
import da0.GroupOption;
import java.util.List;
import kotlin.C3387l6;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import o4.m;
import t2.j;
import u5.g0;
import u5.i0;
import v4.r1;
import x5.TextStyle;
import z30.a;
import z30.l;
import z4.c;

/* JADX INFO: compiled from: KVRadio.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0097\u0001\u0010\u0014\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0014\u0010\u0005\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u009d\u0001\u0010%\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120#H\u0003¢\u0006\u0004\b%\u0010&\u001ag\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0003¢\u0006\u0004\b(\u0010)\u001a7\u0010+\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00120#2\u0006\u0010*\u001a\u00020\n2\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b+\u0010,¨\u0006.²\u0006\u001c\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"T", "Lo4/m;", "modifier", "", "Lda0/h;", "options", "default", "", "showDivider", "isVertical", "Lv3/l6;", "radioColors", "Lt2/j$m;", "verticalArrangement", "Ll6/i;", "minHeight", "horizontalPadding", "Lkotlin/Function1;", "Ll30/j0;", "onSelectedOption", "q", "(Lo4/m;Ljava/util/List;Lda0/h;ZZLv3/l6;Lt2/j$m;Ll6/i;FLz30/l;Lz3/q;II)V", "", "label", "Lv4/r1;", "color", "isSelected", "isLabelRenderedFirst", "secondaryText", "Lx5/b4;", "secondaryStyle", "Lz4/c;", "optionImage", "optionImageSize", "optionImageTint", "Lkotlin/Function0;", "onClick", "n", "(Lo4/m;Ljava/lang/String;Lv4/r1;ZZLv3/l6;Ljava/lang/String;Lx5/b4;Lz4/c;Ll6/i;Lv4/r1;FLz30/a;Lz3/q;III)V", "text", "z", "(Ljava/lang/String;Lv4/r1;Lo4/m;Lz4/c;Ll6/i;Lv4/r1;Ljava/lang/String;Lx5/b4;Lz3/q;II)V", "colors", "o", "(ZLz30/a;Lv3/l6;Lo4/m;Lz3/q;II)V", "selectedOption", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ed {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(String str, r1 r1Var, m mVar, c cVar, i iVar, r1 r1Var2, String str2, TextStyle textStyle, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        z(str, r1Var, mVar, cVar, iVar, r1Var2, str2, textStyle, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(String str, final a aVar, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.b0(semantics, str);
        g0.x(semantics, null, new a() { // from class: tb0.uc
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(ed.C(aVar));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(a aVar) {
        aVar.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(i0 clearAndSetSemantics) {
        s.i(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(m mVar, String str, r1 r1Var, boolean z11, boolean z12, C3387l6 c3387l6, String str2, TextStyle textStyle, c cVar, i iVar, r1 r1Var2, float f11, a aVar, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        n(mVar, str, r1Var, z11, z12, c3387l6, str2, textStyle, cVar, iVar, r1Var2, f11, aVar, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final <T> void n(o4.m r30, final java.lang.String r31, final v4.r1 r32, final boolean r33, final boolean r34, final kotlin.C3387l6 r35, java.lang.String r36, x5.TextStyle r37, z4.c r38, l6.i r39, v4.r1 r40, float r41, final z30.a<l30.j0> r42, kotlin.InterfaceC3901q r43, final int r44, final int r45, final int r46) {
        /*
            Method dump skipped, instruction units count: 1021
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ed.n(o4.m, java.lang.String, v4.r1, boolean, boolean, v3.l6, java.lang.String, x5.b4, z4.c, l6.i, v4.r1, float, z30.a, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void o(final boolean r15, final z30.a<l30.j0> r16, final kotlin.C3387l6 r17, o4.m r18, kotlin.InterfaceC3901q r19, final int r20, final int r21) {
        /*
            r5 = r20
            r0 = 1414798756(0x54541da4, float:3.6441214E12)
            r1 = r19
            z3.q r12 = r1.j(r0)
            r1 = r5 & 6
            if (r1 != 0) goto L1a
            boolean r1 = r12.b(r15)
            if (r1 == 0) goto L17
            r1 = 4
            goto L18
        L17:
            r1 = 2
        L18:
            r1 = r1 | r5
            goto L1b
        L1a:
            r1 = r5
        L1b:
            r2 = r5 & 48
            r3 = 32
            if (r2 != 0) goto L2f
            r2 = r16
            boolean r4 = r12.G(r2)
            if (r4 == 0) goto L2b
            r4 = r3
            goto L2d
        L2b:
            r4 = 16
        L2d:
            r1 = r1 | r4
            goto L31
        L2f:
            r2 = r16
        L31:
            r4 = r5 & 384(0x180, float:5.38E-43)
            r10 = r17
            if (r4 != 0) goto L43
            boolean r4 = r12.X(r10)
            if (r4 == 0) goto L40
            r4 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r4 = 128(0x80, float:1.8E-43)
        L42:
            r1 = r1 | r4
        L43:
            r4 = r21 & 8
            if (r4 == 0) goto L4c
            r1 = r1 | 3072(0xc00, float:4.305E-42)
        L49:
            r6 = r18
            goto L5e
        L4c:
            r6 = r5 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L49
            r6 = r18
            boolean r7 = r12.X(r6)
            if (r7 == 0) goto L5b
            r7 = 2048(0x800, float:2.87E-42)
            goto L5d
        L5b:
            r7 = 1024(0x400, float:1.435E-42)
        L5d:
            r1 = r1 | r7
        L5e:
            r7 = r1 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r7 == r8) goto L66
            r7 = 1
            goto L67
        L66:
            r7 = 0
        L67:
            r8 = r1 & 1
            boolean r7 = r12.q(r7, r8)
            if (r7 == 0) goto La7
            if (r4 == 0) goto L74
            o4.m$a r4 = o4.m.INSTANCE
            goto L75
        L74:
            r4 = r6
        L75:
            boolean r6 = kotlin.C3804c0.m()
            if (r6 == 0) goto L81
            r6 = -1
            java.lang.String r7 = "nl.kruidvat.customer.app.ui.common.KVRadioButton (KVRadio.kt:262)"
            kotlin.C3804c0.q(r0, r1, r6, r7)
        L81:
            float r0 = (float) r3
            float r0 = l6.i.j(r0)
            o4.m r8 = t2.x3.r(r4, r0)
            r0 = r1 & 126(0x7e, float:1.77E-43)
            r3 = 57344(0xe000, float:8.0356E-41)
            int r1 = r1 << 6
            r1 = r1 & r3
            r13 = r0 | r1
            r14 = 40
            r9 = 0
            r11 = 0
            r6 = r15
            r7 = r2
            kotlin.C3447p6.c(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = kotlin.C3804c0.m()
            if (r0 == 0) goto Lab
            kotlin.C3804c0.p()
            goto Lab
        La7:
            r12.N()
            r4 = r6
        Lab:
            z3.m4 r7 = r12.m()
            if (r7 == 0) goto Lc0
            tb0.sc r0 = new tb0.sc
            r1 = r15
            r2 = r16
            r3 = r17
            r6 = r21
            r0.<init>()
            r7.a(r0)
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ed.o(boolean, z30.a, v3.l6, o4.m, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(boolean z11, a aVar, C3387l6 c3387l6, m mVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        o(z11, aVar, c3387l6, mVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> void q(o4.m r36, final java.util.List<da0.GroupOption<T>> r37, da0.GroupOption<T> r38, boolean r39, final boolean r40, kotlin.C3387l6 r41, t2.j.m r42, l6.i r43, float r44, final z30.l<? super T, l30.j0> r45, kotlin.InterfaceC3901q r46, final int r47, final int r48) {
        /*
            Method dump skipped, instruction units count: 1370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ed.q(o4.m, java.util.List, da0.h, boolean, boolean, v3.l6, t2.j$m, l6.i, float, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(m mVar, List list, GroupOption groupOption, boolean z11, boolean z12, C3387l6 c3387l6, j.m mVar2, i iVar, float f11, l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, list, groupOption, z11, z12, c3387l6, mVar2, iVar, f11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final GroupOption s(InterfaceC3848i2 interfaceC3848i2) {
        return (GroupOption) interfaceC3848i2.getValue();
    }

    private static final void t(InterfaceC3848i2 interfaceC3848i2, GroupOption groupOption) {
        interfaceC3848i2.setValue(groupOption);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(GroupOption groupOption, l lVar, InterfaceC3848i2 interfaceC3848i2) {
        t(interfaceC3848i2, groupOption);
        lVar.invoke(groupOption.b());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 v(final GroupOption groupOption, final l lVar, final InterfaceC3848i2 interfaceC3848i2, i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.x(semantics, null, new a() { // from class: tb0.zc
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(ed.w(groupOption, lVar, interfaceC3848i2));
            }
        }, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w(GroupOption groupOption, l lVar, InterfaceC3848i2 interfaceC3848i2) {
        t(interfaceC3848i2, groupOption);
        lVar.invoke(groupOption.b());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 x(GroupOption groupOption, l lVar, InterfaceC3848i2 interfaceC3848i2) {
        t(interfaceC3848i2, groupOption);
        lVar.invoke(groupOption.b());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(m mVar, List list, GroupOption groupOption, boolean z11, boolean z12, C3387l6 c3387l6, j.m mVar2, i iVar, float f11, l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(mVar, list, groupOption, z11, z12, c3387l6, mVar2, iVar, f11, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void z(final java.lang.String r70, final v4.r1 r71, o4.m r72, z4.c r73, l6.i r74, v4.r1 r75, java.lang.String r76, x5.TextStyle r77, kotlin.InterfaceC3901q r78, final int r79, final int r80) {
        /*
            Method dump skipped, instruction units count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.ed.z(java.lang.String, v4.r1, o4.m, z4.c, l6.i, v4.r1, java.lang.String, x5.b4, z3.q, int, int):void");
    }
}
