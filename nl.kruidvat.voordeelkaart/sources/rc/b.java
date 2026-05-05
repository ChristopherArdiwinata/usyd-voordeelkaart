package rc;

import ac.h;
import android.graphics.drawable.Drawable;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lc.ErrorResult;
import lc.SuccessResult;
import lc.i;
import mc.f;
import rc.d;
import wb.n;
import wb.v;

/* JADX INFO: compiled from: CrossfadeTransition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\rB-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lrc/b;", "Lrc/d;", "Lrc/e;", "target", "Llc/i;", "result", "", "durationMillis", "", "preferExactIntrinsicSize", "<init>", "(Lrc/e;Llc/i;IZ)V", "Ll30/j0;", "a", "()V", "Lrc/e;", "b", "Llc/i;", "c", "I", "()I", "d", "Z", "()Z", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e target;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i result;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int durationMillis;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean preferExactIntrinsicSize;

    public b(e eVar, i iVar, int i11, boolean z11) {
        this.target = eVar;
        this.result = iVar;
        this.durationMillis = i11;
        this.preferExactIntrinsicSize = z11;
        if (i11 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // rc.d
    public void a() {
        Drawable drawableD = this.target.d();
        n image = this.result.getImage();
        Drawable drawableA = image != null ? v.a(image, this.target.getView().getResources()) : null;
        f scale = this.result.getRequest().getScale();
        int i11 = this.durationMillis;
        i iVar = this.result;
        rc.a aVar = new rc.a(drawableD, drawableA, scale, i11, ((iVar instanceof SuccessResult) && ((SuccessResult) iVar).getIsPlaceholderCached()) ? false : true, this.preferExactIntrinsicSize);
        i iVar2 = this.result;
        if (iVar2 instanceof SuccessResult) {
            this.target.c(v.c(aVar));
        } else {
            if (!(iVar2 instanceof ErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            this.target.a(v.c(aVar));
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDurationMillis() {
        return this.durationMillis;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getPreferExactIntrinsicSize() {
        return this.preferExactIntrinsicSize;
    }

    /* JADX INFO: compiled from: CrossfadeTransition.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lrc/b$a;", "Lrc/d$a;", "", "durationMillis", "", "preferExactIntrinsicSize", "<init>", "(IZ)V", "Lrc/e;", "target", "Llc/i;", "result", "Lrc/d;", "a", "(Lrc/e;Llc/i;)Lrc/d;", "c", "I", "getDurationMillis", "()I", "d", "Z", "getPreferExactIntrinsicSize", "()Z", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements d.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int durationMillis;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final boolean preferExactIntrinsicSize;

        public a(int i11, boolean z11) {
            this.durationMillis = i11;
            this.preferExactIntrinsicSize = z11;
            if (i11 <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }

        @Override // rc.d.a
        public d a(e target, i result) {
            return !(result instanceof SuccessResult) ? d.a.f65588b.a(target, result) : ((SuccessResult) result).getDataSource() == h.MEMORY_CACHE ? d.a.f65588b.a(target, result) : new b(target, result, this.durationMillis, this.preferExactIntrinsicSize);
        }

        public /* synthetic */ a(int i11, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this((i12 & 1) != 0 ? 200 : i11, (i12 & 2) != 0 ? false : z11);
        }
    }
}
