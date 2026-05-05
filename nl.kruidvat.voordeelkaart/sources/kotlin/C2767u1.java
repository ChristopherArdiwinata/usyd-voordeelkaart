package kotlin;

import com.adyen.threeds2.R;
import i2.k;
import kotlin.Metadata;
import l6.i;
import r2.b;
import r2.e;
import r2.h;
import r2.j;
import r2.o;

/* JADX INFO: renamed from: p3.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Elevation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lp3/u1;", "", "<init>", "()V", "Lr2/j;", "interaction", "Li2/k;", "Ll6/i;", "a", "(Lr2/j;)Li2/k;", "b", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2767u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2767u1 f60743a = new C2767u1();

    private C2767u1() {
    }

    public final k<i> a(j interaction) {
        if ((interaction instanceof o.b) || (interaction instanceof b) || (interaction instanceof h) || (interaction instanceof e)) {
            return C2773v1.f60762a;
        }
        return null;
    }

    public final k<i> b(j interaction) {
        if (!(interaction instanceof o.b) && !(interaction instanceof b)) {
            if (interaction instanceof h) {
                return C2773v1.f60764c;
            }
            if (interaction instanceof e) {
                return C2773v1.f60763b;
            }
            return null;
        }
        return C2773v1.f60763b;
    }
}
