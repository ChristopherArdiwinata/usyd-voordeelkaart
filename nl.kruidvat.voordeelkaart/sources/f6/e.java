package f6;

import android.graphics.Typeface;
import b6.FontWeight;
import b6.b1;
import b6.m;
import b6.z;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import x5.Placeholder;
import x5.SpanStyle;
import x5.TextStyle;
import x5.a0;
import x5.e;

/* JADX INFO: compiled from: AndroidParagraphIntrinsics.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\u00020.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010/\u001a\u0004\b$\u00100R\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b)\u00105R\u0018\u00109\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010B\u001a\u00020>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b3\u0010AR\u0014\u0010E\u001a\u00020C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010DR\u0014\u0010F\u001a\u00020C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010DR\u0014\u0010H\u001a\u00020:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010G¨\u0006I"}, d2 = {"Lf6/e;", "Lx5/a0;", "", "text", "Lx5/b4;", "style", "", "Lx5/e$d;", "Lx5/e$a;", "annotations", "Lx5/f0;", "placeholders", "Lb6/m$b;", "fontFamilyResolver", "Ll6/e;", "density", "<init>", "(Ljava/lang/String;Lx5/b4;Ljava/util/List;Ljava/util/List;Lb6/m$b;Ll6/e;)V", "a", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "b", "Lx5/b4;", "h", "()Lx5/b4;", "c", "Ljava/util/List;", "getAnnotations", "()Ljava/util/List;", "d", "getPlaceholders", "e", "Lb6/m$b;", "getFontFamilyResolver", "()Lb6/m$b;", "f", "Ll6/e;", "getDensity", "()Ll6/e;", "Lf6/i;", "g", "Lf6/i;", "j", "()Lf6/i;", "textPaint", "", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "charSequence", "Ly5/t;", "i", "Ly5/t;", "()Ly5/t;", "layoutIntrinsics", "Lf6/v;", "Lf6/v;", "resolvedTypefaces", "", "k", "Z", "emojiCompatProcessed", "", "l", "I", "()I", "textDirectionHeuristic", "", "()F", "maxIntrinsicWidth", "minIntrinsicWidth", "()Z", "hasStaleResolvedFonts", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextStyle style;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<e.Range<? extends e.a>> annotations;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final List<e.Range<Placeholder>> placeholders;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final m.b fontFamilyResolver;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final l6.e density;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final i textPaint;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final CharSequence charSequence;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final y5.t layoutIntrinsics;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private v resolvedTypefaces;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean emojiCompatProcessed;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final int textDirectionHeuristic;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Collection, java.util.List, java.util.List<? extends x5.e$d<? extends x5.e$a>>, java.util.List<x5.e$d<? extends x5.e$a>>] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List<x5.e$d<? extends x5.e$a>>] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    public e(String str, TextStyle textStyle, List<? extends e.Range<? extends e.a>> list, List<e.Range<Placeholder>> list2, m.b bVar, l6.e eVar) {
        Object obj;
        ?? arrayList;
        this.text = str;
        this.style = textStyle;
        this.annotations = list;
        this.placeholders = list2;
        this.fontFamilyResolver = bVar;
        this.density = eVar;
        i iVar = new i(1, eVar.getDensity());
        this.textPaint = iVar;
        this.emojiCompatProcessed = !f.c(textStyle) ? false : q.f27422a.a().getValue().booleanValue();
        this.textDirectionHeuristic = f.d(textStyle.B(), textStyle.u());
        z30.r rVar = new z30.r() { // from class: f6.d
            @Override // z30.r
            public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) {
                return e.e(this.f27391a, (b6.m) obj2, (FontWeight) obj3, (z) obj4, (b6.a0) obj5);
            }
        };
        g6.e.e(iVar, textStyle.E());
        SpanStyle spanStyle = textStyle.getSpanStyle();
        int size = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i11);
            if (((e.Range) obj).g() instanceof SpanStyle) {
                break;
            } else {
                i11++;
            }
        }
        SpanStyle spanStyleA = g6.e.a(iVar, spanStyle, rVar, eVar, obj != null);
        if (spanStyleA != null) {
            int size2 = this.annotations.size() + 1;
            arrayList = new ArrayList(size2);
            int i12 = 0;
            while (i12 < size2) {
                arrayList.add(i12 == 0 ? new e.Range<>(spanStyleA, 0, this.text.length()) : this.annotations.get(i12 - 1));
                i12++;
            }
        } else {
            arrayList = this.annotations;
        }
        CharSequence charSequenceA = c.a(this.text, this.textPaint.getTextSize(), this.style, arrayList, this.placeholders, this.density, rVar, this.emojiCompatProcessed);
        this.charSequence = charSequenceA;
        this.layoutIntrinsics = new y5.t(charSequenceA, this.textPaint, this.textDirectionHeuristic);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typeface e(e eVar, b6.m mVar, FontWeight fontWeight, z zVar, b6.a0 a0Var) {
        InterfaceC3928t5<Object> interfaceC3928t5A = eVar.fontFamilyResolver.a(mVar, fontWeight, zVar.getValue(), a0Var.getValue());
        if (interfaceC3928t5A instanceof b1.b) {
            Object value = ((b1.b) interfaceC3928t5A).getValue();
            kotlin.jvm.internal.s.g(value, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) value;
        }
        v vVar = new v(interfaceC3928t5A, eVar.resolvedTypefaces);
        eVar.resolvedTypefaces = vVar;
        return vVar.a();
    }

    @Override // x5.a0
    public float a() {
        return this.layoutIntrinsics.i();
    }

    @Override // x5.a0
    public boolean b() {
        v vVar = this.resolvedTypefaces;
        if (vVar != null ? vVar.b() : false) {
            return true;
        }
        return !this.emojiCompatProcessed && f.c(this.style) && q.f27422a.a().getValue().booleanValue();
    }

    @Override // x5.a0
    public float d() {
        return this.layoutIntrinsics.j();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final CharSequence getCharSequence() {
        return this.charSequence;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final y5.t getLayoutIntrinsics() {
        return this.layoutIntrinsics;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final TextStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getTextDirectionHeuristic() {
        return this.textDirectionHeuristic;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final i getTextPaint() {
        return this.textPaint;
    }
}
