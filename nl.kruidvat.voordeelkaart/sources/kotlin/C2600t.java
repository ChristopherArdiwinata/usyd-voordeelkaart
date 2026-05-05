package kotlin;

import android.os.Build;
import android.view.ViewConfiguration;
import com.adyen.threeds2.R;
import h5.PointerInputChange;
import h5.n;
import java.util.List;
import kotlin.Metadata;
import l6.e;
import l6.i;

/* JADX INFO: renamed from: p2.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidScrollable.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\tJ#\u0010\u0010\u001a\u00020\u000f*\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lp2/t;", "Lp2/b2;", "Landroid/view/ViewConfiguration;", "viewConfiguration", "<init>", "(Landroid/view/ViewConfiguration;)V", "Ll6/e;", "", "e", "(Ll6/e;)F", "d", "Lh5/n;", "event", "Ll6/s;", "bounds", "Lu4/e;", "a", "(Ll6/e;Lh5/n;J)J", "Landroid/view/ViewConfiguration;", "getViewConfiguration", "()Landroid/view/ViewConfiguration;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2600t implements InterfaceC2521b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewConfiguration viewConfiguration;

    public C2600t(ViewConfiguration viewConfiguration) {
        this.viewConfiguration = viewConfiguration;
    }

    @Override // kotlin.InterfaceC2521b2
    public long a(e eVar, n nVar, long j11) {
        float f11 = -e(eVar);
        float f12 = -d(eVar);
        List<PointerInputChange> listC = nVar.c();
        u4.e eVarD = u4.e.d(u4.e.INSTANCE.c());
        int size = listC.size();
        for (int i11 = 0; i11 < size; i11++) {
            eVarD = u4.e.d(u4.e.q(eVarD.getPackedValue(), listC.get(i11).getScrollDelta()));
        }
        long packedValue = eVarD.getPackedValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (packedValue >> 32)) * f12;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (packedValue & 4294967295L)) * f11;
        return u4.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L));
    }

    public final float d(e eVar) {
        return Build.VERSION.SDK_INT > 26 ? C2567k3.f59750a.a(this.viewConfiguration) : eVar.O1(i.j(64));
    }

    public final float e(e eVar) {
        return Build.VERSION.SDK_INT > 26 ? C2567k3.f59750a.b(this.viewConfiguration) : eVar.O1(i.j(64));
    }
}
