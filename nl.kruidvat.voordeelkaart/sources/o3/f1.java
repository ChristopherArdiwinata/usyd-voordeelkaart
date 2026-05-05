package o3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: SelectionHelpers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lx5/s3;", "", "offset", "Li6/i;", "a", "(Lx5/s3;I)Li6/i;", "", "b", "(Lx5/s3;I)Z", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f1 {
    public static final i6.i a(TextLayoutResult s3Var, int i11) {
        return b(s3Var, i11) ? s3Var.y(i11) : s3Var.c(i11);
    }

    private static final boolean b(TextLayoutResult s3Var, int i11) {
        if (s3Var.getLayoutInput().getText().length() != 0) {
            int iQ = s3Var.q(i11);
            if (i11 != 0 && iQ == s3Var.q(i11 - 1)) {
                return false;
            }
            if (i11 != s3Var.getLayoutInput().getText().length() && iQ == s3Var.q(i11 + 1)) {
                return false;
            }
        }
        return true;
    }
}
