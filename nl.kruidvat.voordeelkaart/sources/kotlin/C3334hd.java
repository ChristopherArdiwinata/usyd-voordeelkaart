package kotlin;

import com.adyen.threeds2.R;
import i2.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.r1;
import v4.t1;

/* JADX INFO: renamed from: v3.hd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJI\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b \u0010\u001a¨\u0006!"}, d2 = {"Lv3/hd;", "", "Lv4/r1;", "containerColor", "scrolledContainerColor", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "subtitleContentColor", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJ)Lv3/hd;", "", "colorTransitionFraction", "a", "(F)J", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "getContainerColor-0d7_KjU", "()J", "getScrolledContainerColor-0d7_KjU", "c", "e", "d", "g", "f", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3334hd {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long containerColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long scrolledContainerColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long navigationIconContentColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long titleContentColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long actionIconContentColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long subtitleContentColor;

    public /* synthetic */ C3334hd(long j11, long j12, long j13, long j14, long j15, long j16, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13, j14, j15, j16);
    }

    public static /* synthetic */ C3334hd c(C3334hd c3334hd, long j11, long j12, long j13, long j14, long j15, long j16, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = c3334hd.containerColor;
        }
        return c3334hd.b(j11, (i11 & 2) != 0 ? c3334hd.scrolledContainerColor : j12, (i11 & 4) != 0 ? c3334hd.navigationIconContentColor : j13, (i11 & 8) != 0 ? c3334hd.titleContentColor : j14, (i11 & 16) != 0 ? c3334hd.actionIconContentColor : j15, (i11 & 32) != 0 ? c3334hd.subtitleContentColor : j16);
    }

    public final long a(float colorTransitionFraction) {
        return t1.h(this.containerColor, this.scrolledContainerColor, g0.c().a(colorTransitionFraction));
    }

    public final C3334hd b(long containerColor, long scrolledContainerColor, long navigationIconContentColor, long titleContentColor, long actionIconContentColor, long subtitleContentColor) {
        return new C3334hd(containerColor != 16 ? containerColor : this.containerColor, scrolledContainerColor != 16 ? scrolledContainerColor : this.scrolledContainerColor, navigationIconContentColor != 16 ? navigationIconContentColor : this.navigationIconContentColor, titleContentColor != 16 ? titleContentColor : this.titleContentColor, actionIconContentColor != 16 ? actionIconContentColor : this.actionIconContentColor, subtitleContentColor != 16 ? subtitleContentColor : this.subtitleContentColor, null);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getActionIconContentColor() {
        return this.actionIconContentColor;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getNavigationIconContentColor() {
        return this.navigationIconContentColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C3334hd)) {
            return false;
        }
        C3334hd c3334hd = (C3334hd) other;
        return r1.p(this.containerColor, c3334hd.containerColor) && r1.p(this.scrolledContainerColor, c3334hd.scrolledContainerColor) && r1.p(this.navigationIconContentColor, c3334hd.navigationIconContentColor) && r1.p(this.titleContentColor, c3334hd.titleContentColor) && r1.p(this.actionIconContentColor, c3334hd.actionIconContentColor) && r1.p(this.subtitleContentColor, c3334hd.subtitleContentColor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getSubtitleContentColor() {
        return this.subtitleContentColor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getTitleContentColor() {
        return this.titleContentColor;
    }

    public int hashCode() {
        return (((((((((r1.v(this.containerColor) * 31) + r1.v(this.scrolledContainerColor)) * 31) + r1.v(this.navigationIconContentColor)) * 31) + r1.v(this.titleContentColor)) * 31) + r1.v(this.actionIconContentColor)) * 31) + r1.v(this.subtitleContentColor);
    }

    private C3334hd(long j11, long j12, long j13, long j14, long j15, long j16) {
        this.containerColor = j11;
        this.scrolledContainerColor = j12;
        this.navigationIconContentColor = j13;
        this.titleContentColor = j14;
        this.actionIconContentColor = j15;
        this.subtitleContentColor = j16;
    }
}
