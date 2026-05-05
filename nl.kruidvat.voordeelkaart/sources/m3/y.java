package m3;

import android.view.inputmethod.CursorAnchorInfo;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: LegacyCursorAnchorInfoBuilder.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lm3/y;", "", "<init>", "()V", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "Lx5/s3;", "textLayoutResult", "Lu4/g;", "innerTextFieldBounds", "a", "(Landroid/view/inputmethod/CursorAnchorInfo$Builder;Lx5/s3;Lu4/g;)Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f49129a = new y();

    private y() {
    }

    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, TextLayoutResult textLayoutResult, u4.g innerTextFieldBounds) {
        int iF;
        int iN;
        int iN2;
        if (!innerTextFieldBounds.o() && (iN = f40.k.n(textLayoutResult.r(innerTextFieldBounds.getTop()), 0, (iF = f40.k.f(textLayoutResult.n() - 1, 0)))) <= (iN2 = f40.k.n(textLayoutResult.r(innerTextFieldBounds.getBottom()), 0, iF))) {
            while (true) {
                builder.addVisibleLineBounds(textLayoutResult.s(iN), textLayoutResult.v(iN), textLayoutResult.t(iN), textLayoutResult.m(iN));
                if (iN == iN2) {
                    break;
                }
                iN++;
            }
        }
        return builder;
    }
}
