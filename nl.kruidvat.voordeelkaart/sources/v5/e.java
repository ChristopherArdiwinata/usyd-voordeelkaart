package v5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.o;
import n5.j;
import v4.k3;

/* JADX INFO: compiled from: RelativeLayoutBounds.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001BC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lv5/e;", "", "", "topLeft", "bottomRight", "Ll6/o;", "windowOffset", "screenOffset", "windowSize", "Lv4/k3;", "viewToWindowMatrix", "Ln5/j;", "node", "<init>", "(JJJJJ[FLn5/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "b", "c", "d", "e", "f", "[F", "g", "Ln5/j;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long topLeft;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long bottomRight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long windowOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long screenOffset;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long windowSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float[] viewToWindowMatrix;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final j node;

    public /* synthetic */ e(long j11, long j12, long j13, long j14, long j15, float[] fArr, j jVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13, j14, j15, fArr, jVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L65
            java.lang.Class<v5.e> r2 = v5.e.class
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L10
            goto L65
        L10:
            v5.e r7 = (v5.e) r7
            long r2 = r6.topLeft
            long r4 = r7.topLeft
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L1b
            return r1
        L1b:
            long r2 = r6.bottomRight
            long r4 = r7.bottomRight
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L24
            return r1
        L24:
            long r2 = r6.windowSize
            long r4 = r7.windowSize
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2d
            return r1
        L2d:
            long r2 = r6.windowOffset
            long r4 = r7.windowOffset
            boolean r2 = l6.o.h(r2, r4)
            if (r2 != 0) goto L38
            return r1
        L38:
            long r2 = r6.screenOffset
            long r4 = r7.screenOffset
            boolean r2 = l6.o.h(r2, r4)
            if (r2 != 0) goto L43
            return r1
        L43:
            float[] r2 = r6.viewToWindowMatrix
            float[] r3 = r7.viewToWindowMatrix
            if (r2 != 0) goto L4f
            if (r3 != 0) goto L4d
            r2 = r0
            goto L56
        L4d:
            r2 = r1
            goto L56
        L4f:
            if (r3 != 0) goto L52
            goto L4d
        L52:
            boolean r2 = v4.k3.e(r2, r3)
        L56:
            if (r2 != 0) goto L59
            return r1
        L59:
            n5.j r2 = r6.node
            n5.j r7 = r7.node
            boolean r7 = kotlin.jvm.internal.s.e(r2, r7)
            if (r7 != 0) goto L64
            return r1
        L64:
            return r0
        L65:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v5.e.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        int iHashCode = ((((((((Long.hashCode(this.topLeft) * 31) + Long.hashCode(this.bottomRight)) * 31) + Long.hashCode(this.windowSize)) * 31) + o.k(this.windowOffset)) * 31) + o.k(this.screenOffset)) * 31;
        float[] fArr = this.viewToWindowMatrix;
        return ((iHashCode + (fArr != null ? k3.f(fArr) : 0)) * 31) + this.node.hashCode();
    }

    private e(long j11, long j12, long j13, long j14, long j15, float[] fArr, j jVar) {
        this.topLeft = j11;
        this.bottomRight = j12;
        this.windowOffset = j13;
        this.screenOffset = j14;
        this.windowSize = j15;
        this.viewToWindowMatrix = fArr;
        this.node = jVar;
    }
}
