package kotlin;

import com.adyen.threeds2.R;
import f40.k;
import java.util.List;
import k4.b;
import k4.v;
import k4.z;
import kotlin.C3835g3;
import kotlin.InterfaceC3827f2;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.pd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u0016\u0010\u0017\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R$\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\rR\u0011\u0010\u001d\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000bR\u0011\u0010\u001f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000b¨\u0006!"}, d2 = {"Lv3/pd;", "", "", "initialHeightOffsetLimit", "initialHeightOffset", "initialContentOffset", "<init>", "(FFF)V", "a", "F", "i", "()F", "m", "(F)V", "heightOffsetLimit", "<set-?>", "b", "Lz3/f2;", "g", "k", "contentOffset", "Lz3/f2;", "c", "_heightOffset", "newOffset", "h", "l", "heightOffset", "f", "collapsedFraction", "j", "overlappedFraction", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3454pd {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final v<C3454pd, ?> f79083e = b.b(new p() { // from class: v3.nd
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return C3454pd.c((z) obj, (C3454pd) obj2);
        }
    }, new l() { // from class: v3.od
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C3454pd.d((List) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private float heightOffsetLimit;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 contentOffset;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3827f2 _heightOffset;

    /* JADX INFO: renamed from: v3.pd$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lv3/pd$a;", "", "<init>", "()V", "Lk4/v;", "Lv3/pd;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final v<C3454pd, ?> a() {
            return C3454pd.f79083e;
        }

        private Companion() {
        }
    }

    public C3454pd(float f11, float f12, float f13) {
        this.heightOffsetLimit = f11;
        this.contentOffset = C3835g3.a(f13);
        this._heightOffset = C3835g3.a(f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(z zVar, C3454pd c3454pd) {
        return u.q(Float.valueOf(c3454pd.heightOffsetLimit), Float.valueOf(c3454pd.h()), Float.valueOf(c3454pd.g()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3454pd d(List list) {
        return new C3454pd(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue(), ((Number) list.get(2)).floatValue());
    }

    public final float f() {
        if (this.heightOffsetLimit == 0.0f) {
            return 0.0f;
        }
        return h() / this.heightOffsetLimit;
    }

    public final float g() {
        return this.contentOffset.a();
    }

    public final float h() {
        return this._heightOffset.a();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final float getHeightOffsetLimit() {
        return this.heightOffsetLimit;
    }

    public final float j() {
        float f11 = this.heightOffsetLimit;
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return 1 - (k.m(f11 - g(), this.heightOffsetLimit, 0.0f) / this.heightOffsetLimit);
    }

    public final void k(float f11) {
        this.contentOffset.J(f11);
    }

    public final void l(float f11) {
        this._heightOffset.J(k.m(f11, this.heightOffsetLimit, 0.0f));
    }

    public final void m(float f11) {
        this.heightOffsetLimit = f11;
    }
}
