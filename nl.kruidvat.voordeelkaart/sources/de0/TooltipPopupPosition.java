package de0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: de0.r, reason: from toString */
/* JADX INFO: compiled from: TooltipPopup.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, d2 = {"Lde0/r;", "", "Ll6/o;", "offset", "Lde0/a;", "alignment", "", "centerPositionX", "<init>", "(JLde0/a;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "b", "Lde0/a;", "()Lde0/a;", "F", "()F", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TooltipPopupPosition {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final long offset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final a alignment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final float centerPositionX;

    public /* synthetic */ TooltipPopupPosition(long j11, a aVar, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, aVar, f11);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getCenterPositionX() {
        return this.centerPositionX;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getOffset() {
        return this.offset;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TooltipPopupPosition)) {
            return false;
        }
        TooltipPopupPosition tooltipPopupPosition = (TooltipPopupPosition) other;
        return l6.o.h(this.offset, tooltipPopupPosition.offset) && this.alignment == tooltipPopupPosition.alignment && Float.compare(this.centerPositionX, tooltipPopupPosition.centerPositionX) == 0;
    }

    public int hashCode() {
        return (((l6.o.k(this.offset) * 31) + this.alignment.hashCode()) * 31) + Float.hashCode(this.centerPositionX);
    }

    public String toString() {
        return "TooltipPopupPosition(offset=" + l6.o.n(this.offset) + ", alignment=" + this.alignment + ", centerPositionX=" + this.centerPositionX + ")";
    }

    private TooltipPopupPosition(long j11, a alignment, float f11) {
        kotlin.jvm.internal.s.i(alignment, "alignment");
        this.offset = j11;
        this.alignment = alignment;
        this.centerPositionX = f11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TooltipPopupPosition(long j11, a aVar, float f11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 1) != 0) {
            long j12 = 0;
            j11 = l6.o.d((j12 & 4294967295L) | (j12 << 32));
        }
        this(j11, (i11 & 2) != 0 ? a.TopCenter : aVar, (i11 & 4) != 0 ? 0.0f : f11, null);
    }
}
