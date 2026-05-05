package w3;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r2.o;

/* JADX INFO: compiled from: Elevation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lw3/j1;", "", "<init>", "()V", "Lr2/j;", "interaction", "Li2/k;", "Ll6/i;", "a", "(Lr2/j;)Li2/k;", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f82589a = new j1();

    private j1() {
    }

    public final i2.k<l6.i> a(r2.j interaction) {
        if ((interaction instanceof o.b) || (interaction instanceof r2.b) || (interaction instanceof r2.h) || (interaction instanceof r2.e)) {
            return k1.f82595b;
        }
        return null;
    }

    public final i2.k<l6.i> b(r2.j interaction) {
        if (!(interaction instanceof o.b) && !(interaction instanceof r2.b)) {
            if (interaction instanceof r2.h) {
                return k1.f82597d;
            }
            if (interaction instanceof r2.e) {
                return k1.f82596c;
            }
            return null;
        }
        return k1.f82596c;
    }
}
