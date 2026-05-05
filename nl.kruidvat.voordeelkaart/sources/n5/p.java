package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: DepthSortedSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\fJ\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0011\u0010\u001f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0014¨\u0006 "}, d2 = {"Ln5/p;", "", "", "extraAssertions", "<init>", "(Z)V", "Ln5/j0;", "node", "affectsLookahead", "f", "(Ln5/j0;Z)Z", "e", "(Ln5/j0;)Z", "Ln5/b0;", "invalidation", "Ll30/j0;", "d", "(Ln5/j0;Ln5/b0;)V", "j", "h", "()Z", "i", "Ln5/n;", "a", "Ln5/n;", "lookaheadAndAncestorMeasureSet", "b", "lookaheadAndAncestorPlaceSet", "c", "approachSet", "g", "affectsLookaheadMeasure", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n lookaheadAndAncestorMeasureSet;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n lookaheadAndAncestorPlaceSet;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final n approachSet;

    /* JADX INFO: compiled from: DepthSortedSet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51319a;

        static {
            int[] iArr = new int[b0.values().length];
            try {
                iArr[b0.LookaheadMeasurement.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b0.LookaheadPlacement.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b0.Measurement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b0.Placement.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f51319a = iArr;
        }
    }

    public p(boolean z11) {
        this.lookaheadAndAncestorMeasureSet = new n(z11);
        this.lookaheadAndAncestorPlaceSet = new n(z11);
        this.approachSet = new n(z11);
    }

    public final void d(j0 node, b0 invalidation) {
        int i11 = a.f51319a[invalidation.ordinal()];
        if (i11 == 1) {
            this.lookaheadAndAncestorMeasureSet.a(node);
            this.approachSet.a(node);
            return;
        }
        if (i11 == 2) {
            this.lookaheadAndAncestorPlaceSet.a(node);
            this.approachSet.a(node);
            return;
        }
        if (i11 == 3) {
            if (node.getLookaheadRoot() != null) {
                this.approachSet.a(node);
                return;
            } else {
                this.lookaheadAndAncestorMeasureSet.a(node);
                return;
            }
        }
        if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (node.getLookaheadRoot() != null) {
            this.approachSet.a(node);
        } else {
            this.lookaheadAndAncestorPlaceSet.a(node);
        }
    }

    public final boolean e(j0 node) {
        return this.lookaheadAndAncestorMeasureSet.b(node) || this.lookaheadAndAncestorPlaceSet.b(node) || this.approachSet.b(node);
    }

    public final boolean f(j0 node, boolean affectsLookahead) {
        boolean z11 = node.getLookaheadRoot() == null;
        boolean z12 = this.lookaheadAndAncestorMeasureSet.b(node) || this.lookaheadAndAncestorPlaceSet.b(node);
        return affectsLookahead ? !z11 && z12 : (z11 && z12) || this.approachSet.b(node);
    }

    public final boolean g() {
        return (this.approachSet.c() || this.lookaheadAndAncestorMeasureSet.c()) ? false : true;
    }

    public final boolean h() {
        return this.lookaheadAndAncestorMeasureSet.c() && this.approachSet.c() && this.lookaheadAndAncestorPlaceSet.c();
    }

    public final boolean i() {
        return !h();
    }

    public final boolean j(j0 node) {
        return this.approachSet.e(node) || this.lookaheadAndAncestorMeasureSet.e(node) || this.lookaheadAndAncestorPlaceSet.e(node);
    }
}
