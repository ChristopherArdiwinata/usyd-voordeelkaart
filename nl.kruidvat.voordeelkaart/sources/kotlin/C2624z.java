package kotlin;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.InterfaceC3860k0;
import kotlin.Metadata;
import z30.l;

/* JADX INFO: renamed from: p2.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BringIntoViewSpec.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\"&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005\" \u0010\u000e\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0007\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lz3/l3;", "Lp2/x;", "a", "Lz3/l3;", "c", "()Lz3/l3;", "getLocalBringIntoViewSpec$annotations", "()V", "LocalBringIntoViewSpec", "b", "Lp2/x;", "getPivotBringIntoViewSpec", "()Lp2/x;", "getPivotBringIntoViewSpec$annotations", "PivotBringIntoViewSpec", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2624z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<InterfaceC2616x> f60070a = C3881n0.i(new l() { // from class: p2.y
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C2624z.b((InterfaceC3860k0) obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC2616x f60071b = new a();

    /* JADX INFO: renamed from: p2.z$a */
    /* JADX INFO: compiled from: BringIntoViewSpec.android.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"p2/z$a", "Lp2/x;", "", "offset", "size", "containerSize", "a", "(FFF)F", "b", "F", "getParentFraction", "()F", "parentFraction", "c", "getChildFraction", "childFraction", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2616x {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final float parentFraction = 0.3f;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final float childFraction;

        a() {
        }

        @Override // kotlin.InterfaceC2616x
        public float a(float offset, float size, float containerSize) {
            float fAbs = Math.abs((size + offset) - offset);
            boolean z11 = fAbs <= containerSize;
            float f11 = (this.parentFraction * containerSize) - (this.childFraction * fAbs);
            float f12 = containerSize - f11;
            if (z11 && f12 < fAbs) {
                f11 = containerSize - fAbs;
            }
            return offset - f11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2616x b(InterfaceC3860k0 interfaceC3860k0) {
        return !((Context) interfaceC3860k0.a(AndroidCompositionLocals_androidKt.d())).getPackageManager().hasSystemFeature("android.software.leanback") ? InterfaceC2616x.INSTANCE.b() : f60071b;
    }

    public static final AbstractC3870l3<InterfaceC2616x> c() {
        return f60070a;
    }
}
