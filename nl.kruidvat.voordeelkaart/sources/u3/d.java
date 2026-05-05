package u3;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: RippleAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t¨\u0006\u000b"}, d2 = {"Ll6/e;", "", "bounded", "Lu4/k;", "size", "", "a", "(Ll6/e;ZJ)F", "Ll6/i;", "F", "BoundedRippleExtraRadius", "material-ripple"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f75001a = l6.i.j(10);

    public static final float a(l6.e eVar, boolean z11, long j11) {
        float fK = u4.e.k(u4.f.a(u4.k.i(j11), u4.k.g(j11))) / 2.0f;
        return z11 ? fK + eVar.O1(f75001a) : fK;
    }
}
