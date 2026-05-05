package xb;

import com.adyen.threeds2.R;
import kotlin.C2393f2;
import kotlin.C3941v4;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3834g2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.s1;
import y60.b;
import y60.w;

/* JADX INFO: compiled from: CrossfadePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0017\u001a\u00020\u0016*\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0016*\u00020\u0012H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u00106\u001a\u0004\b9\u00108R+\u0010A\u001a\u00020:2\u0006\u0010;\u001a\u00020:8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010CR\u0016\u0010E\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u00106R\u0016\u0010G\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010FR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010HR(\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010I\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bJ\u0010&\u001a\u0004\bK\u0010(R\u001a\u0010M\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010.\u001a\u0004\b1\u00100¨\u0006N"}, d2 = {"Lxb/k;", "Lz4/c;", "start", "end", "Ll5/l;", "contentScale", "Ly60/b;", "duration", "Ly60/w;", "timeSource", "", "fadeStart", "preferExactIntrinsicSize", "<init>", "(Lz4/c;Lz4/c;Ll5/l;JLy60/w;ZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu4/k;", "o", "(Lz4/c;Lz4/c;)J", "Lx4/f;", "painter", "", "alpha", "Ll30/j0;", "p", "(Lx4/f;Lz4/c;F)V", "srcSize", "dstSize", "n", "(JJ)J", "m", "(Lx4/f;)V", "a", "(F)Z", "Lv4/s1;", "colorFilter", "b", "(Lv4/s1;)Z", "h", "Lz4/c;", "getEnd", "()Lz4/c;", "i", "Ll5/l;", "getContentScale", "()Ll5/l;", "j", "J", "getDuration-UwyO8pc", "()J", "k", "Ly60/w;", "getTimeSource", "()Ly60/w;", "l", "Z", "getFadeStart", "()Z", "getPreferExactIntrinsicSize", "", "<set-?>", "Lz3/g2;", "q", "()I", "r", "(I)V", "invalidateTick", "Ly60/v;", "Ly60/v;", "startTime", "isDone", "F", "maxAlpha", "Lv4/s1;", "value", "x", "getStart", "y", "intrinsicSize", "coil-compose-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k extends z4.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final z4.c end;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2414l contentScale;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long duration;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final y60.w timeSource;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean fadeStart;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final boolean preferExactIntrinsicSize;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 invalidateTick;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private y60.v startTime;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isDone;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private float maxAlpha;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private s1 colorFilter;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z4.c start;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final long intrinsicSize;

    public /* synthetic */ k(z4.c cVar, z4.c cVar2, InterfaceC2414l interfaceC2414l, long j11, y60.w wVar, boolean z11, boolean z12, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, cVar2, interfaceC2414l, j11, wVar, z11, z12);
    }

    private final long n(long srcSize, long dstSize) {
        return (srcSize == 9205357640488583168L || u4.k.k(srcSize) || dstSize == 9205357640488583168L || u4.k.k(dstSize)) ? dstSize : C2393f2.a(srcSize, this.contentScale.a(srcSize, dstSize));
    }

    private final long o(z4.c start, z4.c end) {
        long intrinsicSize = start != null ? start.getIntrinsicSize() : u4.k.INSTANCE.b();
        long intrinsicSize2 = end != null ? end.getIntrinsicSize() : u4.k.INSTANCE.b();
        boolean z11 = intrinsicSize != 9205357640488583168L;
        boolean z12 = intrinsicSize2 != 9205357640488583168L;
        if (z11 && z12) {
            float fMax = Math.max(Float.intBitsToFloat((int) (intrinsicSize >> 32)), Float.intBitsToFloat((int) (intrinsicSize2 >> 32)));
            return u4.k.d((((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (intrinsicSize & 4294967295L)), Float.intBitsToFloat((int) (intrinsicSize2 & 4294967295L))))) & 4294967295L) | (((long) Float.floatToRawIntBits(fMax)) << 32));
        }
        if (this.preferExactIntrinsicSize) {
            if (z11) {
                return intrinsicSize;
            }
            if (z12) {
                return intrinsicSize2;
            }
        }
        return u4.k.INSTANCE.a();
    }

    private final void p(x4.f fVar, z4.c cVar, float f11) {
        if (cVar == null || f11 <= 0.0f) {
            return;
        }
        long jA = fVar.a();
        long jN = n(cVar.getIntrinsicSize(), jA);
        if (jA == 9205357640488583168L || u4.k.k(jA)) {
            cVar.j(fVar, jN, f11, this.colorFilter);
            return;
        }
        float f12 = 2;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jA >> 32)) - Float.intBitsToFloat((int) (jN >> 32))) / f12;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jA & 4294967295L)) - Float.intBitsToFloat((int) (jN & 4294967295L))) / f12;
        fVar.getDrawContext().getTransform().j(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2);
        try {
            cVar.j(fVar, jN, f11, this.colorFilter);
        } finally {
            float f13 = -fIntBitsToFloat;
            float f14 = -fIntBitsToFloat2;
            fVar.getDrawContext().getTransform().j(f13, f14, f13, f14);
        }
    }

    private final int q() {
        return this.invalidateTick.g();
    }

    private final void r(int i11) {
        this.invalidateTick.k(i11);
    }

    @Override // z4.c
    protected boolean a(float alpha) {
        this.maxAlpha = alpha;
        return true;
    }

    @Override // z4.c
    protected boolean b(s1 colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    @Override // z4.c
    /* JADX INFO: renamed from: k, reason: from getter */
    public long getIntrinsicSize() {
        return this.intrinsicSize;
    }

    @Override // z4.c
    protected void m(x4.f fVar) {
        if (this.isDone) {
            p(fVar, this.end, this.maxAlpha);
            return;
        }
        y60.v vVarA = this.startTime;
        if (vVarA == null) {
            vVarA = this.timeSource.a();
            this.startTime = vVarA;
        }
        float fW = y60.b.w(vVarA.a()) / y60.b.w(this.duration);
        float fM = f40.k.m(fW, 0.0f, 1.0f);
        float f11 = this.maxAlpha;
        float f12 = fM * f11;
        if (this.fadeStart) {
            f11 -= f12;
        }
        this.isDone = fW >= 1.0f;
        p(fVar, this.start, f11);
        p(fVar, this.end, f12);
        if (this.isDone) {
            this.start = null;
        } else {
            r(q() + 1);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ k(z4.c cVar, z4.c cVar2, InterfaceC2414l interfaceC2414l, long j11, y60.w wVar, boolean z11, boolean z12, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        long jC;
        InterfaceC2414l interfaceC2414lE = (i11 & 4) != 0 ? InterfaceC2414l.INSTANCE.e() : interfaceC2414l;
        if ((i11 & 8) != 0) {
            b.Companion companion = y60.b.INSTANCE;
            jC = y60.d.C(200, y60.e.MILLISECONDS);
        } else {
            jC = j11;
        }
        this(cVar, cVar2, interfaceC2414lE, jC, (i11 & 16) != 0 ? w.a.f90095a : wVar, (i11 & 32) != 0 ? true : z11, (i11 & 64) != 0 ? false : z12, null);
    }

    private k(z4.c cVar, z4.c cVar2, InterfaceC2414l interfaceC2414l, long j11, y60.w wVar, boolean z11, boolean z12) {
        this.end = cVar2;
        this.contentScale = interfaceC2414l;
        this.duration = j11;
        this.timeSource = wVar;
        this.fadeStart = z11;
        this.preferExactIntrinsicSize = z12;
        this.invalidateTick = C3941v4.a(0);
        this.maxAlpha = 1.0f;
        this.start = cVar;
        this.intrinsicSize = o(cVar, cVar2);
    }
}
