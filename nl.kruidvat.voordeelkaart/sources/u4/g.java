package u4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Rect.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0087\b\u0018\u0000 32\u00020\u0001:\u0001(B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J8\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010&\u001a\u00020\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010)\u0012\u0004\b/\u0010-\u001a\u0004\b.\u0010+R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010)\u0012\u0004\b1\u0010-\u001a\u0004\b0\u0010+R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010)\u0012\u0004\b4\u0010-\u001a\u0004\b3\u0010+R\u001a\u00109\u001a\u0002058FX\u0087\u0004¢\u0006\f\u0012\u0004\b8\u0010-\u001a\u0004\b6\u00107R\u001a\u0010=\u001a\u00020\u001a8FX\u0087\u0004¢\u0006\f\u0012\u0004\b<\u0010-\u001a\u0004\b:\u0010;R\u0011\u0010?\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b>\u00107R\u0011\u0010A\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b@\u00107R\u0011\u0010C\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bB\u00107¨\u0006D"}, d2 = {"Lu4/g;", "", "", "left", "top", "right", "bottom", "<init>", "(FFFF)V", "Lu4/e;", "offset", "r", "(J)Lu4/g;", "translateX", "translateY", "q", "(FF)Lu4/g;", "other", "n", "(Lu4/g;)Lu4/g;", "otherLeft", "otherTop", "otherRight", "otherBottom", "m", "(FFFF)Lu4/g;", "", "p", "(Lu4/g;)Z", "b", "(J)Z", "", "toString", "()Ljava/lang/String;", "c", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "a", "F", "h", "()F", "getLeft$annotations", "()V", "k", "getTop$annotations", "i", "getRight$annotations", "d", "e", "getBottom$annotations", "Lu4/k;", "j", "()J", "getSize-NH-jbRc$annotations", "size", "o", "()Z", "isEmpty$annotations", "isEmpty", "l", "topLeft", "g", "center", "f", "bottomRight", "ui-geometry"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g f75062f = new g(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float left;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final float top;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final float right;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float bottom;

    /* JADX INFO: renamed from: u4.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Rect.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lu4/g$a;", "", "<init>", "()V", "Lu4/g;", "Zero", "Lu4/g;", "a", "()Lu4/g;", "getZero$annotations", "ui-geometry"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g a() {
            return g.f75062f;
        }

        private Companion() {
        }
    }

    public g(float f11, float f12, float f13, float f14) {
        this.left = f11;
        this.top = f12;
        this.right = f13;
        this.bottom = f14;
    }

    public static /* synthetic */ g d(g gVar, float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = gVar.left;
        }
        if ((i11 & 2) != 0) {
            f12 = gVar.top;
        }
        if ((i11 & 4) != 0) {
            f13 = gVar.right;
        }
        if ((i11 & 8) != 0) {
            f14 = gVar.bottom;
        }
        return gVar.c(f11, f12, f13, f14);
    }

    public final boolean b(long offset) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (offset >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (offset & 4294967295L));
        return (fIntBitsToFloat >= this.left) & (fIntBitsToFloat < this.right) & (fIntBitsToFloat2 >= this.top) & (fIntBitsToFloat2 < this.bottom);
    }

    public final g c(float left, float top, float right, float bottom) {
        return new g(left, top, right, bottom);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof g)) {
            return false;
        }
        g gVar = (g) other;
        return Float.compare(this.left, gVar.left) == 0 && Float.compare(this.top, gVar.top) == 0 && Float.compare(this.right, gVar.right) == 0 && Float.compare(this.bottom, gVar.bottom) == 0;
    }

    public final long f() {
        float f11 = this.right;
        return e.e((((long) Float.floatToRawIntBits(this.bottom)) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32));
    }

    public final long g() {
        float right = this.left + ((getRight() - getLeft()) / 2.0f);
        return e.e((((long) Float.floatToRawIntBits(this.top + ((getBottom() - getTop()) / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(right) << 32));
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.right)) * 31) + Float.hashCode(this.bottom);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final float getRight() {
        return this.right;
    }

    public final long j() {
        float right = getRight() - getLeft();
        return k.d((((long) Float.floatToRawIntBits(getBottom() - getTop())) & 4294967295L) | (Float.floatToRawIntBits(right) << 32));
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    public final long l() {
        float f11 = this.left;
        return e.e((((long) Float.floatToRawIntBits(this.top)) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32));
    }

    public final g m(float otherLeft, float otherTop, float otherRight, float otherBottom) {
        return new g(Math.max(this.left, otherLeft), Math.max(this.top, otherTop), Math.min(this.right, otherRight), Math.min(this.bottom, otherBottom));
    }

    public final g n(g other) {
        return new g(Math.max(this.left, other.left), Math.max(this.top, other.top), Math.min(this.right, other.right), Math.min(this.bottom, other.bottom));
    }

    public final boolean o() {
        return (this.left >= this.right) | (this.top >= this.bottom);
    }

    public final boolean p(g other) {
        return (this.left < other.right) & (other.left < this.right) & (this.top < other.bottom) & (other.top < this.bottom);
    }

    public final g q(float translateX, float translateY) {
        return new g(this.left + translateX, this.top + translateY, this.right + translateX, this.bottom + translateY);
    }

    public final g r(long offset) {
        int i11 = (int) (offset >> 32);
        int i12 = (int) (offset & 4294967295L);
        return new g(this.left + Float.intBitsToFloat(i11), this.top + Float.intBitsToFloat(i12), this.right + Float.intBitsToFloat(i11), this.bottom + Float.intBitsToFloat(i12));
    }

    public String toString() {
        return "Rect.fromLTRB(" + b.a(this.left, 1) + ", " + b.a(this.top, 1) + ", " + b.a(this.right, 1) + ", " + b.a(this.bottom, 1) + ')';
    }
}
