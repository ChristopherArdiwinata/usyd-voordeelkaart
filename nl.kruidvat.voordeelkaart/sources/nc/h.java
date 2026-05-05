package nc;

import android.graphics.Canvas;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import kotlin.Metadata;
import wb.n;

/* JADX INFO: compiled from: SvgImage.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u001eR\u0014\u0010\"\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010!¨\u0006#"}, d2 = {"Lnc/h;", "Lwb/n;", "Lcom/caverock/androidsvg/g;", "svg", "Lcom/caverock/androidsvg/f;", "renderOptions", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(Lcom/caverock/androidsvg/g;Lcom/caverock/androidsvg/f;II)V", "Landroid/graphics/Canvas;", "Lcoil3/Canvas;", "canvas", "Ll30/j0;", "e", "(Landroid/graphics/Canvas;)V", "a", "Lcom/caverock/androidsvg/g;", "getSvg", "()Lcom/caverock/androidsvg/g;", "b", "Lcom/caverock/androidsvg/f;", "getRenderOptions", "()Lcom/caverock/androidsvg/f;", "c", "I", "()I", "d", "", "()J", "size", "", "()Z", "shareable", "coil-svg_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.caverock.androidsvg.g svg;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.caverock.androidsvg.f renderOptions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int width;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int height;

    public h(com.caverock.androidsvg.g gVar, com.caverock.androidsvg.f fVar, int i11, int i12) {
        this.svg = gVar;
        this.renderOptions = fVar;
        this.width = i11;
        this.height = i12;
    }

    @Override // wb.n
    public long a() {
        return ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLSX;
    }

    @Override // wb.n
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getHeight() {
        return this.height;
    }

    @Override // wb.n
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getWidth() {
        return this.width;
    }

    @Override // wb.n
    /* JADX INFO: renamed from: d */
    public boolean getShareable() {
        return true;
    }

    @Override // wb.n
    public void e(Canvas canvas) {
        this.svg.o(canvas, this.renderOptions);
    }
}
