package oc;

import android.graphics.RectF;
import com.adyen.threeds2.R;
import com.caverock.androidsvg.SVGParseException;
import com.caverock.androidsvg.f;
import com.caverock.androidsvg.g;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import lc.Options;
import nc.c;
import nc.h;
import nc.i;
import wb.n;

/* JADX INFO: compiled from: parseSvg.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R(\u0010 \u001a\u0004\u0018\u00010\u001b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0011\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010\u0012\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010#¨\u0006$"}, d2 = {"Loc/a;", "Lnc/c;", "Lcom/caverock/androidsvg/g;", "svg", "<init>", "(Lcom/caverock/androidsvg/g;)V", "", "value", "Ll30/j0;", "a", "(Ljava/lang/String;)V", "e", "Llc/m;", "options", "d", "(Llc/m;)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Lwb/n;", "h", "(II)Lwb/n;", "Lcom/caverock/androidsvg/g;", "Lcom/caverock/androidsvg/f;", "b", "Lcom/caverock/androidsvg/f;", "renderOptions", "Lnc/c$b;", "g", "()Lnc/c$b;", "f", "(Lnc/c$b;)V", "viewBox", "", "c", "()F", "coil-svg_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class a implements nc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g svg;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private f renderOptions;

    public a(g gVar) {
        this.svg = gVar;
    }

    @Override // nc.c
    public void a(String value) throws SVGParseException {
        this.svg.t(value);
    }

    @Override // nc.c
    public float b() {
        return this.svg.f();
    }

    @Override // nc.c
    public float c() {
        return this.svg.h();
    }

    @Override // nc.c
    public void d(Options options) {
        String strA = nc.b.a(options);
        if (strA != null) {
            f fVar = new f();
            fVar.a(strA);
            this.renderOptions = fVar;
        }
    }

    @Override // nc.c
    public void e(String value) throws SVGParseException {
        this.svg.r(value);
    }

    @Override // nc.c
    public void f(c.ViewBox viewBox) {
        if (viewBox == null) {
            throw new UnsupportedOperationException();
        }
        this.svg.s(viewBox.getLeft(), viewBox.getTop(), i.b(viewBox), i.a(viewBox));
    }

    @Override // nc.c
    public c.ViewBox g() {
        RectF rectFG = this.svg.g();
        if (rectFG != null) {
            return new c.ViewBox(rectFG.left, rectFG.top, rectFG.right, rectFG.bottom);
        }
        return null;
    }

    @Override // nc.c
    public n h(int width, int height) {
        return new h(this.svg, this.renderOptions, width, height);
    }
}
