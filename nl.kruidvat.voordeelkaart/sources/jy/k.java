package jy;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: compiled from: SymbolInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final k[] f42872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static k[] f42873j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f42874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f42878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f42879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f42880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f42881h;

    static {
        k[] kVarArr = {new k(false, 3, 5, 8, 8, 1), new k(false, 5, 7, 10, 10, 1), new k(true, 5, 7, 16, 6, 1), new k(false, 8, 10, 12, 12, 1), new k(true, 10, 11, 14, 6, 2), new k(false, 12, 12, 14, 14, 1), new k(true, 16, 14, 24, 10, 1), new k(false, 18, 14, 16, 16, 1), new k(false, 22, 18, 18, 18, 1), new k(true, 22, 18, 16, 10, 2), new k(false, 30, 20, 20, 20, 1), new k(true, 32, 24, 16, 14, 2), new k(false, 36, 24, 22, 22, 1), new k(false, 44, 28, 24, 24, 1), new k(true, 49, 28, 22, 14, 2), new k(false, 62, 36, 14, 14, 4), new k(false, 86, 42, 16, 16, 4), new k(false, R.styleable.AppCompatTheme_tooltipForegroundColor, 48, 18, 18, 4), new k(false, 144, 56, 20, 20, 4), new k(false, 174, 68, 22, 22, 4), new k(false, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, 84, 24, 24, 4, 102, 42), new k(false, 280, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 14, 14, 16, 140, 56), new k(false, 368, 144, 16, 16, 16, 92, 36), new k(false, 456, 192, 18, 18, 16, R.styleable.AppCompatTheme_tooltipForegroundColor, 48), new k(false, 576, 224, 20, 20, 16, 144, 56), new k(false, 696, 272, 22, 22, 16, 174, 68), new k(false, 816, 336, 24, 24, 16, 136, 56), new k(false, 1050, 408, 18, 18, 36, 175, 68), new k(false, 1304, 496, 20, 20, 36, 163, 62), new d()};
        f42872i = kVarArr;
        f42873j = kVarArr;
    }

    public k(boolean z11, int i11, int i12, int i13, int i14, int i15) {
        this(z11, i11, i12, i13, i14, i15, i11, i12);
    }

    private int e() {
        int i11 = this.f42879f;
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2 && i11 != 4) {
                if (i11 == 16) {
                    return 4;
                }
                if (i11 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i12;
    }

    private int k() {
        int i11 = this.f42879f;
        if (i11 == 1 || i11 == 2) {
            return 1;
        }
        if (i11 == 4) {
            return 2;
        }
        if (i11 == 16) {
            return 4;
        }
        if (i11 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public static k l(int i11, l lVar, com.google.zxing.b bVar, com.google.zxing.b bVar2, boolean z11) {
        for (k kVar : f42873j) {
            if (!(lVar == l.FORCE_SQUARE && kVar.f42874a) && ((lVar != l.FORCE_RECTANGLE || kVar.f42874a) && ((bVar == null || (kVar.j() >= bVar.b() && kVar.i() >= bVar.a())) && ((bVar2 == null || (kVar.j() <= bVar2.b() && kVar.i() <= bVar2.a())) && i11 <= kVar.f42875b)))) {
                return kVar;
            }
        }
        if (!z11) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i11);
    }

    public final int a() {
        return this.f42875b;
    }

    public int b(int i11) {
        return this.f42880g;
    }

    public final int c() {
        return this.f42876c;
    }

    public final int d(int i11) {
        return this.f42881h;
    }

    public int f() {
        return this.f42875b / this.f42880g;
    }

    public final int g() {
        return k() * this.f42878e;
    }

    public final int h() {
        return e() * this.f42877d;
    }

    public final int i() {
        return g() + (k() << 1);
    }

    public final int j() {
        return h() + (e() << 1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f42874a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.f42877d);
        sb2.append('x');
        sb2.append(this.f42878e);
        sb2.append(", symbol size ");
        sb2.append(j());
        sb2.append('x');
        sb2.append(i());
        sb2.append(", symbol data size ");
        sb2.append(h());
        sb2.append('x');
        sb2.append(g());
        sb2.append(", codewords ");
        sb2.append(this.f42875b);
        sb2.append('+');
        sb2.append(this.f42876c);
        return sb2.toString();
    }

    k(boolean z11, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f42874a = z11;
        this.f42875b = i11;
        this.f42876c = i12;
        this.f42877d = i13;
        this.f42878e = i14;
        this.f42879f = i15;
        this.f42880g = i16;
        this.f42881h = i17;
    }
}
