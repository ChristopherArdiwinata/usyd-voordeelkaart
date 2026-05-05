package kotlin;

import androidx.emoji2.text.e;
import com.adyen.threeds2.R;
import java.text.BreakIterator;
import kotlin.Metadata;

/* JADX INFO: compiled from: StringHelpers.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "", "index", "d", "(Ljava/lang/String;I)I", "c", "", "ifNotFound", "a", "(Ljava/lang/CharSequence;II)I", "b", "(Ljava/lang/String;II)I", "Landroidx/emoji2/text/e;", "e", "()Landroidx/emoji2/text/e;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class y3 {
    private static final int a(CharSequence charSequence, int i11, int i12) {
        return i11 <= 0 ? i12 : Character.offsetByCodePoints(charSequence, i11, -1);
    }

    public static final int b(String str, int i11, int i12) {
        if (i11 <= 0) {
            return i12;
        }
        e eVarE = e();
        if (eVarE == null) {
            return a(str, i11, i12);
        }
        int iF = eVarE.f(str, i11 - 1);
        return iF < 0 ? a(str, i11, i12) : iF;
    }

    public static final int c(String str, int i11) {
        e eVarE = e();
        Integer num = null;
        if (eVarE != null) {
            Integer numValueOf = Integer.valueOf(eVarE.d(str, i11));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i11);
    }

    public static final int d(String str, int i11) {
        e eVarE = e();
        Integer num = null;
        if (eVarE != null) {
            Integer numValueOf = Integer.valueOf(eVarE.f(str, Math.max(0, i11 - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i11);
    }

    private static final e e() {
        if (e.k()) {
            e eVarC = e.c();
            if (eVarC.g() == 1) {
                return eVarC;
            }
        }
        return null;
    }
}
