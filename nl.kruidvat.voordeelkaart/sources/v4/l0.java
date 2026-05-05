package v4;

import android.graphics.Bitmap;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidImageBitmap.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Lv4/l0;", "Lv4/f3;", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Landroid/graphics/Bitmap;)V", "Ll30/j0;", "a", "()V", "b", "Landroid/graphics/Bitmap;", "e", "()Landroid/graphics/Bitmap;", "", "c", "()I", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lv4/g3;", "d", "config", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 implements f3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Bitmap bitmap;

    public l0(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    @Override // v4.f3
    public void a() {
        this.bitmap.prepareToDraw();
    }

    @Override // v4.f3
    public int b() {
        return this.bitmap.getHeight();
    }

    @Override // v4.f3
    public int c() {
        return this.bitmap.getWidth();
    }

    @Override // v4.f3
    public int d() {
        Bitmap.Config config = this.bitmap.getConfig();
        kotlin.jvm.internal.s.f(config);
        return o0.e(config);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }
}
