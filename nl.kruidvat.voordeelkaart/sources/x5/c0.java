package x5;

import b6.m;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import x5.e;

/* JADX INFO: compiled from: Paragraph.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\u001au\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u000b0\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a1\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u0010*\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"", "text", "Lx5/b4;", "style", "Ll6/c;", "constraints", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "", "Lx5/e$d;", "Lx5/g3;", "spanStyles", "Lx5/f0;", "placeholders", "", "maxLines", "Li6/v;", "overflow", "Lx5/x;", "a", "(Ljava/lang/String;Lx5/b4;JLl6/e;Lb6/m$b;Ljava/util/List;Ljava/util/List;II)Lx5/x;", "Lx5/a0;", "paragraphIntrinsics", "c", "(Lx5/a0;JII)Lx5/x;", "", "d", "(F)I", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c0 {
    public static final x a(String str, TextStyle textStyle, long j11, l6.e eVar, m.b bVar, List<e.Range<SpanStyle>> list, List<e.Range<Placeholder>> list2, int i11, int i12) {
        return f6.g.b(str, textStyle, list, list2, i11, i12, j11, eVar, bVar);
    }

    public static final x c(a0 a0Var, long j11, int i11, int i12) {
        return f6.g.a(a0Var, i11, i12, j11);
    }

    public static final int d(float f11) {
        return (int) Math.ceil(f11);
    }
}
