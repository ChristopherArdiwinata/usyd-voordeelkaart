package b6;

import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: b6.e0, reason: from toString */
/* JADX INFO: compiled from: FontWeight.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lb6/e0;", "", "", "weight", "<init>", "(I)V", "other", "p", "(Lb6/e0;)I", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "q", "b", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FontWeight implements Comparable<FontWeight> {
    private static final List<FontWeight> A;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FontWeight f9698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FontWeight f9699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FontWeight f9700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final FontWeight f9701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final FontWeight f9702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final FontWeight f9703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final FontWeight f9704i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final FontWeight f9705j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final FontWeight f9706k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final FontWeight f9707l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final FontWeight f9708m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final FontWeight f9709n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final FontWeight f9710o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final FontWeight f9711p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final FontWeight f9712q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final FontWeight f9713r;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final FontWeight f9714x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final FontWeight f9715y;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final int weight;

    /* JADX INFO: renamed from: b6.e0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FontWeight.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR \u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR \u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\bR \u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010\bR \u0010%\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0006\u0012\u0004\b'\u0010\u0003\u001a\u0004\b&\u0010\bR \u0010(\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\u0006\u0012\u0004\b*\u0010\u0003\u001a\u0004\b)\u0010\b¨\u0006+"}, d2 = {"Lb6/e0$a;", "", "<init>", "()V", "Lb6/e0;", "W400", "Lb6/e0;", "h", "()Lb6/e0;", "getW400$annotations", "W500", "i", "getW500$annotations", "W600", "j", "getW600$annotations", "W700", "k", "getW700$annotations", "W800", "l", "getW800$annotations", "Light", "d", "getLight$annotations", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21707z2, "f", "getNormal$annotations", "Medium", "e", "getMedium$annotations", "SemiBold", "g", "getSemiBold$annotations", "Bold", "b", "getBold$annotations", "ExtraBold", "c", "getExtraBold$annotations", "Black", "a", "getBlack$annotations", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FontWeight a() {
            return FontWeight.f9715y;
        }

        public final FontWeight b() {
            return FontWeight.f9713r;
        }

        public final FontWeight c() {
            return FontWeight.f9714x;
        }

        public final FontWeight d() {
            return FontWeight.f9709n;
        }

        public final FontWeight e() {
            return FontWeight.f9711p;
        }

        public final FontWeight f() {
            return FontWeight.f9710o;
        }

        public final FontWeight g() {
            return FontWeight.f9712q;
        }

        public final FontWeight h() {
            return FontWeight.f9701f;
        }

        public final FontWeight i() {
            return FontWeight.f9702g;
        }

        public final FontWeight j() {
            return FontWeight.f9703h;
        }

        public final FontWeight k() {
            return FontWeight.f9704i;
        }

        public final FontWeight l() {
            return FontWeight.f9705j;
        }

        private Companion() {
        }
    }

    static {
        FontWeight fontWeight = new FontWeight(100);
        f9698c = fontWeight;
        FontWeight fontWeight2 = new FontWeight(200);
        f9699d = fontWeight2;
        FontWeight fontWeight3 = new FontWeight(300);
        f9700e = fontWeight3;
        FontWeight fontWeight4 = new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE);
        f9701f = fontWeight4;
        FontWeight fontWeight5 = new FontWeight(500);
        f9702g = fontWeight5;
        FontWeight fontWeight6 = new FontWeight(600);
        f9703h = fontWeight6;
        FontWeight fontWeight7 = new FontWeight(700);
        f9704i = fontWeight7;
        FontWeight fontWeight8 = new FontWeight(800);
        f9705j = fontWeight8;
        FontWeight fontWeight9 = new FontWeight(DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
        f9706k = fontWeight9;
        f9707l = fontWeight;
        f9708m = fontWeight2;
        f9709n = fontWeight3;
        f9710o = fontWeight4;
        f9711p = fontWeight5;
        f9712q = fontWeight6;
        f9713r = fontWeight7;
        f9714x = fontWeight8;
        f9715y = fontWeight9;
        A = kotlin.collections.u.q(fontWeight, fontWeight2, fontWeight3, fontWeight4, fontWeight5, fontWeight6, fontWeight7, fontWeight8, fontWeight9);
    }

    public FontWeight(int i11) {
        this.weight = i11;
        boolean z11 = false;
        if (1 <= i11 && i11 < 1001) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        d6.a.a("Font weight can be in range [1, 1000]. Current value: " + i11);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FontWeight) && this.weight == ((FontWeight) other).weight;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public int getWeight() {
        return this.weight;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int compareTo(FontWeight other) {
        return kotlin.jvm.internal.s.k(this.weight, other.weight);
    }

    public final int q() {
        return this.weight;
    }

    public String toString() {
        return "FontWeight(weight=" + this.weight + ')';
    }
}
