package n2;

import android.view.View;
import android.widget.Magnifier;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import n2.n2;

/* JADX INFO: compiled from: PlatformMagnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ln2/o2;", "Ln2/m2;", "<init>", "()V", "Landroid/view/View;", "view", "", "useTextDefault", "Ll6/l;", "size", "Ll6/i;", "cornerRadius", "elevation", "clippingEnabled", "Ll6/e;", "density", "", "initialZoom", "Ln2/o2$a;", "c", "(Landroid/view/View;ZJFFZLl6/e;F)Ln2/o2$a;", "Z", "a", "()Z", "canUpdateZoom", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o2 implements m2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o2 f50740b = new o2();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final boolean canUpdateZoom = true;

    /* JADX INFO: compiled from: PlatformMagnifier.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ln2/o2$a;", "Ln2/n2$a;", "Landroid/widget/Magnifier;", "magnifier", "<init>", "(Landroid/widget/Magnifier;)V", "Lu4/e;", "sourceCenter", "magnifierCenter", "", "zoom", "Ll30/j0;", "a", "(JJF)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends n2.a {
        public a(Magnifier magnifier) {
            super(magnifier);
        }

        @Override // n2.n2.a, n2.l2
        public void a(long sourceCenter, long magnifierCenter, float zoom) {
            if (!Float.isNaN(zoom)) {
                getMagnifier().setZoom(zoom);
            }
            if ((9223372034707292159L & magnifierCenter) != 9205357640488583168L) {
                getMagnifier().show(Float.intBitsToFloat((int) (sourceCenter >> 32)), Float.intBitsToFloat((int) (sourceCenter & 4294967295L)), Float.intBitsToFloat((int) (magnifierCenter >> 32)), Float.intBitsToFloat((int) (magnifierCenter & 4294967295L)));
            } else {
                getMagnifier().show(Float.intBitsToFloat((int) (sourceCenter >> 32)), Float.intBitsToFloat((int) (sourceCenter & 4294967295L)));
            }
        }
    }

    private o2() {
    }

    @Override // n2.m2
    public boolean a() {
        return canUpdateZoom;
    }

    @Override // n2.m2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a b(View view, boolean useTextDefault, long size, float cornerRadius, float elevation, boolean clippingEnabled, l6.e density, float initialZoom) {
        if (useTextDefault) {
            return new a(new Magnifier(view));
        }
        long jI2 = density.i2(size);
        float fO1 = density.O1(cornerRadius);
        float fO12 = density.O1(elevation);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jI2 != 9205357640488583168L) {
            builder.setSize(b40.a.e(Float.intBitsToFloat((int) (jI2 >> 32))), b40.a.e(Float.intBitsToFloat((int) (jI2 & 4294967295L))));
        }
        if (!Float.isNaN(fO1)) {
            builder.setCornerRadius(fO1);
        }
        if (!Float.isNaN(fO12)) {
            builder.setElevation(fO12);
        }
        if (!Float.isNaN(initialZoom)) {
            builder.setInitialZoom(initialZoom);
        }
        builder.setClippingEnabled(clippingEnabled);
        return new a(builder.build());
    }
}
