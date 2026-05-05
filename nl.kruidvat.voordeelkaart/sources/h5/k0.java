package h5;

import android.view.MotionEvent;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerInteropUtils.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\t\u0010\b\u001a-\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0010\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lh5/n;", "Lu4/e;", "offset", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "Ll30/j0;", "block", "c", "(Lh5/n;JLz30/l;)V", "b", "", "nowMillis", "a", "(JLz30/l;)V", "", "cancel", "d", "(Lh5/n;JLz30/l;Z)V", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k0 {
    public static final void a(long j11, z30.l<? super MotionEvent, l30.j0> lVar) {
        MotionEvent motionEventObtain = MotionEvent.obtain(j11, j11, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setSource(0);
        lVar.invoke(motionEventObtain);
        motionEventObtain.recycle();
    }

    public static final void b(n nVar, long j11, z30.l<? super MotionEvent, l30.j0> lVar) {
        d(nVar, j11, lVar, true);
    }

    public static final void c(n nVar, long j11, z30.l<? super MotionEvent, l30.j0> lVar) {
        d(nVar, j11, lVar, false);
    }

    private static final void d(n nVar, long j11, z30.l<? super MotionEvent, l30.j0> lVar, boolean z11) {
        MotionEvent motionEventG = nVar.g();
        if (motionEventG == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEventG.getAction();
        if (z11) {
            motionEventG.setAction(3);
        }
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        motionEventG.offsetLocation(-Float.intBitsToFloat(i11), -Float.intBitsToFloat(i12));
        lVar.invoke(motionEventG);
        motionEventG.offsetLocation(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12));
        motionEventG.setAction(action);
    }
}
