package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import h5.h0;
import kotlin.C2517a3;
import kotlin.C3905q3;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.u0;
import l30.j0;
import o4.m;
import q30.b;
import u4.e;
import x5.TextLayoutResult;
import x5.TextStyle;
import z30.l;

/* JADX INFO: compiled from: ClickableText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001as\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lx5/e;", "text", "Lo4/m;", "modifier", "Lx5/b4;", "style", "", "softWrap", "Li6/v;", "overflow", "", "maxLines", "Lkotlin/Function1;", "Lx5/s3;", "Ll30/j0;", "onTextLayout", "onClick", "d", "(Lx5/e;Lo4/m;Lx5/b4;ZIILz30/l;Lz30/l;Lz3/q;II)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u0 {

    /* JADX INFO: compiled from: ClickableText.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<TextLayoutResult> f12055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<Integer, j0> f12056b;

        /* JADX WARN: Multi-variable type inference failed */
        a(InterfaceC3848i2<TextLayoutResult> interfaceC3848i2, l<? super Integer, j0> lVar) {
            this.f12055a = interfaceC3848i2;
            this.f12056b = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 b(InterfaceC3848i2 interfaceC3848i2, l lVar, e eVar) {
            TextLayoutResult textLayoutResult = (TextLayoutResult) interfaceC3848i2.getValue();
            if (textLayoutResult != null) {
                lVar.invoke(Integer.valueOf(textLayoutResult.x(eVar.getPackedValue())));
            }
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            final InterfaceC3848i2<TextLayoutResult> interfaceC3848i2 = this.f12055a;
            final l<Integer, j0> lVar = this.f12056b;
            Object objK = C2517a3.k(h0Var, null, null, null, new l() { // from class: c3.t0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return u0.a.b(interfaceC3848i2, lVar, (e) obj);
                }
            }, continuation, 7, null);
            return objK == b.f() ? objK : j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f5  */
    @l30.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final x5.e r26, o4.m r27, x5.TextStyle r28, boolean r29, int r30, int r31, z30.l<? super x5.TextLayoutResult, l30.j0> r32, final z30.l<? super java.lang.Integer, l30.j0> r33, kotlin.InterfaceC3901q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.u0.d(x5.e, o4.m, x5.b4, boolean, int, int, z30.l, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(TextLayoutResult textLayoutResult) {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(InterfaceC3848i2 interfaceC3848i2, l lVar, TextLayoutResult textLayoutResult) {
        interfaceC3848i2.setValue(textLayoutResult);
        lVar.invoke(textLayoutResult);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(x5.e eVar, m mVar, TextStyle textStyle, boolean z11, int i11, int i12, l lVar, l lVar2, int i13, int i14, InterfaceC3901q interfaceC3901q, int i15) {
        d(eVar, mVar, textStyle, z11, i11, i12, lVar, lVar2, interfaceC3901q, C3905q3.a(i13 | 1), i14);
        return j0.f45804a;
    }
}
