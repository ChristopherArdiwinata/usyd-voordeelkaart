package n3;

import b6.m;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.List;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.c4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n3.w;
import n5.h0;
import v4.u1;
import x5.Placeholder;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: SelectableTextAnnotatedStringNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BÓ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0013\u0010+\u001a\u00020\r*\u00020*H\u0016¢\u0006\u0004\b+\u0010,J#\u00103\u001a\u000202*\u00020-2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b3\u00104J#\u00108\u001a\u00020\u0013*\u0002052\u0006\u0010/\u001a\u0002062\u0006\u00107\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u00109J#\u0010;\u001a\u00020\u0013*\u0002052\u0006\u0010/\u001a\u0002062\u0006\u0010:\u001a\u00020\u0013H\u0016¢\u0006\u0004\b;\u00109J#\u0010<\u001a\u00020\u0013*\u0002052\u0006\u0010/\u001a\u0002062\u0006\u00107\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u00109J#\u0010=\u001a\u00020\u0013*\u0002052\u0006\u0010/\u001a\u0002062\u0006\u0010:\u001a\u00020\u0013H\u0016¢\u0006\u0004\b=\u00109J\u00ad\u0001\u0010?\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010>\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b?\u0010@R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Ln3/i;", "Ln5/m;", "Ln5/e0;", "Ln5/t;", "Ln5/v;", "Lx5/e;", "text", "Lx5/b4;", "style", "Lb6/m$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lx5/s3;", "Ll30/j0;", "onTextLayout", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "Lu4/g;", "onPlaceholderLayout", "Ln3/m;", "selectionController", "Lv4/u1;", "overrideColor", "Lc3/c4;", "autoSize", "Ln3/w$a;", "onShowTranslation", "<init>", "(Lx5/e;Lx5/b4;Lb6/m$b;Lz30/l;IZIILjava/util/List;Lz30/l;Ln3/m;Lv4/u1;Lc3/c4;Lz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll5/a0;", "coordinates", "s", "(Ll5/a0;)V", "Lx4/c;", "l", "(Lx4/c;)V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", OTUXParamsKeys.OT_UX_HEIGHT, "v", "(Ll5/w;Ll5/v;I)I", OTUXParamsKeys.OT_UX_WIDTH, "G", "M", "C", "color", "f3", "(Lx5/e;Lx5/b4;Ljava/util/List;IIZLb6/m$b;ILz30/l;Lz30/l;Ln3/m;Lv4/u1;Lc3/c4;)V", "r", "Ln3/m;", "x", "Lz30/l;", "Ln3/w;", "y", "Ln3/w;", "textAnnotatedStringNode", "D2", "()Z", "shouldAutoInvalidate", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i extends n5.m implements n5.e0, n5.t, n5.v {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private m selectionController;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super w.TextSubstitutionValue, j0> onShowTranslation;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final w textAnnotatedStringNode;

    public /* synthetic */ i(x5.e eVar, TextStyle textStyle, m.b bVar, z30.l lVar, int i11, boolean z11, int i12, int i13, List list, z30.l lVar2, m mVar, u1 u1Var, c4 c4Var, z30.l lVar3, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, lVar, i11, z11, i12, i13, list, lVar2, mVar, u1Var, c4Var, lVar3);
    }

    @Override // n5.e0
    public int C(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return this.textAnnotatedStringNode.o3(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // n5.e0
    public int G(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return this.textAnnotatedStringNode.s3(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // n5.e0
    public int M(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return this.textAnnotatedStringNode.p3(interfaceC2457w, interfaceC2454v, i11);
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        return this.textAnnotatedStringNode.q3(interfaceC2461x0, interfaceC2451u0, j11);
    }

    public final void f3(x5.e text, TextStyle style, List<e.Range<Placeholder>> placeholders, int minLines, int maxLines, boolean softWrap, m.b fontFamilyResolver, int overflow, z30.l<? super TextLayoutResult, j0> onTextLayout, z30.l<? super List<u4.g>, j0> onPlaceholderLayout, m selectionController, u1 color, c4 autoSize) {
        w wVar = this.textAnnotatedStringNode;
        wVar.j3(wVar.w3(color, style), this.textAnnotatedStringNode.y3(text), this.textAnnotatedStringNode.x3(style, placeholders, minLines, maxLines, softWrap, fontFamilyResolver, overflow, autoSize), this.textAnnotatedStringNode.v3(onTextLayout, onPlaceholderLayout, selectionController, this.onShowTranslation));
        this.selectionController = selectionController;
        h0.b(this);
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        this.textAnnotatedStringNode.k3(cVar);
    }

    @Override // n5.v
    public void s(InterfaceC2371a0 coordinates) {
        m mVar = this.selectionController;
        if (mVar != null) {
            mVar.l(coordinates);
        }
    }

    @Override // n5.e0
    public int v(InterfaceC2457w interfaceC2457w, InterfaceC2454v interfaceC2454v, int i11) {
        return this.textAnnotatedStringNode.t3(interfaceC2457w, interfaceC2454v, i11);
    }

    private i(x5.e eVar, TextStyle textStyle, m.b bVar, z30.l<? super TextLayoutResult, j0> lVar, int i11, boolean z11, int i12, int i13, List<e.Range<Placeholder>> list, z30.l<? super List<u4.g>, j0> lVar2, m mVar, u1 u1Var, c4 c4Var, z30.l<? super w.TextSubstitutionValue, j0> lVar3) {
        this.selectionController = mVar;
        this.onShowTranslation = lVar3;
        this.textAnnotatedStringNode = (w) Z2(new w(eVar, textStyle, bVar, lVar, i11, z11, i12, i13, list, lVar2, this.selectionController, u1Var, c4Var, this.onShowTranslation, null));
        if (this.selectionController != null) {
            return;
        }
        s2.e.b("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        throw new KotlinNothingValueException();
    }

    public /* synthetic */ i(x5.e eVar, TextStyle textStyle, m.b bVar, z30.l lVar, int i11, boolean z11, int i12, int i13, List list, z30.l lVar2, m mVar, u1 u1Var, c4 c4Var, z30.l lVar3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, (i14 & 8) != 0 ? null : lVar, (i14 & 16) != 0 ? i6.v.INSTANCE.a() : i11, (i14 & 32) != 0 ? true : z11, (i14 & 64) != 0 ? Integer.MAX_VALUE : i12, (i14 & 128) != 0 ? 1 : i13, (i14 & 256) != 0 ? null : list, (i14 & 512) != 0 ? null : lVar2, (i14 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : mVar, (i14 & 2048) != 0 ? null : u1Var, (i14 & 4096) != 0 ? null : c4Var, (i14 & 8192) != 0 ? null : lVar3, null);
    }
}
