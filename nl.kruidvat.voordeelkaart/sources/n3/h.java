package n3;

import b6.m;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.c4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import n5.z0;
import v4.u1;
import x5.Placeholder;
import x5.TextLayoutResult;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: SelectableTextAnnotatedStringElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B»\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u0014\u0012\u001e\b\u0002\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010'H\u0096\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00103R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00105R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00105R\"\u0010\u0017\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u0015\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R*\u0010\u0019\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00103R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, d2 = {"Ln3/h;", "Ln5/z0;", "Ln3/i;", "Lx5/e;", "text", "Lx5/b4;", "style", "Lb6/m$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lx5/s3;", "Ll30/j0;", "onTextLayout", "Li6/v;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "Lu4/g;", "onPlaceholderLayout", "Ln3/m;", "selectionController", "Lv4/u1;", "color", "Lc3/c4;", "autoSize", "<init>", "(Lx5/e;Lx5/b4;Lb6/m$b;Lz30/l;IZIILjava/util/List;Lz30/l;Ln3/m;Lv4/u1;Lc3/c4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "()Ln3/i;", "node", "g", "(Ln3/i;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "d", "Lx5/e;", "e", "Lx5/b4;", "f", "Lb6/m$b;", "Lz30/l;", "h", "I", "i", "Z", "j", "k", "l", "Ljava/util/List;", "m", "n", "Ln3/m;", "o", "Lv4/u1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h extends z0<i> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final x5.e text;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextStyle style;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final m.b fontFamilyResolver;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final z30.l<TextLayoutResult, j0> onTextLayout;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final int overflow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final boolean softWrap;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final int maxLines;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int minLines;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final z30.l<List<u4.g>, j0> onPlaceholderLayout;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final m selectionController;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final u1 color;

    public /* synthetic */ h(x5.e eVar, TextStyle textStyle, m.b bVar, z30.l lVar, int i11, boolean z11, int i12, int i13, List list, z30.l lVar2, m mVar, u1 u1Var, c4 c4Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, textStyle, bVar, lVar, i11, z11, i12, i13, list, lVar2, mVar, u1Var, c4Var);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public i a() {
        return new i(this.text, this.style, this.fontFamilyResolver, this.onTextLayout, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, this.onPlaceholderLayout, this.selectionController, this.color, null, null, 8192, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof h)) {
            return false;
        }
        h hVar = (h) other;
        return kotlin.jvm.internal.s.e(this.color, hVar.color) && kotlin.jvm.internal.s.e(this.text, hVar.text) && kotlin.jvm.internal.s.e(this.style, hVar.style) && kotlin.jvm.internal.s.e(this.placeholders, hVar.placeholders) && kotlin.jvm.internal.s.e(this.fontFamilyResolver, hVar.fontFamilyResolver) && kotlin.jvm.internal.s.e(null, null) && this.onTextLayout == hVar.onTextLayout && i6.v.g(this.overflow, hVar.overflow) && this.softWrap == hVar.softWrap && this.maxLines == hVar.maxLines && this.minLines == hVar.minLines && this.onPlaceholderLayout == hVar.onPlaceholderLayout && kotlin.jvm.internal.s.e(this.selectionController, hVar.selectionController);
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(i node) {
        node.f3(this.text, this.style, this.placeholders, this.minLines, this.maxLines, this.softWrap, this.fontFamilyResolver, this.overflow, this.onTextLayout, this.onPlaceholderLayout, this.selectionController, this.color, null);
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.style.hashCode()) * 31) + this.fontFamilyResolver.hashCode()) * 31;
        z30.l<TextLayoutResult, j0> lVar = this.onTextLayout;
        int iHashCode2 = (((((((((iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31) + i6.v.h(this.overflow)) * 31) + Boolean.hashCode(this.softWrap)) * 31) + this.maxLines) * 31) + this.minLines) * 31;
        List<e.Range<Placeholder>> list = this.placeholders;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        z30.l<List<u4.g>, j0> lVar2 = this.onPlaceholderLayout;
        int iHashCode4 = (iHashCode3 + (lVar2 != null ? lVar2.hashCode() : 0)) * 31;
        m mVar = this.selectionController;
        int iHashCode5 = (iHashCode4 + (mVar != null ? mVar.hashCode() : 0)) * 961;
        u1 u1Var = this.color;
        return iHashCode5 + (u1Var != null ? u1Var.hashCode() : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h(x5.e eVar, TextStyle textStyle, m.b bVar, z30.l<? super TextLayoutResult, j0> lVar, int i11, boolean z11, int i12, int i13, List<e.Range<Placeholder>> list, z30.l<? super List<u4.g>, j0> lVar2, m mVar, u1 u1Var, c4 c4Var) {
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
        this.color = u1Var;
    }
}
