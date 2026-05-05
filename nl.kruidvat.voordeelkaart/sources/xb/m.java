package xb;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImagePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lxb/m;", "Lz4/c;", "Lwb/n;", "image", "<init>", "(Lwb/n;)V", "Lx4/f;", "Ll30/j0;", "m", "(Lx4/f;)V", "h", "Lwb/n;", "getImage", "()Lwb/n;", "Lu4/k;", "k", "()J", "intrinsicSize", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m extends z4.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final wb.n image;

    public m(wb.n nVar) {
        this.image = nVar;
    }

    @Override // z4.c
    /* JADX INFO: renamed from: k */
    public long getIntrinsicSize() {
        int i11 = this.image.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        float f11 = i11 > 0 ? i11 : Float.NaN;
        int i12 = this.image.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        return u4.k.d((((long) Float.floatToRawIntBits(i12 > 0 ? i12 : Float.NaN)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11)) << 32));
    }

    @Override // z4.c
    protected void m(x4.f fVar) {
        int i11 = this.image.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        float fIntBitsToFloat = i11 > 0 ? Float.intBitsToFloat((int) (fVar.a() >> 32)) / i11 : 1.0f;
        int i12 = this.image.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        float fIntBitsToFloat2 = i12 > 0 ? Float.intBitsToFloat((int) (fVar.a() & 4294967295L)) / i12 : 1.0f;
        long jC = u4.e.INSTANCE.c();
        x4.d drawContext = fVar.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().g(fIntBitsToFloat, fIntBitsToFloat2, jC);
            this.image.e(n.c(fVar.getDrawContext().e()));
        } finally {
            drawContext.e().n();
            drawContext.g(jA);
        }
    }
}
