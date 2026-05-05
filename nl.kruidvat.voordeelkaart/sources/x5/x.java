package x5;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import v4.Shadow;

/* JADX INFO: compiled from: Paragraph.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u0015J\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0016H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\rH&¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J'\u0010/\u001a\u00020.2\u0006\u0010)\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H&¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b1\u0010\u000bJ)\u00107\u001a\u0002062\u0006\u00102\u001a\u00020.2\u0006\u00104\u001a\u0002032\b\b\u0001\u00105\u001a\u00020\u0002H&¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020.2\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b9\u0010:JO\u0010G\u001a\u0002062\u0006\u0010<\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020=2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\b\b\u0002\u0010F\u001a\u00020EH&¢\u0006\u0004\bG\u0010HJW\u0010L\u001a\u0002062\u0006\u0010<\u001a\u00020;2\u0006\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020\r2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010A2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010C2\b\b\u0002\u0010F\u001a\u00020EH&¢\u0006\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010OR\u0014\u0010T\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010OR\u0014\u0010V\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010OR\u0014\u0010X\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010OR\u0014\u0010Z\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010OR\u0014\u0010]\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0a8&X¦\u0004¢\u0006\u0006\u001a\u0004\bb\u0010c\u0082\u0001\u0001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006fÀ\u0006\u0003"}, d2 = {"Lx5/x;", "", "", "start", "end", "Lv4/q3;", "t", "(II)Lv4/q3;", "offset", "Lu4/g;", "g", "(I)Lu4/g;", "lineIndex", "", "w", "(I)F", "n", "f", "B", "o", "k", "(I)I", "", "visibleEnd", "l", "(IZ)I", "z", "usePrimaryDirection", "v", "(IZ)F", "Li6/i;", "e", "(I)Li6/i;", "A", "vertical", "q", "(F)I", "Lu4/e;", "position", "j", "(J)I", "rect", "Lx5/l3;", "granularity", "Lx5/p3;", "inclusionStrategy", "Lx5/z3;", "r", "(Lu4/g;ILx5/p3;)J", m20.a.f49006c, "range", "", "array", "arrayStart", "Ll30/j0;", "x", "(J[FI)V", "h", "(I)J", "Lv4/l1;", "canvas", "Lv4/r1;", "color", "Lv4/c4;", "shadow", "Li6/k;", "textDecoration", "Lx4/g;", "drawStyle", "Lv4/c1;", "blendMode", "F", "(Lv4/l1;JLv4/c4;Li6/k;Lx4/g;I)V", "Lv4/j1;", "brush", "alpha", "s", "(Lv4/l1;Lv4/j1;FLv4/c4;Li6/k;Lx4/g;I)V", "c", "()F", OTUXParamsKeys.OT_UX_WIDTH, "b", OTUXParamsKeys.OT_UX_HEIGHT, "d", "minIntrinsicWidth", "a", "maxIntrinsicWidth", "i", "firstBaseline", "y", "lastBaseline", "p", "()Z", "didExceedMaxLines", "m", "()I", "lineCount", "", "E", "()Ljava/util/List;", "placeholderRects", "Lx5/b;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface x {
    static /* synthetic */ void C(x xVar, v4.l1 l1Var, v4.j1 j1Var, float f11, Shadow shadow, i6.k kVar, x4.g gVar, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-hn5TExg");
        }
        if ((i12 & 4) != 0) {
            f11 = Float.NaN;
        }
        xVar.s(l1Var, j1Var, f11, (i12 & 8) != 0 ? null : shadow, (i12 & 16) != 0 ? null : kVar, (i12 & 32) != 0 ? null : gVar, (i12 & 64) != 0 ? x4.f.INSTANCE.a() : i11);
    }

    static /* synthetic */ void u(x xVar, v4.l1 l1Var, long j11, Shadow shadow, i6.k kVar, x4.g gVar, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: paint-LG529CI");
        }
        xVar.F(l1Var, (i12 & 2) != 0 ? v4.r1.INSTANCE.h() : j11, (i12 & 4) != 0 ? null : shadow, (i12 & 8) != 0 ? null : kVar, (i12 & 16) == 0 ? gVar : null, (i12 & 32) != 0 ? x4.f.INSTANCE.a() : i11);
    }

    i6.i A(int offset);

    float B(int lineIndex);

    u4.g D(int offset);

    List<u4.g> E();

    void F(v4.l1 canvas, long color, Shadow shadow, i6.k textDecoration, x4.g drawStyle, int blendMode);

    float a();

    float b();

    float c();

    float d();

    i6.i e(int offset);

    float f(int lineIndex);

    u4.g g(int offset);

    long h(int offset);

    float i();

    int j(long position);

    int k(int lineIndex);

    int l(int lineIndex, boolean visibleEnd);

    int m();

    float n(int lineIndex);

    float o(int lineIndex);

    boolean p();

    int q(float vertical);

    long r(u4.g rect, int granularity, p3 inclusionStrategy);

    void s(v4.l1 canvas, v4.j1 brush, float alpha, Shadow shadow, i6.k textDecoration, x4.g drawStyle, int blendMode);

    v4.q3 t(int start, int end);

    float v(int offset, boolean usePrimaryDirection);

    float w(int lineIndex);

    void x(long range, float[] array, int arrayStart);

    float y();

    int z(int offset);
}
