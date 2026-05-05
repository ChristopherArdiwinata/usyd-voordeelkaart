package a6;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.x;

/* JADX INFO: compiled from: PlaceholderSpan.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0001\u0018\u0000 :2\u00020\u0001:\u0001#BA\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fB9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u000fJ;\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019JY\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010$R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010$R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010$R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b'\u0010,R$\u00101\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00168\u0006@BX\u0086.¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b#\u00100R$\u00103\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b(\u0010,R$\u00105\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00048F@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b%\u0010,R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"La6/j;", "Landroid/text/style/ReplacementSpan;", "", OTUXParamsKeys.OT_UX_WIDTH, "", "widthUnit", OTUXParamsKeys.OT_UX_HEIGHT, "heightUnit", "widthAsSpInPx", "heightAsSpInPx", "verticalAlign", "<init>", "(FIFIFFI)V", "Ll6/e;", "density", "(FIFILl6/e;I)V", "Landroid/graphics/Paint;", "paint", "", "text", "start", "end", "Landroid/graphics/Paint$FontMetricsInt;", "fm", "getSize", "(Landroid/graphics/Paint;Ljava/lang/CharSequence;IILandroid/graphics/Paint$FontMetricsInt;)I", "Landroid/graphics/Canvas;", "canvas", "x", "top", "y", "bottom", "Ll30/j0;", "draw", "(Landroid/graphics/Canvas;Ljava/lang/CharSequence;IIFIIILandroid/graphics/Paint;)V", "a", "F", "b", "I", "c", "d", "e", "f", "g", "()I", "value", "h", "Landroid/graphics/Paint$FontMetricsInt;", "()Landroid/graphics/Paint$FontMetricsInt;", "fontMetrics", "i", "widthPx", "j", "heightPx", "", "k", "Z", "isLaidOut", "l", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j extends ReplacementSpan {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f879m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float width;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int widthUnit;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float height;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int heightUnit;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float widthAsSpInPx;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float heightAsSpInPx;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int verticalAlign;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Paint.FontMetricsInt fontMetrics;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int widthPx;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int heightPx;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean isLaidOut;

    private j(float f11, int i11, float f12, int i12, float f13, float f14, int i13) {
        this.width = f11;
        this.widthUnit = i11;
        this.height = f12;
        this.heightUnit = i12;
        this.widthAsSpInPx = f13;
        this.heightAsSpInPx = f14;
        this.verticalAlign = i13;
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.fontMetrics;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        s.y("fontMetrics");
        return null;
    }

    public final int b() {
        if (!this.isLaidOut) {
            d6.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.heightPx;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getVerticalAlign() {
        return this.verticalAlign;
    }

    public final int d() {
        if (!this.isLaidOut) {
            d6.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.widthPx;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm2) {
        float f11;
        float f12;
        this.isLaidOut = true;
        float textSize = paint.getTextSize();
        this.fontMetrics = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            d6.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        int i11 = this.widthUnit;
        if (i11 == 0) {
            f11 = this.widthAsSpInPx;
        } else {
            if (i11 != 1) {
                d6.a.b("Unsupported unit.");
                throw new KotlinNothingValueException();
            }
            f11 = this.width * textSize;
        }
        this.widthPx = k.a(f11);
        int i12 = this.heightUnit;
        if (i12 == 0) {
            f12 = this.heightAsSpInPx;
        } else {
            if (i12 != 1) {
                d6.a.b("Unsupported unit.");
                throw new KotlinNothingValueException();
            }
            f12 = this.height * textSize;
        }
        this.heightPx = k.a(f12);
        if (fm2 != null) {
            fm2.ascent = a().ascent;
            fm2.descent = a().descent;
            fm2.leading = a().leading;
            switch (this.verticalAlign) {
                case 0:
                    if (fm2.ascent > (-b())) {
                        fm2.ascent = -b();
                    }
                    break;
                case 1:
                case 4:
                    if (fm2.ascent + b() > fm2.descent) {
                        fm2.descent = fm2.ascent + b();
                    }
                    break;
                case 2:
                case 5:
                    if (fm2.ascent > fm2.descent - b()) {
                        fm2.ascent = fm2.descent - b();
                    }
                    break;
                case 3:
                case 6:
                    if (fm2.descent - fm2.ascent < b()) {
                        int iB = fm2.ascent - ((b() - (fm2.descent - fm2.ascent)) / 2);
                        fm2.ascent = iB;
                        fm2.descent = iB + b();
                    }
                    break;
                default:
                    d6.a.a("Unknown verticalAlign.");
                    break;
            }
            fm2.top = Math.min(a().top, fm2.ascent);
            fm2.bottom = Math.max(a().bottom, fm2.descent);
        }
        return d();
    }

    public j(float f11, int i11, float f12, int i12, l6.e eVar, int i13) {
        this(f11, i11, f12, i12, i11 == 0 ? eVar.X0(x.f(f11)) : 0.0f, i12 == 0 ? eVar.X0(x.f(f12)) : 0.0f, i13);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x11, int top, int y11, int bottom, Paint paint) {
    }
}
