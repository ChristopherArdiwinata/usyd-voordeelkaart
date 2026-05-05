package kotlin;

import b6.m;
import com.adyen.threeds2.R;
import i6.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x5.Placeholder;
import x5.TextStyle;
import x5.e;

/* JADX INFO: compiled from: TextDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001as\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "", "a", "(F)I", "Lc3/e4;", "current", "Lx5/e;", "text", "Lx5/b4;", "style", "Ll6/e;", "density", "Lb6/m$b;", "fontFamilyResolver", "", "softWrap", "Li6/v;", "overflow", "maxLines", "minLines", "", "Lx5/e$d;", "Lx5/f0;", "placeholders", "b", "(Lc3/e4;Lx5/e;Lx5/b4;Ll6/e;Lb6/m$b;ZIIILjava/util/List;)Lc3/e4;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f4 {
    public static final int a(float f11) {
        return Math.round((float) Math.ceil(f11));
    }

    public static final e4 b(e4 e4Var, e eVar, TextStyle textStyle, l6.e eVar2, m.b bVar, boolean z11, int i11, int i12, int i13, List<e.Range<Placeholder>> list) {
        m.b bVar2;
        boolean z12;
        int i14;
        int i15;
        int i16;
        List<e.Range<Placeholder>> list2;
        if (s.e(e4Var.getText(), eVar) && s.e(e4Var.getStyle(), textStyle)) {
            z12 = z11;
            if (e4Var.getSoftWrap() == z12) {
                i14 = i11;
                if (!v.g(e4Var.getOverflow(), i14)) {
                    bVar2 = bVar;
                    i15 = i12;
                    i16 = i13;
                    list2 = list;
                    return new e4(eVar, textStyle, i15, i16, z12, i14, eVar2, bVar2, list2, null);
                }
                i15 = i12;
                if (e4Var.getMaxLines() != i15) {
                    bVar2 = bVar;
                    i16 = i13;
                    list2 = list;
                    return new e4(eVar, textStyle, i15, i16, z12, i14, eVar2, bVar2, list2, null);
                }
                i16 = i13;
                if (e4Var.getMinLines() != i16 || !s.e(e4Var.getDensity(), eVar2)) {
                    bVar2 = bVar;
                    list2 = list;
                    return new e4(eVar, textStyle, i15, i16, z12, i14, eVar2, bVar2, list2, null);
                }
                list2 = list;
                if (s.e(e4Var.h(), list2)) {
                    bVar2 = bVar;
                    if (e4Var.getFontFamilyResolver() == bVar2) {
                        return e4Var;
                    }
                } else {
                    bVar2 = bVar;
                }
                return new e4(eVar, textStyle, i15, i16, z12, i14, eVar2, bVar2, list2, null);
            }
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            z12 = z11;
        }
        i14 = i11;
        i15 = i12;
        i16 = i13;
        list2 = list;
        return new e4(eVar, textStyle, i15, i16, z12, i14, eVar2, bVar2, list2, null);
    }

    public static /* synthetic */ e4 c(e4 e4Var, e eVar, TextStyle textStyle, l6.e eVar2, m.b bVar, boolean z11, int i11, int i12, int i13, List list, int i14, Object obj) {
        if ((i14 & 32) != 0) {
            z11 = true;
        }
        if ((i14 & 64) != 0) {
            i11 = v.INSTANCE.a();
        }
        if ((i14 & 128) != 0) {
            i12 = Integer.MAX_VALUE;
        }
        if ((i14 & 256) != 0) {
            i13 = 1;
        }
        return b(e4Var, eVar, textStyle, eVar2, bVar, z11, i11, i12, i13, list);
    }
}
