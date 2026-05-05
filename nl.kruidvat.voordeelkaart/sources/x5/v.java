package x5;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MultiParagraph.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0013\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"", "Lx5/y;", "paragraphInfoList", "", "index", "b", "(Ljava/util/List;I)I", "", "y", "e", "(Ljava/util/List;F)I", "Lx5/z3;", "range", "Lkotlin/Function1;", "Ll30/j0;", "action", "f", "(Ljava/util/List;JLz30/l;)V", "lineIndex", "d", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v {
    public static final int b(List<ParagraphInfo> list, int i11) {
        int i12;
        int endIndex = ((ParagraphInfo) kotlin.collections.u.E0(list)).getEndIndex();
        boolean z11 = false;
        if (!(i11 <= ((ParagraphInfo) kotlin.collections.u.E0(list)).getEndIndex())) {
            d6.a.a("Index " + i11 + " should be less or equal than last line's end " + endIndex);
        }
        int size = list.size() - 1;
        int i13 = 0;
        while (true) {
            if (i13 > size) {
                i12 = -(i13 + 1);
                break;
            }
            i12 = (i13 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i12);
            byte b11 = paragraphInfo.getStartIndex() > i11 ? (byte) 1 : paragraphInfo.getEndIndex() <= i11 ? (byte) -1 : (byte) 0;
            if (b11 >= 0) {
                if (b11 <= 0) {
                    break;
                }
                size = i12 - 1;
            } else {
                i13 = i12 + 1;
            }
        }
        if (i12 >= 0 && i12 < list.size()) {
            z11 = true;
        }
        if (!z11) {
            d6.a.a("Found paragraph index " + i12 + " should be in range [0, " + list.size() + ").\nDebug info: index=" + i11 + ", paragraphs=[" + n6.b.e(list, null, null, null, 0, null, new z30.l() { // from class: x5.u
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return v.c((ParagraphInfo) obj);
                }
            }, 31, null) + ']');
        }
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(ParagraphInfo paragraphInfo) {
        return '[' + paragraphInfo.getStartIndex() + ", " + paragraphInfo.getEndIndex() + ')';
    }

    public static final int d(List<ParagraphInfo> list, int i11) {
        int size = list.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i13);
            byte b11 = paragraphInfo.getStartLineIndex() > i11 ? (byte) 1 : paragraphInfo.getEndLineIndex() <= i11 ? (byte) -1 : (byte) 0;
            if (b11 < 0) {
                i12 = i13 + 1;
            } else {
                if (b11 <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    public static final int e(List<ParagraphInfo> list, float f11) {
        if (f11 <= 0.0f) {
            return 0;
        }
        if (f11 >= ((ParagraphInfo) kotlin.collections.u.E0(list)).getBottom()) {
            return kotlin.collections.u.p(list);
        }
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            ParagraphInfo paragraphInfo = list.get(i12);
            byte b11 = paragraphInfo.getTop() > f11 ? (byte) 1 : paragraphInfo.getBottom() <= f11 ? (byte) -1 : (byte) 0;
            if (b11 < 0) {
                i11 = i12 + 1;
            } else {
                if (b11 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final void f(List<ParagraphInfo> list, long j11, z30.l<? super ParagraphInfo, l30.j0> lVar) {
        int size = list.size();
        for (int iB = b(list, z3.l(j11)); iB < size; iB++) {
            ParagraphInfo paragraphInfo = list.get(iB);
            if (paragraphInfo.getStartIndex() >= z3.k(j11)) {
                return;
            }
            if (paragraphInfo.getStartIndex() != paragraphInfo.getEndIndex()) {
                lVar.invoke(paragraphInfo);
            }
        }
    }
}
