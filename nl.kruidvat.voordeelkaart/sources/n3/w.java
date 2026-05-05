package n3;

import android.os.Trace;
import b6.m;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2370a;
import kotlin.AbstractC2444s1;
import kotlin.C2374b;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.c4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n5.a2;
import n5.b2;
import n5.h0;
import o4.m;
import u5.g0;
import u5.i0;
import v4.Shadow;
import v4.j1;
import v4.l1;
import v4.r1;
import v4.u1;
import x5.Placeholder;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: TextAnnotatedStringNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u008c\u0001BÓ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00112\b\u00100\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b3\u0010-J]\u00104\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b4\u00105Ja\u00106\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b6\u00107J-\u0010<\u001a\u00020\r2\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\rH\u0000¢\u0006\u0004\b>\u0010/J\u0013\u0010@\u001a\u00020\r*\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ%\u0010I\u001a\u00020H2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bI\u0010JJ#\u0010K\u001a\u00020H*\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bK\u0010JJ%\u0010P\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013¢\u0006\u0004\bP\u0010QJ#\u0010R\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013H\u0016¢\u0006\u0004\bR\u0010QJ%\u0010T\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013¢\u0006\u0004\bT\u0010QJ#\u0010U\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013H\u0016¢\u0006\u0004\bU\u0010QJ%\u0010V\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013¢\u0006\u0004\bV\u0010QJ#\u0010W\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013H\u0016¢\u0006\u0004\bW\u0010QJ%\u0010X\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013¢\u0006\u0004\bX\u0010QJ#\u0010Y\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013H\u0016¢\u0006\u0004\bY\u0010QJ\u0015\u0010\\\u001a\u00020\r2\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J\u0013\u0010^\u001a\u00020\r*\u00020ZH\u0016¢\u0006\u0004\b^\u0010]R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010hR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010hR$\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR,\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010fR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010fR*\u0010x\u001a\u0010\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020\u0013\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bW\u0010v\u0012\u0004\bw\u0010/R\u0018\u0010{\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR*\u0010~\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0|\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010fR*\u0010\u0085\u0001\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u0088\u0001\u001a\u00020(8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\u00118VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008d\u0001"}, d2 = {"Ln3/w;", "Lo4/m$c;", "Ln5/e0;", "Ln5/t;", "Ln5/a2;", "Lx5/e;", "text", "Lx5/b4;", "style", "Lb6/m$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lx5/s3;", "Ll30/j0;", "onTextLayout", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "Lu4/g;", "onPlaceholderLayout", "Ln3/m;", "selectionController", "Lv4/u1;", "overrideColor", "Lc3/c4;", "autoSize", "Ln3/w$a;", "onShowTranslation", "<init>", "(Lx5/e;Lx5/b4;Lb6/m$b;Lz30/l;IZIILjava/util/List;Lz30/l;Ln3/m;Lv4/u1;Lc3/c4;Lz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll6/e;", "density", "Ln3/f;", "m3", "(Ll6/e;)Ln3/f;", "updatedText", "u3", "(Lx5/e;)Z", "n3", "()V", "color", "w3", "(Lv4/u1;Lx5/b4;)Z", "y3", "x3", "(Lx5/b4;Ljava/util/List;IIZLb6/m$b;ILc3/c4;)Z", "v3", "(Lz30/l;Lz30/l;Ln3/m;Lz30/l;)Z", "drawChanged", "textChanged", "layoutChanged", "callbacksChanged", "j3", "(ZZZZ)V", "i3", "Lu5/i0;", "s2", "(Lu5/i0;)V", "Ll5/x0;", "measureScope", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "q3", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "d", "Ll5/w;", "intrinsicMeasureScope", "Ll5/v;", OTUXParamsKeys.OT_UX_HEIGHT, "t3", "(Ll5/w;Ll5/v;I)I", "v", OTUXParamsKeys.OT_UX_WIDTH, "s3", "G", "p3", "M", "o3", "C", "Lx4/c;", "contentDrawScope", "k3", "(Lx4/c;)V", "l", "p", "Lx5/e;", "q", "Lx5/b4;", "r", "Lb6/m$b;", "x", "Lz30/l;", "y", "I", "A", "Z", "B", m20.a.f49006c, "Ljava/util/List;", "E", "F", "Ln3/m;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lv4/u1;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "", "Ll5/a;", "Ljava/util/Map;", "getBaselineCache$annotations", "baselineCache", "N", "Ln3/f;", "_layoutCache", "", "Q", "semanticsTextLayoutResult", "X", "Ln3/w$a;", "getTextSubstitution$foundation", "()Ln3/w$a;", "setTextSubstitution$foundation", "(Ln3/w$a;)V", "textSubstitution", "l3", "()Ln3/f;", "layoutCache", "D2", "()Z", "shouldAutoInvalidate", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w extends m.c implements n5.e0, n5.t, a2 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean softWrap;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int maxLines;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int minLines;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private z30.l<? super List<u4.g>, j0> onPlaceholderLayout;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private m selectionController;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private u1 overrideColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private z30.l<? super TextSubstitutionValue, j0> onShowTranslation;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private Map<AbstractC2370a, Integer> baselineCache;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private f _layoutCache;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private z30.l<? super List<TextLayoutResult>, Boolean> semanticsTextLayoutResult;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private TextSubstitutionValue textSubstitution;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private x5.e text;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private TextStyle style;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private m.b fontFamilyResolver;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super TextLayoutResult, j0> onTextLayout;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int overflow;

    public /* synthetic */ w(x5.e eVar, TextStyle textStyle, m.b bVar, z30.l lVar, int i11, boolean z11, int i12, int i13, List list, z30.l lVar2, m mVar, u1 u1Var, c4 c4Var, z30.l lVar3, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, lVar, i11, z11, i12, i13, list, lVar2, mVar, u1Var, c4Var, lVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean e3(n3.w r37, java.util.List r38) {
        /*
            r0 = r37
            n3.f r1 = r0.l3()
            x5.s3 r2 = r1.getLayoutCache()
            if (r2 == 0) goto Laf
            x5.r3 r3 = new x5.r3
            x5.r3 r1 = r2.getLayoutInput()
            x5.e r4 = r1.getText()
            x5.b4 r5 = r0.style
            v4.u1 r0 = r0.overrideColor
            if (r0 == 0) goto L22
            long r0 = r0.a()
        L20:
            r6 = r0
            goto L29
        L22:
            v4.r1$a r0 = v4.r1.INSTANCE
            long r0 = r0.h()
            goto L20
        L29:
            r35 = 16777214(0xfffffe, float:2.3509884E-38)
            r36 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            x5.b4 r5 = x5.TextStyle.L(r5, r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36)
            x5.r3 r0 = r2.getLayoutInput()
            java.util.List r6 = r0.g()
            x5.r3 r0 = r2.getLayoutInput()
            int r7 = r0.getMaxLines()
            x5.r3 r0 = r2.getLayoutInput()
            boolean r8 = r0.getSoftWrap()
            x5.r3 r0 = r2.getLayoutInput()
            int r9 = r0.getOverflow()
            x5.r3 r0 = r2.getLayoutInput()
            l6.e r10 = r0.getDensity()
            x5.r3 r0 = r2.getLayoutInput()
            l6.u r11 = r0.getLayoutDirection()
            x5.r3 r0 = r2.getLayoutInput()
            b6.m$b r12 = r0.getFontFamilyResolver()
            x5.r3 r0 = r2.getLayoutInput()
            long r13 = r0.getConstraints()
            r15 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15)
            r6 = 2
            r7 = 0
            r4 = 0
            x5.s3 r0 = x5.TextLayoutResult.b(r2, r3, r4, r6, r7)
            if (r0 == 0) goto Laf
            r1 = r38
            r1.add(r0)
            goto Lb0
        Laf:
            r0 = 0
        Lb0:
            if (r0 == 0) goto Lb4
            r0 = 1
            return r0
        Lb4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: n3.w.e3(n3.w, java.util.List):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f3(w wVar, x5.e eVar) {
        wVar.u3(eVar);
        wVar.n3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g3(w wVar, boolean z11) {
        TextSubstitutionValue textSubstitutionValue = wVar.textSubstitution;
        if (textSubstitutionValue == null) {
            return false;
        }
        z30.l<? super TextSubstitutionValue, j0> lVar = wVar.onShowTranslation;
        if (lVar != null) {
            kotlin.jvm.internal.s.f(textSubstitutionValue);
            lVar.invoke(textSubstitutionValue);
        }
        TextSubstitutionValue textSubstitutionValue2 = wVar.textSubstitution;
        if (textSubstitutionValue2 != null) {
            textSubstitutionValue2.f(z11);
        }
        wVar.n3();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h3(w wVar) {
        wVar.i3();
        wVar.n3();
        return true;
    }

    private final f l3() {
        if (this._layoutCache == null) {
            this._layoutCache = new f(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, null, null);
        }
        f fVar = this._layoutCache;
        kotlin.jvm.internal.s.f(fVar);
        return fVar;
    }

    private final f m3(l6.e density) {
        f layoutCache;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null && textSubstitutionValue.getIsShowingSubstitution() && (layoutCache = textSubstitutionValue.getLayoutCache()) != null) {
            layoutCache.m(density);
            return layoutCache;
        }
        f fVarL3 = l3();
        fVarL3.m(density);
        return fVarL3;
    }

    private final void n3() {
        b2.b(this);
        h0.b(this);
        n5.u.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r3(AbstractC2444s1 abstractC2444s1, AbstractC2444s1.a aVar) {
        AbstractC2444s1.a.C(aVar, abstractC2444s1, 0, 0, 0.0f, 4, null);
        return j0.f45804a;
    }

    private final boolean u3(x5.e updatedText) {
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            if (kotlin.jvm.internal.s.e(updatedText, textSubstitutionValue.getSubstitution())) {
                return false;
            }
            textSubstitutionValue.g(updatedText);
            f layoutCache = textSubstitutionValue.getLayoutCache();
            if (layoutCache == null) {
                return false;
            }
            layoutCache.q(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, kotlin.collections.u.n(), null);
            return true;
        }
        TextSubstitutionValue textSubstitutionValue2 = new TextSubstitutionValue(this.text, updatedText, false, null, 12, null);
        f fVar = new f(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, kotlin.collections.u.n(), null, null);
        fVar.m(l3().getDensity());
        textSubstitutionValue2.e(fVar);
        this.textSubstitution = textSubstitutionValue2;
        return true;
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return m3(interfaceC2457w).d(i11, interfaceC2457w.getLayoutDirection());
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return m3(interfaceC2457w).d(i11, interfaceC2457w.getLayoutDirection());
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return m3(interfaceC2457w).i(interfaceC2457w.getLayoutDirection());
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            f fVarM3 = m3(interfaceC2461x0);
            boolean zF = fVarM3.f(j11, interfaceC2461x0.getLayoutDirection());
            TextLayoutResult textLayoutResultC = fVarM3.c();
            textLayoutResultC.getMultiParagraph().getIntrinsics().b();
            if (zF) {
                h0.a(this);
                z30.l<? super TextLayoutResult, j0> lVar = this.onTextLayout;
                if (lVar != null) {
                    lVar.invoke(textLayoutResultC);
                }
                m mVar = this.selectionController;
                if (mVar != null) {
                    mVar.m(textLayoutResultC);
                }
                Map<AbstractC2370a, Integer> linkedHashMap = this.baselineCache;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>(2);
                }
                linkedHashMap.put(C2374b.a(), Integer.valueOf(Math.round(textLayoutResultC.getFirstBaseline())));
                linkedHashMap.put(C2374b.b(), Integer.valueOf(Math.round(textLayoutResultC.getLastBaseline())));
                this.baselineCache = linkedHashMap;
            }
            z30.l<? super List<u4.g>, j0> lVar2 = this.onPlaceholderLayout;
            if (lVar2 != null) {
                lVar2.invoke(textLayoutResultC.A());
            }
            final AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(l6.c.INSTANCE.b((int) (textLayoutResultC.getSize() >> 32), (int) (textLayoutResultC.getSize() >> 32), (int) (textLayoutResultC.getSize() & 4294967295L), (int) (textLayoutResultC.getSize() & 4294967295L)));
            int size = (int) (textLayoutResultC.getSize() >> 32);
            int size2 = (int) (textLayoutResultC.getSize() & 4294967295L);
            Map<AbstractC2370a, Integer> map = this.baselineCache;
            kotlin.jvm.internal.s.f(map);
            InterfaceC2458w0 interfaceC2458w0R0 = interfaceC2461x0.R0(size, size2, map, new z30.l() { // from class: n3.r
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return w.r3(abstractC2444s1N0, (AbstractC2444s1.a) obj);
                }
            });
            Trace.endSection();
            return interfaceC2458w0R0;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void i3() {
        this.textSubstitution = null;
    }

    public final void j3(boolean drawChanged, boolean textChanged, boolean layoutChanged, boolean callbacksChanged) {
        if (textChanged || layoutChanged || callbacksChanged) {
            l3().q(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, null);
        }
        if (getIsAttached()) {
            if (textChanged || (drawChanged && this.semanticsTextLayoutResult != null)) {
                b2.b(this);
            }
            if (textChanged || layoutChanged || callbacksChanged) {
                h0.b(this);
                n5.u.a(this);
            }
            if (drawChanged) {
                n5.u.a(this);
            }
        }
    }

    public final void k3(x4.c contentDrawScope) {
        l(contentDrawScope);
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        if (getIsAttached()) {
            m mVar = this.selectionController;
            if (mVar != null) {
                mVar.f(cVar);
            }
            l1 l1VarE = cVar.getDrawContext().e();
            TextLayoutResult textLayoutResultC = m3(cVar).c();
            x5.p multiParagraph = textLayoutResultC.getMultiParagraph();
            boolean z11 = true;
            boolean z12 = textLayoutResultC.i() && !i6.v.g(this.overflow, i6.v.INSTANCE.e());
            if (z12) {
                u4.g gVarC = u4.h.c(u4.e.INSTANCE.c(), u4.k.d((((long) Float.floatToRawIntBits((int) (textLayoutResultC.getSize() >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (textLayoutResultC.getSize() & 4294967295L))) & 4294967295L)));
                l1VarE.q();
                l1.x(l1VarE, gVarC, 0, 2, null);
            }
            try {
                i6.k kVarA = this.style.A();
                if (kVarA == null) {
                    kVarA = i6.k.INSTANCE.c();
                }
                i6.k kVar = kVarA;
                Shadow shadowX = this.style.x();
                if (shadowX == null) {
                    shadowX = Shadow.INSTANCE.a();
                }
                Shadow shadow = shadowX;
                x4.g gVarI = this.style.i();
                if (gVarI == null) {
                    gVarI = x4.j.f85798b;
                }
                x4.g gVar = gVarI;
                j1 j1VarG = this.style.g();
                if (j1VarG != null) {
                    x5.p.M(multiParagraph, l1VarE, j1VarG, this.style.d(), shadow, kVar, gVar, 0, 64, null);
                } else {
                    u1 u1Var = this.overrideColor;
                    long jA = u1Var != null ? u1Var.a() : r1.INSTANCE.h();
                    if (jA == 16) {
                        jA = this.style.h() != 16 ? this.style.h() : r1.INSTANCE.a();
                    }
                    multiParagraph.J(l1VarE, (32 & 2) != 0 ? r1.INSTANCE.h() : jA, (32 & 4) != 0 ? null : shadow, (32 & 8) != 0 ? null : kVar, (32 & 16) == 0 ? gVar : null, (32 & 32) != 0 ? x4.f.INSTANCE.a() : 0);
                }
                if (z12) {
                    l1VarE.n();
                }
                TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
                if (!((textSubstitutionValue == null || !textSubstitutionValue.getIsShowingSubstitution()) ? x.a(this.text) : false)) {
                    List<e.Range<Placeholder>> list = this.placeholders;
                    if (list != null && !list.isEmpty()) {
                        z11 = false;
                    }
                    if (z11) {
                        return;
                    }
                }
                cVar.q2();
            } catch (Throwable th2) {
                if (z12) {
                    l1VarE.n();
                }
                throw th2;
            }
        }
    }

    public final int o3(InterfaceC2457w intrinsicMeasureScope, InterfaceC2454v measurable, int width) {
        return C(intrinsicMeasureScope, measurable, width);
    }

    public final int p3(InterfaceC2457w intrinsicMeasureScope, InterfaceC2454v measurable, int height) {
        return M(intrinsicMeasureScope, measurable, height);
    }

    public final InterfaceC2458w0 q3(InterfaceC2461x0 measureScope, InterfaceC2451u0 measurable, long constraints) {
        return d(measureScope, measurable, constraints);
    }

    @Override // n5.a2
    public void s2(i0 i0Var) {
        z30.l<? super List<TextLayoutResult>, Boolean> lVar = this.semanticsTextLayoutResult;
        if (lVar == null) {
            lVar = new z30.l() { // from class: n3.s
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(w.e3(this.f51006a, (List) obj));
                }
            };
            this.semanticsTextLayoutResult = lVar;
        }
        g0.x0(i0Var, this.text);
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            g0.B0(i0Var, textSubstitutionValue.getSubstitution());
            g0.u0(i0Var, textSubstitutionValue.getIsShowingSubstitution());
        }
        g0.C0(i0Var, null, new z30.l() { // from class: n3.t
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(w.f3(this.f51007a, (x5.e) obj));
            }
        }, 1, null);
        g0.I0(i0Var, null, new z30.l() { // from class: n3.u
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(w.g3(this.f51008a, ((Boolean) obj).booleanValue()));
            }
        }, 1, null);
        g0.b(i0Var, null, new z30.a() { // from class: n3.v
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(w.h3(this.f51009a));
            }
        }, 1, null);
        g0.q(i0Var, null, lVar, 1, null);
    }

    public final int s3(InterfaceC2457w intrinsicMeasureScope, InterfaceC2454v measurable, int width) {
        return G(intrinsicMeasureScope, measurable, width);
    }

    public final int t3(InterfaceC2457w intrinsicMeasureScope, InterfaceC2454v measurable, int height) {
        return v(intrinsicMeasureScope, measurable, height);
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return m3(interfaceC2457w).j(interfaceC2457w.getLayoutDirection());
    }

    public final boolean v3(z30.l<? super TextLayoutResult, j0> onTextLayout, z30.l<? super List<u4.g>, j0> onPlaceholderLayout, m selectionController, z30.l<? super TextSubstitutionValue, j0> onShowTranslation) {
        boolean z11;
        if (this.onTextLayout != onTextLayout) {
            this.onTextLayout = onTextLayout;
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.onPlaceholderLayout != onPlaceholderLayout) {
            this.onPlaceholderLayout = onPlaceholderLayout;
            z11 = true;
        }
        if (!kotlin.jvm.internal.s.e(this.selectionController, selectionController)) {
            this.selectionController = selectionController;
            z11 = true;
        }
        if (this.onShowTranslation == onShowTranslation) {
            return z11;
        }
        this.onShowTranslation = onShowTranslation;
        return true;
    }

    public final boolean w3(u1 color, TextStyle style) {
        boolean zE = kotlin.jvm.internal.s.e(color, this.overrideColor);
        this.overrideColor = color;
        return (zE && style.F(this.style)) ? false : true;
    }

    public final boolean x3(TextStyle style, List<e.Range<Placeholder>> placeholders, int minLines, int maxLines, boolean softWrap, m.b fontFamilyResolver, int overflow, c4 autoSize) {
        boolean z11 = !this.style.G(style);
        this.style = style;
        if (!kotlin.jvm.internal.s.e(this.placeholders, placeholders)) {
            this.placeholders = placeholders;
            z11 = true;
        }
        if (this.minLines != minLines) {
            this.minLines = minLines;
            z11 = true;
        }
        if (this.maxLines != maxLines) {
            this.maxLines = maxLines;
            z11 = true;
        }
        if (this.softWrap != softWrap) {
            this.softWrap = softWrap;
            z11 = true;
        }
        if (!kotlin.jvm.internal.s.e(this.fontFamilyResolver, fontFamilyResolver)) {
            this.fontFamilyResolver = fontFamilyResolver;
            z11 = true;
        }
        if (!i6.v.g(this.overflow, overflow)) {
            this.overflow = overflow;
            z11 = true;
        }
        if (kotlin.jvm.internal.s.e(null, autoSize)) {
            return z11;
        }
        return true;
    }

    public final boolean y3(x5.e text) {
        boolean zE = kotlin.jvm.internal.s.e(this.text.getText(), text.getText());
        boolean z11 = (zE && this.text.m(text)) ? false : true;
        if (z11) {
            this.text = text;
        }
        if (!zE) {
            i3();
        }
        return z11;
    }

    private w(x5.e eVar, TextStyle textStyle, m.b bVar, z30.l<? super TextLayoutResult, j0> lVar, int i11, boolean z11, int i12, int i13, List<e.Range<Placeholder>> list, z30.l<? super List<u4.g>, j0> lVar2, m mVar, u1 u1Var, c4 c4Var, z30.l<? super TextSubstitutionValue, j0> lVar3) {
        this.text = eVar;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.onTextLayout = lVar;
        this.overflow = i11;
        this.softWrap = z11;
        this.maxLines = i12;
        this.minLines = i13;
        this.placeholders = list;
        this.onPlaceholderLayout = lVar2;
        this.selectionController = mVar;
        this.overrideColor = u1Var;
        this.onShowTranslation = lVar3;
    }

    /* JADX INFO: renamed from: n3.w$a, reason: from toString */
    /* JADX INFO: compiled from: TextAnnotatedStringNode.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0014\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Ln3/w$a;", "", "Lx5/e;", "original", "substitution", "", "isShowingSubstitution", "Ln3/f;", "layoutCache", "<init>", "(Lx5/e;Lx5/e;ZLn3/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lx5/e;", "b", "()Lx5/e;", "c", "g", "(Lx5/e;)V", "Z", "d", "()Z", "f", "(Z)V", "Ln3/f;", "()Ln3/f;", "e", "(Ln3/f;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* data */ class TextSubstitutionValue {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final x5.e original;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private x5.e substitution;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private boolean isShowingSubstitution;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private f layoutCache;

        public TextSubstitutionValue(x5.e eVar, x5.e eVar2, boolean z11, f fVar) {
            this.original = eVar;
            this.substitution = eVar2;
            this.isShowingSubstitution = z11;
            this.layoutCache = fVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final f getLayoutCache() {
            return this.layoutCache;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final x5.e getOriginal() {
            return this.original;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final x5.e getSubstitution() {
            return this.substitution;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getIsShowingSubstitution() {
            return this.isShowingSubstitution;
        }

        public final void e(f fVar) {
            this.layoutCache = fVar;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) other;
            return kotlin.jvm.internal.s.e(this.original, textSubstitutionValue.original) && kotlin.jvm.internal.s.e(this.substitution, textSubstitutionValue.substitution) && this.isShowingSubstitution == textSubstitutionValue.isShowingSubstitution && kotlin.jvm.internal.s.e(this.layoutCache, textSubstitutionValue.layoutCache);
        }

        public final void f(boolean z11) {
            this.isShowingSubstitution = z11;
        }

        public final void g(x5.e eVar) {
            this.substitution = eVar;
        }

        public int hashCode() {
            int iHashCode = ((((this.original.hashCode() * 31) + this.substitution.hashCode()) * 31) + Boolean.hashCode(this.isShowingSubstitution)) * 31;
            f fVar = this.layoutCache;
            return iHashCode + (fVar == null ? 0 : fVar.hashCode());
        }

        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.original) + ", substitution=" + ((Object) this.substitution) + ", isShowingSubstitution=" + this.isShowingSubstitution + ", layoutCache=" + this.layoutCache + ')';
        }

        public /* synthetic */ TextSubstitutionValue(x5.e eVar, x5.e eVar2, boolean z11, f fVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(eVar, eVar2, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? null : fVar);
        }
    }
}
