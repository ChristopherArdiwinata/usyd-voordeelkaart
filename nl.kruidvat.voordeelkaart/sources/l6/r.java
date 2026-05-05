package l6;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: IntRect.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0004*\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ll6/o;", "offset", "Ll6/s;", "size", "Ll6/q;", "a", "(JJ)Ll6/q;", "Lu4/g;", "c", "(Ll6/q;)Lu4/g;", "b", "(Lu4/g;)Ll6/q;", "ui-unit"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {
    public static final q a(long j11, long j12) {
        return new q(o.i(j11), o.j(j11), o.i(j11) + ((int) (j12 >> 32)), o.j(j11) + ((int) (j12 & 4294967295L)));
    }

    public static final q b(u4.g gVar) {
        return new q(Math.round(gVar.getLeft()), Math.round(gVar.getTop()), Math.round(gVar.getRight()), Math.round(gVar.getBottom()));
    }

    public static final u4.g c(q qVar) {
        return new u4.g(qVar.getLeft(), qVar.getTop(), qVar.getRight(), qVar.getBottom());
    }
}
