package o3;

import com.adyen.threeds2.R;
import kotlin.C2375b0;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\u000b"}, d2 = {"Ll5/a0;", "Lu4/g;", "b", "(Ll5/a0;)Lu4/g;", "Lu4/e;", "offset", "", "a", "(Lu4/g;J)Z", "Lu4/g;", "invertedInfiniteRect", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u4.g f55897a = new u4.g(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final boolean a(u4.g gVar, long j11) {
        float left = gVar.getLeft();
        float right = gVar.getRight();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32));
        if (left > fIntBitsToFloat || fIntBitsToFloat > right) {
            return false;
        }
        float top = gVar.getTop();
        float bottom = gVar.getBottom();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L));
        return top <= fIntBitsToFloat2 && fIntBitsToFloat2 <= bottom;
    }

    public static final u4.g b(InterfaceC2371a0 interfaceC2371a0) {
        u4.g gVarE = C2375b0.e(interfaceC2371a0, false, 1, null);
        return u4.h.a(interfaceC2371a0.G(gVarE.l()), interfaceC2371a0.G(gVarE.f()));
    }
}
