package kotlin;

import c6.TextFieldValue;
import c6.e1;
import com.adyen.threeds2.R;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l3.a;
import l30.j0;
import l6.i;
import l6.j;
import o4.m;
import v4.j1;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.z3;
import z30.l;
import z30.q;

/* JADX INFO: compiled from: BasicTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a×\u0001\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u001a\b\u0002\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001c\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a×\u0001\u0010!\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020 2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u001a\b\u0002\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u001c\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b!\u0010\"\"\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\"\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u00061²\u0006\f\u0010,\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u00020+8\nX\u008a\u0084\u0002²\u0006\u000e\u0010/\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "value", "Lkotlin/Function1;", "Ll30/j0;", "onValueChange", "Lo4/m;", "modifier", "", "enabled", "readOnly", "Lx5/b4;", "textStyle", "Lc3/i3;", "keyboardOptions", "Lc3/h3;", "keyboardActions", "singleLine", "", "maxLines", "minLines", "Lc6/e1;", "visualTransformation", "Lx5/s3;", "onTextLayout", "Lr2/m;", "interactionSource", "Lv4/j1;", "cursorBrush", "Lkotlin/Function0;", "decorationBox", "i", "(Ljava/lang/String;Lz30/l;Lo4/m;ZZLx5/b4;Lc3/i3;Lc3/h3;ZIILc6/e1;Lz30/l;Lr2/m;Lv4/j1;Lz30/q;Lz3/q;III)V", "Lc6/t0;", "h", "(Lc6/t0;Lz30/l;Lo4/m;ZZLx5/b4;Lc3/i3;Lc3/h3;ZIILc6/e1;Lz30/l;Lr2/m;Lv4/j1;Lz30/q;Lz3/q;III)V", "Ll3/a;", "a", "Ll3/a;", "DefaultTextFieldDecorator", "Ll6/l;", "b", "J", "MinTouchTargetSizeForHandles", "", "cursorHandleState", "startHandleState", "endHandleState", "textFieldValueState", "lastTextValue", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f12064a = Function0.f12066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f12065b;

    /* JADX INFO: renamed from: c3.v$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: BasicTextField.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "it", "<anonymous>", "(Lz30/a;)V"}, k = 3, mv = {2, 0, 0})
    static final class Function0 implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Function0 f12066a = new Function0();

        Function0() {
        }
    }

    static {
        float f11 = 40;
        f12065b = j.a(i.j(f11), i.j(f11));
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final c6.TextFieldValue r38, final z30.l<? super c6.TextFieldValue, l30.j0> r39, o4.m r40, boolean r41, boolean r42, x5.TextStyle r43, kotlin.KeyboardOptions r44, kotlin.h3 r45, boolean r46, int r47, int r48, c6.e1 r49, z30.l<? super x5.TextLayoutResult, l30.j0> r50, r2.m r51, v4.j1 r52, z30.q<? super z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r53, kotlin.InterfaceC3901q r54, final int r55, final int r56, final int r57) {
        /*
            Method dump skipped, instruction units count: 1071
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.v.h(c6.t0, z30.l, o4.m, boolean, boolean, x5.b4, c3.i3, c3.h3, boolean, int, int, c6.e1, z30.l, r2.m, v4.j1, z30.q, z3.q, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final java.lang.String r37, final z30.l<? super java.lang.String, l30.j0> r38, o4.m r39, boolean r40, boolean r41, x5.TextStyle r42, kotlin.KeyboardOptions r43, kotlin.h3 r44, boolean r45, int r46, int r47, c6.e1 r48, z30.l<? super x5.TextLayoutResult, l30.j0> r49, r2.m r50, v4.j1 r51, z30.q<? super z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0>, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r52, kotlin.InterfaceC3901q r53, final int r54, final int r55, final int r56) {
        /*
            Method dump skipped, instruction units count: 1156
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.v.i(java.lang.String, z30.l, o4.m, boolean, boolean, x5.b4, c3.i3, c3.h3, boolean, int, int, c6.e1, z30.l, r2.m, v4.j1, z30.q, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(TextLayoutResult textLayoutResult) {
        return j0.f45804a;
    }

    private static final TextFieldValue k(InterfaceC3848i2<TextFieldValue> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void l(InterfaceC3848i2<TextFieldValue> interfaceC3848i2, TextFieldValue textFieldValue) {
        interfaceC3848i2.setValue(textFieldValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(TextFieldValue textFieldValue, InterfaceC3848i2 interfaceC3848i2) {
        if (!z3.g(textFieldValue.getSelection(), k(interfaceC3848i2).getSelection()) || !s.e(textFieldValue.getComposition(), k(interfaceC3848i2).getComposition())) {
            l(interfaceC3848i2, textFieldValue);
        }
        return j0.f45804a;
    }

    private static final String n(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void o(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(l lVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, TextFieldValue textFieldValue) {
        l(interfaceC3848i2, textFieldValue);
        boolean zE = s.e(n(interfaceC3848i22), textFieldValue.l());
        o(interfaceC3848i22, textFieldValue.l());
        if (!zE) {
            lVar.invoke(textFieldValue.l());
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q(String str, l lVar, m mVar, boolean z11, boolean z12, TextStyle textStyle, KeyboardOptions keyboardOptions, h3 h3Var, boolean z13, int i11, int i12, e1 e1Var, l lVar2, r2.m mVar2, j1 j1Var, q qVar, int i13, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        i(str, lVar, mVar, z11, z12, textStyle, keyboardOptions, h3Var, z13, i11, i12, e1Var, lVar2, mVar2, j1Var, qVar, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), i15);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(TextLayoutResult textLayoutResult) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(TextFieldValue textFieldValue, l lVar, TextFieldValue textFieldValue2) {
        if (!s.e(textFieldValue, textFieldValue2)) {
            lVar.invoke(textFieldValue2);
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(TextFieldValue textFieldValue, l lVar, m mVar, boolean z11, boolean z12, TextStyle textStyle, KeyboardOptions keyboardOptions, h3 h3Var, boolean z13, int i11, int i12, e1 e1Var, l lVar2, r2.m mVar2, j1 j1Var, q qVar, int i13, int i14, int i15, InterfaceC3901q interfaceC3901q, int i16) {
        h(textFieldValue, lVar, mVar, z11, z12, textStyle, keyboardOptions, h3Var, z13, i11, i12, e1Var, lVar2, mVar2, j1Var, qVar, interfaceC3901q, C3905q3.a(i13 | 1), C3905q3.a(i14), i15);
        return j0.f45804a;
    }
}
