package y3;

import b6.FontWeight;
import b6.m;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TypefaceTokens.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0015"}, d2 = {"Ly3/p0;", "", "<init>", "()V", "Lb6/i0;", "b", "Lb6/i0;", "a", "()Lb6/i0;", "Brand", "c", "Plain", "Lb6/e0;", "d", "Lb6/e0;", "()Lb6/e0;", "WeightBold", "e", "WeightMedium", "f", "WeightRegular", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p0 f89340a = new p0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final b6.i0 Brand;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final b6.i0 Plain;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final FontWeight WeightBold;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final FontWeight WeightMedium;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final FontWeight WeightRegular;

    static {
        m.Companion companion = b6.m.INSTANCE;
        Brand = companion.b();
        Plain = companion.b();
        FontWeight.Companion companion2 = FontWeight.INSTANCE;
        WeightBold = companion2.b();
        WeightMedium = companion2.e();
        WeightRegular = companion2.f();
    }

    private p0() {
    }

    public final b6.i0 a() {
        return Brand;
    }

    public final b6.i0 b() {
        return Plain;
    }

    public final FontWeight c() {
        return WeightBold;
    }

    public final FontWeight d() {
        return WeightMedium;
    }

    public final FontWeight e() {
        return WeightRegular;
    }
}
