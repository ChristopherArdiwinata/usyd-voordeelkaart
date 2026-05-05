package kotlin;

import c6.ImeOptions;
import c6.TextFieldValue;
import c6.TransformedText;
import c6.b1;
import c6.i0;
import c6.j;
import c6.m;
import c6.t;
import c6.v0;
import com.adyen.threeds2.R;
import i6.k;
import java.util.List;
import kotlin.C2375b0;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.n0;
import kotlin.n4;
import l30.j0;
import l30.y;
import l6.s;
import l6.u;
import o3.p1;
import v4.k3;
import v4.l1;
import v4.o3;
import v4.r1;
import x5.SpanStyle;
import x5.TextLayoutResult;
import x5.a4;
import x5.e;
import x5.x3;
import x5.z3;
import z30.a;
import z30.l;

/* JADX INFO: compiled from: TextFieldDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lc3/n4;", "", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c3.n4$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TextFieldDelegate.kt */
    @Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\n0\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010#\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b#\u0010$JG\u0010+\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b+\u0010,J/\u0010/\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u0010-\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020.H\u0001¢\u0006\u0004\b/\u00100JC\u00109\u001a\u00020\u000e2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\b\u00108\u001a\u0004\u0018\u00010'H\u0001¢\u0006\u0004\b9\u0010:JC\u0010=\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u000b\u001a\u00020.2\u0006\u00105\u001a\u0002042\u0006\u0010\t\u001a\u00020\b2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\b=\u0010>JW\u0010E\u001a\u00020'2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u0002042\u0006\u0010B\u001a\u00020A2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bE\u0010FJW\u0010G\u001a\u00020'2\u0006\u0010@\u001a\u00020?2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00105\u001a\u0002042\u0006\u0010B\u001a\u00020A2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e062\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bG\u0010FJ3\u0010H\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u0002042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e06H\u0001¢\u0006\u0004\bH\u0010IJ\u001d\u0010M\u001a\u00020K2\u0006\u0010J\u001a\u00020\u00062\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lc3/n4$a;", "", "<init>", "()V", "Lv4/l1;", "canvas", "Lx5/z3;", "range", "Lc6/i0;", "offsetMapping", "Lx5/s3;", "textLayoutResult", "Lv4/o3;", "paint", "Ll30/j0;", "e", "(Lv4/l1;JLc6/i0;Lx5/s3;Lv4/o3;)V", "Lc3/e4;", "textDelegate", "Ll6/c;", "constraints", "Ll6/u;", "layoutDirection", "prevResultText", "Ll30/y;", "", "f", "(Lc3/e4;JLl6/u;Lx5/s3;)Ll30/y;", "Lc6/t0;", "value", "selectionPreviewHighlightRange", "deletionPreviewHighlightRange", "highlightPaint", "Lv4/r1;", "selectionBackgroundColor", "d", "(Lv4/l1;Lc6/t0;JJLc6/i0;Lx5/s3;Lv4/o3;J)V", "Ll5/a0;", "layoutCoordinates", "Lc6/b1;", "textInputSession", "", "hasFocus", "g", "(Lc6/t0;Lc3/e4;Lx5/s3;Ll5/a0;Lc6/b1;ZLc6/i0;)V", "textFieldValue", "Lc3/y5;", "o", "(Lc6/b1;Lc6/t0;Lc6/i0;Lc3/y5;)V", "", "Lc6/j;", "ops", "Lc6/m;", "editProcessor", "Lkotlin/Function1;", "onValueChange", "session", "j", "(Ljava/util/List;Lc6/m;Lz30/l;Lc6/b1;)V", "Lu4/e;", "position", "n", "(JLc3/y5;Lc6/m;Lc6/i0;Lz30/l;)V", "Lc6/v0;", "textInputService", "Lc6/u;", "imeOptions", "Lc6/t;", "onImeActionPerformed", "l", "(Lc6/v0;Lc6/t0;Lc6/m;Lc6/u;Lz30/l;Lz30/l;)Lc6/b1;", "k", "i", "(Lc6/b1;Lc6/m;Lz30/l;)V", "compositionRange", "Lc6/c1;", "transformed", "c", "(JLc6/c1;)Lc6/c1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: c3.n4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextFieldDelegate.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0187a implements l<k3, j0> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ InterfaceC2371a0 f11887a;

            C0187a(InterfaceC2371a0 interfaceC2371a0) {
                this.f11887a = interfaceC2371a0;
            }

            public final void a(float[] fArr) {
                if (this.f11887a.d()) {
                    C2375b0.f(this.f11887a).H(this.f11887a, fArr);
                }
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(k3 k3Var) {
                a(k3Var.getValues());
                return j0.f45804a;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void e(l1 canvas, long range, i0 offsetMapping, TextLayoutResult textLayoutResult, o3 paint) {
            int iB = offsetMapping.b(z3.l(range));
            int iB2 = offsetMapping.b(z3.k(range));
            if (iB != iB2) {
                canvas.i(textLayoutResult.z(iB, iB2), paint);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final s h(e4 e4Var) {
            return s.b(o4.b(e4Var.getStyle(), e4Var.getDensity(), e4Var.getFontFamilyResolver(), null, 0, 24, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final j0 m(m mVar, l lVar, n0 n0Var, List list) {
            n4.INSTANCE.j(list, mVar, lVar, (b1) n0Var.f45123a);
            return j0.f45804a;
        }

        public final TransformedText c(long compositionRange, TransformedText transformed) {
            int iB = transformed.getOffsetMapping().b(z3.n(compositionRange));
            int iB2 = transformed.getOffsetMapping().b(z3.i(compositionRange));
            int iMin = Math.min(iB, iB2);
            int iMax = Math.max(iB, iB2);
            e.b bVar = new e.b(transformed.getText());
            bVar.c(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, k.INSTANCE.d(), null, null, null, 61439, null), iMin, iMax);
            return new TransformedText(bVar.r(), transformed.getOffsetMapping());
        }

        public final void d(l1 canvas, TextFieldValue value, long selectionPreviewHighlightRange, long deletionPreviewHighlightRange, i0 offsetMapping, TextLayoutResult textLayoutResult, o3 highlightPaint, long selectionBackgroundColor) {
            if (!z3.h(selectionPreviewHighlightRange)) {
                highlightPaint.l(selectionBackgroundColor);
                e(canvas, selectionPreviewHighlightRange, offsetMapping, textLayoutResult, highlightPaint);
            } else if (!z3.h(deletionPreviewHighlightRange)) {
                r1 r1VarJ = r1.j(textLayoutResult.getLayoutInput().getStyle().h());
                if (r1VarJ.getValue() == 16) {
                    r1VarJ = null;
                }
                long value2 = r1VarJ != null ? r1VarJ.getValue() : r1.INSTANCE.a();
                highlightPaint.l(r1.n(value2, r1.q(value2) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
                e(canvas, deletionPreviewHighlightRange, offsetMapping, textLayoutResult, highlightPaint);
            } else if (!z3.h(value.getSelection())) {
                highlightPaint.l(selectionBackgroundColor);
                e(canvas, value.getSelection(), offsetMapping, textLayoutResult, highlightPaint);
            }
            x3.f86009a.a(canvas, textLayoutResult);
        }

        public final y<Integer, Integer, TextLayoutResult> f(e4 textDelegate, long constraints, u layoutDirection, TextLayoutResult prevResultText) {
            TextLayoutResult textLayoutResultL = textDelegate.l(constraints, layoutDirection, prevResultText);
            return new y<>(Integer.valueOf((int) (textLayoutResultL.getSize() >> 32)), Integer.valueOf((int) (textLayoutResultL.getSize() & 4294967295L)), textLayoutResultL);
        }

        public final void g(TextFieldValue value, final e4 textDelegate, TextLayoutResult textLayoutResult, InterfaceC2371a0 layoutCoordinates, b1 textInputSession, boolean hasFocus, i0 offsetMapping) {
            if (hasFocus) {
                textInputSession.c(o4.c(textLayoutResult, layoutCoordinates, offsetMapping.b(z3.k(value.getSelection())), new a() { // from class: c3.l4
                    @Override // z30.a
                    public final Object invoke() {
                        return n4.Companion.h(textDelegate);
                    }
                }));
            }
        }

        public final void i(b1 textInputSession, m editProcessor, l<? super TextFieldValue, j0> onValueChange) {
            onValueChange.invoke(TextFieldValue.h(editProcessor.getMBufferState(), null, 0L, null, 3, null));
            textInputSession.a();
        }

        public final void j(List<? extends j> ops, m editProcessor, l<? super TextFieldValue, j0> onValueChange, b1 session) {
            TextFieldValue textFieldValueB = editProcessor.b(ops);
            if (session != null) {
                session.d(null, textFieldValueB);
            }
            onValueChange.invoke(textFieldValueB);
        }

        public final b1 k(v0 textInputService, TextFieldValue value, m editProcessor, ImeOptions imeOptions, l<? super TextFieldValue, j0> onValueChange, l<? super t, j0> onImeActionPerformed) {
            return l(textInputService, value, editProcessor, imeOptions, onValueChange, onImeActionPerformed);
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, c6.b1] */
        public final b1 l(v0 textInputService, TextFieldValue value, final m editProcessor, ImeOptions imeOptions, final l<? super TextFieldValue, j0> onValueChange, l<? super t, j0> onImeActionPerformed) {
            final n0 n0Var = new n0();
            ?? D = textInputService.d(value, imeOptions, new l() { // from class: c3.m4
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return n4.Companion.m(editProcessor, onValueChange, n0Var, (List) obj);
                }
            }, onImeActionPerformed);
            n0Var.f45123a = D;
            return D;
        }

        public final void n(long position, y5 textLayoutResult, m editProcessor, i0 offsetMapping, l<? super TextFieldValue, j0> onValueChange) {
            onValueChange.invoke(TextFieldValue.h(editProcessor.getMBufferState(), null, a4.a(offsetMapping.a(y5.e(textLayoutResult, position, false, 2, null))), null, 5, null));
        }

        public final void o(b1 textInputSession, TextFieldValue textFieldValue, i0 offsetMapping, y5 textLayoutResult) {
            InterfaceC2371a0 decorationBoxCoordinates;
            InterfaceC2371a0 innerTextFieldCoordinates = textLayoutResult.getInnerTextFieldCoordinates();
            if (innerTextFieldCoordinates == null || !innerTextFieldCoordinates.d() || (decorationBoxCoordinates = textLayoutResult.getDecorationBoxCoordinates()) == null) {
                return;
            }
            textInputSession.e(textFieldValue, offsetMapping, textLayoutResult.getValue(), new C0187a(innerTextFieldCoordinates), p1.b(innerTextFieldCoordinates), innerTextFieldCoordinates.T(decorationBoxCoordinates, false));
        }

        private Companion() {
        }
    }
}
